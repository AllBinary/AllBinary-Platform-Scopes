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
# jpackage org.allbinary.debug
# jclass NoDebug extends Object implements DebugInterface
global NoDebug__sinit = 0:i64
global NoDebug__sv_SINGLETON = 0:i64
# jsig NoDebug__sget_SINGLETON -> i64
fn NoDebug__sget_SINGLETON ()
    returning i64
    (NoDebug__clinit)
    return (deref NoDebug__sv_SINGLETON)
# jsig NoDebug__sset_SINGLETON i64 -> i64
fn NoDebug__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NoDebug__clinit)
    NoDebug__sv_SINGLETON = v
    return v
# jsig NoDebug__clinit -> i64
fn NoDebug__clinit ()
    returning i64
    if ((deref NoDebug__sinit) != 0:i64)
        return 0:i64
    NoDebug__sinit = 1:i64
    (Object__clinit)
    NoDebug__sv_SINGLETON = (NoDebug__new_0)
    return 0:i64
# jsig NoDebug__initFields i64 -> i64
fn NoDebug__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoDebug__init_0 i64 -> i64
fn NoDebug__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoDebug__initFields this)
# jsig NoDebug__new_0 -> i64
fn NoDebug__new_0 ()
    returning i64
    (NoDebug__clinit)
    local this : i64 = (jnew (deref jcid_NoDebug) (deref jsize_NoDebug))
    (NoDebug__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoDebug__s_getInstance_0 -> i64
fn NoDebug__s_getInstance_0 ()
    returning i64
    (NoDebug__clinit)
    return (NoDebug__sget_SINGLETON)
# jsig NoDebug__m_start_0 i64 -> i64
fn NoDebug__m_start_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoDebug__m_stop_0 i64 -> i64
fn NoDebug__m_stop_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoDebug__m_getMaxTime_0 i64 -> i64
fn NoDebug__m_getMaxTime_0 (this)
    returning i64
    let this = (jI this)
    return 10000:i64
# jsig NoDebug__m_getStartTime_0 i64 -> i64
fn NoDebug__m_getStartTime_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoDebug__m_isRunning_0 i64 -> i64
fn NoDebug__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

