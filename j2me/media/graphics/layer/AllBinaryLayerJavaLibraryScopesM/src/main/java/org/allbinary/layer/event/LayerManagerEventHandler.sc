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
# jpackage org.allbinary.layer.event
# jclass LayerManagerEventHandler extends BasicEventHandler
# jfield LayerManagerEventHandler list CREATE DELETE
global LayerManagerEventHandler__sinit = 0:i64
global LayerManagerEventHandler__sv_instance = 0:i64
# jsig LayerManagerEventHandler__sget_instance -> i64
fn LayerManagerEventHandler__sget_instance ()
    returning i64
    (LayerManagerEventHandler__clinit)
    return (deref LayerManagerEventHandler__sv_instance)
# jsig LayerManagerEventHandler__sset_instance i64 -> i64
fn LayerManagerEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerManagerEventHandler__clinit)
    LayerManagerEventHandler__sv_instance = v
    return v
# jsig LayerManagerEventHandler__clinit -> i64
fn LayerManagerEventHandler__clinit ()
    returning i64
    if ((deref LayerManagerEventHandler__sinit) != 0:i64)
        return 0:i64
    LayerManagerEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    LayerManagerEventHandler__sv_instance = (LayerManagerEventHandler__new_0)
    return 0:i64
# jsig LayerManagerEventHandler__initFields i64 -> i64
fn LayerManagerEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (LayerManagerEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerEventHandler__uset_CREATE this (jr_str "Create"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerEventHandler__uset_DELETE this (jr_str "Delete"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerEventHandler__s_getInstance_0 -> i64
fn LayerManagerEventHandler__s_getInstance_0 ()
    returning i64
    (LayerManagerEventHandler__clinit)
    return (LayerManagerEventHandler__sget_instance)
# jsig LayerManagerEventHandler__init_0 i64 -> i64
fn LayerManagerEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManagerEventHandler__initFields this)
    return 0:i64
# jsig LayerManagerEventHandler__new_0 -> i64
fn LayerManagerEventHandler__new_0 ()
    returning i64
    (LayerManagerEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_LayerManagerEventHandler) (deref jsize_LayerManagerEventHandler))
    (LayerManagerEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManagerEventHandler__m_addListener_1__pO__xLayerManagerEventListener i64 i64 -> i64
fn LayerManagerEventHandler__m_addListener_1__pO__xLayerManagerEventListener (this p_layerManagerEventListener)
    returning i64
    let this = (jI this)
    let p_layerManagerEventListener = (jI p_layerManagerEventListener)
    local l_layerManagerEventListener : i64 = p_layerManagerEventListener
    if (jt (jnot (jm_contains_1__hO__xLayerManagerEventListener (LayerManagerEventHandler__uget_list this) (deref l_layerManagerEventListener))))
        (jm_add_1__hO__xLayerManagerEventListener (LayerManagerEventHandler__uget_list this) (deref l_layerManagerEventListener))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LayerManagerEventHandler__m_removeAllListeners_0 i64 -> i64
fn LayerManagerEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (LayerManagerEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn LayerManagerEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (LayerManagerEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn LayerManagerEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (LayerManagerEventHandler__uget_list this))
    local jfirst_N68384 : bool = true
    loop ()
        jfirst_N68384 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_layerManagerEventListener : i64 = (jr_aget (jgetf_objectArray (LayerManagerEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onCreateLayerManagerEvent_1__hO__xLayerManagerEvent (deref l_layerManagerEventListener) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (LayerManagerEventHandler__uget_logUtil this) (jgetf_EXCEPTION (LayerManagerEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig LayerManagerEventHandler__m_fireDeleteEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn LayerManagerEventHandler__m_fireDeleteEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (LayerManagerEventHandler__uget_list this))
    local jfirst_N68876 : bool = true
    loop ()
        jfirst_N68876 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_layerManagerEventListener : i64 = (jr_aget (jgetf_objectArray (LayerManagerEventHandler__uget_list this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onDeleteLayerManagerEvent_1__hO__xLayerManagerEvent (deref l_layerManagerEventListener) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (LayerManagerEventHandler__uget_logUtil this) (jgetf_EXCEPTION (LayerManagerEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_eventListenerInterfaceList : i64 = (LayerManagerEventHandler__uget_eventListenerInterfaceList this)
    local l_eventListenerInterface : i64 = 0:i64
    local l_layerManagerEventListenerInterface : i64 = 0:i64
    local l_listenerIndex : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_listenerIndex) < (jm_size_0 (deref l_eventListenerInterfaceList)))))
            loop ()
                l_eventListenerInterface = (jr_aget (jgetf_objectArray (deref l_eventListenerInterfaceList)) (deref l_listenerIndex))
                if ((deref jexc) != 0:i64)
                    break;
                l_layerManagerEventListenerInterface = (deref l_eventListenerInterface)
                (jm_onDeleteLayerManagerEvent_1__hO__xLayerManagerEvent (deref l_layerManagerEventListenerInterface) (deref l_eventObject))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hSOSU (LayerManagerEventHandler__uget_logUtil this) (jgetf_EXCEPTION (LayerManagerEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if ((deref jexc) != 0:i64)
                break;
            l_listenerIndex = (ji ((deref l_listenerIndex) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerManagerEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn LayerManagerEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_layerManagerEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onCreateLayerManagerEvent_1__hO__xLayerManagerEvent (deref l_layerManagerEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

