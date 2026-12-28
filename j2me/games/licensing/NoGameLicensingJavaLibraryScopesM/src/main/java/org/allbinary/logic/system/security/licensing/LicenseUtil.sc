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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LicenseUtil extends Object
# jfield LicenseUtil lockObject
global LicenseUtil__sinit = 0:i64
global LicenseUtil__sv_instance = 0:i64
# jsig LicenseUtil__sget_instance -> i64
fn LicenseUtil__sget_instance ()
    returning i64
    (LicenseUtil__clinit)
    return (deref LicenseUtil__sv_instance)
# jsig LicenseUtil__sset_instance i64 -> i64
fn LicenseUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LicenseUtil__clinit)
    LicenseUtil__sv_instance = v
    return v
# jsig LicenseUtil__clinit -> i64
fn LicenseUtil__clinit ()
    returning i64
    if ((deref LicenseUtil__sinit) != 0:i64)
        return 0:i64
    LicenseUtil__sinit = 1:i64
    (Object__clinit)
    LicenseUtil__sv_instance = (LicenseUtil__new_0)
    return 0:i64
# jsig LicenseUtil__initFields i64 -> i64
fn LicenseUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LicenseUtil__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LicenseUtil__init_0 i64 -> i64
fn LicenseUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseUtil__initFields this)
# jsig LicenseUtil__new_0 -> i64
fn LicenseUtil__new_0 ()
    returning i64
    (LicenseUtil__clinit)
    local this : i64 = (jnew (deref jcid_LicenseUtil) (deref jsize_LicenseUtil))
    (LicenseUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseUtil__s_getInstance_0 -> i64
fn LicenseUtil__s_getInstance_0 ()
    returning i64
    (LicenseUtil__clinit)
    return (LicenseUtil__sget_instance)
# jsig LicenseUtil__m_init_0 i64 -> i64
fn LicenseUtil__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseUtil__m_isRunning_0 i64 -> i64
fn LicenseUtil__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseUtil__m_setRunning_1__pZ i64 i64 -> i64
fn LicenseUtil__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    return 0:i64
# jsig LicenseUtil__m_shouldWait_1__pO__xCommandListener i64 i64 -> i64
fn LicenseUtil__m_shouldWait_1__pO__xCommandListener (this p_commandListener)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    local l_commandListener : i64 = p_commandListener
    return (jm_isRunning_0 this)

