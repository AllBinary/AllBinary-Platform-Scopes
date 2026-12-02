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
# jpackage org.allbinary.canvas
# jclass Processor extends Object
global Processor__sinit = 0:i64
global Processor__sv_SINGLETON = 0:i64
# jsig Processor__sget_SINGLETON -> i64
fn Processor__sget_SINGLETON ()
    returning i64
    (Processor__clinit)
    return (deref Processor__sv_SINGLETON)
# jsig Processor__sset_SINGLETON i64 -> i64
fn Processor__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (Processor__clinit)
    Processor__sv_SINGLETON = v
    return v
# jsig Processor__clinit -> i64
fn Processor__clinit ()
    returning i64
    if ((deref Processor__sinit) != 0:i64)
        return 0:i64
    Processor__sinit = 1:i64
    (Object__clinit)
    Processor__sv_SINGLETON = (Processor__new_0)
    return 0:i64
# jsig Processor__initFields i64 -> i64
fn Processor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Processor__init_0 i64 -> i64
fn Processor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Processor__initFields this)
# jsig Processor__new_0 -> i64
fn Processor__new_0 ()
    returning i64
    (Processor__clinit)
    local this : i64 = (jnew (deref jcid_Processor) (deref jsize_Processor))
    (Processor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Processor__s_getInstance_0 -> i64
fn Processor__s_getInstance_0 ()
    returning i64
    (Processor__clinit)
    return (Processor__sget_SINGLETON)
# jsig Processor__m_process_0 i64 -> i64
fn Processor__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Processor__m_processt_1__pL i64 i64 -> i64
fn Processor__m_processt_1__pL (this p_timeDelta)
    returning i64
    let this = (jI this)
    let p_timeDelta = (jI p_timeDelta)
    local l_timeDelta : i64 = p_timeDelta
    return 0:i64

