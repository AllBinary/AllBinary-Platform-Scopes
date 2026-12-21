#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullPathFindingLayer extends Object implements PathFindingLayerInterface
global NullPathFindingLayer__sinit = 0:i64
global NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER = 0:i64
# jsig NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER -> i64
fn NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER ()
    returning i64
    (NullPathFindingLayer__clinit)
    return (deref NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER)
# jsig NullPathFindingLayer__sset_NULL_PATH_FINDING_LAYER i64 -> i64
fn NullPathFindingLayer__sset_NULL_PATH_FINDING_LAYER (v)
    returning i64
    let v = (jI v)
    (NullPathFindingLayer__clinit)
    NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER = v
    return v
# jsig NullPathFindingLayer__clinit -> i64
fn NullPathFindingLayer__clinit ()
    returning i64
    if ((deref NullPathFindingLayer__sinit) != 0:i64)
        return 0:i64
    NullPathFindingLayer__sinit = 1:i64
    (Object__clinit)
    NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER = (NullPathFindingLayer__new_0)
    return 0:i64
# jsig NullPathFindingLayer__initFields i64 -> i64
fn NullPathFindingLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPathFindingLayer__init_0 i64 -> i64
fn NullPathFindingLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullPathFindingLayer__initFields this)
# jsig NullPathFindingLayer__new_0 -> i64
fn NullPathFindingLayer__new_0 ()
    returning i64
    (NullPathFindingLayer__clinit)
    local this : i64 = (jnew (deref jcid_NullPathFindingLayer) (deref jsize_NullPathFindingLayer))
    (NullPathFindingLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullPathFindingLayer__m_getName_0 i64 -> i64
fn NullPathFindingLayer__m_getName_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getEndGeographicMapCellPositionList_0 i64 -> i64
fn NullPathFindingLayer__m_getEndGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_shouldHandleStartSameAsEnd_0 i64 -> i64
fn NullPathFindingLayer__m_shouldHandleStartSameAsEnd_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getGeographicMapCellPositionArea_0 i64 -> i64
fn NullPathFindingLayer__m_getGeographicMapCellPositionArea_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getHudPaintable_0 i64 -> i64
fn NullPathFindingLayer__m_getHudPaintable_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_handleCost_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn NullPathFindingLayer__m_handleCost_1__pO__xPathFindingLayerInterface (this p_ownerLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getParentLayer_0 i64 -> i64
fn NullPathFindingLayer__m_getParentLayer_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getRTSLayer2LogHelper_0 i64 -> i64
fn NullPathFindingLayer__m_getRTSLayer2LogHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_setTarget_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn NullPathFindingLayer__m_setTarget_1__pO__xPathFindingLayerInterface (this p_targetGameLayer)
    returning i64
    let this = (jI this)
    let p_targetGameLayer = (jI p_targetGameLayer)
    local l_targetGameLayer : i64 = p_targetGameLayer
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_init_2__pOO__xGeographicMapCellHistory_BasicArrayList i64 i64 i64 -> i64
fn NullPathFindingLayer__m_init_2__pOO__xGeographicMapCellHistory_BasicArrayList (this p_geographicMapCellHistory p_geographicMapCellPositionBasicArrayList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_geographicMapCellPositionBasicArrayList = (jI p_geographicMapCellPositionBasicArrayList)
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_geographicMapCellPositionBasicArrayList : i64 = p_geographicMapCellPositionBasicArrayList
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getMoveOutOfBuildAreaPath_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn NullPathFindingLayer__m_getMoveOutOfBuildAreaPath_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_setClosestGeographicMapCellHistory_1__pO__xBasicArrayList i64 i64 -> i64
fn NullPathFindingLayer__m_setClosestGeographicMapCellHistory_1__pO__xBasicArrayList (this p_pathsList)
    returning i64
    let this = (jI this)
    let p_pathsList = (jI p_pathsList)
    local l_pathsList : i64 = p_pathsList
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_teleportTo_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn NullPathFindingLayer__m_teleportTo_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_setLoad_1__pI i64 i64 -> i64
fn NullPathFindingLayer__m_setLoad_1__pI (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getSurroundingGeographicMapCellPositionList_0 i64 -> i64
fn NullPathFindingLayer__m_getSurroundingGeographicMapCellPositionList_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_isSelected_0 i64 -> i64
fn NullPathFindingLayer__m_isSelected_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_shouldAddWaypointFromBuilding_0 i64 -> i64
fn NullPathFindingLayer__m_shouldAddWaypointFromBuilding_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_isShowMoreCaptionStates_0 i64 -> i64
fn NullPathFindingLayer__m_isShowMoreCaptionStates_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_trackTo_1__pS i64 i64 -> i64
fn NullPathFindingLayer__m_trackTo_1__pS (this p_reason)
    returning i64
    let this = (jI this)
    let p_reason = (jI p_reason)
    local l_reason : i64 = p_reason
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_trackToDXY_2__pII i64 i64 i64 -> i64
fn NullPathFindingLayer__m_trackToDXY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn NullPathFindingLayer__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition (this p_allbinaryLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    local l_cellPosition : i64 = p_cellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getTrackingEvent_0 i64 -> i64
fn NullPathFindingLayer__m_getTrackingEvent_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_allStop_0 i64 -> i64
fn NullPathFindingLayer__m_allStop_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_isWaypointListEmptyOrOnlyTargets_0 i64 -> i64
fn NullPathFindingLayer__m_isWaypointListEmptyOrOnlyTargets_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getCurrentGeographicMapCellPosition_0 i64 -> i64
fn NullPathFindingLayer__m_getCurrentGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getTopLeftGeographicMapCellPosition_0 i64 -> i64
fn NullPathFindingLayer__m_getTopLeftGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getCaptionAnimationHelper_0 i64 -> i64
fn NullPathFindingLayer__m_getCaptionAnimationHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getWaypointBehavior_0 i64 -> i64
fn NullPathFindingLayer__m_getWaypointBehavior_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getWaypointLogHelper_0 i64 -> i64
fn NullPathFindingLayer__m_getWaypointLogHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getWaypoint2LogHelper_0 i64 -> i64
fn NullPathFindingLayer__m_getWaypoint2LogHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getWaypointRunnableLogHelper_0 i64 -> i64
fn NullPathFindingLayer__m_getWaypointRunnableLogHelper_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getGroupInterface_0 i64 -> i64
fn NullPathFindingLayer__m_getGroupInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_isDestroyed_0 i64 -> i64
fn NullPathFindingLayer__m_isDestroyed_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullPathFindingLayer__m_getSourceId_0 i64 -> i64
fn NullPathFindingLayer__m_getSourceId_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

