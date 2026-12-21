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
# jpackage org.allbinary.game.layer.hud.event
# jclass GameNotificationEventHandler extends BasicEventHandler
# jfield GameNotificationEventHandler enabled
global GameNotificationEventHandler__sinit = 0:i64
global GameNotificationEventHandler__sv_instance = 0:i64
# jsig GameNotificationEventHandler__sget_instance -> i64
fn GameNotificationEventHandler__sget_instance ()
    returning i64
    (GameNotificationEventHandler__clinit)
    return (deref GameNotificationEventHandler__sv_instance)
# jsig GameNotificationEventHandler__sset_instance i64 -> i64
fn GameNotificationEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameNotificationEventHandler__clinit)
    GameNotificationEventHandler__sv_instance = v
    return v
# jsig GameNotificationEventHandler__clinit -> i64
fn GameNotificationEventHandler__clinit ()
    returning i64
    if ((deref GameNotificationEventHandler__sinit) != 0:i64)
        return 0:i64
    GameNotificationEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    GameNotificationEventHandler__sv_instance = (GameNotificationEventHandler__new_0)
    return 0:i64
# jsig GameNotificationEventHandler__initFields i64 -> i64
fn GameNotificationEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (GameNotificationEventHandler__uset_enabled this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotificationEventHandler__init_0 i64 -> i64
fn GameNotificationEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationEventHandler__initFields this)
    return 0:i64
# jsig GameNotificationEventHandler__new_0 -> i64
fn GameNotificationEventHandler__new_0 ()
    returning i64
    (GameNotificationEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GameNotificationEventHandler) (deref jsize_GameNotificationEventHandler))
    (GameNotificationEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameNotificationEventHandler__m_removeAllListeners_0 i64 -> i64
fn GameNotificationEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    local l_eventListenerInterface : i64 = (NullEventListener__sget_NULL_EVENT_LISTENER)
    local l_list : i64 = (GameNotificationEventHandler__uget_eventListenerInterfaceList this)
    if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
        l_eventListenerInterface = (jr_aget (jgetf_objectArray (deref l_list)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_eventListenerInterface) != (NullEventListener__sget_NULL_EVENT_LISTENER))))
        (jm_addListenerInterface_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameNotificationEventHandler__s_getInstance_0 -> i64
fn GameNotificationEventHandler__s_getInstance_0 ()
    returning i64
    (GameNotificationEventHandler__clinit)
    return (GameNotificationEventHandler__sget_instance)
# jsig GameNotificationEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn GameNotificationEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    if (jt (jnot (GameNotificationEventHandler__uget_enabled this)))
        return 0:i64
    local l_gameNotificationListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onGameNotificationEvent_1__hO__xGameNotificationEvent (deref l_gameNotificationListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

