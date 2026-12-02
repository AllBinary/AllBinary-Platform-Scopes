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
# jpackage org.allbinary.time
# jclass NoTimeDelayHelper extends TimeDelayHelper
global NoTimeDelayHelper__sinit = 0:i64
global NoTimeDelayHelper__sv_SINGLETON = 0:i64
# jsig NoTimeDelayHelper__sget_SINGLETON -> i64
fn NoTimeDelayHelper__sget_SINGLETON ()
    returning i64
    (NoTimeDelayHelper__clinit)
    return (deref NoTimeDelayHelper__sv_SINGLETON)
# jsig NoTimeDelayHelper__sset_SINGLETON i64 -> i64
fn NoTimeDelayHelper__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NoTimeDelayHelper__clinit)
    NoTimeDelayHelper__sv_SINGLETON = v
    return v
# jsig NoTimeDelayHelper__clinit -> i64
fn NoTimeDelayHelper__clinit ()
    returning i64
    if ((deref NoTimeDelayHelper__sinit) != 0:i64)
        return 0:i64
    NoTimeDelayHelper__sinit = 1:i64
    (TimeDelayHelper__clinit)
    NoTimeDelayHelper__sv_SINGLETON = (NoTimeDelayHelper__new_0)
    return 0:i64
# jsig NoTimeDelayHelper__initFields i64 -> i64
fn NoTimeDelayHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoTimeDelayHelper__init_0 i64 -> i64
fn NoTimeDelayHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (TimeDelayHelper__init_1 this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoTimeDelayHelper__initFields this)
    return 0:i64
# jsig NoTimeDelayHelper__new_0 -> i64
fn NoTimeDelayHelper__new_0 ()
    returning i64
    (NoTimeDelayHelper__clinit)
    local this : i64 = (jnew (deref jcid_NoTimeDelayHelper) (deref jsize_NoTimeDelayHelper))
    (NoTimeDelayHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoTimeDelayHelper__m_isTimeTNT_0 i64 -> i64
fn NoTimeDelayHelper__m_isTimeTNT_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig NoTimeDelayHelper__m_isTimeSinceTNT_1__pI i64 i64 -> i64
fn NoTimeDelayHelper__m_isTimeSinceTNT_1__pI (this p_delay)
    returning i64
    let this = (jI this)
    let p_delay = (jI p_delay)
    local l_delay : i64 = p_delay
    return 1:i64
# jsig NoTimeDelayHelper__m_isTime_1__pL i64 i64 -> i64
fn NoTimeDelayHelper__m_isTime_1__pL (this p_currentTime)
    returning i64
    let this = (jI this)
    let p_currentTime = (jI p_currentTime)
    local l_currentTime : i64 = p_currentTime
    return 1:i64
# jsig NoTimeDelayHelper__m_isTimeSince_2__pIL i64 i64 i64 -> i64
fn NoTimeDelayHelper__m_isTimeSince_2__pIL (this p_delay p_currentTime)
    returning i64
    let this = (jI this)
    let p_delay = (jI p_delay)
    let p_currentTime = (jI p_currentTime)
    local l_delay : i64 = p_delay
    local l_currentTime : i64 = p_currentTime
    return 1:i64

