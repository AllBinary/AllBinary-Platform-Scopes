#!/usr/bin/env bash

# Checks the Scopes files the Scopes converter generated. The Scopes files are the Goose converter's output translated to
# Scopes functions, so a project is one program like Goose: the hand written runtime, the Scopes sources of the
# dependencies (META-INF/scopes/src of their jars) and this project are copied to one tree and ScopesProgramGenerator writes
# jprogram.sc (the runtime's imports, checks and globals, class ids, top level globals, a forward declaration of every
# function, every file, method dispatchers, field accessors, and stubs for classes of dependencies Maven does not add,
# which are reported, then a static-typify of every function with its parameter types). The generator reports missing
# classes, unresolved members, functions defined twice, signatures without a definition and files the translator could
# not translate. Then scopes loads the program: an undeclared name fails when scopes expands it (even in a function no one
# calls), and static-typify types every function (a wrong argument count, a parameter given another type or a wrong
# result type fails it); scopes exits 1 on any error. The program prints "Scopes program loaded" after the typing, which
# the module requires. In the mode run it then runs jr_runInits (JIT compiled): every file init and every static
# initializer, printing "Scopes clinit exception: <name>: <exception>" for each one that leaves an exception uncaught (reported,
# not a failure: Java throws in some too) and "Scopes static initializers run <n>" at the end, which the
# module requires. No game code runs.
# This project's sources are written to <output>/src.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error
# compiler: scopes.exe; flags: the mode (run: typify, then every static initializer; typify: the type check alone)

set -uo pipefail

export PATH="/usr/local/bin:/usr/bin:/bin:$PATH"
export LC_ALL=C

source_dir="$(cygpath -u "$1")"
output_dir="$(cygpath -u "$2")"
object_dir="$(cygpath -u "$3")"
dependency_dir="$(cygpath -u "$4")"
runtime_dir="$(cygpath -u "$5")"
compiler="$(cygpath -u "$6")"
mode="$7"
artifact="$8"
fail_on_error="${9:-true}"
generator="G:/mnt/bc/mydev/work/allbinary_src/JavaAsXmlToLanguageLibraryM/src/main/java/org/allbinary/converter/scopes/ScopesProgramGenerator.java"
loaded="Scopes program loaded"
clinit_exception="Scopes clinit exception: "
inits_run="Scopes static initializers run"

if [ ! -d "$source_dir" ]; then
    echo "No Scopes sources: $source_dir"
    exit 0
fi
rm -rf "$output_dir" "$object_dir"
tree="$object_dir/tree"
mkdir -p "$output_dir/src" "$output_dir/modules/$artifact" "$tree"
cp -R "$source_dir/." "$output_dir/src/"
# The sources again under modules/<artifactId>: all dependency jars are unpacked into one folder, so a class two modules
# have (a platform variant and its No*/Null*/None* stub) is only told apart there
cp -R "$source_dir/." "$output_dir/modules/$artifact/"
cp -R "$runtime_dir/." "$tree/"
if [ -d "$dependency_dir/src" ]; then
    cp -R "$dependency_dir/src/." "$tree/"
fi
# A file more dependency modules have: the one of a module that is not a No*/Null*/None* stub, else the one with more
# functions (a superset satisfies code written against the smaller one), as for Goose
if [ -d "$dependency_dir/modules" ]; then
    perl -e '
        use strict;
        my ($modules, $target) = @ARGV;
        my %candidates;
        opendir(my $dir, $modules) or exit 0;
        my @names = sort grep { !/^\./ && -d "$modules/$_" } readdir($dir);
        closedir($dir);
        for my $module (@names) {
            my @stack = ("");
            while (@stack) {
                my $relative = shift @stack;
                my $path = $relative eq "" ? "$modules/$module" : "$modules/$module/$relative";
                if (-d $path) {
                    opendir(my $sub, $path) or next;
                    push @stack, map { $relative eq "" ? $_ : "$relative/$_" } grep { !/^\./ } readdir($sub);
                    closedir($sub);
                } elsif ($relative =~ /\.sc$/) {
                    push @{$candidates{$relative}}, $module;
                }
            }
        }
        sub stub { return $_[0] =~ /^(No|Null|None)[A-Z]/ ? 1 : 0; }
        sub members {
            my ($file) = @_;
            open(my $in, "<", $file) or return 0;
            my $count = 0;
            while (my $line = <$in>) { $count++ if $line =~ /^fn [A-Za-z_][A-Za-z0-9_]* \(/; }
            close($in);
            return $count;
        }
        for my $relative (sort keys %candidates) {
            my @list = @{$candidates{$relative}};
            next if @list < 2;
            my $best = $list[0];
            for my $module (@list[1..$#list]) {
                my ($a, $b) = (stub($best), stub($module));
                if ($a != $b) {
                    $best = $module if $a;
                } elsif (members("$modules/$module/$relative") > members("$modules/$best/$relative")) {
                    $best = $module;
                }
            }
            print "Scopes duplicate file $relative: using $best (of @list)\n";
            system("cp", "$modules/$best/$relative", "$target/$relative");
        }
    ' "$dependency_dir/modules" "$tree"
fi
cp -R "$source_dir/." "$tree/"
echo "Scopes files: $(find "$source_dir" -type f -name '*.sc' | wc -l)"

# A deep project folder plus a deep package can pass the Windows 260 character path limit, so the program is made in a
# short temporary copy of the tree
short_tree="$(mktemp -d /tmp/scopesXXXXXX)"
trap 'rm -rf "$short_tree"' EXIT
cp -R "$tree/." "$short_tree/"
cd "$short_tree" || exit 1
generated="$(java "$generator" . jprogram.sc "" "$mode")" || { echo "$generated"; exit 1; }
echo "$generated" | grep -v -E '^Scopes program: (same name interface|a class of another package)' | head -60
# The classes the program has, so an optional dependency adder adds only classes no file defines
grep -h -o -E "^# j(class|interface) [A-Za-z0-9_\$]+" -r --include='*.sc' . | sed 's/^.* //' | sort -u > "$object_dir/defined.txt"
cp jprogram.sc "$object_dir/"

errors=0
# A class no file of the program defines, a member or virtual method no class of the program has, a function two files
# define, a signature without a definition or an untranslated file: the module fails
findings="$(echo "$generated" | grep -c -E '^Scopes (missing class|unresolved|duplicate function|untranslated file):')"
errors=$((errors + findings))
# scopes expands the program (every name), types every function (static-typify) and exits 1 on an error. The Windows JIT
# (LLVM RuntimeDyld COFF) sometimes stops compiling the biggest programs' static initializer run with "LLVM ERROR:
# IMAGE_REL_AMD64_ADDR32NB relocation requires an ordered section layout" (exit 3): where the memory of the sections lands
# decides it (DamageGame, 22315 functions: 1 of 4 runs of the same program), not the program, so that error alone is retried
# (at most 4 runs, each one reported)
attempt=1
while true; do
    timeout 3600 "$compiler" jprogram.sc < /dev/null > scopes.out 2>&1
    status=$?
    if [ "$status" != "0" ] && [ "$attempt" -lt 4 ] && grep -q -F "LLVM ERROR: IMAGE_REL_AMD64_ADDR32NB relocation requires an ordered section layout" scopes.out; then
        echo "Scopes JIT section layout error (LLVM IMAGE_REL_AMD64_ADDR32NB) in run $attempt: scopes runs the program again"
        attempt=$((attempt + 1))
        continue
    fi
    break
done
output="$(tr -d '\r' < scopes.out | sed 's/\x1b\[[0-9;]*m//g')"
diagnostics="$(echo "$output" | grep -v -x -F "$loaded" | grep -v -E "^[[:space:]]*$|^$clinit_exception|^$inits_run " )"
diagnostic_count=0
if [ -n "$diagnostics" ]; then
    diagnostic_count="$(echo "$diagnostics" | grep -c -E 'error:')"
    # The error message comes last in scopes' output (after the trace of the expansion), so it is printed first
    echo "$diagnostics" | grep -E 'error:' | head -10
    echo "$diagnostics" | head -40
fi
errors=$((errors + diagnostic_count))
if [ "$status" != "0" ]; then
    echo "scopes exit status $status"
    errors=$((errors + 1))
fi
if ! echo "$output" | grep -q -x -F "$loaded"; then
    echo "scopes did not reach the end of the program (no \"$loaded\" line)"
    errors=$((errors + 1))
fi
clinit_reported=0
if [ "$mode" = "run" ]; then
    # Every static initializer ran: an uncaught exception of one is printed ("Scopes clinit exception: <name>: <exception>")
    # and counted, but it is not a failure (Tier 3, the rule of GNU Awk and C3): Java throws too in some of them when
    # nothing is set up (NoOperatingSystem's NullPointerException without a file system, microemu Alert, List, ChoiceGroup,
    # DateField, Launcher, PushRegistry ... with NullDevice); a scopes error, a crash or a missing run line still fails
    exceptions="$(echo "$output" | grep -E "^$clinit_exception")"
    if [ -n "$exceptions" ]; then
        echo "$exceptions" | head -40
        clinit_reported="$(echo "$exceptions" | grep -c .)"
        echo "Scopes static initializer exceptions (reported, not fatal): $clinit_reported"
    fi
    if ! echo "$output" | grep -q -E "^$inits_run [0-9]+"; then
        echo "scopes did not finish the static initializers (no \"$inits_run\" line)"
        errors=$((errors + 1))
    fi
fi
if [ "$errors" = "0" ]; then
    echo "Scopes checked ($mode): $artifact"
    exit 0
fi
echo "Scopes errors: $errors (generator findings $findings, scopes errors $diagnostic_count, scopes exit $status, static initializer exceptions reported $clinit_reported)"
echo "Scopes build failed: $artifact" >&2
if [ "$fail_on_error" = "true" ]; then
    exit 1
fi
exit 0
