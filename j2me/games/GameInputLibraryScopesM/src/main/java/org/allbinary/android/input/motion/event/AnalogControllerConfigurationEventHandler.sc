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
# jpackage org.allbinary.android.input.motion.event
# jclass AnalogControllerConfigurationEventHandler extends BasicEventHandler
# jfield AnalogControllerConfigurationEventHandler list
global AnalogControllerConfigurationEventHandler__sinit = 0:i64
global AnalogControllerConfigurationEventHandler__sv_instance = 0:i64
# jsig AnalogControllerConfigurationEventHandler__sget_instance -> i64
fn AnalogControllerConfigurationEventHandler__sget_instance ()
    returning i64
    (AnalogControllerConfigurationEventHandler__clinit)
    return (deref AnalogControllerConfigurationEventHandler__sv_instance)
# jsig AnalogControllerConfigurationEventHandler__sset_instance i64 -> i64
fn AnalogControllerConfigurationEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnalogControllerConfigurationEventHandler__clinit)
    AnalogControllerConfigurationEventHandler__sv_instance = v
    return v
# jsig AnalogControllerConfigurationEventHandler__clinit -> i64
fn AnalogControllerConfigurationEventHandler__clinit ()
    returning i64
    if ((deref AnalogControllerConfigurationEventHandler__sinit) != 0:i64)
        return 0:i64
    AnalogControllerConfigurationEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    AnalogControllerConfigurationEventHandler__sv_instance = (AnalogControllerConfigurationEventHandler__new_0)
    return 0:i64
# jsig AnalogControllerConfigurationEventHandler__initFields i64 -> i64
fn AnalogControllerConfigurationEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (AnalogControllerConfigurationEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogControllerConfigurationEventHandler__s_getInstance_0 -> i64
fn AnalogControllerConfigurationEventHandler__s_getInstance_0 ()
    returning i64
    (AnalogControllerConfigurationEventHandler__clinit)
    return (AnalogControllerConfigurationEventHandler__sget_instance)
# jsig AnalogControllerConfigurationEventHandler__init_0 i64 -> i64
fn AnalogControllerConfigurationEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerConfigurationEventHandler__initFields this)
    return 0:i64
# jsig AnalogControllerConfigurationEventHandler__new_0 -> i64
fn AnalogControllerConfigurationEventHandler__new_0 ()
    returning i64
    (AnalogControllerConfigurationEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_AnalogControllerConfigurationEventHandler) (deref jsize_AnalogControllerConfigurationEventHandler))
    (AnalogControllerConfigurationEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogControllerConfigurationEventHandler__m_addListener_1__pO__xAnalogControllerConfigurationEventListenerInterface i64 i64 -> i64
fn AnalogControllerConfigurationEventHandler__m_addListener_1__pO__xAnalogControllerConfigurationEventListenerInterface (this p_analogControllerConfigurationEventListenerInterface)
    returning i64
    let this = (jI this)
    let p_analogControllerConfigurationEventListenerInterface = (jI p_analogControllerConfigurationEventListenerInterface)
    local l_analogControllerConfigurationEventListenerInterface : i64 = p_analogControllerConfigurationEventListenerInterface
    if (jt (jnot (jm_contains_1__hO__xAnalogControllerConfigurationEventListenerInterface (AnalogControllerConfigurationEventHandler__uget_list this) (deref l_analogControllerConfigurationEventListenerInterface))))
        (jm_add_1__hO__xAnalogControllerConfigurationEventListenerInterface (AnalogControllerConfigurationEventHandler__uget_list this) (deref l_analogControllerConfigurationEventListenerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AnalogControllerConfigurationEventHandler__m_removeAllListeners_0 i64 -> i64
fn AnalogControllerConfigurationEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (AnalogControllerConfigurationEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogControllerConfigurationEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn AnalogControllerConfigurationEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (AnalogControllerConfigurationEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogControllerConfigurationEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn AnalogControllerConfigurationEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (AnalogControllerConfigurationEventHandler__uget_list this))
    local jfirst_N67668 : bool = true
    loop ()
        jfirst_N67668 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_playerGameInput : i64 = (jr_aget (jgetf_objectArray (AnalogControllerConfigurationEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onAnalogControllerConfigurationEvent_1__hO__xAnalogControllerConfigurationEvent (deref l_playerGameInput) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (AnalogControllerConfigurationEventHandler__uget_logUtil this) (jgetf_EXCEPTION (AnalogControllerConfigurationEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig AnalogControllerConfigurationEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn AnalogControllerConfigurationEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_analogControllerConfigurationEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onAnalogControllerConfigurationEvent_1__hO__xAnalogControllerConfigurationEvent (deref l_analogControllerConfigurationEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

