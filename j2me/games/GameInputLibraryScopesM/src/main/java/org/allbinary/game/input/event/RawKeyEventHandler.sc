#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass RawKeyEventHandler extends Object
# jfield RawKeyEventHandler logUtil eventListenerInterfaceList
global RawKeyEventHandler__sinit = 0:i64
global RawKeyEventHandler__sv_instance = 0:i64
# jsig RawKeyEventHandler__sget_instance -> i64
fn RawKeyEventHandler__sget_instance ()
    returning i64
    (RawKeyEventHandler__clinit)
    return (deref RawKeyEventHandler__sv_instance)
# jsig RawKeyEventHandler__sset_instance i64 -> i64
fn RawKeyEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (RawKeyEventHandler__clinit)
    RawKeyEventHandler__sv_instance = v
    return v
global RawKeyEventHandler__sv_TOTAL_LISTENERS = 0:i64
# jsig RawKeyEventHandler__sget_TOTAL_LISTENERS -> i64
fn RawKeyEventHandler__sget_TOTAL_LISTENERS ()
    returning i64
    (RawKeyEventHandler__clinit)
    return (deref RawKeyEventHandler__sv_TOTAL_LISTENERS)
# jsig RawKeyEventHandler__sset_TOTAL_LISTENERS i64 -> i64
fn RawKeyEventHandler__sset_TOTAL_LISTENERS (v)
    returning i64
    let v = (jI v)
    (RawKeyEventHandler__clinit)
    RawKeyEventHandler__sv_TOTAL_LISTENERS = v
    return v
global RawKeyEventHandler__sv_LISTENER_LABEL = 0:i64
# jsig RawKeyEventHandler__sget_LISTENER_LABEL -> i64
fn RawKeyEventHandler__sget_LISTENER_LABEL ()
    returning i64
    (RawKeyEventHandler__clinit)
    return (deref RawKeyEventHandler__sv_LISTENER_LABEL)
# jsig RawKeyEventHandler__sset_LISTENER_LABEL i64 -> i64
fn RawKeyEventHandler__sset_LISTENER_LABEL (v)
    returning i64
    let v = (jI v)
    (RawKeyEventHandler__clinit)
    RawKeyEventHandler__sv_LISTENER_LABEL = v
    return v
# jsig RawKeyEventHandler__clinit -> i64
fn RawKeyEventHandler__clinit ()
    returning i64
    if ((deref RawKeyEventHandler__sinit) != 0:i64)
        return 0:i64
    RawKeyEventHandler__sinit = 1:i64
    (Object__clinit)
    RawKeyEventHandler__sv_instance = (RawKeyEventHandler__new_0)
    RawKeyEventHandler__sv_TOTAL_LISTENERS = (jr_str "Total Listeners: ")
    RawKeyEventHandler__sv_LISTENER_LABEL = (jr_str " Listener: ")
    return 0:i64
# jsig RawKeyEventHandler__initFields i64 -> i64
fn RawKeyEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (RawKeyEventHandler__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__s_getInstance_0 -> i64
fn RawKeyEventHandler__s_getInstance_0 ()
    returning i64
    (RawKeyEventHandler__clinit)
    return (RawKeyEventHandler__sget_instance)
# jsig RawKeyEventHandler__init_0 i64 -> i64
fn RawKeyEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RawKeyEventHandler__initFields this)
    (RawKeyEventHandler__uset_eventListenerInterfaceList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__new_0 -> i64
fn RawKeyEventHandler__new_0 ()
    returning i64
    (RawKeyEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_RawKeyEventHandler) (deref jsize_RawKeyEventHandler))
    (RawKeyEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RawKeyEventHandler__m_removeAllListeners_0 i64 -> i64
fn RawKeyEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (RawKeyEventHandler__uset_eventListenerInterfaceList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__m_addListeners_1__pO__xBasicArrayList i64 i64 -> i64
fn RawKeyEventHandler__m_addListeners_1__pO__xBasicArrayList (this p_vector)
    returning i64
    let this = (jI this)
    let p_vector = (jI p_vector)
    local l_vector : i64 = p_vector
    local l_eventListenerInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_vector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68223 : bool = true
    loop ()
        if (not (deref jfirst_N68223))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68223 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_eventListenerInterface = (jm_get_1__hI (deref l_vector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addListener_1__hO__xRawKeyEventListener this (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__m_addListenerSingleThreaded_1__pO__xRawKeyEventListener i64 i64 -> i64
fn RawKeyEventHandler__m_addListenerSingleThreaded_1__pO__xRawKeyEventListener (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    if (jt (jnot (jm_contains_1__hO__xRawKeyEventListener (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))))
        (jm_add_1__hO__xRawKeyEventListener (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RawKeyEventHandler__m_addListener_1__pO__xRawKeyEventListener i64 i64 -> i64
fn RawKeyEventHandler__m_addListener_1__pO__xRawKeyEventListener (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    if (jt (jnot (jm_contains_1__hO__xRawKeyEventListener (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))))
        (jm_add_1__hO__xRawKeyEventListener (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RawKeyEventHandler__m_removeListenerSingleThreaded_1__pO__xRawKeyEventListener i64 i64 -> i64
fn RawKeyEventHandler__m_removeListenerSingleThreaded_1__pO__xRawKeyEventListener (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xRawKeyEventListener (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__m_removeListener_1__pO__xRawKeyEventListener i64 i64 -> i64
fn RawKeyEventHandler__m_removeListener_1__pO__xRawKeyEventListener (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xRawKeyEventListener (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__m_fireEvent_3__pIIZ i64 i64 i64 i64 -> i64
fn RawKeyEventHandler__m_fireEvent_3__pIIZ (this p_keyCode p_deviceId p_repeated)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    local l_eventListenerInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_size_0 (RawKeyEventHandler__uget_eventListenerInterfaceList this)))))
            loop ()
                l_eventListenerInterface = (jm_get_1__hI (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_process_4__hIIZO__xint_int_boolean_RawKeyEventListener this (deref l_keyCode) (deref l_deviceId) (deref l_repeated) (deref l_eventListenerInterface))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_4__hSOSU (RawKeyEventHandler__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig RawKeyEventHandler__m_process_4__pIIZO__xint_int_boolean_RawKeyEventListener i64 i64 i64 i64 i64 -> i64
fn RawKeyEventHandler__m_process_4__pIIZO__xint_int_boolean_RawKeyEventListener (this p_keyCode p_deviceId p_repeated p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    let p_repeated = (jI p_repeated)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    local l_repeated : i64 = p_repeated
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_onEventRaw_3__hIIZ (deref l_eventListenerInterface) (deref l_keyCode) (deref l_deviceId) (deref l_repeated))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RawKeyEventHandler__m_getEventListenerInterfaceListP_0 i64 -> i64
fn RawKeyEventHandler__m_getEventListenerInterfaceListP_0 (this)
    returning i64
    let this = (jI this)
    return (RawKeyEventHandler__uget_eventListenerInterfaceList this)
# jsig RawKeyEventHandler__m_toString_0 i64 -> i64
fn RawKeyEventHandler__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (RawKeyEventHandler__sget_TOTAL_LISTENERS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (RawKeyEventHandler__uget_eventListenerInterfaceList this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_eventListenerInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_size_0 (RawKeyEventHandler__uget_eventListenerInterfaceList this)))))
            loop ()
                l_eventListenerInterface = (jm_get_1__hI (RawKeyEventHandler__uget_eventListenerInterfaceList this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (RawKeyEventHandler__sget_LISTENER_LABEL))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_eventListenerInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_4__hSOSU (RawKeyEventHandler__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_TOSTRING (deref l_commonStrings)) (deref l_e))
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

