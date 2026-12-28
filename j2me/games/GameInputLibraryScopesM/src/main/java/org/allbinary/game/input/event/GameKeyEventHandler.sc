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
# jpackage org.allbinary.game.input.event
# jclass GameKeyEventHandler extends Object
# jfield GameKeyEventHandler lockObject logUtil commonStrings pressGameKeyEventHandler upGameKeyEventHandler downGameKeyEventHandler
global GameKeyEventHandler__sinit = 0:i64
global GameKeyEventHandler__sv_instance = 0:i64
# jsig GameKeyEventHandler__sget_instance -> i64
fn GameKeyEventHandler__sget_instance ()
    returning i64
    (GameKeyEventHandler__clinit)
    return (deref GameKeyEventHandler__sv_instance)
# jsig GameKeyEventHandler__sset_instance i64 -> i64
fn GameKeyEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameKeyEventHandler__clinit)
    GameKeyEventHandler__sv_instance = v
    return v
# jsig GameKeyEventHandler__clinit -> i64
fn GameKeyEventHandler__clinit ()
    returning i64
    if ((deref GameKeyEventHandler__sinit) != 0:i64)
        return 0:i64
    GameKeyEventHandler__sinit = 1:i64
    (Object__clinit)
    GameKeyEventHandler__sv_instance = (GameKeyEventHandler__new_0)
    return 0:i64
# jsig GameKeyEventHandler__initFields i64 -> i64
fn GameKeyEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyEventHandler__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventHandler__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventHandler__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventHandler__uset_pressGameKeyEventHandler this (PressGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventHandler__uset_upGameKeyEventHandler this (UpGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyEventHandler__uset_downGameKeyEventHandler this (DownGameKeyEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEventHandler__init_0 i64 -> i64
fn GameKeyEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameKeyEventHandler__initFields this)
# jsig GameKeyEventHandler__new_0 -> i64
fn GameKeyEventHandler__new_0 ()
    returning i64
    (GameKeyEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyEventHandler) (deref jsize_GameKeyEventHandler))
    (GameKeyEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyEventHandler__s_getInstance_0 -> i64
fn GameKeyEventHandler__s_getInstance_0 ()
    returning i64
    (GameKeyEventHandler__clinit)
    return (GameKeyEventHandler__sget_instance)
# jsig GameKeyEventHandler__m_removeAllListeners_0 i64 -> i64
fn GameKeyEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeAllListeners_0 (GameKeyEventHandler__uget_pressGameKeyEventHandler this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (GameKeyEventHandler__uget_upGameKeyEventHandler this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (GameKeyEventHandler__uget_downGameKeyEventHandler this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEventHandler__m_addListenerForPlayer_2__pOI__xEventListenerInterface_int i64 i64 i64 -> i64
fn GameKeyEventHandler__m_addListenerForPlayer_2__pOI__xEventListenerInterface_int (this p_eventListenerInterface p_playerInputId)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    let p_playerInputId = (jI p_playerInputId)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_playerInputId : i64 = p_playerInputId
    (jm_putF_3__hSOS (GameKeyEventHandler__uget_logUtil this) (jm_toString_0 (deref l_eventListenerInterface)) this (jgetf_ADD_LISTENER (GameKeyEventHandler__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_pressGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerSingleThreaded_1__hO__xEventListenerInterface (jm_getInstanceForPlayer_1__hI (GameKeyEventHandler__uget_upGameKeyEventHandler this) (deref l_playerInputId)) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerSingleThreaded_1__hO__xEventListenerInterface (jm_getInstanceForPlayer_1__hI (GameKeyEventHandler__uget_downGameKeyEventHandler this) (deref l_playerInputId)) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEventHandler__m_addListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn GameKeyEventHandler__m_addListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_putF_3__hSOS (GameKeyEventHandler__uget_logUtil this) (jm_toString_0 (deref l_eventListenerInterface)) this (jgetf_ADD_LISTENER (GameKeyEventHandler__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_pressGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_upGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_downGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn GameKeyEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_putF_3__hSOS (GameKeyEventHandler__uget_logUtil this) (jm_toString_0 (deref l_eventListenerInterface)) this (jgetf_REMOVE_LISTENER (GameKeyEventHandler__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_pressGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_upGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface (GameKeyEventHandler__uget_downGameKeyEventHandler this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

