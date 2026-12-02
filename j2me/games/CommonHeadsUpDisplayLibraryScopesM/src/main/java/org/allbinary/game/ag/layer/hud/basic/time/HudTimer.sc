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
# jpackage org.allbinary.game.ag.layer.hud.basic.time
# jclass HudTimer extends Object
# jfield HudTimer startTime hundredthTime maxTime modifier hundrethsString totalDigits primitiveLongUtil MAX gameTickTimeDelayHelper
global HudTimer__sinit = 0:i64
# jsig HudTimer__clinit -> i64
fn HudTimer__clinit ()
    returning i64
    if ((deref HudTimer__sinit) != 0:i64)
        return 0:i64
    HudTimer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HudTimer__initFields i64 -> i64
fn HudTimer__initFields (this)
    returning i64
    let this = (jI this)
    (HudTimer__uset_startTime this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudTimer__uset_hundrethsString this (jgetf_ZERO (PrimitiveLongSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudTimer__uset_totalDigits this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudTimer__uset_MAX this (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 76:i64) (jr_aput ja1 1:i64 79:i64) (jr_aput ja1 2:i64 76:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudTimer__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HudTimer__init_1 i64 i64 -> i64
fn HudTimer__init_1 (this p_maxTime)
    returning i64
    let this = (jI this)
    let p_maxTime = (jI p_maxTime)
    local l_maxTime : i64 = p_maxTime
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudTimer__initFields this)
    (HudTimer__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI (deref l_maxTime)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudTimer__uset_maxTime this (deref l_maxTime))
    return 0:i64
# jsig HudTimer__new_1 i64 -> i64
fn HudTimer__new_1 (p_maxTime)
    returning i64
    let p_maxTime = (jI p_maxTime)
    (HudTimer__clinit)
    local this : i64 = (jnew (deref jcid_HudTimer) (deref jsize_HudTimer))
    (HudTimer__init_1 (deref this) p_maxTime)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HudTimer__m_start_0 i64 -> i64
fn HudTimer__m_start_0 (this)
    returning i64
    let this = (jI this)
    (HudTimer__uset_hundredthTime this 0:i64)
    (HudTimer__uset_startTime this (jgetf_startTime (HudTimer__uget_gameTickTimeDelayHelper this)))
    return 0:i64
# jsig HudTimer__m_get_0 i64 -> i64
fn HudTimer__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (HudTimer__uget_hundredthTime this)
# jsig HudTimer__m_update_0 i64 -> i64
fn HudTimer__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_lastLowerTime : i64 = (HudTimer__uget_hundredthTime this)
    local l_currentTime : i64 = (jlsub (jladd (HudTimer__uget_modifier this) (jgetf_startTime (HudTimer__uget_gameTickTimeDelayHelper this))) (HudTimer__uget_startTime this))
    if (jt (jb ((deref l_currentTime) < 0:i64)))
        l_currentTime = 0:i64
        _;
    (HudTimer__uset_hundredthTime this (jldiv (deref l_currentTime) 100:i64))
    if (jt (jb ((HudTimer__uget_hundredthTime this) >= (HudTimer__uget_maxTime this))))
        if (jt (jb ((HudTimer__uget_startTime this) > 0:i64)))
            (HudTimer__uset_hundrethsString this (HudTimer__uget_MAX this))
            _;
        _;
    else
        if (jt (jb ((deref l_lastLowerTime) != (HudTimer__uget_hundredthTime this))))
            (HudTimer__uset_hundrethsString this (jm_getCharArray_1__hI (HudTimer__uget_primitiveLongUtil this) (ji (HudTimer__uget_hundredthTime this))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (HudTimer__uset_totalDigits this (jm_getCurrentTotalDigits_0 (HudTimer__uget_primitiveLongUtil this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig HudTimer__m_reduce_1__pI i64 i64 -> i64
fn HudTimer__m_reduce_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (HudTimer__uset_modifier this (jlsub (HudTimer__uget_modifier this) (deref l_value)))
    return 0:i64
# jsig HudTimer__m_add_1__pI i64 i64 -> i64
fn HudTimer__m_add_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (HudTimer__uset_modifier this (jladd (HudTimer__uget_modifier this) (deref l_value)))
    return 0:i64
# jsig HudTimer__m_getTimeChars_0 i64 -> i64
fn HudTimer__m_getTimeChars_0 (this)
    returning i64
    let this = (jI this)
    return (HudTimer__uget_hundrethsString this)
# jsig HudTimer__m_getCurrentTotalDigits_0 i64 -> i64
fn HudTimer__m_getCurrentTotalDigits_0 (this)
    returning i64
    let this = (jI this)
    return (HudTimer__uget_totalDigits this)

