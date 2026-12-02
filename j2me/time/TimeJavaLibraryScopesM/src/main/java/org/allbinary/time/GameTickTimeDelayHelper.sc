#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass GameTickTimeDelayHelper extends Object
# jfield GameTickTimeDelayHelper timeDelta startTime lastStartTime
global GameTickTimeDelayHelper__sinit = 0:i64
# jsig GameTickTimeDelayHelper__clinit -> i64
fn GameTickTimeDelayHelper__clinit ()
    returning i64
    if ((deref GameTickTimeDelayHelper__sinit) != 0:i64)
        return 0:i64
    GameTickTimeDelayHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameTickTimeDelayHelper__initFields i64 -> i64
fn GameTickTimeDelayHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameTickTimeDelayHelper__init_1 i64 i64 -> i64
fn GameTickTimeDelayHelper__init_1 (this p_startTime)
    returning i64
    let this = (jI this)
    let p_startTime = (jI p_startTime)
    local l_startTime : i64 = p_startTime
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameTickTimeDelayHelper__initFields this)
    (GameTickTimeDelayHelper__uset_startTime this (deref l_startTime))
    (GameTickTimeDelayHelper__uset_lastStartTime this 0:i64)
    return 0:i64
# jsig GameTickTimeDelayHelper__new_1 i64 -> i64
fn GameTickTimeDelayHelper__new_1 (p_startTime)
    returning i64
    let p_startTime = (jI p_startTime)
    (GameTickTimeDelayHelper__clinit)
    local this : i64 = (jnew (deref jcid_GameTickTimeDelayHelper) (deref jsize_GameTickTimeDelayHelper))
    (GameTickTimeDelayHelper__init_1 (deref this) p_startTime)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameTickTimeDelayHelper__m_setStartTime_0 i64 -> i64
fn GameTickTimeDelayHelper__m_setStartTime_0 (this)
    returning i64
    let this = (jI this)
    (GameTickTimeDelayHelper__uset_startTime this (System__s_currentTimeMillis_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameTickTimeDelayHelper__uget_startTime this)
# jsig GameTickTimeDelayHelper__m_loop_0 i64 -> i64
fn GameTickTimeDelayHelper__m_loop_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((GameTickTimeDelayHelper__uget_lastStartTime this) == (Long__sget_MIN_VALUE))))
        (GameTickTimeDelayHelper__uset_timeDelta this 0:i64)
        _;
    else
        (GameTickTimeDelayHelper__uset_timeDelta this (jlsub (System__s_currentTimeMillis_0) (GameTickTimeDelayHelper__uget_lastStartTime this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameTickTimeDelayHelper__m_getTimeFromStart_0 i64 -> i64
fn GameTickTimeDelayHelper__m_getTimeFromStart_0 (this)
    returning i64
    let this = (jI this)
    return (jlsub (GameTickTimeDelayHelper__uget_startTime this) (GameTickTimeDelayHelper__uget_lastStartTime this))

