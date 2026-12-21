#!/usr/bin/env bash

# Own converter and runtime (2026-12): the Scopes files come from the Scopes converter's own XSL (converter/scopes); the runtime
# class files in workscopes J2SEForScopesLibraryScopesM are Scopes source (the Goose route that first made them is retired).
# Loads, types and RUNS the Scopes files the Scopes converter generated. A project is one program: the hand written runtime,
# the Scopes sources of the dependencies (META-INF/scopes/src of their jars) and this project are copied to one tree and
# ScopesProgramGenerator writes jprogram.sc (the runtime's imports, checks and globals, class ids, top level globals, a forward
# declaration of every function, every file, method dispatchers, field accessors, stubs for classes of dependencies Maven does
# not add (reported), a static-typify of every function with its parameter types, and jr_runInits).
# Scopes integration s1 (2026-12-20, VHDL/FreeBASIC integration precedent): the generator's exit status must be 0, its
# findings line "Scopes generator findings: 0", and it must print exactly one to-run and one key line (a new random key per
# generation); the program must define as many static initializers as the to-run count. Then scopes loads the program (an
# undeclared name fails at expansion, static-typify types every function), prints "Scopes program loaded" and runs
# jr_runInits (JIT): every file init and every static initializer. A Java exception one leaves is reported and reset by the
# program ("Scopes static initializer X__clinit left exception E (reset)"). The run (stdout and stderr apart, CR stripped,
# SCOPES_RUN_TIMEOUT seconds, default 1800, no retry) must exit 0 with nothing on stderr that names an error (a line that is exactly a Java throwable is program output), no scopes/LLVM
# error line on stdout, the loaded line, and its last two non-empty stdout lines exactly "Scopes check key: <the key of this
# generation>" and "Scopes static initializers run: N (K left an exception)" with N = the to-run count and K = the number of
# reset lines. Anything else (a scopes error, an LLVM error, a crash, System.exit in an initializer, a timeout, a missing or
# wrong key/count line) fails the module.
# This project's sources are written to <output>/src.
# Arguments: source_dir output_dir object_dir dependency_dir runtime_dir compiler "flags" artifactId fail_on_error
# compiler: scopes.exe; flags: run (the only mode)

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
run_timeout="${SCOPES_RUN_TIMEOUT:-1800}"
loaded="Scopes program loaded"

if [ ! -d "$source_dir" ]; then
    echo "No Scopes sources: $source_dir"
    exit 0
fi

fail() {
    echo "Scopes errors: $1"
    echo "Scopes build failed: $artifact" >&2
    if [ "$fail_on_error" = "true" ]; then
        exit 1
    fi
    exit 0
}

[ "$mode" = "run" ] || fail "flags '$mode': the only mode is run"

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
# Scopes integration s2: the generator JVM stays under the 4 GB per process limit (default heap is a quarter of the memory)
java -Xmx3g "$generator" . jprogram.sc "" run > generator.out 2>&1
generator_status=$?
tr -d '\r' < generator.out > generator.lf
grep -v -E '^Scopes program: (same name interface|a class of another package)' generator.lf | head -200
[ "$generator_status" = "0" ] || fail "generator exit $generator_status"
to_run_lines="$(grep -c -E '^Scopes static initializers to run: [0-9]+$' generator.lf)"
key_lines="$(grep -c -E '^Scopes check key: [0-9a-f]{32}$' generator.lf)"
findings_zero="$(grep -c -x 'Scopes generator findings: 0' generator.lf)"
[ "$to_run_lines" = "1" ] && [ "$key_lines" = "1" ] || fail "generator to-run lines $to_run_lines, key lines $key_lines (1 each expected)"
to_run="$(grep -E '^Scopes static initializers to run: [0-9]+$' generator.lf)"
to_run="${to_run##* }"
key_line="$(grep -E '^Scopes check key: [0-9a-f]{32}$' generator.lf)"
# A class no file of the program defines, a member or virtual method no class of the program has, a function two files
# define, a signature without a definition or an untranslated file: the module fails
findings="$(grep -c -E '^Scopes (missing class|unresolved|duplicate function|untranslated file):' generator.lf)"
[ "$findings" = "0" ] && [ "$findings_zero" = "1" ] || fail "generator findings: $findings finding lines, findings-0 line $findings_zero"
# The classes the program has, so an optional dependency adder adds only classes no file defines
grep -h -o -E "^# j(class|interface) [A-Za-z0-9_\$]+" -r --include='*.sc' . | while IFS= read -r class_line; do echo "${class_line##* }"; done | sort -u > "$object_dir/defined.txt"
cp jprogram.sc "$object_dir/"
# Every static initializer the program defines is run: the generator's to-run count must equal the definitions
defined_clinits="$(tr -d '\r' < jprogram.sc | grep -c -E '^fn [A-Za-z0-9_$]+__clinit \(\)$')"
[ "$defined_clinits" = "$to_run" ] || fail "program defines $defined_clinits static initializers, to-run $to_run"

# scopes expands the program (every name), types every function (static-typify), prints the loaded line, then runs
# jr_runInits. scopes exits 1 on a scopes error; an LLVM error exits 3. One run, no retry.
timeout -k 10 "$run_timeout" "$compiler" jprogram.sc < /dev/null > run.out 2> run.err
run_status=$?
tr -d '\r' < run.out > run.lf
tr -d '\r' < run.err > run.errlf
cp run.lf "$object_dir/run.out"
cp run.errlf "$object_dir/run.err"
resets="$(grep -c -E '^Scopes static initializer [^ ]+ left exception .* \(reset\)$' run.lf)"
grep -E '^Scopes static initializer [^ ]+ left exception ' run.lf | head -300
if [ -s run.errlf ]; then
    echo "Scopes run stderr (first 20 lines):"
    head -20 run.errlf
fi
# A scopes error (its messages start with "error:" or name a source position with "error"), an LLVM error, or any error
# word on stderr fails the run even with exit status 0 (program text on stdout is free). Scopes integration s2: a stderr line
# that is exactly a Java throwable the converted program prints (System.err / printStackTrace: "java.lang.NullPointerException"
# or "java.io.IOException: message") is program output, a Java throwable, not a Scopes error; every other stderr line is checked.
java_throwable_line='^(java|javax|org|com)\.[A-Za-z0-9_$.]*(Exception|Error|Throwable)(: .*)?$'
run_errors_out="$(grep -c -E '^error: |^LLVM ERROR|^[^ ]+:[0-9]+:[0-9]+: (error|while )|^Assertion failed|^Traceback' run.lf)"
run_errors_err="$(grep -v -E "$java_throwable_line" run.errlf | grep -c -i -E 'error|exception|abort|assert|fault|traceback')"
java_throwable_err="$(grep -c -E "$java_throwable_line" run.errlf)"
[ "$java_throwable_err" != "0" ] && echo "Scopes run stderr Java throwable lines (program output): $java_throwable_err"
run_errors=$((run_errors_out + run_errors_err))
loaded_lines="$(grep -c -x -F "$loaded" run.lf)"
last_two="$(grep -v -E '^[[:space:]]*$' run.lf | tail -2)"
expected="$key_line
Scopes static initializers run: $to_run ($resets left an exception)"
if [ "$run_status" != "0" ] || [ "$run_errors" != "0" ] || [ "$loaded_lines" != "1" ] || [ "$last_two" != "$expected" ]; then
    echo "Scopes run errors (first 10):"
    grep -E '^error: |^LLVM ERROR|^[^ ]+:[0-9]+:[0-9]+: error' run.lf | head -10
    echo "Scopes run last lines:"
    tail -20 run.lf
    fail "run exit $run_status$([ "$run_status" = "124" ] && echo " (over $run_timeout s)"), scopes/stderr error lines $run_errors, loaded lines $loaded_lines, last two lines $([ "$last_two" = "$expected" ] && echo ok || echo "not the key line + 'Scopes static initializers run: $to_run ($resets left an exception)'")"
fi
echo "Scopes static initializers run: $to_run ($resets left an exception)"
echo "Scopes run checked: $artifact ($to_run static initializers, $resets left an exception)"
echo "Scopes checked (run): $artifact"
echo "Scopes checked: $artifact"
exit 0
