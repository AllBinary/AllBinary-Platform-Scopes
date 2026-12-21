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
# jpackage org.allbinary.media.audio
# jclass BasicPlayer extends Object implements Player TimeBaseInterface Controllable2
# jfield BasicPlayer listenersList timeBase stateP loopCountP
global BasicPlayer__sinit = 0:i64
global BasicPlayer__sv_CONTROL_TYPE = 0:i64
# jsig BasicPlayer__sget_CONTROL_TYPE -> i64
fn BasicPlayer__sget_CONTROL_TYPE ()
    returning i64
    (BasicPlayer__clinit)
    return (deref BasicPlayer__sv_CONTROL_TYPE)
# jsig BasicPlayer__sset_CONTROL_TYPE i64 -> i64
fn BasicPlayer__sset_CONTROL_TYPE (v)
    returning i64
    let v = (jI v)
    (BasicPlayer__clinit)
    BasicPlayer__sv_CONTROL_TYPE = v
    return v
# jsig BasicPlayer__clinit -> i64
fn BasicPlayer__clinit ()
    returning i64
    if ((deref BasicPlayer__sinit) != 0:i64)
        return 0:i64
    BasicPlayer__sinit = 1:i64
    (Object__clinit)
    BasicPlayer__sv_CONTROL_TYPE = (jr_str "ToneControl")
    return 0:i64
# jsig BasicPlayer__initFields i64 -> i64
fn BasicPlayer__initFields (this)
    returning i64
    let this = (jI this)
    (BasicPlayer__uset_listenersList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlayer__init_0 i64 -> i64
fn BasicPlayer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPlayer__initFields this)
    (jm_setLoopCount_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setState_1__hI this (Player__sget_UNREALIZED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlayer__new_0 -> i64
fn BasicPlayer__new_0 ()
    returning i64
    (BasicPlayer__clinit)
    local this : i64 = (jnew (deref jcid_BasicPlayer) (deref jsize_BasicPlayer))
    (BasicPlayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPlayer__m_getContentType_0 i64 -> i64
fn BasicPlayer__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
# jsig BasicPlayer__m_getControl_1__pS i64 i64 -> i64
fn BasicPlayer__m_getControl_1__pS (this p_controlType)
    returning i64
    let this = (jI this)
    let p_controlType = (jI p_controlType)
    local l_controlType : i64 = p_controlType
    return (NullControl__new_0)
# jsig BasicPlayer__m_getControls_0 i64 -> i64
fn BasicPlayer__m_getControls_0 (this)
    returning i64
    let this = (jI this)
    return (jr_newArray 0:i64)
# jsig BasicPlayer__m_close_0 i64 -> i64
fn BasicPlayer__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlayer__m_addPlayerListener_1__pO__xPlayerListener i64 i64 -> i64
fn BasicPlayer__m_addPlayerListener_1__pO__xPlayerListener (this p_playerListener)
    returning i64
    let this = (jI this)
    let p_playerListener = (jI p_playerListener)
    local l_playerListener : i64 = p_playerListener
    if (jt (jnot (jm_contains_1__hO__xPlayerListener (BasicPlayer__uget_listenersList this) (deref l_playerListener))))
        (jm_add_1__hO__xPlayerListener (BasicPlayer__uget_listenersList this) (deref l_playerListener))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicPlayer__m_removePlayerListener_1__pO__xPlayerListener i64 i64 -> i64
fn BasicPlayer__m_removePlayerListener_1__pO__xPlayerListener (this p_playerListener)
    returning i64
    let this = (jI this)
    let p_playerListener = (jI p_playerListener)
    local l_playerListener : i64 = p_playerListener
    (jm_remove_1__hO__xPlayerListener (BasicPlayer__uget_listenersList this) (deref l_playerListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlayer__m_getState_0 i64 -> i64
fn BasicPlayer__m_getState_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPlayer__uget_stateP this)
# jsig BasicPlayer__m_setState_1__pI i64 i64 -> i64
fn BasicPlayer__m_setState_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    (BasicPlayer__uset_stateP this (deref l_state))
    return 0:i64
# jsig BasicPlayer__m_getDuration_0 i64 -> i64
fn BasicPlayer__m_getDuration_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlayer__m_getMediaTime_0 i64 -> i64
fn BasicPlayer__m_getMediaTime_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlayer__m_getTimeBase_0 i64 -> i64
fn BasicPlayer__m_getTimeBase_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPlayer__uget_timeBase this)
# jsig BasicPlayer__m_setTimeBase_1__pO__xTimeBase i64 i64 -> i64
fn BasicPlayer__m_setTimeBase_1__pO__xTimeBase (this p_timeBase)
    returning i64
    let this = (jI this)
    let p_timeBase = (jI p_timeBase)
    local l_timeBase : i64 = p_timeBase
    (BasicPlayer__uset_timeBase this (deref l_timeBase))
    return 0:i64
# jsig BasicPlayer__m_deallocate_0 i64 -> i64
fn BasicPlayer__m_deallocate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlayer__m_prefetch_0 i64 -> i64
fn BasicPlayer__m_prefetch_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlayer__m_realize_0 i64 -> i64
fn BasicPlayer__m_realize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPlayer__m_setLoopCount_1__pI i64 i64 -> i64
fn BasicPlayer__m_setLoopCount_1__pI (this p_count)
    returning i64
    let this = (jI this)
    let p_count = (jI p_count)
    local l_count : i64 = p_count
    (BasicPlayer__uset_loopCountP this (deref l_count))
    return 0:i64
# jsig BasicPlayer__m_getLoopCount_0 i64 -> i64
fn BasicPlayer__m_getLoopCount_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPlayer__uget_loopCountP this)
# jsig BasicPlayer__m_setMediaTime_1__pL i64 i64 -> i64
fn BasicPlayer__m_setMediaTime_1__pL (this p_now)
    returning i64
    let this = (jI this)
    let p_now = (jI p_now)
    local l_now : i64 = p_now
    return 0:i64
# jsig BasicPlayer__m_start_0 i64 -> i64
fn BasicPlayer__m_start_0 (this)
    returning i64
    let this = (jI this)
    (jm_setState_1__hU this (Player__sget_STARTED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlayer__m_stop_0 i64 -> i64
fn BasicPlayer__m_stop_0 (this)
    returning i64
    let this = (jI this)
    (jm_setState_1__hI this (Player__sget_PREFETCHED))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPlayer__m_setVolume_2__pII i64 i64 i64 -> i64
fn BasicPlayer__m_setVolume_2__pII (this p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    return 0:i64

