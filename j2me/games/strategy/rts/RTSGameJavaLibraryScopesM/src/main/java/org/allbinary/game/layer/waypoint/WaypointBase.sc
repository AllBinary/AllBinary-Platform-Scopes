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
# jclass WaypointBase extends Object implements EventListenerInterface
# jfield WaypointBase connectedWaypointList sound allBinaryGameLayerManagerP
global WaypointBase__sinit = 0:i64
global WaypointBase__sv_NULL_WAYPOINT_BASE = 0:i64
# jsig WaypointBase__sget_NULL_WAYPOINT_BASE -> i64
fn WaypointBase__sget_NULL_WAYPOINT_BASE ()
    returning i64
    (WaypointBase__clinit)
    return (deref WaypointBase__sv_NULL_WAYPOINT_BASE)
# jsig WaypointBase__sset_NULL_WAYPOINT_BASE i64 -> i64
fn WaypointBase__sset_NULL_WAYPOINT_BASE (v)
    returning i64
    let v = (jI v)
    (WaypointBase__clinit)
    WaypointBase__sv_NULL_WAYPOINT_BASE = v
    return v
# jsig WaypointBase__clinit -> i64
fn WaypointBase__clinit ()
    returning i64
    if ((deref WaypointBase__sinit) != 0:i64)
        return 0:i64
    WaypointBase__sinit = 1:i64
    (Object__clinit)
    WaypointBase__sv_NULL_WAYPOINT_BASE = (WaypointBase__new_1 (NoSound__s_getInstance_0))
    return 0:i64
# jsig WaypointBase__initFields i64 -> i64
fn WaypointBase__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointBase__uset_connectedWaypointList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointBase__uset_allBinaryGameLayerManagerP this (AllBinaryGameLayerManager__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBase__init_1 i64 i64 -> i64
fn WaypointBase__init_1 (this p_sound)
    returning i64
    let this = (jI this)
    let p_sound = (jI p_sound)
    local l_sound : i64 = p_sound
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointBase__initFields this)
    (WaypointBase__uset_sound this (deref l_sound))
    return 0:i64
# jsig WaypointBase__new_1 i64 -> i64
fn WaypointBase__new_1 (p_sound)
    returning i64
    let p_sound = (jI p_sound)
    (WaypointBase__clinit)
    local this : i64 = (jnew (deref jcid_WaypointBase) (deref jsize_WaypointBase))
    (WaypointBase__init_1 (deref this) p_sound)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointBase__m_getSound_0 i64 -> i64
fn WaypointBase__m_getSound_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointBase__uget_sound this)
# jsig WaypointBase__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn WaypointBase__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (WaypointBase__uset_allBinaryGameLayerManagerP this (deref l_allBinaryGameLayerManager))
    return 0:i64
# jsig WaypointBase__m_getConnectedWaypointList_0 i64 -> i64
fn WaypointBase__m_getConnectedWaypointList_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointBase__uget_connectedWaypointList this)
# jsig WaypointBase__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn WaypointBase__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBase__m_getPathFindingInfo_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn WaypointBase__m_getPathFindingInfo_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBase__m_getPathsList_3__pOOO__xGeographicMapCellPosition_PathFindingInfo_MultipassState i64 i64 i64 i64 -> i64
fn WaypointBase__m_getPathsList_3__pOOO__xGeographicMapCellPosition_PathFindingInfo_MultipassState (this p_geographicMapCellPosition p_pathFindingInfo p_multipassState)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_multipassState = (jI p_multipassState)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_multipassState : i64 = p_multipassState
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBase__m_getPathsListRunnable_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn WaypointBase__m_getPathsListRunnable_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBase__m_getPathsListFromCacheOnly_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn WaypointBase__m_getPathsListFromCacheOnly_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointBase__m_visit_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointBase__m_visit_1__pO__xPathFindingLayerInterface (this p_unitLayer)
    returning i64
    let this = (jI this)
    let p_unitLayer = (jI p_unitLayer)
    local l_unitLayer : i64 = p_unitLayer
    return 0:i64
# jsig WaypointBase__m_reset_0 i64 -> i64
fn WaypointBase__m_reset_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointBase__m_getType_0 i64 -> i64
fn WaypointBase__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

