#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass AdvancedPlayerOwnedRTSLayers extends PlayerOwnedRTSLayers
# jfield AdvancedPlayerOwnedRTSLayers unitsList waypointsList buildingList baseList garrisonList houseList labList factoryList
global AdvancedPlayerOwnedRTSLayers__sinit = 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__clinit -> i64
fn AdvancedPlayerOwnedRTSLayers__clinit ()
    returning i64
    if ((deref AdvancedPlayerOwnedRTSLayers__sinit) != 0:i64)
        return 0:i64
    AdvancedPlayerOwnedRTSLayers__sinit = 1:i64
    (PlayerOwnedRTSLayers__clinit)
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__initFields i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__initFields (this)
    returning i64
    let this = (jI this)
    (AdvancedPlayerOwnedRTSLayers__uset_unitsList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_waypointsList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_buildingList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_baseList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_garrisonList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_houseList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_labList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedPlayerOwnedRTSLayers__uset_factoryList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__init_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__init_0 (this)
    returning i64
    let this = (jI this)
    (PlayerOwnedRTSLayers__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AdvancedPlayerOwnedRTSLayers__initFields this)
# jsig AdvancedPlayerOwnedRTSLayers__new_0 -> i64
fn AdvancedPlayerOwnedRTSLayers__new_0 ()
    returning i64
    (AdvancedPlayerOwnedRTSLayers__clinit)
    local this : i64 = (jnew (deref jcid_AdvancedPlayerOwnedRTSLayers) (deref jsize_AdvancedPlayerOwnedRTSLayers))
    (AdvancedPlayerOwnedRTSLayers__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvancedPlayerOwnedRTSLayers__m_addUnit_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addUnit_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_unitsList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_addWaypoint_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addWaypoint_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_waypointsList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_addBase_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addBase_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_baseList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_buildingList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_addGarrison_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addGarrison_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_garrisonList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_buildingList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_addHouse_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addHouse_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_houseList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_buildingList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_addLab_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addLab_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_labList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_buildingList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_addFactory_1__pO__xRTSLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_addFactory_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_factoryList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_buildingList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xRTSLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_removeUnit_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_removeUnit_1__pO__xAllBinaryGameLayer (this p_gameLayer)
    returning i64
    let this = (jI this)
    let p_gameLayer = (jI p_gameLayer)
    local l_gameLayer : i64 = p_gameLayer
    (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_unitsList this) (deref l_gameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_gameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_removeWaypoint_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_removeWaypoint_1__pO__xAllBinaryGameLayer (this p_gameLayer)
    returning i64
    let this = (jI this)
    let p_gameLayer = (jI p_gameLayer)
    local l_gameLayer : i64 = p_gameLayer
    (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_waypointsList this) (deref l_gameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_gameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_getUnitsList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getUnitsList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_unitsList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getWaypointsList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getWaypointsList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_waypointsList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getBaseList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getBaseList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_baseList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getGarrisonList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getGarrisonList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_garrisonList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getHouseList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getHouseList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_houseList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getLabList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getLabList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_labList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getFactoryList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getFactoryList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_factoryList this)
# jsig AdvancedPlayerOwnedRTSLayers__m_getTotalBuildings_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getTotalBuildings_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ji ((ji ((ji ((jm_size_0 (AdvancedPlayerOwnedRTSLayers__uget_baseList this)) + (jm_size_0 (AdvancedPlayerOwnedRTSLayers__uget_garrisonList this)))) + (jm_size_0 (AdvancedPlayerOwnedRTSLayers__uget_houseList this)))) + (jm_size_0 (AdvancedPlayerOwnedRTSLayers__uget_labList this)))) + (jm_size_0 (AdvancedPlayerOwnedRTSLayers__uget_factoryList this))))
# jsig AdvancedPlayerOwnedRTSLayers__m_removeBuilding_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_removeBuilding_1__pO__xAllBinaryGameLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jm_add_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_buildingList this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_remove_1__hO__xAllBinaryGameLayer (jm_getBaseList_0 this) (deref l_layerInterface)))
        (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_remove_1__hO__xAllBinaryGameLayer (jm_getFactoryList_0 this) (deref l_layerInterface)))
            (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_remove_1__hO__xAllBinaryGameLayer (jm_getGarrisonList_0 this) (deref l_layerInterface)))
                (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_layerInterface))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (jm_remove_1__hO__xAllBinaryGameLayer (jm_getLabList_0 this) (deref l_layerInterface)))
                    (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_layerInterface))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    if (jt (jm_remove_1__hO__xAllBinaryGameLayer (jm_getHouseList_0 this) (deref l_layerInterface)))
                        (jm_remove_1__hO__xAllBinaryGameLayer (AdvancedPlayerOwnedRTSLayers__uget_rtsLayerList this) (deref l_layerInterface))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig AdvancedPlayerOwnedRTSLayers__m_toString_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PlayerOwnedRTSLayers__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Bases: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getBaseList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Factory: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getFactoryList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Garrison: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getGarrisonList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Labs: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getLabList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Houses: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getHouseList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Waypoints: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getWaypointsList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Units: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (jm_getUnitsList_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AdvancedPlayerOwnedRTSLayers__m_getBuildingList_0 i64 -> i64
fn AdvancedPlayerOwnedRTSLayers__m_getBuildingList_0 (this)
    returning i64
    let this = (jI this)
    return (AdvancedPlayerOwnedRTSLayers__uget_buildingList this)

