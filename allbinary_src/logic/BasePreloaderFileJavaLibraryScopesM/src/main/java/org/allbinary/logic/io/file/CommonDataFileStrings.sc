#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot 
# *   
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.io.file
# jclass CommonDataFileStrings extends Object
# jfield CommonDataFileStrings XML _XML JSON _JSON XSL _XSL JAVA _JAVA KT _KT TS _TS JS _JS CPP _CPP H _H PY _PY GO _GO CS _CS ADB _ADB ADS _ADS ADA _ADA RUST _RUST C _C CSHARP _CSHARP ERL _ERL HS _HS HX _HX LUA _LUA PAS _PAS ML _ML PL _PL RB _RB ZIG _ZIG PM _PM KTS _KTS CBL _CBL COB _COB F90 _F90 F _F DART _DART EX _EX EXS _EXS M _M SWIFT _SWIFT ASM _ASM S _S NIM _NIM VALA _VALA LISP _LISP RKT _RKT SCM _SCM AS _AS OBX _OBX SCALA _SCALA GROOVY _GROOVY JL _JL TCL _TCL WREN _WREN JANET _JANET GR _GR ELM _ELM KOTLIN TYPESCRIPT JAVASCRIPT C_PLUS_PLUS PYTHON C_SHARP RUST_NAME RUBY PERL OBJECT_PASCAL OCAML HASKELL HAXE ERLANG COBOL FORTRAN ELIXIR OBJECTIVE_C RACKET SCHEME ACTIONSCRIPT OBERON_PLUS JULIA GRAIN CPLUSPLUS GOLANG CSHARP_ALIAS C23 PASCAL OBJECT_PASCAL_ALIAS OBJC OBJECTIVE_C_ALIAS ASSEMBLY COMMON_LISP OBERON OBERON_PLUS_ALIAS KT_SHORT_NAME TS_SHORT_NAME JS_SHORT_NAME CPP_SHORT_NAME PY_SHORT_NAME GO_SHORT_NAME CS_SHORT_NAME ADA_SHORT_NAME RUST_SHORT_NAME LUA_SHORT_NAME C_SHORT_NAME ZIG_SHORT_NAME RB_SHORT_NAME PL_SHORT_NAME PAS_SHORT_NAME ML_SHORT_NAME HS_SHORT_NAME HX_SHORT_NAME ERL_SHORT_NAME CBL_SHORT_NAME F90_SHORT_NAME DART_SHORT_NAME EX_SHORT_NAME OBJC_SHORT_NAME SWIFT_SHORT_NAME ASM_SHORT_NAME NIM_SHORT_NAME VALA_SHORT_NAME LISP_SHORT_NAME RKT_SHORT_NAME SCM_SHORT_NAME AS_SHORT_NAME OBX_SHORT_NAME SCALA_SHORT_NAME GROOVY_SHORT_NAME JL_SHORT_NAME TCL_SHORT_NAME WREN_SHORT_NAME JANET_SHORT_NAME GR_SHORT_NAME ELM_SHORT_NAME UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global CommonDataFileStrings__sinit = 0:i64
global CommonDataFileStrings__sv_instance = 0:i64
# jsig CommonDataFileStrings__sget_instance -> i64
fn CommonDataFileStrings__sget_instance ()
    returning i64
    (CommonDataFileStrings__clinit)
    return (deref CommonDataFileStrings__sv_instance)
# jsig CommonDataFileStrings__sset_instance i64 -> i64
fn CommonDataFileStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonDataFileStrings__clinit)
    CommonDataFileStrings__sv_instance = v
    return v
# jsig CommonDataFileStrings__clinit -> i64
fn CommonDataFileStrings__clinit ()
    returning i64
    if ((deref CommonDataFileStrings__sinit) != 0:i64)
        return 0:i64
    CommonDataFileStrings__sinit = 1:i64
    (Object__clinit)
    CommonDataFileStrings__sv_instance = (CommonDataFileStrings__new_0)
    return 0:i64
# jsig CommonDataFileStrings__initFields i64 -> i64
fn CommonDataFileStrings__initFields (this)
    returning i64
    let this = (jI this)
    (CommonDataFileStrings__uset_XML this (jr_str "xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__XML this (jr_str ".xml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JSON this (jr_str "json"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__JSON this (jr_str ".json"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_XSL this (jr_str "xsl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__XSL this (jr_str ".xsl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JAVA this (jr_str "java"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__JAVA this (jr_str ".java"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_KT this (jr_str "kt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__KT this (jr_str ".kt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_TS this (jr_str "ts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__TS this (jr_str ".ts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JS this (jr_str "js"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__JS this (jr_str ".js"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CPP this (jr_str "cpp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__CPP this (jr_str ".cpp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_H this (jr_str "h"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__H this (jr_str ".h"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PY this (jr_str "py"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__PY this (jr_str ".py"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GO this (jr_str "go"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__GO this (jr_str ".go"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CS this (jr_str "cs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__CS this (jr_str ".cs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ADB this (jr_str "adb"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ADB this (jr_str ".adb"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ADS this (jr_str "ads"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ADS this (jr_str ".ads"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ADA this (jr_str "ada"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ADA this (jr_str ".ada"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RUST this (jr_str "rs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__RUST this (jr_str ".rs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_C this (jr_str "c"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__C this (jr_str ".c"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CSHARP this (jr_str "cs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__CSHARP this (jr_str ".cs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ERL this (jr_str "erl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ERL this (jr_str ".erl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_HS this (jr_str "hs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__HS this (jr_str ".hs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_HX this (jr_str "hx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__HX this (jr_str ".hx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_LUA this (jr_str "lua"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__LUA this (jr_str ".lua"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PAS this (jr_str "pas"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__PAS this (jr_str ".pas"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ML this (jr_str "ml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ML this (jr_str ".ml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PL this (jr_str "pl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__PL this (jr_str ".pl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RB this (jr_str "rb"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__RB this (jr_str ".rb"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ZIG this (jr_str "zig"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ZIG this (jr_str ".zig"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PM this (jr_str "pm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__PM this (jr_str ".pm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_KTS this (jr_str "kts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__KTS this (jr_str ".kts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CBL this (jr_str "cbl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__CBL this (jr_str ".cbl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_COB this (jr_str "cob"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__COB this (jr_str ".cob"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_F90 this (jr_str "f90"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__F90 this (jr_str ".f90"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_F this (jr_str "f"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__F this (jr_str ".f"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_DART this (jr_str "dart"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__DART this (jr_str ".dart"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_EX this (jr_str "ex"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__EX this (jr_str ".ex"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_EXS this (jr_str "exs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__EXS this (jr_str ".exs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_M this (jr_str "m"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__M this (jr_str ".m"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SWIFT this (jr_str "swift"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__SWIFT this (jr_str ".swift"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ASM this (jr_str "asm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ASM this (jr_str ".asm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_S this (jr_str "s"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__S this (jr_str ".s"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_NIM this (jr_str "nim"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__NIM this (jr_str ".nim"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_VALA this (jr_str "vala"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__VALA this (jr_str ".vala"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_LISP this (jr_str "lisp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__LISP this (jr_str ".lisp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RKT this (jr_str "rkt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__RKT this (jr_str ".rkt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SCM this (jr_str "scm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__SCM this (jr_str ".scm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_AS this (jr_str "as"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__AS this (jr_str ".as"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBX this (jr_str "obx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__OBX this (jr_str ".obx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SCALA this (jr_str "scala"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__SCALA this (jr_str ".scala"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GROOVY this (jr_str "groovy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__GROOVY this (jr_str ".groovy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JL this (jr_str "jl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__JL this (jr_str ".jl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_TCL this (jr_str "tcl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__TCL this (jr_str ".tcl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_WREN this (jr_str "wren"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__WREN this (jr_str ".wren"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JANET this (jr_str "janet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__JANET this (jr_str ".janet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GR this (jr_str "gr"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__GR this (jr_str ".gr"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ELM this (jr_str "elm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset__ELM this (jr_str ".elm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_KOTLIN this (jr_str "kotlin"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_TYPESCRIPT this (jr_str "typescript"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JAVASCRIPT this (jr_str "javascript"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_C_PLUS_PLUS this (jr_str "c++"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PYTHON this (jr_str "python"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_C_SHARP this (jr_str "c#"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RUST_NAME this (jr_str "rust"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RUBY this (jr_str "ruby"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PERL this (jr_str "perl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBJECT_PASCAL this (jr_str "objectpascal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OCAML this (jr_str "ocaml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_HASKELL this (jr_str "haskell"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_HAXE this (jr_str "haxe"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ERLANG this (jr_str "erlang"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_COBOL this (jr_str "cobol"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_FORTRAN this (jr_str "fortran"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ELIXIR this (jr_str "elixir"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBJECTIVE_C this (jr_str "objective-c"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RACKET this (jr_str "racket"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SCHEME this (jr_str "scheme"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ACTIONSCRIPT this (jr_str "actionscript"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBERON_PLUS this (jr_str "oberon+"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JULIA this (jr_str "julia"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GRAIN this (jr_str "grain"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CPLUSPLUS this (jr_str "cplusplus"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GOLANG this (jr_str "golang"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CSHARP_ALIAS this (jr_str "csharp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_C23 this (jr_str "c23"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PASCAL this (jr_str "pascal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBJECT_PASCAL_ALIAS this (jr_str "object pascal"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBJC this (jr_str "objc"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBJECTIVE_C_ALIAS this (jr_str "objectivec"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ASSEMBLY this (jr_str "assembly"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_COMMON_LISP this (jr_str "common lisp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBERON this (jr_str "oberon"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBERON_PLUS_ALIAS this (jr_str "oberonplus"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_KT_SHORT_NAME this (jr_str "Kt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_TS_SHORT_NAME this (jr_str "Ts"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JS_SHORT_NAME this (jr_str "Js"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CPP_SHORT_NAME this (jr_str "Cpp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PY_SHORT_NAME this (jr_str "Py"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GO_SHORT_NAME this (jr_str "Go"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CS_SHORT_NAME this (jr_str "Cs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ADA_SHORT_NAME this (jr_str "Ada"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RUST_SHORT_NAME this (jr_str "Rust"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_LUA_SHORT_NAME this (jr_str "Lua"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_C_SHORT_NAME this (jr_str "C"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ZIG_SHORT_NAME this (jr_str "Zig"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RB_SHORT_NAME this (jr_str "Rb"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PL_SHORT_NAME this (jr_str "Pl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_PAS_SHORT_NAME this (jr_str "Pas"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ML_SHORT_NAME this (jr_str "Ml"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_HS_SHORT_NAME this (jr_str "Hs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_HX_SHORT_NAME this (jr_str "Hx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ERL_SHORT_NAME this (jr_str "Erl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_CBL_SHORT_NAME this (jr_str "Cbl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_F90_SHORT_NAME this (jr_str "F90"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_DART_SHORT_NAME this (jr_str "Dart"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_EX_SHORT_NAME this (jr_str "Ex"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBJC_SHORT_NAME this (jr_str "ObjC"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SWIFT_SHORT_NAME this (jr_str "Swift"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ASM_SHORT_NAME this (jr_str "Asm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_NIM_SHORT_NAME this (jr_str "Nim"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_VALA_SHORT_NAME this (jr_str "Vala"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_LISP_SHORT_NAME this (jr_str "Lisp"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_RKT_SHORT_NAME this (jr_str "Rkt"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SCM_SHORT_NAME this (jr_str "Scm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_AS_SHORT_NAME this (jr_str "As"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_OBX_SHORT_NAME this (jr_str "Obx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_SCALA_SHORT_NAME this (jr_str "Scala"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GROOVY_SHORT_NAME this (jr_str "Groovy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JL_SHORT_NAME this (jr_str "Jl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_TCL_SHORT_NAME this (jr_str "Tcl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_WREN_SHORT_NAME this (jr_str "Wren"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_JANET_SHORT_NAME this (jr_str "Janet"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_GR_SHORT_NAME this (jr_str "Gr"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ELM_SHORT_NAME this (jr_str "Elm"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_UNCRYPTED_EXTENSION this (CommonDataFileStrings__uget_XML this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonDataFileStrings__uset_ENCRYPTED_EXTENSION this (jr_str "abd"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonDataFileStrings__init_0 i64 -> i64
fn CommonDataFileStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommonDataFileStrings__initFields this)
# jsig CommonDataFileStrings__new_0 -> i64
fn CommonDataFileStrings__new_0 ()
    returning i64
    (CommonDataFileStrings__clinit)
    local this : i64 = (jnew (deref jcid_CommonDataFileStrings) (deref jsize_CommonDataFileStrings))
    (CommonDataFileStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonDataFileStrings__s_getInstance_0 -> i64
fn CommonDataFileStrings__s_getInstance_0 ()
    returning i64
    (CommonDataFileStrings__clinit)
    return (CommonDataFileStrings__sget_instance)

