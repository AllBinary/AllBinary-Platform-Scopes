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
# jpackage org.allbinary.game.input
# jclass CompleteMotionGestureInputEventHandler extends BasicEventHandler
# jfield CompleteMotionGestureInputEventHandler list
global CompleteMotionGestureInputEventHandler__sinit = 0:i64
global CompleteMotionGestureInputEventHandler__sv_SINGLETON = 0:i64
# jsig CompleteMotionGestureInputEventHandler__sget_SINGLETON -> i64
fn CompleteMotionGestureInputEventHandler__sget_SINGLETON ()
    returning i64
    (CompleteMotionGestureInputEventHandler__clinit)
    return (deref CompleteMotionGestureInputEventHandler__sv_SINGLETON)
# jsig CompleteMotionGestureInputEventHandler__sset_SINGLETON i64 -> i64
fn CompleteMotionGestureInputEventHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (CompleteMotionGestureInputEventHandler__clinit)
    CompleteMotionGestureInputEventHandler__sv_SINGLETON = v
    return v
# jsig CompleteMotionGestureInputEventHandler__clinit -> i64
fn CompleteMotionGestureInputEventHandler__clinit ()
    returning i64
    if ((deref CompleteMotionGestureInputEventHandler__sinit) != 0:i64)
        return 0:i64
    CompleteMotionGestureInputEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    CompleteMotionGestureInputEventHandler__sv_SINGLETON = (CompleteMotionGestureInputEventHandler__new_0)
    return 0:i64
# jsig CompleteMotionGestureInputEventHandler__initFields i64 -> i64
fn CompleteMotionGestureInputEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (CompleteMotionGestureInputEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompleteMotionGestureInputEventHandler__s_getInstance_0 -> i64
fn CompleteMotionGestureInputEventHandler__s_getInstance_0 ()
    returning i64
    (CompleteMotionGestureInputEventHandler__clinit)
    return (CompleteMotionGestureInputEventHandler__sget_SINGLETON)
# jsig CompleteMotionGestureInputEventHandler__init_0 i64 -> i64
fn CompleteMotionGestureInputEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompleteMotionGestureInputEventHandler__initFields this)
    return 0:i64
# jsig CompleteMotionGestureInputEventHandler__new_0 -> i64
fn CompleteMotionGestureInputEventHandler__new_0 ()
    returning i64
    (CompleteMotionGestureInputEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_CompleteMotionGestureInputEventHandler) (deref jsize_CompleteMotionGestureInputEventHandler))
    (CompleteMotionGestureInputEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompleteMotionGestureInputEventHandler__m_addListener_1__pO__xCompleteMotionGestureInputEventListener i64 i64 -> i64
fn CompleteMotionGestureInputEventHandler__m_addListener_1__pO__xCompleteMotionGestureInputEventListener (this p_completeMotionGestureInputEventListener)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEventListener = (jI p_completeMotionGestureInputEventListener)
    local l_completeMotionGestureInputEventListener : i64 = p_completeMotionGestureInputEventListener
    if (jt (jnot (jm_contains_1__hO__xCompleteMotionGestureInputEventListener (CompleteMotionGestureInputEventHandler__uget_list this) (deref l_completeMotionGestureInputEventListener))))
        (jm_add_1__hO__xCompleteMotionGestureInputEventListener (CompleteMotionGestureInputEventHandler__uget_list this) (deref l_completeMotionGestureInputEventListener))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CompleteMotionGestureInputEventHandler__m_removeAllListeners_0 i64 -> i64
fn CompleteMotionGestureInputEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (CompleteMotionGestureInputEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompleteMotionGestureInputEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn CompleteMotionGestureInputEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (CompleteMotionGestureInputEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompleteMotionGestureInputEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn CompleteMotionGestureInputEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (CompleteMotionGestureInputEventHandler__uget_list this))
    local jfirst_N67801 : bool = true
    loop ()
        jfirst_N67801 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_completeMotionGestureInputEventListener : i64 = (jr_aget (jgetf_objectArray (CompleteMotionGestureInputEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onCompleteMotionGestureInputEvent_1__hO__xCompleteMotionGestureInputEvent (deref l_completeMotionGestureInputEventListener) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (CompleteMotionGestureInputEventHandler__uget_logUtil this) (jgetf_EXCEPTION (CompleteMotionGestureInputEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig CompleteMotionGestureInputEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn CompleteMotionGestureInputEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_completeMotionGestureInputEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onCompleteMotionGestureInputEvent_1__hO__xCompleteMotionGestureInputEvent (deref l_completeMotionGestureInputEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

