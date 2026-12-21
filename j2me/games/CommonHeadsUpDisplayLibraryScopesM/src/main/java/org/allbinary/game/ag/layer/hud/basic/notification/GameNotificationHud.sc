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
# jpackage org.allbinary.game.ag.layer.hud.basic.notification
# jclass GameNotificationHud extends BasicHud implements GameNotificationListenerInterface
# jfield GameNotificationHud METHOD_NAME lastGameNotificationEvent
global GameNotificationHud__sinit = 0:i64
global GameNotificationHud__sv_NULL_GAME_NOTIFICATION = 0:i64
# jsig GameNotificationHud__sget_NULL_GAME_NOTIFICATION -> i64
fn GameNotificationHud__sget_NULL_GAME_NOTIFICATION ()
    returning i64
    (GameNotificationHud__clinit)
    return (deref GameNotificationHud__sv_NULL_GAME_NOTIFICATION)
# jsig GameNotificationHud__sset_NULL_GAME_NOTIFICATION i64 -> i64
fn GameNotificationHud__sset_NULL_GAME_NOTIFICATION (v)
    returning i64
    let v = (jI v)
    (GameNotificationHud__clinit)
    GameNotificationHud__sv_NULL_GAME_NOTIFICATION = v
    return v
# jsig GameNotificationHud__clinit -> i64
fn GameNotificationHud__clinit ()
    returning i64
    if ((deref GameNotificationHud__sinit) != 0:i64)
        return 0:i64
    GameNotificationHud__sinit = 1:i64
    (BasicHud__clinit)
    GameNotificationHud__sv_NULL_GAME_NOTIFICATION = (GameNotificationHud__new_4 (jgetf_TOPCENTER (BasicHudFactory__s_getInstance_0)) (jgetf_HORIZONTAL (BasicHudFactory__s_getInstance_0)) 0:i64 (jgetf_RED (BasicColorFactory__s_getInstance_0)))
    return 0:i64
# jsig GameNotificationHud__initFields i64 -> i64
fn GameNotificationHud__initFields (this)
    returning i64
    let this = (jI this)
    (GameNotificationHud__uset_METHOD_NAME this (jr_str "onGameNotificationEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationHud__uset_lastGameNotificationEvent this (GameNotification__sget_NULL_GAME_NOTIFICATION_EVENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotificationHud__init_4 i64 i64 i64 i64 i64 -> i64
fn GameNotificationHud__init_4 (this p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_bufferZone : i64 = p_bufferZone
    local l_basicColor : i64 = p_basicColor
    (BasicHud__init_4 this (deref l_location) (deref l_direction) (deref l_bufferZone) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationHud__initFields this)
    return 0:i64
# jsig GameNotificationHud__new_4 i64 i64 i64 i64 -> i64
fn GameNotificationHud__new_4 (p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    (GameNotificationHud__clinit)
    local this : i64 = (jnew (deref jcid_GameNotificationHud) (deref jsize_GameNotificationHud))
    (GameNotificationHud__init_4 (deref this) p_location p_direction p_bufferZone p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameNotificationHud__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameNotificationHud__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotificationHud__m_onGameNotificationEvent_1__pO__xGameNotificationEvent i64 i64 -> i64
fn GameNotificationHud__m_onGameNotificationEvent_1__pO__xGameNotificationEvent (this p_gameNotificationEvent)
    returning i64
    let this = (jI this)
    let p_gameNotificationEvent = (jI p_gameNotificationEvent)
    local l_gameNotificationEvent : i64 = p_gameNotificationEvent
    if (jt (jb ((GameNotificationHud__uget_lastGameNotificationEvent this) != (deref l_gameNotificationEvent))))
        (GameNotificationHud__uset_lastGameNotificationEvent this (deref l_gameNotificationEvent))
        (jm_putF_3__hSOS (GameNotificationHud__uget_logUtil this) (jm_getString_0 (deref l_gameNotificationEvent)) this (GameNotificationHud__uget_METHOD_NAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_add_4__hSUUU this (jm_getString_0 (deref l_gameNotificationEvent)) (jm_getSeconds_0 (deref l_gameNotificationEvent)) (jm_getBasicColorP_0 (deref l_gameNotificationEvent)) (jm_getPermanent_0 (deref l_gameNotificationEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotificationHud__m_add_4__pSOOO__xString_Integer_BasicColor_Boolean i64 i64 i64 i64 i64 -> i64
fn GameNotificationHud__m_add_4__pSOOO__xString_Integer_BasicColor_Boolean (this p_string p_seconds p_basicColor p_permanent)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_seconds = (jI p_seconds)
    let p_basicColor = (jI p_basicColor)
    let p_permanent = (jI p_permanent)
    local l_string : i64 = p_string
    local l_seconds : i64 = p_seconds
    local l_basicColor : i64 = p_basicColor
    local l_permanent : i64 = p_permanent
    return 0:i64
# jsig GameNotificationHud__m_processTick_0 i64 -> i64
fn GameNotificationHud__m_processTick_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameNotificationHud__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameNotificationHud__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig GameNotificationHud__m_clear_0 i64 -> i64
fn GameNotificationHud__m_clear_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

