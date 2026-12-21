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
# jpackage org.allbinary.media.graphics.geography.map.event
# jclass GeographicMapCellPositionEventHandler extends BasicEventHandler
# jfield GeographicMapCellPositionEventHandler list
global GeographicMapCellPositionEventHandler__sinit = 0:i64
global GeographicMapCellPositionEventHandler__sv_instance = 0:i64
# jsig GeographicMapCellPositionEventHandler__sget_instance -> i64
fn GeographicMapCellPositionEventHandler__sget_instance ()
    returning i64
    (GeographicMapCellPositionEventHandler__clinit)
    return (deref GeographicMapCellPositionEventHandler__sv_instance)
# jsig GeographicMapCellPositionEventHandler__sset_instance i64 -> i64
fn GeographicMapCellPositionEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellPositionEventHandler__clinit)
    GeographicMapCellPositionEventHandler__sv_instance = v
    return v
# jsig GeographicMapCellPositionEventHandler__clinit -> i64
fn GeographicMapCellPositionEventHandler__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionEventHandler__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    GeographicMapCellPositionEventHandler__sv_instance = (GeographicMapCellPositionEventHandler__new_0)
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__initFields i64 -> i64
fn GeographicMapCellPositionEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPositionEventHandler__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__s_getInstance_0 -> i64
fn GeographicMapCellPositionEventHandler__s_getInstance_0 ()
    returning i64
    (GeographicMapCellPositionEventHandler__clinit)
    return (GeographicMapCellPositionEventHandler__sget_instance)
# jsig GeographicMapCellPositionEventHandler__init_0 i64 -> i64
fn GeographicMapCellPositionEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionEventHandler__initFields this)
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__new_0 -> i64
fn GeographicMapCellPositionEventHandler__new_0 ()
    returning i64
    (GeographicMapCellPositionEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionEventHandler) (deref jsize_GeographicMapCellPositionEventHandler))
    (GeographicMapCellPositionEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionEventHandler__m_addListener_1__pO__xMiniMapLayer i64 i64 -> i64
fn GeographicMapCellPositionEventHandler__m_addListener_1__pO__xMiniMapLayer (this p_miniMapLayer)
    returning i64
    let this = (jI this)
    let p_miniMapLayer = (jI p_miniMapLayer)
    local l_miniMapLayer : i64 = p_miniMapLayer
    if (jt (jnot (jm_contains_1__hO__xMiniMapLayer (GeographicMapCellPositionEventHandler__uget_list this) (deref l_miniMapLayer))))
        (jm_add_1__hO__xMiniMapLayer (GeographicMapCellPositionEventHandler__uget_list this) (deref l_miniMapLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__m_removeAllListeners_0 i64 -> i64
fn GeographicMapCellPositionEventHandler__m_removeAllListeners_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (GeographicMapCellPositionEventHandler__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeAllListeners_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__m_removeListener_1__pO__xEventListenerInterface i64 i64 -> i64
fn GeographicMapCellPositionEventHandler__m_removeListener_1__pO__xEventListenerInterface (this p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    (jm_remove_1__hO__xEventListenerInterface (GeographicMapCellPositionEventHandler__uget_list this) (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEventHandler__m_removeListener_1__hO__xEventListenerInterface this (deref l_eventListenerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GeographicMapCellPositionEventHandler__m_fireEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_index : i64 = (jm_size_0 (GeographicMapCellPositionEventHandler__uget_list this))
    local jfirst_N70533 : bool = true
    loop ()
        jfirst_N70533 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_miniMapLayer : i64 = (jm_get_1__hI (GeographicMapCellPositionEventHandler__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent (deref l_miniMapLayer) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (GeographicMapCellPositionEventHandler__uget_logUtil this) (jgetf_EXCEPTION (GeographicMapCellPositionEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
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
# jsig GeographicMapCellPositionEventHandler__m_fireRemoveEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GeographicMapCellPositionEventHandler__m_fireRemoveEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_list : i64 = (GeographicMapCellPositionEventHandler__uget_eventListenerInterfaceList this)
    local l_index : i64 = (jm_size_0 (GeographicMapCellPositionEventHandler__uget_list this))
    local jfirst_N70972 : bool = true
    loop ()
        jfirst_N70972 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        loop ()
            local l_miniMapLayer : i64 = (jm_get_1__hI (GeographicMapCellPositionEventHandler__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_onRemoveGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent (deref l_miniMapLayer) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (GeographicMapCellPositionEventHandler__uget_logUtil this) (jgetf_EXCEPTION (GeographicMapCellPositionEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_eventListenerInterface : i64 = 0:i64
    local l_geographicMapCellPositionEventListenerInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71380 : bool = true
    loop ()
        if (not (deref jfirst_N71380))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71380 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        loop ()
            l_eventListenerInterface = (jm_get_1__hI (deref l_list) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_geographicMapCellPositionEventListenerInterface = (deref l_eventListenerInterface)
            (jm_onRemoveGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent (deref l_geographicMapCellPositionEventListenerInterface) (deref l_eventObject))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (GeographicMapCellPositionEventHandler__uget_logUtil this) (jgetf_EXCEPTION (GeographicMapCellPositionEventHandler__uget_commonStrings this)) this (jgetf_FIRE_EVENT (EventStrings__s_getInstance_0)) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn GeographicMapCellPositionEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_geographicMapCellPositionEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onGeographicMapCellPositionEvent_1__hO__xGeographicMapCellPositionEvent (deref l_geographicMapCellPositionEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

