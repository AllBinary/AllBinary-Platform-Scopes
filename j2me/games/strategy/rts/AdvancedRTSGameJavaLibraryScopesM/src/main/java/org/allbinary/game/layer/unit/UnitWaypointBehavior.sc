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
# jpackage org.allbinary.game.layer.unit
# jclass UnitWaypointBehavior extends WaypointBehaviorBase implements WaypointEventListenerInterface
# jfield UnitWaypointBehavior commonSeps unitWaypointStrings longWeaponRange sensorAction completeTimeDelayHelper currentGeographicMapCellHistoryP lastPathGeographicMapCellPosition currentPathGeographicMapCellPosition FAKE_WAYPOINT_LAYER targetList possibleTargetList associatedAdvancedRTSGameLayer moving movingFromStopped waypointPathsListP currentTargetDistance currentTargetLayerInterfaceP trackingWaypoint repeatedToLong
global UnitWaypointBehavior__sinit = 0:i64
# jsig UnitWaypointBehavior__clinit -> i64
fn UnitWaypointBehavior__clinit ()
    returning i64
    if ((deref UnitWaypointBehavior__sinit) != 0:i64)
        return 0:i64
    UnitWaypointBehavior__sinit = 1:i64
    (WaypointBehaviorBase__clinit)
    return 0:i64
# jsig UnitWaypointBehavior__initFields i64 -> i64
fn UnitWaypointBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (UnitWaypointBehavior__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_unitWaypointStrings this (UnitWaypointStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_longWeaponRange this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_sensorAction this (jgetf_ATTACK (SensorActionFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_lastPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_currentPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_moving this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_movingFromStopped this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_waypointPathsListP this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_currentTargetDistance this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_currentTargetLayerInterfaceP this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_repeatedToLong this (TimeDelayHelper__new_1 22000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior__init_2 i64 i64 i64 -> i64
fn UnitWaypointBehavior__init_2 (this p_associatedAdvancedRTSGameLayer p_fakeWaypoint)
    returning i64
    let this = (jI this)
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_fakeWaypoint = (jI p_fakeWaypoint)
    local l_associatedAdvancedRTSGameLayer : i64 = p_associatedAdvancedRTSGameLayer
    local l_fakeWaypoint : i64 = p_fakeWaypoint
    (WaypointBehaviorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__initFields this)
    (UnitWaypointBehavior__uset_associatedAdvancedRTSGameLayer this (deref l_associatedAdvancedRTSGameLayer))
    (UnitWaypointBehavior__uset_completeTimeDelayHelper this (TimeDelayHelper__new_1 30000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_targetList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_possibleTargetList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setWaypointPathsList_1__hU this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_currentGeographicMapCellHistoryP this (GeographicMapCellHistory__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior__uset_FAKE_WAYPOINT_LAYER this (deref l_fakeWaypoint))
    return 0:i64
# jsig UnitWaypointBehavior__new_2 i64 i64 -> i64
fn UnitWaypointBehavior__new_2 (p_associatedAdvancedRTSGameLayer p_fakeWaypoint)
    returning i64
    let p_associatedAdvancedRTSGameLayer = (jI p_associatedAdvancedRTSGameLayer)
    let p_fakeWaypoint = (jI p_fakeWaypoint)
    (UnitWaypointBehavior__clinit)
    local this : i64 = (jnew (deref jcid_UnitWaypointBehavior) (deref jsize_UnitWaypointBehavior))
    (UnitWaypointBehavior__init_2 (deref this) p_associatedAdvancedRTSGameLayer p_fakeWaypoint)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitWaypointBehavior__m_initRange_1__pI i64 i64 -> i64
fn UnitWaypointBehavior__m_initRange_1__pI (this p_weaponRange)
    returning i64
    let this = (jI this)
    let p_weaponRange = (jI p_weaponRange)
    local l_weaponRange : i64 = p_weaponRange
    (UnitWaypointBehavior__uset_longWeaponRange this (jidiv (deref l_weaponRange) 2:i64))
    return 0:i64
# jsig UnitWaypointBehavior__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn UnitWaypointBehavior__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior__m_onWaypointEvent_1__pO__xRTSLayerEvent i64 i64 -> i64
fn UnitWaypointBehavior__m_onWaypointEvent_1__pO__xRTSLayerEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    local l_advancedRTSGameLayer : i64 = (jm_getRtsLayer_0 (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onWaypointEvent_2__hOO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_advancedRTSGameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isSelected_0 (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)))
        (jm_addWaypointFromUser_1__hO__xAdvancedRTSGameLayer this (deref l_advancedRTSGameLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_shouldAddWaypointFromBuilding_0 (deref l_advancedRTSGameLayer)))
            (jm_addWaypointFromBuilding_1__hO__xAdvancedRTSGameLayer this (deref l_advancedRTSGameLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior__m_addWaypointFromUser_1__pO__xAdvancedRTSGameLayer i64 i64 -> i64
fn UnitWaypointBehavior__m_addWaypointFromUser_1__pO__xAdvancedRTSGameLayer (this p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    return 0:i64
# jsig UnitWaypointBehavior__m_addWaypointFromBuilding_1__pO__xAdvancedRTSGameLayer i64 i64 -> i64
fn UnitWaypointBehavior__m_addWaypointFromBuilding_1__pO__xAdvancedRTSGameLayer (this p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    if (jt (jb ((jt (jb ((deref l_advancedRTSGameLayer) == (jm_getWaypointLayer_0 (PrimaryWaypointHelper__s_getInstance_0))))) or (jt (jb ((jm_getParentLayer_0 (deref l_advancedRTSGameLayer)) == (jm_getParentLayer_0 (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this))))))))
        if (jt (jnot (jm_contains_1__hO__xAdvancedRTSGameLayer (UnitWaypointBehavior__uget_targetList this) (deref l_advancedRTSGameLayer))))
            (jm_addWaypointFromBuilding_2__hOO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_advancedRTSGameLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_isDestroyed_0 (deref l_advancedRTSGameLayer)))
                (jthrow (Exception__new_1 (jr_concat (jr_str "Trying to add a dead: ") (jr_strOf (deref l_advancedRTSGameLayer)))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_add_1__hO__xAdvancedRTSGameLayer (UnitWaypointBehavior__uget_targetList this) (deref l_advancedRTSGameLayer))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_addWaypointFromBuildingList_3__hOOO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_advancedRTSGameLayer) (UnitWaypointBehavior__uget_targetList this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior__m_isWaypointListEmptyOrOnlyTargets_0 i64 -> i64
fn UnitWaypointBehavior__m_isWaypointListEmptyOrOnlyTargets_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UnitWaypointBehavior__m_insertWaypoint_2__pIO__xint_CollidableDestroyableDamageableLayer i64 i64 i64 -> i64
fn UnitWaypointBehavior__m_insertWaypoint_2__pIO__xint_CollidableDestroyableDamageableLayer (this p_index p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_index : i64 = p_index
    local l_rtsLayer : i64 = p_rtsLayer
    if (jt (jm_canInsertWaypoint_2__hIO__xint_CollidableDestroyableDamageableLayer this (deref l_index) (deref l_rtsLayer)))
        (jm_insertWaypoint_4__hOIOS (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_index) (deref l_rtsLayer) (jm_getName_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isDestroyed_0 (deref l_rtsLayer)))
            (jthrow (Exception__new_1 (jr_concat (jr_str "Trying to add a dead: ") (jr_strOf (deref l_rtsLayer)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_addAt_2__hIO__xint_CollidableDestroyableDamageableLayer (UnitWaypointBehavior__uget_targetList this) (deref l_index) (deref l_rtsLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_insertWaypointList_5__hOIOSO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_index) (deref l_rtsLayer) (jm_getName_0 this) (UnitWaypointBehavior__uget_targetList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    return 0:i64
# jsig UnitWaypointBehavior__m_move_0 i64 -> i64
fn UnitWaypointBehavior__m_move_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isMoving_0 this))
        (jm_setMovingFromStopped_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setMovingFromStopped_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setMoving_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior__m_setRandomGeographicMapCellHistory_1__pO__xBasicArrayList i64 i64 -> i64
fn UnitWaypointBehavior__m_setRandomGeographicMapCellHistory_1__pO__xBasicArrayList (this p_pathsList)
    returning i64
    let this = (jI this)
    let p_pathsList = (jI p_pathsList)
    local l_pathsList : i64 = p_pathsList
    local l_size : i64 = (jm_size_0 (deref l_pathsList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRandomGeographicMapCellHistoryList_2__hOO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_pathsList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        local l_geographicMapCellPositionBasicArrayList : i64 = (jm_getRandom_1__hO__xBasicArrayList (BasicArrayListUtil__s_getInstance_0) (deref l_pathsList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setGeographicMapCellHistoryPath_1__hO__xBasicArrayList this (deref l_geographicMapCellPositionBasicArrayList))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior__m_setGeographicMapCellHistoryPath_1__pO__xBasicArrayList i64 i64 -> i64
fn UnitWaypointBehavior__m_setGeographicMapCellHistoryPath_1__pO__xBasicArrayList (this p_geographicMapCellPositionBasicArrayList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionBasicArrayList = (jI p_geographicMapCellPositionBasicArrayList)
    local l_geographicMapCellPositionBasicArrayList : i64 = p_geographicMapCellPositionBasicArrayList
    (UnitWaypointBehavior__uset_lastPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if (jt (jgetf_showMoreCaptionStates (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)))
        (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (jgetf_PATHING (UnitWaypointBehavior__uget_unitWaypointStrings this)) (jgetf_GREEN (BasicColorFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_0 (UnitWaypointBehavior__uget_currentGeographicMapCellHistoryP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hOO (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (UnitWaypointBehavior__uget_currentGeographicMapCellHistoryP this) (deref l_geographicMapCellPositionBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTrackingWaypoint_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setStartTimeTNT_0 (jm_getCompleteTimeDelayHelper_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior__m_canInsertWaypoint_2__pIO__xint_CollidableDestroyableDamageableLayer i64 i64 i64 -> i64
fn UnitWaypointBehavior__m_canInsertWaypoint_2__pIO__xint_CollidableDestroyableDamageableLayer (this p_index p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_index : i64 = p_index
    local l_rtsLayer : i64 = p_rtsLayer
    if (jt (jb ((jm_size_0 (UnitWaypointBehavior__uget_targetList this)) > 4:i64)))
        _;
    else
        if (jt (jm_contains_1__hO__xCollidableDestroyableDamageableLayer (UnitWaypointBehavior__uget_targetList this) (deref l_rtsLayer)))
            _;
        else
            return 1:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior__m_addBuildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn UnitWaypointBehavior__m_addBuildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition (this p_allbinaryLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    local l_cellPosition : i64 = p_cellPosition
    return 0:i64
# jsig UnitWaypointBehavior__m_moveAwayFromBuilding_1__pO__xBuildingLayer i64 i64 -> i64
fn UnitWaypointBehavior__m_moveAwayFromBuilding_1__pO__xBuildingLayer (this p_buildingLayer)
    returning i64
    let this = (jI this)
    let p_buildingLayer = (jI p_buildingLayer)
    local l_buildingLayer : i64 = p_buildingLayer
    local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getOccupyingGeographicMapCellPositionList_0 (jgetf_geographicMapCellPositionAreaBase (deref l_buildingLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hO__xGeographicMapCellPosition (deref l_list) (deref l_geographicMapCellPosition)))
        if (jt (jm_insertWaypoint_2__hIO this 0:i64 (UnitWaypointBehavior__uget_FAKE_WAYPOINT_LAYER this)))
            (jm_moveAwayFromBuilding_1__hO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setCurrentTargetLayerInterface_1__hO__xCollidableDestroyableDamageableLayer this (UnitWaypointBehavior__uget_FAKE_WAYPOINT_LAYER this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_pathsList : i64 = (jm_getMoveOutOfBuildAreaPath_1__hO__xGeographicMapCellPosition (deref l_buildingLayer) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setClosestGeographicMapCellHistory_1__hO__xBasicArrayList (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) (deref l_pathsList))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior__m_needToMove_0 i64 -> i64
fn UnitWaypointBehavior__m_needToMove_0 (this)
    returning i64
    let this = (jI this)
    (jm_needToMove_2__hOO (jgetf_waypointLogHelperP (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jm_isTrackingWaypoint_0 this)) or (jt (jb ((UnitWaypointBehavior__uget_sensorAction this) == (jgetf_EVADE (SensorActionFactory__s_getInstance_0)))))))) or (jt (jb ((jt (jb ((UnitWaypointBehavior__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))) and (jt (jb ((jm_getCurrentTargetDistance_0 this) >= (ji ((UnitWaypointBehavior__uget_longWeaponRange this) + (jm_getHalfHeight_0 (UnitWaypointBehavior__uget_currentTargetLayerInterfaceP this)))))))))))))
        (jm_setStartTimeTNT_0 (UnitWaypointBehavior__uget_repeatedToLong this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    if (jt (jm_isTimeTNT_0 (UnitWaypointBehavior__uget_repeatedToLong this)))
        local l_message : i64 = (jr_concat (jr_str "Repeating too long: ") (jr_strOf (jm_getMovementLogicAsString_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ForcedLogUtil__s_log_2__hSO (deref l_message) (UnitWaypointBehavior__uget_associatedAdvancedRTSGameLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior__m_getMovementLogicAsString_0 i64 -> i64
fn UnitWaypointBehavior__m_getMovementLogicAsString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "isTrackingWaypoint: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isTrackingWaypoint_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " sensorAction: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_name (UnitWaypointBehavior__uget_sensorAction this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " getCurrentTargetLayerInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (UnitWaypointBehavior__uget_currentTargetLayerInterfaceP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((UnitWaypointBehavior__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Target Range: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_getCurrentTargetDistance_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " >= "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (ji ((UnitWaypointBehavior__uget_longWeaponRange this) + (jm_getHalfHeight_0 (UnitWaypointBehavior__uget_currentTargetLayerInterfaceP this)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig UnitWaypointBehavior__m_isMovingFromStopped_0 i64 -> i64
fn UnitWaypointBehavior__m_isMovingFromStopped_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_movingFromStopped this)
# jsig UnitWaypointBehavior__m_setMovingFromStopped_1__pZ i64 i64 -> i64
fn UnitWaypointBehavior__m_setMovingFromStopped_1__pZ (this p_movingFromStopped)
    returning i64
    let this = (jI this)
    let p_movingFromStopped = (jI p_movingFromStopped)
    local l_movingFromStopped : i64 = p_movingFromStopped
    (UnitWaypointBehavior__uset_movingFromStopped this (deref l_movingFromStopped))
    return 0:i64
# jsig UnitWaypointBehavior__m_setWaypointPathsList_1__pO__xBasicArrayList i64 i64 -> i64
fn UnitWaypointBehavior__m_setWaypointPathsList_1__pO__xBasicArrayList (this p_waypointPathsList)
    returning i64
    let this = (jI this)
    let p_waypointPathsList = (jI p_waypointPathsList)
    local l_waypointPathsList : i64 = p_waypointPathsList
    (UnitWaypointBehavior__uset_waypointPathsListP this (deref l_waypointPathsList))
    return 0:i64
# jsig UnitWaypointBehavior__m_getWaypointPathsList_0 i64 -> i64
fn UnitWaypointBehavior__m_getWaypointPathsList_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_waypointPathsListP this)
# jsig UnitWaypointBehavior__m_isMoving_0 i64 -> i64
fn UnitWaypointBehavior__m_isMoving_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_moving this)
# jsig UnitWaypointBehavior__m_setMoving_1__pZ i64 i64 -> i64
fn UnitWaypointBehavior__m_setMoving_1__pZ (this p_moving)
    returning i64
    let this = (jI this)
    let p_moving = (jI p_moving)
    local l_moving : i64 = p_moving
    (UnitWaypointBehavior__uset_moving this (deref l_moving))
    return 0:i64
# jsig UnitWaypointBehavior__m_isTrackingWaypoint_0 i64 -> i64
fn UnitWaypointBehavior__m_isTrackingWaypoint_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_trackingWaypoint this)
# jsig UnitWaypointBehavior__m_getPossibleTargetList_0 i64 -> i64
fn UnitWaypointBehavior__m_getPossibleTargetList_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_possibleTargetList this)
# jsig UnitWaypointBehavior__m_setLastPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn UnitWaypointBehavior__m_setLastPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_lastPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_lastPathGeographicMapCellPosition = (jI p_lastPathGeographicMapCellPosition)
    local l_lastPathGeographicMapCellPosition : i64 = p_lastPathGeographicMapCellPosition
    (UnitWaypointBehavior__uset_lastPathGeographicMapCellPosition this (deref l_lastPathGeographicMapCellPosition))
    return 0:i64
# jsig UnitWaypointBehavior__m_getLastPathGeographicMapCellPosition_0 i64 -> i64
fn UnitWaypointBehavior__m_getLastPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_lastPathGeographicMapCellPosition this)
# jsig UnitWaypointBehavior__m_setCurrentPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn UnitWaypointBehavior__m_setCurrentPathGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_currentPathGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_currentPathGeographicMapCellPosition = (jI p_currentPathGeographicMapCellPosition)
    local l_currentPathGeographicMapCellPosition : i64 = p_currentPathGeographicMapCellPosition
    (UnitWaypointBehavior__uset_currentPathGeographicMapCellPosition this (deref l_currentPathGeographicMapCellPosition))
    return 0:i64
# jsig UnitWaypointBehavior__m_getCurrentPathGeographicMapCellPosition_0 i64 -> i64
fn UnitWaypointBehavior__m_getCurrentPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_currentPathGeographicMapCellPosition this)
# jsig UnitWaypointBehavior__m_setSensorAction_1__pO__xSensorAction i64 i64 -> i64
fn UnitWaypointBehavior__m_setSensorAction_1__pO__xSensorAction (this p_sensorAction)
    returning i64
    let this = (jI this)
    let p_sensorAction = (jI p_sensorAction)
    local l_sensorAction : i64 = p_sensorAction
    (UnitWaypointBehavior__uset_sensorAction this (deref l_sensorAction))
    return 0:i64
# jsig UnitWaypointBehavior__m_getSensorAction_0 i64 -> i64
fn UnitWaypointBehavior__m_getSensorAction_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_sensorAction this)
# jsig UnitWaypointBehavior__m_setCurrentTargetLayerInterface_1__pO__xCollidableDestroyableDamageableLayer i64 i64 -> i64
fn UnitWaypointBehavior__m_setCurrentTargetLayerInterface_1__pO__xCollidableDestroyableDamageableLayer (this p_currentTargetLayerInterface)
    returning i64
    let this = (jI this)
    let p_currentTargetLayerInterface = (jI p_currentTargetLayerInterface)
    local l_currentTargetLayerInterface : i64 = p_currentTargetLayerInterface
    (UnitWaypointBehavior__uset_currentTargetLayerInterfaceP this (deref l_currentTargetLayerInterface))
    return 0:i64
# jsig UnitWaypointBehavior__m_getCurrentTargetLayerInterface_0 i64 -> i64
fn UnitWaypointBehavior__m_getCurrentTargetLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_currentTargetLayerInterfaceP this)
# jsig UnitWaypointBehavior__m_setCurrentTargetDistance_1__pI i64 i64 -> i64
fn UnitWaypointBehavior__m_setCurrentTargetDistance_1__pI (this p_currentTargetDistance)
    returning i64
    let this = (jI this)
    let p_currentTargetDistance = (jI p_currentTargetDistance)
    local l_currentTargetDistance : i64 = p_currentTargetDistance
    (UnitWaypointBehavior__uset_currentTargetDistance this (deref l_currentTargetDistance))
    return 0:i64
# jsig UnitWaypointBehavior__m_getCurrentTargetDistance_0 i64 -> i64
fn UnitWaypointBehavior__m_getCurrentTargetDistance_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_currentTargetDistance this)
# jsig UnitWaypointBehavior__m_getCompleteTimeDelayHelper_0 i64 -> i64
fn UnitWaypointBehavior__m_getCompleteTimeDelayHelper_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_completeTimeDelayHelper this)
# jsig UnitWaypointBehavior__m_getCurrentGeographicMapCellHistory_0 i64 -> i64
fn UnitWaypointBehavior__m_getCurrentGeographicMapCellHistory_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior__uget_currentGeographicMapCellHistoryP this)
# jsig UnitWaypointBehavior__m_setTrackingWaypoint_1__pZ i64 i64 -> i64
fn UnitWaypointBehavior__m_setTrackingWaypoint_1__pZ (this p_trackingWaypoint)
    returning i64
    let this = (jI this)
    let p_trackingWaypoint = (jI p_trackingWaypoint)
    local l_trackingWaypoint : i64 = p_trackingWaypoint
    (UnitWaypointBehavior__uset_trackingWaypoint this (deref l_trackingWaypoint))
    return 0:i64

