#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.logic.system.hardware.components.linux
# jclass CpuInfo extends Object
# jfield CpuInfo name
global CpuInfo__sinit = 0:i64
global CpuInfo__sv_PROCESSOR = 0:i64
# jsig CpuInfo__sget_PROCESSOR -> i64
fn CpuInfo__sget_PROCESSOR ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_PROCESSOR)
# jsig CpuInfo__sset_PROCESSOR i64 -> i64
fn CpuInfo__sset_PROCESSOR (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_PROCESSOR = v
    return v
global CpuInfo__sv_VENDORID = 0:i64
# jsig CpuInfo__sget_VENDORID -> i64
fn CpuInfo__sget_VENDORID ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_VENDORID)
# jsig CpuInfo__sset_VENDORID i64 -> i64
fn CpuInfo__sset_VENDORID (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_VENDORID = v
    return v
global CpuInfo__sv_CPUFAMILY = 0:i64
# jsig CpuInfo__sget_CPUFAMILY -> i64
fn CpuInfo__sget_CPUFAMILY ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_CPUFAMILY)
# jsig CpuInfo__sset_CPUFAMILY i64 -> i64
fn CpuInfo__sset_CPUFAMILY (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_CPUFAMILY = v
    return v
global CpuInfo__sv_MODEL = 0:i64
# jsig CpuInfo__sget_MODEL -> i64
fn CpuInfo__sget_MODEL ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_MODEL)
# jsig CpuInfo__sset_MODEL i64 -> i64
fn CpuInfo__sset_MODEL (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_MODEL = v
    return v
global CpuInfo__sv_MODELNAME = 0:i64
# jsig CpuInfo__sget_MODELNAME -> i64
fn CpuInfo__sget_MODELNAME ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_MODELNAME)
# jsig CpuInfo__sset_MODELNAME i64 -> i64
fn CpuInfo__sset_MODELNAME (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_MODELNAME = v
    return v
global CpuInfo__sv_STEPPING = 0:i64
# jsig CpuInfo__sget_STEPPING -> i64
fn CpuInfo__sget_STEPPING ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_STEPPING)
# jsig CpuInfo__sset_STEPPING i64 -> i64
fn CpuInfo__sset_STEPPING (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_STEPPING = v
    return v
global CpuInfo__sv_CPUMHZ = 0:i64
# jsig CpuInfo__sget_CPUMHZ -> i64
fn CpuInfo__sget_CPUMHZ ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_CPUMHZ)
# jsig CpuInfo__sset_CPUMHZ i64 -> i64
fn CpuInfo__sset_CPUMHZ (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_CPUMHZ = v
    return v
global CpuInfo__sv_CACHESIZE = 0:i64
# jsig CpuInfo__sget_CACHESIZE -> i64
fn CpuInfo__sget_CACHESIZE ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_CACHESIZE)
# jsig CpuInfo__sset_CACHESIZE i64 -> i64
fn CpuInfo__sset_CACHESIZE (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_CACHESIZE = v
    return v
global CpuInfo__sv_FDIVBUG = 0:i64
# jsig CpuInfo__sget_FDIVBUG -> i64
fn CpuInfo__sget_FDIVBUG ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_FDIVBUG)
# jsig CpuInfo__sset_FDIVBUG i64 -> i64
fn CpuInfo__sset_FDIVBUG (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_FDIVBUG = v
    return v
global CpuInfo__sv_HLTBUG = 0:i64
# jsig CpuInfo__sget_HLTBUG -> i64
fn CpuInfo__sget_HLTBUG ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_HLTBUG)
# jsig CpuInfo__sset_HLTBUG i64 -> i64
fn CpuInfo__sset_HLTBUG (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_HLTBUG = v
    return v
global CpuInfo__sv_F00FBUG = 0:i64
# jsig CpuInfo__sget_F00FBUG -> i64
fn CpuInfo__sget_F00FBUG ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_F00FBUG)
# jsig CpuInfo__sset_F00FBUG i64 -> i64
fn CpuInfo__sset_F00FBUG (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_F00FBUG = v
    return v
global CpuInfo__sv_COMABUG = 0:i64
# jsig CpuInfo__sget_COMABUG -> i64
fn CpuInfo__sget_COMABUG ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_COMABUG)
# jsig CpuInfo__sset_COMABUG i64 -> i64
fn CpuInfo__sset_COMABUG (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_COMABUG = v
    return v
global CpuInfo__sv_FPU = 0:i64
# jsig CpuInfo__sget_FPU -> i64
fn CpuInfo__sget_FPU ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_FPU)
# jsig CpuInfo__sset_FPU i64 -> i64
fn CpuInfo__sset_FPU (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_FPU = v
    return v
global CpuInfo__sv_FPUEXCEPTION = 0:i64
# jsig CpuInfo__sget_FPUEXCEPTION -> i64
fn CpuInfo__sget_FPUEXCEPTION ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_FPUEXCEPTION)
# jsig CpuInfo__sset_FPUEXCEPTION i64 -> i64
fn CpuInfo__sset_FPUEXCEPTION (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_FPUEXCEPTION = v
    return v
global CpuInfo__sv_CPUIDLEVEL = 0:i64
# jsig CpuInfo__sget_CPUIDLEVEL -> i64
fn CpuInfo__sget_CPUIDLEVEL ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_CPUIDLEVEL)
# jsig CpuInfo__sset_CPUIDLEVEL i64 -> i64
fn CpuInfo__sset_CPUIDLEVEL (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_CPUIDLEVEL = v
    return v
global CpuInfo__sv_WP = 0:i64
# jsig CpuInfo__sget_WP -> i64
fn CpuInfo__sget_WP ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_WP)
# jsig CpuInfo__sset_WP i64 -> i64
fn CpuInfo__sset_WP (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_WP = v
    return v
global CpuInfo__sv_FLAGS = 0:i64
# jsig CpuInfo__sget_FLAGS -> i64
fn CpuInfo__sget_FLAGS ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_FLAGS)
# jsig CpuInfo__sset_FLAGS i64 -> i64
fn CpuInfo__sset_FLAGS (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_FLAGS = v
    return v
global CpuInfo__sv_BOGOMIPS = 0:i64
# jsig CpuInfo__sget_BOGOMIPS -> i64
fn CpuInfo__sget_BOGOMIPS ()
    returning i64
    (CpuInfo__clinit)
    return (deref CpuInfo__sv_BOGOMIPS)
# jsig CpuInfo__sset_BOGOMIPS i64 -> i64
fn CpuInfo__sset_BOGOMIPS (v)
    returning i64
    let v = (jI v)
    (CpuInfo__clinit)
    CpuInfo__sv_BOGOMIPS = v
    return v
# jsig CpuInfo__clinit -> i64
fn CpuInfo__clinit ()
    returning i64
    if ((deref CpuInfo__sinit) != 0:i64)
        return 0:i64
    CpuInfo__sinit = 1:i64
    (Object__clinit)
    CpuInfo__sv_PROCESSOR = (CpuInfo__new_1 (jr_str "processor"))
    CpuInfo__sv_VENDORID = (CpuInfo__new_1 (jr_str "vendor_id"))
    CpuInfo__sv_CPUFAMILY = (CpuInfo__new_1 (jr_str "cpu family"))
    CpuInfo__sv_MODEL = (CpuInfo__new_1 (jr_str "model"))
    CpuInfo__sv_MODELNAME = (CpuInfo__new_1 (jr_str "model name"))
    CpuInfo__sv_STEPPING = (CpuInfo__new_1 (jr_str "stepping"))
    CpuInfo__sv_CPUMHZ = (CpuInfo__new_1 (jr_str "cpu MHz"))
    CpuInfo__sv_CACHESIZE = (CpuInfo__new_1 (jr_str "cache size"))
    CpuInfo__sv_FDIVBUG = (CpuInfo__new_1 (jr_str "fdiv_bug"))
    CpuInfo__sv_HLTBUG = (CpuInfo__new_1 (jr_str "hlt_bug"))
    CpuInfo__sv_F00FBUG = (CpuInfo__new_1 (jr_str "f00f_bug"))
    CpuInfo__sv_COMABUG = (CpuInfo__new_1 (jr_str "coma_bug"))
    CpuInfo__sv_FPU = (CpuInfo__new_1 (jr_str "fpu"))
    CpuInfo__sv_FPUEXCEPTION = (CpuInfo__new_1 (jr_str "fpu_exception"))
    CpuInfo__sv_CPUIDLEVEL = (CpuInfo__new_1 (jr_str "cache size"))
    CpuInfo__sv_WP = (CpuInfo__new_1 (jr_str "yes"))
    CpuInfo__sv_FLAGS = (CpuInfo__new_1 (jr_str "flags"))
    CpuInfo__sv_BOGOMIPS = (CpuInfo__new_1 (jr_str "bogomips"))
    return 0:i64
# jsig CpuInfo__initFields i64 -> i64
fn CpuInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CpuInfo__init_1 i64 i64 -> i64
fn CpuInfo__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CpuInfo__initFields this)
    (CpuInfo__uset_name this (deref l_name))
    return 0:i64
# jsig CpuInfo__new_1 i64 -> i64
fn CpuInfo__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (CpuInfo__clinit)
    local this : i64 = (jnew (deref jcid_CpuInfo) (deref jsize_CpuInfo))
    (CpuInfo__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CpuInfo__m_toString_0 i64 -> i64
fn CpuInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (CpuInfo__uget_name this)

