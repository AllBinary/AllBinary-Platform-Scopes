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
# jclass TimeDelayHelper extends Object
# jfield TimeDelayHelper startTime elapsedTimeAtPause delay
global TimeDelayHelper__sinit = 0:i64
# jsig TimeDelayHelper__clinit -> i64
fn TimeDelayHelper__clinit ()
    returning i64
    if ((deref TimeDelayHelper__sinit) != 0:i64)
        return 0:i64
    TimeDelayHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TimeDelayHelper__initFields i64 -> i64
fn TimeDelayHelper__initFields (this)
    returning i64
    let this = (jI this)
    (TimeDelayHelper__uset_startTime this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeDelayHelper__uset_elapsedTimeAtPause this (Long__sget_MIN_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeDelayHelper__init_1 i64 i64 -> i64
fn TimeDelayHelper__init_1 (this p_delay)
    returning i64
    let this = (jI this)
    let p_delay = (jI p_delay)
    local l_delay : i64 = p_delay
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeDelayHelper__initFields this)
    (TimeDelayHelper__uset_delay this (deref l_delay))
    (jm_setStartTimeTNT_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeDelayHelper__new_1 i64 -> i64
fn TimeDelayHelper__new_1 (p_delay)
    returning i64
    let p_delay = (jI p_delay)
    (TimeDelayHelper__clinit)
    local this : i64 = (jnew (deref jcid_TimeDelayHelper) (deref jsize_TimeDelayHelper))
    (TimeDelayHelper__init_1 (deref this) p_delay)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeDelayHelper__m_isTimeTNT_0 i64 -> i64
fn TimeDelayHelper__m_isTimeTNT_0 (this)
    returning i64
    let this = (jI this)
    local l_currentTime : i64 = (System__s_currentTimeMillis_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jlsub (deref l_currentTime) (TimeDelayHelper__uget_startTime this)) > (TimeDelayHelper__uget_delay this))))
        (TimeDelayHelper__uset_startTime this (deref l_currentTime))
        return 1:i64
    return 0:i64
# jsig TimeDelayHelper__m_isTimeSinceTNT_1__pI i64 i64 -> i64
fn TimeDelayHelper__m_isTimeSinceTNT_1__pI (this p_delay)
    returning i64
    let this = (jI this)
    let p_delay = (jI p_delay)
    local l_delay : i64 = p_delay
    local l_currentTime : i64 = (System__s_currentTimeMillis_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jlsub (deref l_currentTime) (TimeDelayHelper__uget_startTime this)) > (deref l_delay))))
        (TimeDelayHelper__uset_startTime this (deref l_currentTime))
        return 1:i64
    return 0:i64
# jsig TimeDelayHelper__m_isTime_1__pL i64 i64 -> i64
fn TimeDelayHelper__m_isTime_1__pL (this p_currentTime)
    returning i64
    let this = (jI this)
    let p_currentTime = (jI p_currentTime)
    local l_currentTime : i64 = p_currentTime
    if (jt (jb ((jlsub (deref l_currentTime) (TimeDelayHelper__uget_startTime this)) > (TimeDelayHelper__uget_delay this))))
        (TimeDelayHelper__uset_startTime this (deref l_currentTime))
        return 1:i64
    return 0:i64
# jsig TimeDelayHelper__m_isTimeWithoutReset_1__pL i64 i64 -> i64
fn TimeDelayHelper__m_isTimeWithoutReset_1__pL (this p_currentTime)
    returning i64
    let this = (jI this)
    let p_currentTime = (jI p_currentTime)
    local l_currentTime : i64 = p_currentTime
    if (jt (jb ((jlsub (deref l_currentTime) (TimeDelayHelper__uget_startTime this)) > (TimeDelayHelper__uget_delay this))))
        return 1:i64
    return 0:i64
# jsig TimeDelayHelper__m_isTimeSince_2__pIL i64 i64 i64 -> i64
fn TimeDelayHelper__m_isTimeSince_2__pIL (this p_delay p_currentTime)
    returning i64
    let this = (jI this)
    let p_delay = (jI p_delay)
    let p_currentTime = (jI p_currentTime)
    local l_delay : i64 = p_delay
    local l_currentTime : i64 = p_currentTime
    if (jt (jb ((jlsub (deref l_currentTime) (TimeDelayHelper__uget_startTime this)) > (TimeDelayHelper__uget_delay this))))
        (TimeDelayHelper__uset_startTime this (deref l_currentTime))
        return 1:i64
    return 0:i64
# jsig TimeDelayHelper__m_getElapsedTNT_0 i64 -> i64
fn TimeDelayHelper__m_getElapsedTNT_0 (this)
    returning i64
    let this = (jI this)
    return (jlsub (System__s_currentTimeMillis_0) (TimeDelayHelper__uget_startTime this))
# jsig TimeDelayHelper__m_getElapsed_1__pL i64 i64 -> i64
fn TimeDelayHelper__m_getElapsed_1__pL (this p_currentTime)
    returning i64
    let this = (jI this)
    let p_currentTime = (jI p_currentTime)
    local l_currentTime : i64 = p_currentTime
    return (jlsub (deref l_currentTime) (TimeDelayHelper__uget_startTime this))
# jsig TimeDelayHelper__m_isElapsed_2__pLL i64 i64 i64 -> i64
fn TimeDelayHelper__m_isElapsed_2__pLL (this p_currentTime p_time)
    returning i64
    let this = (jI this)
    let p_currentTime = (jI p_currentTime)
    let p_time = (jI p_time)
    local l_currentTime : i64 = p_currentTime
    local l_time : i64 = p_time
    if (jt (jb ((jm_getElapsed_1__hL this (deref l_currentTime)) > (deref l_time))))
        return 1:i64
    else
        return 0:i64
# jsig TimeDelayHelper__m_isElapsedTNT_1__pL i64 i64 -> i64
fn TimeDelayHelper__m_isElapsedTNT_1__pL (this p_time)
    returning i64
    let this = (jI this)
    let p_time = (jI p_time)
    local l_time : i64 = p_time
    if (jt (jb ((jm_getElapsedTNT_0 this) > (deref l_time))))
        return 1:i64
    else
        return 0:i64
# jsig TimeDelayHelper__m_setStartTime_1__pL i64 i64 -> i64
fn TimeDelayHelper__m_setStartTime_1__pL (this p_startTime)
    returning i64
    let this = (jI this)
    let p_startTime = (jI p_startTime)
    local l_startTime : i64 = p_startTime
    (TimeDelayHelper__uset_startTime this (deref l_startTime))
    return 0:i64
# jsig TimeDelayHelper__m_getStartTime_0 i64 -> i64
fn TimeDelayHelper__m_getStartTime_0 (this)
    returning i64
    let this = (jI this)
    return (TimeDelayHelper__uget_startTime this)
# jsig TimeDelayHelper__m_setStartTimeTNT_0 i64 -> i64
fn TimeDelayHelper__m_setStartTimeTNT_0 (this)
    returning i64
    let this = (jI this)
    (TimeDelayHelper__uset_startTime this (System__s_currentTimeMillis_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeDelayHelper__m_pause_0 i64 -> i64
fn TimeDelayHelper__m_pause_0 (this)
    returning i64
    let this = (jI this)
    (TimeDelayHelper__uset_elapsedTimeAtPause this (jm_getElapsedTNT_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeDelayHelper__uset_startTime this (Long__sget_MAX_VALUE))
    return 0:i64
# jsig TimeDelayHelper__m_resume_0 i64 -> i64
fn TimeDelayHelper__m_resume_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((TimeDelayHelper__uget_elapsedTimeAtPause this) != (Long__sget_MIN_VALUE))))
        (TimeDelayHelper__uset_startTime this (jladd (System__s_currentTimeMillis_0) (TimeDelayHelper__uget_elapsedTimeAtPause this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TimeDelayHelper__uset_elapsedTimeAtPause this (Long__sget_MIN_VALUE))
        (jm_setStartTimeTNT_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    return 0:i64
# jsig TimeDelayHelper__m_toStringAt_1__pL i64 i64 -> i64
fn TimeDelayHelper__m_toStringAt_1__pL (this p_currentTime)
    returning i64
    let this = (jI this)
    let p_currentTime = (jI p_currentTime)
    local l_currentTime : i64 = p_currentTime
    local l_elapsed : i64 = (jm_getElapsed_1__hL this (deref l_currentTime))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_elapsed) > 0:i64)))
        local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_elapsedAsString : i64 = (jr_strOfLong (deref l_elapsed))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendlong_1__hL (jm_append_1__hS (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jgetf_START (deref l_commonLabels))) (TimeDelayHelper__uget_startTime this)) (jgetf_CURRENT (deref l_commonLabels))) (deref l_currentTime)) (jgetf_ELAPSED (deref l_commonLabels))) (deref l_elapsedAsString)))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig TimeDelayHelper__m_toString_0 i64 -> i64
fn TimeDelayHelper__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_currentTime : i64 = (System__s_currentTimeMillis_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_elapsed : i64 = (jm_getElapsed_1__hL this (deref l_currentTime))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_elapsed) > 0:i64)))
        local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_elapsedAsString : i64 = (jr_strOfLong (deref l_elapsed))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendlong_1__hL (jm_append_1__hS (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jgetf_START (deref l_commonLabels))) (TimeDelayHelper__uget_startTime this)) (jgetf_CURRENT (deref l_commonLabels))) (deref l_currentTime)) (jgetf_ELAPSED (deref l_commonLabels))) (deref l_elapsedAsString)))
    else
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

