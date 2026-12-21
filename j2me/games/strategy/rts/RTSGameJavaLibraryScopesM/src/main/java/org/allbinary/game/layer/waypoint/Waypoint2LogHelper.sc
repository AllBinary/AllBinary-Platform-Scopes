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
# jclass Waypoint2LogHelper extends Object
global Waypoint2LogHelper__sinit = 0:i64
global Waypoint2LogHelper__sv_instance = 0:i64
# jsig Waypoint2LogHelper__sget_instance -> i64
fn Waypoint2LogHelper__sget_instance ()
    returning i64
    (Waypoint2LogHelper__clinit)
    return (deref Waypoint2LogHelper__sv_instance)
# jsig Waypoint2LogHelper__sset_instance i64 -> i64
fn Waypoint2LogHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (Waypoint2LogHelper__clinit)
    Waypoint2LogHelper__sv_instance = v
    return v
# jsig Waypoint2LogHelper__clinit -> i64
fn Waypoint2LogHelper__clinit ()
    returning i64
    if ((deref Waypoint2LogHelper__sinit) != 0:i64)
        return 0:i64
    Waypoint2LogHelper__sinit = 1:i64
    (Object__clinit)
    Waypoint2LogHelper__sv_instance = (Waypoint2LogHelper__new_0)
    return 0:i64
# jsig Waypoint2LogHelper__initFields i64 -> i64
fn Waypoint2LogHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Waypoint2LogHelper__init_0 i64 -> i64
fn Waypoint2LogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Waypoint2LogHelper__initFields this)
# jsig Waypoint2LogHelper__new_0 -> i64
fn Waypoint2LogHelper__new_0 ()
    returning i64
    (Waypoint2LogHelper__clinit)
    local this : i64 = (jnew (deref jcid_Waypoint2LogHelper) (deref jsize_Waypoint2LogHelper))
    (Waypoint2LogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Waypoint2LogHelper__s_getInstance_0 -> i64
fn Waypoint2LogHelper__s_getInstance_0 ()
    returning i64
    (Waypoint2LogHelper__clinit)
    return (Waypoint2LogHelper__sget_instance)
# jsig Waypoint2LogHelper__m_initRange_3__pOII__xPathFindingLayerInterface_int_int i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_initRange_3__pOII__xPathFindingLayerInterface_int_int (this p_associatedAdvancedRTSGameLayer p_closeRange p_sensorRange)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_closeRange = (jI p_closeRange)
    let p_sensorRange = (jI p_sensorRange)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_closeRange : i64 = p_closeRange
    local l_sensorRange : i64 = p_sensorRange
    return 0:i64
# jsig Waypoint2LogHelper__m_processPossibleTarget_6__pOOOIZZ__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int_boolean_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processPossibleTarget_6__pOOOIZZ__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int_boolean_boolean (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance p_isShorterThanCurrentTargetDistance p_isCurrentTargetDestroyed)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    let p_isShorterThanCurrentTargetDistance = (jI p_isShorterThanCurrentTargetDistance)
    let p_isCurrentTargetDestroyed = (jI p_isCurrentTargetDestroyed)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    local l_isShorterThanCurrentTargetDistance : i64 = p_isShorterThanCurrentTargetDistance
    local l_isCurrentTargetDestroyed : i64 = p_isCurrentTargetDestroyed
    return 0:i64
# jsig Waypoint2LogHelper__m_processSetTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processSetTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    return 0:i64
# jsig Waypoint2LogHelper__m_processPossibleTargetCloser_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processPossibleTargetCloser_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    return 0:i64
# jsig Waypoint2LogHelper__m_setTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_setTarget_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    return 0:i64
# jsig Waypoint2LogHelper__m_setTargetPath_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2LogHelper__m_setTargetPath_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig Waypoint2LogHelper__m_setTargetPathIgnoreNewPath_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_setTargetPathIgnoreNewPath_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    return 0:i64
# jsig Waypoint2LogHelper__m_processWaypoint_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int i64 i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processWaypoint_4__pOOOI__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_int (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_targetLayer p_size)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_targetLayer = (jI p_targetLayer)
    let p_size = (jI p_size)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_targetLayer : i64 = p_targetLayer
    local l_size : i64 = p_size
    return 0:i64
# jsig Waypoint2LogHelper__m_processWaypointTracked_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processWaypointTracked_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    return 0:i64
# jsig Waypoint2LogHelper__m_processWaypointTrackedVisit_2__pOO__xPathFindingLayerInterface_GeographicMapCellPosition i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processWaypointTrackedVisit_2__pOO__xPathFindingLayerInterface_GeographicMapCellPosition (this p_associatedAdvancedRTSGameLayer p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    return 0:i64
# jsig Waypoint2LogHelper__m_processWaypointTrackedWithoutProgress_2__pOS__xPathFindingLayerInterface_String i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processWaypointTrackedWithoutProgress_2__pOS__xPathFindingLayerInterface_String (this p_associatedAdvancedRTSGameLayer p_reason)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_reason = (jI p_reason)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_reason : i64 = p_reason
    return 0:i64
# jsig Waypoint2LogHelper__m_wander_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2LogHelper__m_wander_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig Waypoint2LogHelper__m_targetDestroyed_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2LogHelper__m_targetDestroyed_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig Waypoint2LogHelper__m_processTargeting_3__pOII__xPathFindingLayerInterface_int_int i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processTargeting_3__pOII__xPathFindingLayerInterface_int_int (this p_associatedAdvancedRTSGameLayer p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return 0:i64
# jsig Waypoint2LogHelper__m_processTargetingNonWayPoint_3__pOII__xPathFindingLayerInterface_int_int i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_processTargetingNonWayPoint_3__pOII__xPathFindingLayerInterface_int_int (this p_associatedAdvancedRTSGameLayer p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return 0:i64
# jsig Waypoint2LogHelper__m_removeWaypoint_4__pOOOS__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_String i64 i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_removeWaypoint_4__pOOOS__xPathFindingLayerInterface_WaypointBehaviorBase_PathFindingLayerInterface_String (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_waypointLayer p_reason)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_waypointLayer = (jI p_waypointLayer)
    let p_reason = (jI p_reason)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_waypointLayer : i64 = p_waypointLayer
    local l_reason : i64 = p_reason
    return 0:i64
# jsig Waypoint2LogHelper__m_removeWaypointList_3__pOOO__xPathFindingLayerInterface_WaypointBehaviorBase_BasicArrayList i64 i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_removeWaypointList_3__pOOO__xPathFindingLayerInterface_WaypointBehaviorBase_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior2 p_list)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior2 = (jI p_unitWaypointBehavior2)
    let p_list = (jI p_list)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior2 : i64 = p_unitWaypointBehavior2
    local l_list : i64 = p_list
    return 0:i64
# jsig Waypoint2LogHelper__m_removeWaypointClear_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2LogHelper__m_removeWaypointClear_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig Waypoint2LogHelper__m_clearTarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2LogHelper__m_clearTarget_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig Waypoint2LogHelper__m_addWaypointFromUser_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface i64 i64 i64 -> i64
fn Waypoint2LogHelper__m_addWaypointFromUser_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    return 0:i64
# jsig Waypoint2LogHelper__m_targetMovedSoRetarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn Waypoint2LogHelper__m_targetMovedSoRetarget_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64

