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
# jclass DownGameKeyEventHandler extends DownGameKeyEventHandlerBase
# jfield DownGameKeyEventHandler playerInputIdFactory
global DownGameKeyEventHandler__sinit = 0:i64
global DownGameKeyEventHandler__sv_instance = 0:i64
# jsig DownGameKeyEventHandler__sget_instance -> i64
fn DownGameKeyEventHandler__sget_instance ()
    returning i64
    (DownGameKeyEventHandler__clinit)
    return (deref DownGameKeyEventHandler__sv_instance)
# jsig DownGameKeyEventHandler__sset_instance i64 -> i64
fn DownGameKeyEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (DownGameKeyEventHandler__clinit)
    DownGameKeyEventHandler__sv_instance = v
    return v
global DownGameKeyEventHandler__sv_instanceArray = 0:i64
# jsig DownGameKeyEventHandler__sget_instanceArray -> i64
fn DownGameKeyEventHandler__sget_instanceArray ()
    returning i64
    (DownGameKeyEventHandler__clinit)
    return (deref DownGameKeyEventHandler__sv_instanceArray)
# jsig DownGameKeyEventHandler__sset_instanceArray i64 -> i64
fn DownGameKeyEventHandler__sset_instanceArray (v)
    returning i64
    let v = (jI v)
    (DownGameKeyEventHandler__clinit)
    DownGameKeyEventHandler__sv_instanceArray = v
    return v
# jsig DownGameKeyEventHandler__clinit -> i64
fn DownGameKeyEventHandler__clinit ()
    returning i64
    if ((deref DownGameKeyEventHandler__sinit) != 0:i64)
        return 0:i64
    DownGameKeyEventHandler__sinit = 1:i64
    (DownGameKeyEventHandlerBase__clinit)
    DownGameKeyEventHandler__sv_instance = (DownGameKeyEventHandler__new_0)
    DownGameKeyEventHandler__sv_instanceArray = (do (let ja1 = (jr_newArray 6:i64)) (jr_aput ja1 0:i64 (DownGameKeyEventHandlerBase__new_0)) (jr_aput ja1 1:i64 (DownGameKeyEventHandlerBase__new_0)) (jr_aput ja1 2:i64 (DownGameKeyEventHandlerBase__new_0)) (jr_aput ja1 3:i64 (DownGameKeyEventHandlerBase__new_0)) (jr_aput ja1 4:i64 (DownGameKeyEventHandlerBase__new_0)) (jr_aput ja1 5:i64 (DownGameKeyEventHandlerBase__new_0)) ja1)
    return 0:i64
# jsig DownGameKeyEventHandler__initFields i64 -> i64
fn DownGameKeyEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (DownGameKeyEventHandler__uset_playerInputIdFactory this (LocalPlayerInputIdFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandler__s_getInstance_0 -> i64
fn DownGameKeyEventHandler__s_getInstance_0 ()
    returning i64
    (DownGameKeyEventHandler__clinit)
    return (DownGameKeyEventHandler__sget_instance)
# jsig DownGameKeyEventHandler__m_getInstanceForDevice_1__pI i64 i64 -> i64
fn DownGameKeyEventHandler__m_getInstanceForDevice_1__pI (this p_deviceId)
    returning i64
    let this = (jI this)
    let p_deviceId = (jI p_deviceId)
    local l_deviceId : i64 = p_deviceId
    local l_playerInputId : i64 = (jm_getPlayerForDevice_1__hI (DownGameKeyEventHandler__uget_playerInputIdFactory this) (deref l_deviceId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (DownGameKeyEventHandler__sget_instanceArray) (deref l_playerInputId))
# jsig DownGameKeyEventHandler__m_getInstanceForPlayer_1__pI i64 i64 -> i64
fn DownGameKeyEventHandler__m_getInstanceForPlayer_1__pI (this p_playerInputId)
    returning i64
    let this = (jI this)
    let p_playerInputId = (jI p_playerInputId)
    local l_playerInputId : i64 = p_playerInputId
    return (jr_aget (DownGameKeyEventHandler__sget_instanceArray) (deref l_playerInputId))
# jsig DownGameKeyEventHandler__init_0 i64 -> i64
fn DownGameKeyEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (DownGameKeyEventHandlerBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownGameKeyEventHandler__initFields this)
    return 0:i64
# jsig DownGameKeyEventHandler__new_0 -> i64
fn DownGameKeyEventHandler__new_0 ()
    returning i64
    (DownGameKeyEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_DownGameKeyEventHandler) (deref jsize_DownGameKeyEventHandler))
    (DownGameKeyEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownGameKeyEventHandler__m_removeAllListeners_0 i64 -> i64
fn DownGameKeyEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (DownGameKeyEventHandlerBase__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (DownGameKeyEventHandler__sget_instanceArray)) - 1:i64))
    local jfirst_N67439 : bool = true
    loop ()
        if (not (deref jfirst_N67439))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67439 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_removeAllListeners_0 (jr_aget (DownGameKeyEventHandler__sget_instanceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandler__m_removeListenerSingleThreaded_1__pO__xEventListenerInterface i64 i64 -> i64
fn DownGameKeyEventHandler__m_removeListenerSingleThreaded_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (DownGameKeyEventHandlerBase__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (DownGameKeyEventHandler__sget_instanceArray)) - 1:i64))
    local jfirst_N67640 : bool = true
    loop ()
        if (not (deref jfirst_N67640))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67640 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_removeListenerSingleThreaded_1__hO__xEventListenerInterface (jr_aget (DownGameKeyEventHandler__sget_instanceArray) (deref l_index)) (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn DownGameKeyEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (DownGameKeyEventHandlerBase__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (DownGameKeyEventHandler__sget_instanceArray)) - 1:i64))
    local jfirst_N67872 : bool = true
    loop ()
        if (not (deref jfirst_N67872))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67872 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_removeListener_1__hO__xEventListenerInterface (jr_aget (DownGameKeyEventHandler__sget_instanceArray) (deref l_index)) (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

