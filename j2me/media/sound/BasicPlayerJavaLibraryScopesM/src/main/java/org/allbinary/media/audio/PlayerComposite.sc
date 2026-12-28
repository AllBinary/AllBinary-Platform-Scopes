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
# jclass PlayerComposite extends Object implements Controllable Player
# jfield PlayerComposite lockObject logUtil commonStrings player timeElapsedHelper gameTickTimeDelayHelper
global PlayerComposite__sinit = 0:i64
# jsig PlayerComposite__clinit -> i64
fn PlayerComposite__clinit ()
    returning i64
    if ((deref PlayerComposite__sinit) != 0:i64)
        return 0:i64
    PlayerComposite__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PlayerComposite__initFields i64 -> i64
fn PlayerComposite__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerComposite__uset_lockObject this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerComposite__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerComposite__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerComposite__uset_timeElapsedHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerComposite__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__init_2 i64 i64 i64 -> i64
fn PlayerComposite__init_2 (this p_player p_repeatTime)
    returning i64
    let this = (jI this)
    let p_player = (jI p_player)
    let p_repeatTime = (jI p_repeatTime)
    local l_player : i64 = p_player
    local l_repeatTime : i64 = p_repeatTime
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerComposite__initFields this)
    (PlayerComposite__uset_player this (deref l_player))
    (jsetf_delay (PlayerComposite__uget_timeElapsedHelper this) (deref l_repeatTime))
    return 0:i64
# jsig PlayerComposite__new_2 i64 i64 -> i64
fn PlayerComposite__new_2 (p_player p_repeatTime)
    returning i64
    let p_player = (jI p_player)
    let p_repeatTime = (jI p_repeatTime)
    (PlayerComposite__clinit)
    local this : i64 = (jnew (deref jcid_PlayerComposite) (deref jsize_PlayerComposite))
    (PlayerComposite__init_2 (deref this) p_player p_repeatTime)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerComposite__m_addPlayerListener_1__pO__xPlayerListener i64 i64 -> i64
fn PlayerComposite__m_addPlayerListener_1__pO__xPlayerListener (this p_playerListener)
    returning i64
    let this = (jI this)
    let p_playerListener = (jI p_playerListener)
    local l_playerListener : i64 = p_playerListener
    (jm_addPlayerListener_1__hO__xPlayerListener (PlayerComposite__uget_player this) (deref l_playerListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_removePlayerListener_1__pO__xPlayerListener i64 i64 -> i64
fn PlayerComposite__m_removePlayerListener_1__pO__xPlayerListener (this p_playerListener)
    returning i64
    let this = (jI this)
    let p_playerListener = (jI p_playerListener)
    local l_playerListener : i64 = p_playerListener
    (jm_removePlayerListener_1__hO__xPlayerListener (PlayerComposite__uget_player this) (deref l_playerListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_close_0 i64 -> i64
fn PlayerComposite__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_close_0 (PlayerComposite__uget_player this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_deallocate_0 i64 -> i64
fn PlayerComposite__m_deallocate_0 (this)
    returning i64
    let this = (jI this)
    (jm_deallocate_0 (PlayerComposite__uget_player this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_getContentType_0 i64 -> i64
fn PlayerComposite__m_getContentType_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getContentType_0 (PlayerComposite__uget_player this))
# jsig PlayerComposite__m_getDuration_0 i64 -> i64
fn PlayerComposite__m_getDuration_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDuration_0 (PlayerComposite__uget_player this))
# jsig PlayerComposite__m_getMediaTime_0 i64 -> i64
fn PlayerComposite__m_getMediaTime_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getMediaTime_0 (PlayerComposite__uget_player this))
# jsig PlayerComposite__m_prefetch_0 i64 -> i64
fn PlayerComposite__m_prefetch_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_prefetch_0 (PlayerComposite__uget_player this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PlayerComposite__uget_logUtil this) (jgetf_EXCEPTION (PlayerComposite__uget_commonStrings this)) this (jr_str "prefetch") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_realize_0 i64 -> i64
fn PlayerComposite__m_realize_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_realize_0 (PlayerComposite__uget_player this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PlayerComposite__uget_logUtil this) (jgetf_EXCEPTION (PlayerComposite__uget_commonStrings this)) this (jr_str "realize") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_getState_0 i64 -> i64
fn PlayerComposite__m_getState_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getState_0 (PlayerComposite__uget_player this))
# jsig PlayerComposite__m_setLoopCount_1__pI i64 i64 -> i64
fn PlayerComposite__m_setLoopCount_1__pI (this p_count)
    returning i64
    let this = (jI this)
    let p_count = (jI p_count)
    local l_count : i64 = p_count
    (jm_setLoopCount_1__hI (PlayerComposite__uget_player this) (deref l_count))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_setMediaTime_1__pL i64 i64 -> i64
fn PlayerComposite__m_setMediaTime_1__pL (this p_now)
    returning i64
    let this = (jI this)
    let p_now = (jI p_now)
    local l_now : i64 = p_now
    loop ()
        local jreturn_N79069 : i64 = (jm_setMediaTime_1__hL (PlayerComposite__uget_player this) (deref l_now))
        if ((deref jexc) != 0:i64)
            break;
        return (deref jreturn_N79069)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PlayerComposite__uget_logUtil this) (jgetf_EXCEPTION (PlayerComposite__uget_commonStrings this)) this (jr_str "setMediaTime") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return -1:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_start_0 i64 -> i64
fn PlayerComposite__m_start_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_isTime_1__hL (PlayerComposite__uget_timeElapsedHelper this) (jgetf_startTime (PlayerComposite__uget_gameTickTimeDelayHelper this))))
            (jm_start_0 (PlayerComposite__uget_player this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PlayerComposite__uget_logUtil this) (jgetf_EXCEPTION (PlayerComposite__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (PlayerComposite__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_stop_0 i64 -> i64
fn PlayerComposite__m_stop_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_stop_0 (PlayerComposite__uget_player this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PlayerComposite__uget_logUtil this) (jgetf_EXCEPTION (PlayerComposite__uget_commonStrings this)) this (jr_str "stop") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_getControl_1__pS i64 i64 -> i64
fn PlayerComposite__m_getControl_1__pS (this p_controlType)
    returning i64
    let this = (jI this)
    let p_controlType = (jI p_controlType)
    local l_controlType : i64 = p_controlType
    return (jm_getControl_1__hS (PlayerComposite__uget_player this) (deref l_controlType))
# jsig PlayerComposite__m_getControls_0 i64 -> i64
fn PlayerComposite__m_getControls_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_setVolume_2__pII i64 i64 i64 -> i64
fn PlayerComposite__m_setVolume_2__pII (this p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    local l_controllable2 : i64 = (PlayerComposite__uget_player this)
    (jm_setVolume_2__hII (deref l_controllable2) (deref l_leftVolume) (deref l_rightVolume))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerComposite__m_getPlayerP_0 i64 -> i64
fn PlayerComposite__m_getPlayerP_0 (this)
    returning i64
    let this = (jI this)
    return (PlayerComposite__uget_player this)

