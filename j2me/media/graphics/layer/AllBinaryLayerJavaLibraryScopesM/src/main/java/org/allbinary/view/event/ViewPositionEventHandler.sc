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
# jpackage org.allbinary.view.event
# jclass ViewPositionEventHandler extends BasicEventHandler
# jfield ViewPositionEventHandler list
global ViewPositionEventHandler__sinit = 0:i64
global ViewPositionEventHandler__sv_SINGLETON = 0:i64
# jsig ViewPositionEventHandler__sget_SINGLETON -> i64
fn ViewPositionEventHandler__sget_SINGLETON ()
    returning i64
    (ViewPositionEventHandler__clinit)
    return (deref ViewPositionEventHandler__sv_SINGLETON)
# jsig ViewPositionEventHandler__sset_SINGLETON i64 -> i64
fn ViewPositionEventHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (ViewPositionEventHandler__clinit)
    ViewPositionEventHandler__sv_SINGLETON = v
    return v
# jsig ViewPositionEventHandler__clinit -> i64
fn ViewPositionEventHandler__clinit ()
    returning i64
    if ((deref ViewPositionEventHandler__sinit) != 0:i64)
        return 0:i64
    ViewPositionEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    ViewPositionEventHandler__sv_SINGLETON = (ViewPositionEventHandler__new_0)
    return 0:i64
# jsig ViewPositionEventHandler__initFields i64 -> i64
fn ViewPositionEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (ViewPositionEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewPositionEventHandler__s_getInstance_0 -> i64
fn ViewPositionEventHandler__s_getInstance_0 ()
    returning i64
    (ViewPositionEventHandler__clinit)
    return (ViewPositionEventHandler__sget_SINGLETON)
# jsig ViewPositionEventHandler__init_0 i64 -> i64
fn ViewPositionEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewPositionEventHandler__initFields this)
    return 0:i64
# jsig ViewPositionEventHandler__new_0 -> i64
fn ViewPositionEventHandler__new_0 ()
    returning i64
    (ViewPositionEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_ViewPositionEventHandler) (deref jsize_ViewPositionEventHandler))
    (ViewPositionEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewPositionEventHandler__m_addListener_1__pO__xAllBinaryLayer i64 i64 -> i64
fn ViewPositionEventHandler__m_addListener_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jnot (jm_contains_1__hO__xAllBinaryLayer (ViewPositionEventHandler__uget_list this) (deref l_layerInterface))))
        (jm_add_1__hO__xAllBinaryLayer (ViewPositionEventHandler__uget_list this) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ViewPositionEventHandler__m_removeAllListeners_0 i64 -> i64
fn ViewPositionEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (ViewPositionEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewPositionEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn ViewPositionEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (ViewPositionEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewPositionEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn ViewPositionEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (ViewPositionEventHandler__uget_list this))
    local jfirst_N69707 : bool = true
    loop ()
        jfirst_N69707 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_layerInterface : i64 = (jr_aget (jgetf_objectArray (ViewPositionEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onChangeEvent_1__hO__xViewPositionEvent (deref l_layerInterface) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (ViewPositionEventHandler__uget_logUtil this) (jgetf_EXCEPTION (ViewPositionEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig ViewPositionEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn ViewPositionEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_viewPositionEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onChangeEvent_1__hO__xViewPositionEvent (deref l_viewPositionEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

