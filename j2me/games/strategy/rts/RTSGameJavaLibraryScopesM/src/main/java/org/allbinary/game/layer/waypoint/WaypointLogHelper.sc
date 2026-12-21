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
# jpackage org.allbinary.game.layer.waypoint
# jclass WaypointLogHelper extends Object
global WaypointLogHelper__sinit = 0:i64
global WaypointLogHelper__sv_instance = 0:i64
# jsig WaypointLogHelper__sget_instance -> i64
fn WaypointLogHelper__sget_instance ()
    returning i64
    (WaypointLogHelper__clinit)
    return (deref WaypointLogHelper__sv_instance)
# jsig WaypointLogHelper__sset_instance i64 -> i64
fn WaypointLogHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (WaypointLogHelper__clinit)
    WaypointLogHelper__sv_instance = v
    return v
# jsig WaypointLogHelper__clinit -> i64
fn WaypointLogHelper__clinit ()
    returning i64
    if ((deref WaypointLogHelper__sinit) != 0:i64)
        return 0:i64
    WaypointLogHelper__sinit = 1:i64
    (Object__clinit)
    WaypointLogHelper__sv_instance = (WaypointLogHelper__new_0)
    return 0:i64
# jsig WaypointLogHelper__initFields i64 -> i64
fn WaypointLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointLogHelper__init_0 i64 -> i64
fn WaypointLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointLogHelper__initFields this)
# jsig WaypointLogHelper__new_0 -> i64
fn WaypointLogHelper__new_0 ()
    returning i64
    (WaypointLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_WaypointLogHelper) (deref jsize_WaypointLogHelper))
    (WaypointLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointLogHelper__s_getInstance_0 -> i64
fn WaypointLogHelper__s_getInstance_0 ()
    returning i64
    (WaypointLogHelper__clinit)
    return (WaypointLogHelper__sget_instance)
# jsig WaypointLogHelper__m_onWaypointEvent_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface i64 i64 i64 -> i64
fn WaypointLogHelper__m_onWaypointEvent_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    return 0:i64
# jsig WaypointLogHelper__m_addWaypointFromBuilding_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface i64 i64 i64 -> i64
fn WaypointLogHelper__m_addWaypointFromBuilding_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    return 0:i64
# jsig WaypointLogHelper__m_addWaypointFromBuildingList_3__pOOO__xPathFindingLayerInterface_PathFindingLayerInterface_BasicArrayList i64 i64 i64 i64 -> i64
fn WaypointLogHelper__m_addWaypointFromBuildingList_3__pOOO__xPathFindingLayerInterface_PathFindingLayerInterface_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer p_list)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    let p_list = (jI p_list)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    local l_list : i64 = p_list
    return 0:i64
# jsig WaypointLogHelper__m_insertWaypoint_4__pOIOS__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String i64 i64 i64 i64 i64 -> i64
fn WaypointLogHelper__m_insertWaypoint_4__pOIOS__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String (this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_index = (jI p_index)
    let p_rtsLayer = (jI p_rtsLayer)
    let p_waypointName = (jI p_waypointName)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_index : i64 = p_index
    local l_rtsLayer : i64 = p_rtsLayer
    local l_waypointName : i64 = p_waypointName
    return 0:i64
# jsig WaypointLogHelper__m_insertWaypointList_5__pOIOSO__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String_BasicArrayList i64 i64 i64 i64 i64 i64 -> i64
fn WaypointLogHelper__m_insertWaypointList_5__pOIOSO__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName p_list)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_index = (jI p_index)
    let p_rtsLayer = (jI p_rtsLayer)
    let p_waypointName = (jI p_waypointName)
    let p_list = (jI p_list)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_index : i64 = p_index
    local l_rtsLayer : i64 = p_rtsLayer
    local l_waypointName : i64 = p_waypointName
    local l_list : i64 = p_list
    return 0:i64
# jsig WaypointLogHelper__m_setRandomGeographicMapCellHistoryList_2__pOO__xPathFindingLayerInterface_BasicArrayList i64 i64 i64 -> i64
fn WaypointLogHelper__m_setRandomGeographicMapCellHistoryList_2__pOO__xPathFindingLayerInterface_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_pathsList)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_pathsList = (jI p_pathsList)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_pathsList : i64 = p_pathsList
    return 0:i64
# jsig WaypointLogHelper__m_moveAwayFromBuilding_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointLogHelper__m_moveAwayFromBuilding_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig WaypointLogHelper__m_needToMove_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase i64 i64 i64 -> i64
fn WaypointLogHelper__m_needToMove_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior = (jI p_unitWaypointBehavior)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior : i64 = p_unitWaypointBehavior
    return 0:i64
# jsig WaypointLogHelper__m_setRandomGeographicMapCellHistory_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointLogHelper__m_setRandomGeographicMapCellHistory_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig WaypointLogHelper__m_setCurrentPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn WaypointLogHelper__m_setCurrentPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition (this p_associatedAdvancedRTSGameLayer p_existingCurrentPathGeographicMapCellPosition p_currentPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_existingCurrentPathGeographicMapCellPosition = (jI p_existingCurrentPathGeographicMapCellPosition)
    let p_currentPathGeographicMapCellPosition = (jI p_currentPathGeographicMapCellPosition)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_existingCurrentPathGeographicMapCellPosition : i64 = p_existingCurrentPathGeographicMapCellPosition
    local l_currentPathGeographicMapCellPosition : i64 = p_currentPathGeographicMapCellPosition
    return 0:i64
# jsig WaypointLogHelper__m_setNextUnvisitedPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn WaypointLogHelper__m_setNextUnvisitedPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition (this p_associatedAdvancedRTSGameLayer p_existingNextUnvisitedPathGeographicMapCellPosition p_nextUnvisitedPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_existingNextUnvisitedPathGeographicMapCellPosition = (jI p_existingNextUnvisitedPathGeographicMapCellPosition)
    let p_nextUnvisitedPathGeographicMapCellPosition = (jI p_nextUnvisitedPathGeographicMapCellPosition)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_existingNextUnvisitedPathGeographicMapCellPosition : i64 = p_existingNextUnvisitedPathGeographicMapCellPosition
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = p_nextUnvisitedPathGeographicMapCellPosition
    return 0:i64

