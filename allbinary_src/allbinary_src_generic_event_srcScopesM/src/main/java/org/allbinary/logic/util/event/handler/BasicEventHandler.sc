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
# jpackage org.allbinary.logic.util.event.handler
# jclass BasicEventHandler extends Object implements BasicEventHandlerInterface
# jfield BasicEventHandler logUtil eventListenerInterfaceList
global BasicEventHandler__sinit = 0:i64
global BasicEventHandler__sv_PERFORMANCE_MESSAGE = 0:i64
# jsig BasicEventHandler__sget_PERFORMANCE_MESSAGE -> i64
fn BasicEventHandler__sget_PERFORMANCE_MESSAGE ()
    returning i64
    (BasicEventHandler__clinit)
    return (deref BasicEventHandler__sv_PERFORMANCE_MESSAGE)
# jsig BasicEventHandler__sset_PERFORMANCE_MESSAGE i64 -> i64
fn BasicEventHandler__sset_PERFORMANCE_MESSAGE (v)
    returning i64
    let v = (jI v)
    (BasicEventHandler__clinit)
    BasicEventHandler__sv_PERFORMANCE_MESSAGE = v
    return v
# jsig BasicEventHandler__clinit -> i64
fn BasicEventHandler__clinit ()
    returning i64
    if ((deref BasicEventHandler__sinit) != 0:i64)
        return 0:i64
    BasicEventHandler__sinit = 1:i64
    (Object__clinit)
    BasicEventHandler__sv_PERFORMANCE_MESSAGE = (jr_str "Use Custom onEvent Methods for needed optimization")
    return 0:i64
# jsig BasicEventHandler__initFields i64 -> i64
fn BasicEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__init_0 i64 -> i64
fn BasicEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__initFields this)
    (BasicEventHandler__uset_eventListenerInterfaceList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__new_0 -> i64
fn BasicEventHandler__new_0 ()
    returning i64
    (BasicEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_BasicEventHandler) (deref jsize_BasicEventHandler))
    (BasicEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicEventHandler__m_toString_0 i64 -> i64
fn BasicEventHandler__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_LISTENER : i64 = (jr_str " Listener: ")
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Total Listeners: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (BasicEventHandler__uget_eventListenerInterfaceList this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_eventListenerInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_size_0 (BasicEventHandler__uget_eventListenerInterfaceList this)))))
            loop ()
                l_eventListenerInterface = (jr_aget (jgetf_objectArray (BasicEventHandler__uget_eventListenerInterfaceList this)) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_LISTENER))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xEventListenerInterface (StringUtil__s_getInstance_0) (deref l_eventListenerInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_4__hSOSU (BasicEventHandler__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_TOSTRING (deref l_commonStrings)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BasicEventHandler__m_removeAllListeners_0 i64 -> i64
fn BasicEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__uset_eventListenerInterfaceList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__m_addListenerSingleThreaded_1__pO__xEventListenerInterface i64 i64 -> i64
fn BasicEventHandler__m_addListenerSingleThreaded_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    if (jt (jnot (jm_contains_1__hO__xEventListenerInterface (BasicEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))))
        (jm_add_1__hO__xEventListenerInterface (BasicEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicEventHandler__m_addListenerInterface_1__pO__xEventListenerInterface i64 i64 -> i64
fn BasicEventHandler__m_addListenerInterface_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    if (jt (jnot (jm_contains_1__hO__xEventListenerInterface (BasicEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))))
        (jm_add_1__hO__xEventListenerInterface (BasicEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicEventHandler__m_removeListenerSingleThreaded_1__pO__xEventListenerInterface i64 i64 -> i64
fn BasicEventHandler__m_removeListenerSingleThreaded_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (BasicEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn BasicEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (BasicEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn BasicEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = 0:i64
    local l_eventListenerInterface : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_size_0 (BasicEventHandler__uget_eventListenerInterfaceList this)))))
            loop ()
                l_eventListenerInterface = (jr_aget (jgetf_objectArray (BasicEventHandler__uget_eventListenerInterfaceList this)) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_process_2__hOO__xAllBinaryEventObject_EventListenerInterface this (deref l_eventObject) (deref l_eventListenerInterface))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_4__hSOSU (BasicEventHandler__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn BasicEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_onEvent_1__hO__xAllBinaryEventObject (deref l_eventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEventHandler__m_getEventListenerInterfaceListP_0 i64 -> i64
fn BasicEventHandler__m_getEventListenerInterfaceListP_0 (this)
    returning i64
    let this = (jI this)
    return (BasicEventHandler__uget_eventListenerInterfaceList this)

