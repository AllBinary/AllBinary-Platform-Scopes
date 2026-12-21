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
# jclass WaypointSelectedLogHelper extends WaypointLogHelper
# jfield WaypointSelectedLogHelper logUtil commonSeps stringUtil
global WaypointSelectedLogHelper__sinit = 0:i64
global WaypointSelectedLogHelper__sv_instanceC = 0:i64
# jsig WaypointSelectedLogHelper__sget_instanceC -> i64
fn WaypointSelectedLogHelper__sget_instanceC ()
    returning i64
    (WaypointSelectedLogHelper__clinit)
    return (deref WaypointSelectedLogHelper__sv_instanceC)
# jsig WaypointSelectedLogHelper__sset_instanceC i64 -> i64
fn WaypointSelectedLogHelper__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (WaypointSelectedLogHelper__clinit)
    WaypointSelectedLogHelper__sv_instanceC = v
    return v
# jsig WaypointSelectedLogHelper__clinit -> i64
fn WaypointSelectedLogHelper__clinit ()
    returning i64
    if ((deref WaypointSelectedLogHelper__sinit) != 0:i64)
        return 0:i64
    WaypointSelectedLogHelper__sinit = 1:i64
    (WaypointLogHelper__clinit)
    WaypointSelectedLogHelper__sv_instanceC = (WaypointSelectedLogHelper__new_0)
    return 0:i64
# jsig WaypointSelectedLogHelper__initFields i64 -> i64
fn WaypointSelectedLogHelper__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointSelectedLogHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointSelectedLogHelper__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointSelectedLogHelper__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__init_0 i64 -> i64
fn WaypointSelectedLogHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (WaypointLogHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointSelectedLogHelper__initFields this)
# jsig WaypointSelectedLogHelper__new_0 -> i64
fn WaypointSelectedLogHelper__new_0 ()
    returning i64
    (WaypointSelectedLogHelper__clinit)
    local this : i64 = (jnew (deref jcid_WaypointSelectedLogHelper) (deref jsize_WaypointSelectedLogHelper))
    (WaypointSelectedLogHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointSelectedLogHelper__s_getInstance_0 -> i64
fn WaypointSelectedLogHelper__s_getInstance_0 ()
    returning i64
    (WaypointSelectedLogHelper__clinit)
    return (WaypointSelectedLogHelper__sget_instanceC)
# jsig WaypointSelectedLogHelper__m_onWaypointEvent_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_onWaypointEvent_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " onWaypointEvent: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_advancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getParentLayer_0 (deref l_advancedRTSGameLayer)) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " With Parent: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getParentLayer_0 (deref l_advancedRTSGameLayer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "onWaypointEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_addWaypointFromBuilding_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_addWaypointFromBuilding_2__pOO__xPathFindingLayerInterface_PathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Adding Waypoint: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_advancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getParentLayer_0 (deref l_advancedRTSGameLayer)) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " With Parent: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jm_getParentLayer_0 (deref l_advancedRTSGameLayer))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: onWaypointEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_addWaypointFromBuildingList_3__pOOO__xPathFindingLayerInterface_PathFindingLayerInterface_BasicArrayList i64 i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_addWaypointFromBuildingList_3__pOOO__xPathFindingLayerInterface_PathFindingLayerInterface_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_advancedRTSGameLayer p_list)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    let p_list = (jI p_list)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    local l_list : i64 = p_list
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Waypoints: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xBasicArrayList (WaypointSelectedLogHelper__uget_stringUtil this) (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: onWaypointEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_insertWaypoint_4__pOIOS__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String i64 i64 i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_insertWaypoint_4__pOIOS__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String (this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName)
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
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (WaypointSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_waypointName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Insert: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " for Waypoint: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: insertWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_insertWaypointList_5__pOIOSO__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String_BasicArrayList i64 i64 i64 i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_insertWaypointList_5__pOIOSO__xPathFindingLayerInterface_int_CollidableDestroyableDamageableLayer_String_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_index p_rtsLayer p_waypointName p_list)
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
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (WaypointSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_waypointName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Insert: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Waypoints: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xBasicArrayList (WaypointSelectedLogHelper__uget_stringUtil this) (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: insertWaypoint"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_setRandomGeographicMapCellHistoryList_2__pOO__xPathFindingLayerInterface_BasicArrayList i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_setRandomGeographicMapCellHistoryList_2__pOO__xPathFindingLayerInterface_BasicArrayList (this p_associatedAdvancedRTSGameLayer p_pathsList)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_pathsList = (jI p_pathsList)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_pathsList : i64 = p_pathsList
    local l_size : i64 = (jm_size_0 (deref l_pathsList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (WaypointSelectedLogHelper__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " -> "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO__xBasicArrayList (WaypointSelectedLogHelper__uget_stringUtil this) (deref l_pathsList)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "selected: setRandomGeographicMapCellHistory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_moveAwayFromBuilding_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointSelectedLogHelper__m_moveAwayFromBuilding_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " Trying to move away from building"))) this (jr_str "selected: moveAwayFromBuilding"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_needToMove_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_needToMove_2__pOO__xPathFindingLayerInterface_WaypointBehaviorBase (this p_associatedAdvancedRTSGameLayer p_unitWaypointBehavior)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_unitWaypointBehavior = (jI p_unitWaypointBehavior)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_unitWaypointBehavior : i64 = p_unitWaypointBehavior
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jm_getMovementLogicAsString_0 (deref l_unitWaypointBehavior)))) this (jr_str "needToMove"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_setRandomGeographicMapCellHistory_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointSelectedLogHelper__m_setRandomGeographicMapCellHistory_1__pO__xPathFindingLayerInterface (this p_associatedAdvancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " pathsList is null"))) this (jr_str "setRandomGeographicMapCellHistory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointSelectedLogHelper__m_setCurrentPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_setCurrentPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition (this p_associatedAdvancedRTSGameLayer p_existingCurrentPathGeographicMapCellPosition p_currentPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_existingCurrentPathGeographicMapCellPosition = (jI p_existingCurrentPathGeographicMapCellPosition)
    let p_currentPathGeographicMapCellPosition = (jI p_currentPathGeographicMapCellPosition)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_existingCurrentPathGeographicMapCellPosition : i64 = p_existingCurrentPathGeographicMapCellPosition
    local l_currentPathGeographicMapCellPosition : i64 = p_currentPathGeographicMapCellPosition
    if (jt (jb ((deref l_existingCurrentPathGeographicMapCellPosition) == 0:i64)))
        (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " currentPathGeographicMapCellPosition: ")) (jm_toString_1__hO__xGeographicMapCellPosition (WaypointSelectedLogHelper__uget_stringUtil this) (deref l_currentPathGeographicMapCellPosition)))) this (jr_str "setCurrentPathGeographicMapCellPosition"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig WaypointSelectedLogHelper__m_setNextUnvisitedPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn WaypointSelectedLogHelper__m_setNextUnvisitedPathGeographicMapCellPosition_3__pOOO__xPathFindingLayerInterface_GeographicMapCellPosition_GeographicMapCellPosition (this p_associatedAdvancedRTSGameLayer p_existingNextUnvisitedPathGeographicMapCellPosition p_nextUnvisitedPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_existingNextUnvisitedPathGeographicMapCellPosition = (jI p_existingNextUnvisitedPathGeographicMapCellPosition)
    let p_nextUnvisitedPathGeographicMapCellPosition = (jI p_nextUnvisitedPathGeographicMapCellPosition)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_existingNextUnvisitedPathGeographicMapCellPosition : i64 = p_existingNextUnvisitedPathGeographicMapCellPosition
    local l_nextUnvisitedPathGeographicMapCellPosition : i64 = p_nextUnvisitedPathGeographicMapCellPosition
    if (jt (jb ((deref l_existingNextUnvisitedPathGeographicMapCellPosition) != (deref l_nextUnvisitedPathGeographicMapCellPosition))))
        (jm_putF_3__hSOS (WaypointSelectedLogHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_getName_0 (deref l_associatedAdvancedRTSGameLayer))) (jr_str " nextUnvisitedPathGeographicMapCellPosition: ")) (jm_toString_1__hO__xGeographicMapCellPosition (WaypointSelectedLogHelper__uget_stringUtil this) (deref l_nextUnvisitedPathGeographicMapCellPosition)))) this (jr_str "setNextUnvisitedPathGeographicMapCellPosition"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

