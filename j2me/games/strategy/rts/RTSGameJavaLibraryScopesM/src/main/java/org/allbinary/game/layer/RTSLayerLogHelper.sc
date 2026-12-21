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
# jpackage org.allbinary.game.layer
# jclass RTSLayerLogHelper extends Object
global RTSLayerLogHelper__sinit = 0:i64
global RTSLayerLogHelper__sv_instance = 0:i64
# jsig RTSLayerLogHelper__sget_instance -> i64
fn RTSLayerLogHelper__sget_instance ()
    returning i64
    (RTSLayerLogHelper__clinit)
    return (deref RTSLayerLogHelper__sv_instance)
# jsig RTSLayerLogHelper__sset_instance i64 -> i64
fn RTSLayerLogHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (RTSLayerLogHelper__clinit)
    RTSLayerLogHelper__sv_instance = v
    return v
# jsig RTSLayerLogHelper__clinit -> i64
fn RTSLayerLogHelper__clinit ()
    returning i64
    if ((deref RTSLayerLogHelper__sinit) != 0:i64)
        return 0:i64
    RTSLayerLogHelper__sinit = 1:i64
    (Object__clinit)
    RTSLayerLogHelper__sv_instance = (RTSLayerLogHelper__new_0)
    return 0:i64
# jsig RTSLayerLogHelper__initFields i64 -> i64
fn RTSLayerLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSLayerLogHelper__init_0 i64 -> i64
fn RTSLayerLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RTSLayerLogHelper__initFields this)
# jsig RTSLayerLogHelper__new_0 -> i64
fn RTSLayerLogHelper__new_0 ()
    returning i64
    (RTSLayerLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerLogHelper) (deref jsize_RTSLayerLogHelper))
    (RTSLayerLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerLogHelper__s_getInstance_0 -> i64
fn RTSLayerLogHelper__s_getInstance_0 ()
    returning i64
    (RTSLayerLogHelper__clinit)
    return (RTSLayerLogHelper__sget_instance)
# jsig RTSLayerLogHelper__m_setClosestGeographicMapCellHistory_2__pOO__xPathFindingLayerInterface_BasicArrayList i64 i64 i64 -> i64
fn RTSLayerLogHelper__m_setClosestGeographicMapCellHistory_2__pOO__xPathFindingLayerInterface_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_pathsList)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_pathsList = (jI p_pathsList)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_pathsList : i64 = p_pathsList
    return 0:i64
# jsig RTSLayerLogHelper__m_trackTo_5__pOOIIS__xPathFindingLayerInterface_GeographicMapCellPosition_int_int_String i64 i64 i64 i64 i64 i64 -> i64
fn RTSLayerLogHelper__m_trackTo_5__pOOIIS__xPathFindingLayerInterface_GeographicMapCellPosition_int_int_String (this p_associatedAdvancedRTSGameLayer p_nextUnvisitedPathGeographicMapCellPosition p_dx p_dy p_reason)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_nextUnvisitedPathGeographicMapCellPosition = (jI p_nextUnvisitedPathGeographicMapCellPosition)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_reason = (jI p_reason)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = p_nextUnvisitedPathGeographicMapCellPosition
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_reason : i64 = p_reason
    return 0:i64
# jsig RTSLayerLogHelper__m_turnTo_8__pOIIOIOZI__xPathFindingLayerInterface_int_int_AngleInfo_int_NamedAngle_boolean_int i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RTSLayerLogHelper__m_turnTo_8__pOIIOIOZI__xPathFindingLayerInterface_int_int_AngleInfo_int_NamedAngle_boolean_int (this p_associatedAdvancedRTSGameLayer p_dx p_dy p_angleInfo p_angle p_movementAngle p_evading p_targetAngle)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleInfo = (jI p_angleInfo)
    let p_angle = (jI p_angle)
    let p_movementAngle = (jI p_movementAngle)
    let p_evading = (jI p_evading)
    let p_targetAngle = (jI p_targetAngle)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleInfo : i64 = p_angleInfo
    local l_angle : i64 = p_angle
    local l_movementAngle : i64 = p_movementAngle
    local l_evading : i64 = p_evading
    local l_targetAngle : i64 = p_targetAngle
    return 0:i64
# jsig RTSLayerLogHelper__m_doneMoving_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_doneMoving_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_closeEnough_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_closeEnough_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_movingLeft_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_movingLeft_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_movingRight_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_movingRight_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_movingUp_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_movingUp_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_movingDown_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_movingDown_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_currentMoveEnded_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_currentMoveEnded_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_evade_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_evade_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_rotateLeft_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_rotateLeft_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_rotateRight_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_rotateRight_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_handle_2__pOO__xPathFindingLayerInterface_NamedAngle i64 i64 i64 -> i64
fn RTSLayerLogHelper__m_handle_2__pOO__xPathFindingLayerInterface_NamedAngle (this p_associatedAdvancedRTSGameLayer p_movementAngle)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_movementAngle = (jI p_movementAngle)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_movementAngle : i64 = p_movementAngle
    return 0:i64
# jsig RTSLayerLogHelper__m_noRotation_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerLogHelper__m_noRotation_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    return 0:i64
# jsig RTSLayerLogHelper__m_notOnPath_4__pOOOO__xPathFindingLayerInterface_GeographicMapCellHistory_GeographicMapCellPosition_BasicArrayList i64 i64 i64 i64 i64 -> i64
fn RTSLayerLogHelper__m_notOnPath_4__pOOOO__xPathFindingLayerInterface_GeographicMapCellHistory_GeographicMapCellPosition_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_geographicMapCellHistory p_currentGeographicMapCellPosition p_pathList)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_geographicMapCellHistory = (jI p_geographicMapCellHistory)
    let p_currentGeographicMapCellPosition = (jI p_currentGeographicMapCellPosition)
    let p_pathList = (jI p_pathList)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_geographicMapCellHistory : i64 = p_geographicMapCellHistory
    local l_currentGeographicMapCellPosition : i64 = p_currentGeographicMapCellPosition
    local l_pathList : i64 = p_pathList
    return 0:i64

