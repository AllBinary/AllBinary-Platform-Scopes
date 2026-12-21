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
# jclass PressGameKeyEventHandler extends BasicEventHandler
# jfield PressGameKeyEventHandler list
global PressGameKeyEventHandler__sinit = 0:i64
global PressGameKeyEventHandler__sv_instance = 0:i64
# jsig PressGameKeyEventHandler__sget_instance -> i64
fn PressGameKeyEventHandler__sget_instance ()
    returning i64
    (PressGameKeyEventHandler__clinit)
    return (deref PressGameKeyEventHandler__sv_instance)
# jsig PressGameKeyEventHandler__sset_instance i64 -> i64
fn PressGameKeyEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (PressGameKeyEventHandler__clinit)
    PressGameKeyEventHandler__sv_instance = v
    return v
# jsig PressGameKeyEventHandler__clinit -> i64
fn PressGameKeyEventHandler__clinit ()
    returning i64
    if ((deref PressGameKeyEventHandler__sinit) != 0:i64)
        return 0:i64
    PressGameKeyEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    PressGameKeyEventHandler__sv_instance = (PressGameKeyEventHandler__new_0)
    return 0:i64
# jsig PressGameKeyEventHandler__initFields i64 -> i64
fn PressGameKeyEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (PressGameKeyEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PressGameKeyEventHandler__s_getInstance_0 -> i64
fn PressGameKeyEventHandler__s_getInstance_0 ()
    returning i64
    (PressGameKeyEventHandler__clinit)
    return (PressGameKeyEventHandler__sget_instance)
# jsig PressGameKeyEventHandler__init_0 i64 -> i64
fn PressGameKeyEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressGameKeyEventHandler__initFields this)
    return 0:i64
# jsig PressGameKeyEventHandler__new_0 -> i64
fn PressGameKeyEventHandler__new_0 ()
    returning i64
    (PressGameKeyEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_PressGameKeyEventHandler) (deref jsize_PressGameKeyEventHandler))
    (PressGameKeyEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PressGameKeyEventHandler__m_addListener_1__pO__xPlayerGameInput i64 i64 -> i64
fn PressGameKeyEventHandler__m_addListener_1__pO__xPlayerGameInput (this p_playerGameInput)
    returning i64
    let this = (jI this)
    let p_playerGameInput = (jI p_playerGameInput)
    local l_playerGameInput : i64 = p_playerGameInput
    if (jt (jnot (jm_contains_1__hO__xPlayerGameInput (PressGameKeyEventHandler__uget_list this) (deref l_playerGameInput))))
        (jm_add_1__hO__xPlayerGameInput (PressGameKeyEventHandler__uget_list this) (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PressGameKeyEventHandler__m_removeAllListeners_0 i64 -> i64
fn PressGameKeyEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (PressGameKeyEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PressGameKeyEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn PressGameKeyEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (PressGameKeyEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PressGameKeyEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn PressGameKeyEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (PressGameKeyEventHandler__uget_list this))
    local jfirst_N68945 : bool = true
    loop ()
        jfirst_N68945 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_playerGameInput : i64 = (jr_aget (jgetf_objectArray (PressGameKeyEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onPressGameKeyEvent_1__hO__xGameKeyEvent (deref l_playerGameInput) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (PressGameKeyEventHandler__uget_logUtil this) (jgetf_EXCEPTION (PressGameKeyEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_fireEvent_1__hO__xAllBinaryEventObject this (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PressGameKeyEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn PressGameKeyEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_pressGameKeyEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onPressGameKeyEvent_1__hO__xGameKeyEvent (deref l_pressGameKeyEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

