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
# jclass DownGameKeyEventHandlerBase extends BasicEventHandler
# jfield DownGameKeyEventHandlerBase list
global DownGameKeyEventHandlerBase__sinit = 0:i64
global DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS = 0:i64
# jsig DownGameKeyEventHandlerBase__sget_TOTAL_LISTENERS -> i64
fn DownGameKeyEventHandlerBase__sget_TOTAL_LISTENERS ()
    returning i64
    (DownGameKeyEventHandlerBase__clinit)
    return (deref DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS)
# jsig DownGameKeyEventHandlerBase__sset_TOTAL_LISTENERS i64 -> i64
fn DownGameKeyEventHandlerBase__sset_TOTAL_LISTENERS (v)
    returning i64
    let v = (jI v)
    (DownGameKeyEventHandlerBase__clinit)
    DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS = v
    return v
global DownGameKeyEventHandlerBase__sv_LISTENER_LABEL = 0:i64
# jsig DownGameKeyEventHandlerBase__sget_LISTENER_LABEL -> i64
fn DownGameKeyEventHandlerBase__sget_LISTENER_LABEL ()
    returning i64
    (DownGameKeyEventHandlerBase__clinit)
    return (deref DownGameKeyEventHandlerBase__sv_LISTENER_LABEL)
# jsig DownGameKeyEventHandlerBase__sset_LISTENER_LABEL i64 -> i64
fn DownGameKeyEventHandlerBase__sset_LISTENER_LABEL (v)
    returning i64
    let v = (jI v)
    (DownGameKeyEventHandlerBase__clinit)
    DownGameKeyEventHandlerBase__sv_LISTENER_LABEL = v
    return v
# jsig DownGameKeyEventHandlerBase__clinit -> i64
fn DownGameKeyEventHandlerBase__clinit ()
    returning i64
    if ((deref DownGameKeyEventHandlerBase__sinit) != 0:i64)
        return 0:i64
    DownGameKeyEventHandlerBase__sinit = 1:i64
    (BasicEventHandler__clinit)
    DownGameKeyEventHandlerBase__sv_TOTAL_LISTENERS = (jr_str " Total PlayerGameInput Listeners: ")
    DownGameKeyEventHandlerBase__sv_LISTENER_LABEL = (jr_str " PlayerGameInput Listener: ")
    return 0:i64
# jsig DownGameKeyEventHandlerBase__initFields i64 -> i64
fn DownGameKeyEventHandlerBase__initFields (this)
    returning i64
    let this = (jI this)
    (DownGameKeyEventHandlerBase__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandlerBase__init_0 i64 -> i64
fn DownGameKeyEventHandlerBase__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownGameKeyEventHandlerBase__initFields this)
    return 0:i64
# jsig DownGameKeyEventHandlerBase__new_0 -> i64
fn DownGameKeyEventHandlerBase__new_0 ()
    returning i64
    (DownGameKeyEventHandlerBase__clinit)
    local this : i64 = (jnew (deref jcid_DownGameKeyEventHandlerBase) (deref jsize_DownGameKeyEventHandlerBase))
    (DownGameKeyEventHandlerBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownGameKeyEventHandlerBase__m_addListener_1__pO__xPlayerGameInput i64 i64 -> i64
fn DownGameKeyEventHandlerBase__m_addListener_1__pO__xPlayerGameInput (this p_playerGameInput)
    returning i64
    let this = (jI this)
    let p_playerGameInput = (jI p_playerGameInput)
    local l_playerGameInput : i64 = p_playerGameInput
    if (jt (jnot (jm_contains_1__hO__xPlayerGameInput (DownGameKeyEventHandlerBase__uget_list this) (deref l_playerGameInput))))
        (jm_add_1__hO__xPlayerGameInput (DownGameKeyEventHandlerBase__uget_list this) (deref l_playerGameInput))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DownGameKeyEventHandlerBase__m_removeAllListeners_0 i64 -> i64
fn DownGameKeyEventHandlerBase__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (DownGameKeyEventHandlerBase__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandlerBase__m_removeListenerSingleThreaded_1__pO__xEventListenerInterface i64 i64 -> i64
fn DownGameKeyEventHandlerBase__m_removeListenerSingleThreaded_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (DownGameKeyEventHandlerBase__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListenerSingleThreaded_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandlerBase__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn DownGameKeyEventHandlerBase__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (DownGameKeyEventHandlerBase__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandlerBase__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn DownGameKeyEventHandlerBase__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (DownGameKeyEventHandlerBase__uget_list this))
    local jfirst_N68254 : bool = true
    loop ()
        jfirst_N68254 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_playerGameInput : i64 = (jr_aget (jgetf_objectArray (DownGameKeyEventHandlerBase__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onDownGameKeyEvent_1__hO__xGameKeyEvent (deref l_playerGameInput) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (DownGameKeyEventHandlerBase__uget_logUtil this) (jgetf_EXCEPTION (DownGameKeyEventHandlerBase__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig DownGameKeyEventHandlerBase__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn DownGameKeyEventHandlerBase__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_downGameKeyEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onDownGameKeyEvent_1__hO__xGameKeyEvent (deref l_downGameKeyEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownGameKeyEventHandlerBase__m_toString_0 i64 -> i64
fn DownGameKeyEventHandlerBase__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BasicEventHandler__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (DownGameKeyEventHandlerBase__sget_TOTAL_LISTENERS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (DownGameKeyEventHandlerBase__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_eventListenerInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (DownGameKeyEventHandlerBase__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            loop ()
                l_eventListenerInterface = (jm_get_1__hI (DownGameKeyEventHandlerBase__uget_list this) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (DownGameKeyEventHandlerBase__sget_LISTENER_LABEL))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_eventListenerInterface)))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hSOSU (DownGameKeyEventHandlerBase__uget_logUtil this) (jgetf_EXCEPTION (DownGameKeyEventHandlerBase__uget_commonStrings this)) this (jgetf_TOSTRING (DownGameKeyEventHandlerBase__uget_commonStrings this)) (deref l_e))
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

