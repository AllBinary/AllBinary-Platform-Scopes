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
# jclass AndroidDebug extends Object implements DebugInterface
# jfield AndroidDebug startTime running bufferSize
global AndroidDebug__sinit = 0:i64
# jsig AndroidDebug__clinit -> i64
fn AndroidDebug__clinit ()
    returning i64
    if ((deref AndroidDebug__sinit) != 0:i64)
        return 0:i64
    AndroidDebug__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AndroidDebug__initFields i64 -> i64
fn AndroidDebug__initFields (this)
    returning i64
    let this = (jI this)
    (AndroidDebug__uset_startTime this (Long__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidDebug__uset_running this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AndroidDebug__uset_bufferSize this (ji ((ji (32:i64 * 1024:i64)) * 1024:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidDebug__init_0 i64 -> i64
fn AndroidDebug__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidDebug__initFields this)
# jsig AndroidDebug__new_0 -> i64
fn AndroidDebug__new_0 ()
    returning i64
    (AndroidDebug__clinit)
    local this : i64 = (jnew (deref jcid_AndroidDebug) (deref jsize_AndroidDebug))
    (AndroidDebug__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidDebug__m_start_0 i64 -> i64
fn AndroidDebug__m_start_0 (this)
    returning i64
    let this = (jI this)
    (jm_setStartTime_1__hL this (System__s_currentTimeMillis_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Debug__s_startMethodTracing_2__hSI (jr_str "trace") (AndroidDebug__uget_bufferSize this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRunning_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidDebug__m_stop_0 i64 -> i64
fn AndroidDebug__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (AndroidDebug__uset_startTime this (Long__sget_MAX_VALUE))
    (Debug__s_stopMethodTracing_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRunning_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AndroidDebug__m_getMaxTime_0 i64 -> i64
fn AndroidDebug__m_getMaxTime_0 (this)
    returning i64
    let this = (jI this)
    return 120000:i64
# jsig AndroidDebug__m_setStartTime_1__pL i64 i64 -> i64
fn AndroidDebug__m_setStartTime_1__pL (this p_startTime)
    returning i64
    let this = (jI this)
    let p_startTime = (jI p_startTime)
    local l_startTime : i64 = p_startTime
    (AndroidDebug__uset_startTime this (deref l_startTime))
    return 0:i64
# jsig AndroidDebug__m_getStartTime_0 i64 -> i64
fn AndroidDebug__m_getStartTime_0 (this)
    returning i64
    let this = (jI this)
    return (AndroidDebug__uget_startTime this)
# jsig AndroidDebug__m_setRunning_1__pZ i64 i64 -> i64
fn AndroidDebug__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (AndroidDebug__uset_running this (deref l_running))
    return 0:i64
# jsig AndroidDebug__m_isRunning_0 i64 -> i64
fn AndroidDebug__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (AndroidDebug__uget_running this)

