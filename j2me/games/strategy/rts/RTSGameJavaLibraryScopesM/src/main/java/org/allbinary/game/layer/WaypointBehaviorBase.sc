#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jclass WaypointBehaviorBase extends Object implements TickableInterface
# jfield WaypointBehaviorBase ownedWaypointList waypointOverridesAttacking waypoint steeringVisitorList
global WaypointBehaviorBase__sinit = 0:i64
# jsig WaypointBehaviorBase__clinit -> i64
fn WaypointBehaviorBase__clinit ()
    returning i64
    if ((deref WaypointBehaviorBase__sinit) != 0:i64)
        return 0:i64
    WaypointBehaviorBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WaypointBehaviorBase__initFields i64 -> i64
fn WaypointBehaviorBase__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointBehaviorBase__uset_waypointOverridesAttacking this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointBehaviorBase__uset_waypoint this (WaypointBase__sget_NULL_WAYPOINT_BASE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointBehaviorBase__uset_steeringVisitorList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__init_0 i64 -> i64
fn WaypointBehaviorBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointBehaviorBase__initFields this)
    (WaypointBehaviorBase__uset_ownedWaypointList this (BasicArrayListS__new_1 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__new_0 -> i64
fn WaypointBehaviorBase__new_0 ()
    returning i64
    (WaypointBehaviorBase__clinit)
    local this : i64 = (jnew (deref jcid_WaypointBehaviorBase) (deref jsize_WaypointBehaviorBase))
    (WaypointBehaviorBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointBehaviorBase__m_getName_0 i64 -> i64
fn WaypointBehaviorBase__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig WaypointBehaviorBase__m_isRunning_0 i64 -> i64
fn WaypointBehaviorBase__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointBehaviorBase__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn WaypointBehaviorBase__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    return 0:i64
# jsig WaypointBehaviorBase__m_getOwnedWaypointList_0 i64 -> i64
fn WaypointBehaviorBase__m_getOwnedWaypointList_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointBehaviorBase__uget_ownedWaypointList this)
# jsig WaypointBehaviorBase__m_getWaypoint_0 i64 -> i64
fn WaypointBehaviorBase__m_getWaypoint_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointBehaviorBase__uget_waypoint this)
# jsig WaypointBehaviorBase__m_setWaypoint_1__pO__xWaypointBase i64 i64 -> i64
fn WaypointBehaviorBase__m_setWaypoint_1__pO__xWaypointBase (this p_waypoint)
    returning i64
    let this = (jI this)
    let p_waypoint = (jI p_waypoint)
    local l_waypoint : i64 = p_waypoint
    (WaypointBehaviorBase__uset_waypoint this (deref l_waypoint))
    return 0:i64
# jsig WaypointBehaviorBase__m_getSteeringVisitorList_0 i64 -> i64
fn WaypointBehaviorBase__m_getSteeringVisitorList_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointBehaviorBase__uget_steeringVisitorList this)
# jsig WaypointBehaviorBase__m_getMovementLogicAsString_0 i64 -> i64
fn WaypointBehaviorBase__m_getMovementLogicAsString_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_isWaypointListEmptyOrOnlyTargets_0 i64 -> i64
fn WaypointBehaviorBase__m_isWaypointListEmptyOrOnlyTargets_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_isInSensorRange_2__pOI__xCollidableDestroyableDamageableLayer_int i64 i64 i64 -> i64
fn WaypointBehaviorBase__m_isInSensorRange_2__pOI__xCollidableDestroyableDamageableLayer_int (this p_layerInterface p_targetDistance)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_targetDistance = (jI p_targetDistance)
    local l_layerInterface : i64 = p_layerInterface
    local l_targetDistance : i64 = p_targetDistance
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_getCurrentTargetLayerInterface_0 i64 -> i64
fn WaypointBehaviorBase__m_getCurrentTargetLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_getCurrentTargetingStateString_0 i64 -> i64
fn WaypointBehaviorBase__m_getCurrentTargetingStateString_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_isTrackingWaypoint_0 i64 -> i64
fn WaypointBehaviorBase__m_isTrackingWaypoint_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_getCurrentPathGeographicMapCellPosition_0 i64 -> i64
fn WaypointBehaviorBase__m_getCurrentPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_getCurrentGeographicMapCellHistory_0 i64 -> i64
fn WaypointBehaviorBase__m_getCurrentGeographicMapCellHistory_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_isWaypointOverridesAttacking_0 i64 -> i64
fn WaypointBehaviorBase__m_isWaypointOverridesAttacking_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointBehaviorBase__uget_waypointOverridesAttacking this)
# jsig WaypointBehaviorBase__m_getNextUnvisitedPathGeographicMapCellPosition_0 i64 -> i64
fn WaypointBehaviorBase__m_getNextUnvisitedPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_needToMove_0 i64 -> i64
fn WaypointBehaviorBase__m_needToMove_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_setWaypointPathsList_1__pO__xBasicArrayList i64 i64 -> i64
fn WaypointBehaviorBase__m_setWaypointPathsList_1__pO__xBasicArrayList (this p_waypointPathsList)
    returning i64
    let this = (jI this)
    let p_waypointPathsList = (jI p_waypointPathsList)
    local l_waypointPathsList : i64 = p_waypointPathsList
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_getWaypointPathsList_0 i64 -> i64
fn WaypointBehaviorBase__m_getWaypointPathsList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_setTarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointBehaviorBase__m_setTarget_1__pO__xPathFindingLayerInterface (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_setTargetWithDistance_2__pOI__xPathFindingLayerInterface_int i64 i64 i64 -> i64
fn WaypointBehaviorBase__m_setTargetWithDistance_2__pOI__xPathFindingLayerInterface_int (this p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_clearTarget_0 i64 -> i64
fn WaypointBehaviorBase__m_clearTarget_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBehaviorBase__m_updatePathOnTargetMove_1__pS i64 i64 -> i64
fn WaypointBehaviorBase__m_updatePathOnTargetMove_1__pS (this p_reason)
    returning i64
    let this = (jI this)
    let p_reason = (jI p_reason)
    local l_reason : i64 = p_reason
    return 0:i64

