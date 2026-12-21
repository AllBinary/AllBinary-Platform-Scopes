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
# jclass UnitWaypointBehavior2 extends UnitWaypointBehavior
# jfield UnitWaypointBehavior2 logUtil unitWaypointStrings basicColorFactory layerDistanceUtil pathFindingThreadPool progressTimeDelayHelper wanderPathsList waypointPathRunnable sensorRange closeRange nextUnvisitedPathGeographicMapCellPosition afterNextUnvisitedPathGeographicMapCellPosition waitingOnTargetPath waitingOnWaypointPath targetWithoutCachedPathLayerInterface buildingSteeringVisitor
global UnitWaypointBehavior2__sinit = 0:i64
global UnitWaypointBehavior2__sv_runningWaypointPathList = 0:i64
# jsig UnitWaypointBehavior2__sget_runningWaypointPathList -> i64
fn UnitWaypointBehavior2__sget_runningWaypointPathList ()
    returning i64
    (UnitWaypointBehavior2__clinit)
    return (deref UnitWaypointBehavior2__sv_runningWaypointPathList)
# jsig UnitWaypointBehavior2__sset_runningWaypointPathList i64 -> i64
fn UnitWaypointBehavior2__sset_runningWaypointPathList (v)
    returning i64
    let v = (jI v)
    (UnitWaypointBehavior2__clinit)
    UnitWaypointBehavior2__sv_runningWaypointPathList = v
    return v
global UnitWaypointBehavior2__sv_TARGET_DISTANCE = 0:i64
# jsig UnitWaypointBehavior2__sget_TARGET_DISTANCE -> i64
fn UnitWaypointBehavior2__sget_TARGET_DISTANCE ()
    returning i64
    (UnitWaypointBehavior2__clinit)
    return (deref UnitWaypointBehavior2__sv_TARGET_DISTANCE)
# jsig UnitWaypointBehavior2__sset_TARGET_DISTANCE i64 -> i64
fn UnitWaypointBehavior2__sset_TARGET_DISTANCE (v)
    returning i64
    let v = (jI v)
    (UnitWaypointBehavior2__clinit)
    UnitWaypointBehavior2__sv_TARGET_DISTANCE = v
    return v
global UnitWaypointBehavior2__sv_TARGET_LAYER = 0:i64
# jsig UnitWaypointBehavior2__sget_TARGET_LAYER -> i64
fn UnitWaypointBehavior2__sget_TARGET_LAYER ()
    returning i64
    (UnitWaypointBehavior2__clinit)
    return (deref UnitWaypointBehavior2__sv_TARGET_LAYER)
# jsig UnitWaypointBehavior2__sset_TARGET_LAYER i64 -> i64
fn UnitWaypointBehavior2__sset_TARGET_LAYER (v)
    returning i64
    let v = (jI v)
    (UnitWaypointBehavior2__clinit)
    UnitWaypointBehavior2__sv_TARGET_LAYER = v
    return v
# jsig UnitWaypointBehavior2__clinit -> i64
fn UnitWaypointBehavior2__clinit ()
    returning i64
    if ((deref UnitWaypointBehavior2__sinit) != 0:i64)
        return 0:i64
    UnitWaypointBehavior2__sinit = 1:i64
    (UnitWaypointBehavior__clinit)
    UnitWaypointBehavior2__sv_runningWaypointPathList = (BasicArrayListD__new_0)
    UnitWaypointBehavior2__sv_TARGET_DISTANCE = (jr_str "Target Distance")
    UnitWaypointBehavior2__sv_TARGET_LAYER = (jr_str "Target Layer")
    return 0:i64
# jsig UnitWaypointBehavior2__initFields i64 -> i64
fn UnitWaypointBehavior2__initFields (this)
    returning i64
    let this = (jI this)
    (UnitWaypointBehavior2__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_unitWaypointStrings this (UnitWaypointStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_basicColorFactory this (BasicColorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_layerDistanceUtil this (LayerDistanceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_pathFindingThreadPool this (PathFindingThreadPool__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_sensorRange this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_closeRange this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_nextUnvisitedPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_afterNextUnvisitedPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_targetWithoutCachedPathLayerInterface this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_buildingSteeringVisitor this (BuildingSteeringVisitor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__init_2 i64 i64 i64 -> i64
fn UnitWaypointBehavior2__init_2 (this p_ownerAdvancedRTSGameLayer p_fakeWaypoint)
    returning i64
    let this = (jI this)
    let p_ownerAdvancedRTSGameLayer = (jI p_ownerAdvancedRTSGameLayer)
    let p_fakeWaypoint = (jI p_fakeWaypoint)
    local l_ownerAdvancedRTSGameLayer : i64 = p_ownerAdvancedRTSGameLayer
    local l_fakeWaypoint : i64 = p_fakeWaypoint
    (UnitWaypointBehavior__init_2 this (deref l_ownerAdvancedRTSGameLayer) (deref l_fakeWaypoint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__initFields this)
    (UnitWaypointBehavior2__uset_progressTimeDelayHelper this (TimeDelayHelper__new_1 5000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_wanderPathsList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_waypointPathRunnable this (do (if (jt (J2MEUtil__s_isHTML_0)) (MultipassWaypointPathRunnable__new_0)) (else (WaypointPathRunnable__new_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__new_2 i64 i64 -> i64
fn UnitWaypointBehavior2__new_2 (p_ownerAdvancedRTSGameLayer p_fakeWaypoint)
    returning i64
    let p_ownerAdvancedRTSGameLayer = (jI p_ownerAdvancedRTSGameLayer)
    let p_fakeWaypoint = (jI p_fakeWaypoint)
    (UnitWaypointBehavior2__clinit)
    local this : i64 = (jnew (deref jcid_UnitWaypointBehavior2) (deref jsize_UnitWaypointBehavior2))
    (UnitWaypointBehavior2__init_2 (deref this) p_ownerAdvancedRTSGameLayer p_fakeWaypoint)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UnitWaypointBehavior2__m_initRange_1__pI i64 i64 -> i64
fn UnitWaypointBehavior2__m_initRange_1__pI (this p_weaponRange)
    returning i64
    let this = (jI this)
    let p_weaponRange = (jI p_weaponRange)
    local l_weaponRange : i64 = p_weaponRange
    (UnitWaypointBehavior__m_initRange_1__hI this (deref l_weaponRange))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_closeRange this (deref l_weaponRange))
    (UnitWaypointBehavior2__uset_sensorRange this (ji ((deref l_weaponRange) * 4:i64)))
    (jm_initRange_3__hUII (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (UnitWaypointBehavior2__uget_closeRange this) (UnitWaypointBehavior2__uget_sensorRange this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_getNextUnvisitedPathGeographicMapCellPosition_0 i64 -> i64
fn UnitWaypointBehavior2__m_getNextUnvisitedPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this)
# jsig UnitWaypointBehavior2__m_isRunning_0 i64 -> i64
fn UnitWaypointBehavior2__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isRunning_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this)))
        return 1:i64
    else
        return 0:i64
# jsig UnitWaypointBehavior2__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn UnitWaypointBehavior2__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jm_isRunning_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this)))
        if (jt (jb ((UnitWaypointBehavior2__uget_waypointPathsListP this) != (UnitWaypointBehavior2__sget_runningWaypointPathList))))
            (jm_setRunning_1__hZ (UnitWaypointBehavior2__uget_waypointPathRunnable this) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (UnitWaypointBehavior2__uget_waitingOnTargetPath this))
                (jm_setTargetPath_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (jt (UnitWaypointBehavior2__uget_waitingOnWaypointPath this))
                    (jm_setWaypointPath_1__hO__xAdvancedRTSGameLayer this (jm_getTargetLayer_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    (jthrow (Exception__new_1 (jr_str "Should not happen")))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        else
            return 0:i64
        _;
    (jm_processTargetList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isRunning_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this))))
        (jm_processWaypoint_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        return 0:i64
    if (jt (jnot (jm_isRunning_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this))))
        (jm_processTargeting_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        return 0:i64
    if (jt (jnot (jm_isRunning_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this))))
        (jm_teleportIfNoProgress_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_onEnemyMovement_1__pO__xAdvancedRTSGameLayer i64 i64 -> i64
fn UnitWaypointBehavior2__m_onEnemyMovement_1__pO__xAdvancedRTSGameLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = (jm_getDistance_2__hUO (UnitWaypointBehavior2__uget_layerDistanceUtil this) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerInterface) == (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))))
        (jm_setCurrentTargetDistance_1__hI this (deref l_anotherTargetDistance))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_processPossibleTarget_2__hOI__xAdvancedRTSGameLayer_int this (deref l_layerInterface) (deref l_anotherTargetDistance))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_processPossibleTarget_2__pOI__xAdvancedRTSGameLayer_int i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_processPossibleTarget_2__pOI__xAdvancedRTSGameLayer_int (this p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    local l_isShorterThanCurrentTargetDistance : i64 = (jb ((jm_getCurrentTargetDistance_0 this) > (deref l_anotherTargetDistance)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isCurrentTargetDestroyed : i64 = (jb ((jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))) and (jt (jm_isDestroyed_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processPossibleTarget_6__hUOOIZZ (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (deref l_layerInterface) (deref l_anotherTargetDistance) (deref l_isShorterThanCurrentTargetDistance) (deref l_isCurrentTargetDestroyed))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jm_isWaypointListEmptyOrOnlyTargets_0 this)) and (jt (jm_isInSensorRange_2__hOI__xAdvancedRTSGameLayer_int this (deref l_layerInterface) (deref l_anotherTargetDistance)))))) and (jt (jb ((jt (deref l_isShorterThanCurrentTargetDistance)) or (jt (deref l_isCurrentTargetDestroyed))))))))
        (jm_processSetTarget_4__hUOOI (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (deref l_layerInterface) (deref l_anotherTargetDistance))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setTarget_2__hOI__xAdvancedRTSGameLayer_int this (deref l_layerInterface) (deref l_anotherTargetDistance))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((jt (jm_isCloseRange_2__hOI__xAdvancedRTSGameLayer_int this (deref l_layerInterface) (deref l_anotherTargetDistance))) and (jt (jb ((jt (deref l_isShorterThanCurrentTargetDistance)) or (jt (deref l_isCurrentTargetDestroyed))))))))
            (jm_processPossibleTargetCloser_4__hUOOI (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (deref l_layerInterface) (deref l_anotherTargetDistance))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setTarget_2__hOI__xAdvancedRTSGameLayer_int this (deref l_layerInterface) (deref l_anotherTargetDistance))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_teleportIfNoProgress_0 i64 -> i64
fn UnitWaypointBehavior2__m_teleportIfNoProgress_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jm_isTrackingWaypoint_0 this)) or (jt (jm_isDestroyed_0 (jm_getParentLayer_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))))))
        if (jt (jb ((jt (jm_isTimeTNT_0 (UnitWaypointBehavior2__uget_progressTimeDelayHelper this))) and (jt (jb ((UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))))))
            (jm_teleportTo_1__hO (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jm_isTimeTNT_0 (jm_getCompleteTimeDelayHelper_0 this)))
            local l_geographicMapCellPosition : i64 = (jm_get_1__hI (jm_getTracked_0 (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this)) (ji ((jm_getSize_0 (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this)) - 1:i64)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_teleportTo_1__hO__xGeographicMapCellPosition (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_setTarget_2__pOI__xAdvancedRTSGameLayer_int i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_setTarget_2__pOI__xAdvancedRTSGameLayer_int (this p_layerInterface p_anotherTargetDistance)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_anotherTargetDistance = (jI p_anotherTargetDistance)
    local l_layerInterface : i64 = p_layerInterface
    local l_anotherTargetDistance : i64 = p_anotherTargetDistance
    (jm_setTarget_4__hUOOI (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (deref l_layerInterface) (deref l_anotherTargetDistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_TARGET (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_GREEN (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLoad_1__hI (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentTargetDistance_1__hI this (deref l_anotherTargetDistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentTargetLayerInterface_1__hO__xAdvancedRTSGameLayer this (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTrackingWaypoint_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (UnitWaypointBehavior2__uget_targetList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (jm_isCloseRange_2__hOI__xAdvancedRTSGameLayer_int this (deref l_layerInterface) (deref l_anotherTargetDistance)))) and (jt (jm_canInsertWaypoint_2__hIU this 0:i64 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))))))
        local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_pathFindingLayerInterface : i64 = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)
        local l_waypoint : i64 = (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (deref l_pathFindingLayerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_list : i64 = (jm_getPathsListFromCacheOnly_1__hO__xGeographicMapCellPosition (deref l_waypoint) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setWaypointPathsList_1__hO__xBasicArrayList this (deref l_list))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((UnitWaypointBehavior2__uget_waypointPathsListP this) == 0:i64)))
            (UnitWaypointBehavior2__uset_targetWithoutCachedPathLayerInterface this (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))
            _;
        else
            if (jt (jb ((jm_size_0 (UnitWaypointBehavior2__uget_waypointPathsListP this)) != 0:i64)))
                (jm_setTargetPath_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_setTargetPath_0 i64 -> i64
fn UnitWaypointBehavior2__m_setTargetPath_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        if (jt (jm_isDestroyed_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)))
            (jm_setTargetPath_1__hU (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_KILL (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_ORANGE (UnitWaypointBehavior2__uget_basicColorFactory this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_clearTarget_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        if (jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) == (jm_getTargetLayer_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this)))))
            (jm_setTargetPathIgnoreNewPath_2__hUO (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_insertWaypoint_2__hIU this 0:i64 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_setRandomGeographicMapCellHistory_1__hU this (UnitWaypointBehavior2__uget_waypointPathsListP this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_setGeographicMapCellHistoryPath_1__pO__xBasicArrayList i64 i64 -> i64
fn UnitWaypointBehavior2__m_setGeographicMapCellHistoryPath_1__pO__xBasicArrayList (this p_geographicMapCellPositionBasicArrayList)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPositionBasicArrayList = (jI p_geographicMapCellPositionBasicArrayList)
    local l_geographicMapCellPositionBasicArrayList : i64 = p_geographicMapCellPositionBasicArrayList
    (jm_setCurrentPathGeographicMapCellPosition_1__hU this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_nextUnvisitedPathGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    (UnitWaypointBehavior__m_setGeographicMapCellHistoryPath_1__hO__xBasicArrayList this (deref l_geographicMapCellPositionBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_processWaypoint_0 i64 -> i64
fn UnitWaypointBehavior2__m_processWaypoint_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (UnitWaypointBehavior2__uget_targetList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        local l_targetLayer : i64 = (jm_get_1__hI (UnitWaypointBehavior2__uget_targetList this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processWaypoint_4__hUOOI (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (deref l_targetLayer) (deref l_size))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isDestroyed_0 (deref l_targetLayer)))
            (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_WAYPOINT_DESTROYED_SHORT (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_YELLOW (UnitWaypointBehavior2__uget_basicColorFactory this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_removeWaypoint_2__hOS__xAdvancedRTSGameLayer_String this (deref l_targetLayer) (jgetf_WAYPOINT_DESTROYED (UnitWaypointBehavior2__uget_unitWaypointStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_isTrackingWaypoint_0 this))
                (jm_processWaypointTracked_2__hUO (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jm_visitIfAtMidPoint_1__hO__xGeographicMapCellPosition this (deref l_geographicMapCellPosition)))
                    (jm_processWaypointTrackedVisit_2__hUO (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                if (jt (jb ((jt (jm_isAllVisited2_0 (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this))) and (jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))))))
                    local l_oldWaypointLayer : i64 = (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)
                    (jm_visit_1__hU (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (deref l_oldWaypointLayer))) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_ALL_VISITED_SHORT (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_GREEN (UnitWaypointBehavior2__uget_basicColorFactory this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_removeWaypoint_2__hOS__xAdvancedRTSGameLayer_String this (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) (jgetf_ALL_VISITED (UnitWaypointBehavior2__uget_unitWaypointStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                if (jt (jb ((jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) == 0:i64))) or (jt (UnitWaypointBehavior2__uget_waypointOverridesAttacking this)))))
                    local l_list : i64 = (jm_getPathsListFromCacheOnly_1__hO__xGeographicMapCellPosition (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (deref l_targetLayer))) (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_setWaypointPathsList_1__hO__xBasicArrayList this (deref l_list))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    if (jt (jb ((UnitWaypointBehavior2__uget_waypointPathsListP this) == 0:i64)))
                        (UnitWaypointBehavior2__uset_waitingOnWaypointPath this 1:i64)
                        (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_THINKING (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_GREEN (UnitWaypointBehavior2__uget_basicColorFactory this)))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_runWaypointPathTask_1__hO__xAdvancedRTSGameLayer this (deref l_targetLayer))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        return 0:i64
                    (jm_setWaypointPath_1__hO__xAdvancedRTSGameLayer this (deref l_targetLayer))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_wander_0 i64 -> i64
fn UnitWaypointBehavior2__m_wander_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isAllVisited2_0 (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this)))
        (jm_wander_1__hU (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_WANDERING (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_RED (UnitWaypointBehavior2__uget_basicColorFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_clear_0 (UnitWaypointBehavior2__uget_wanderPathsList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hU (UnitWaypointBehavior2__uget_wanderPathsList this) (jm_getSurroundingGeographicMapCellPositionList_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRandomGeographicMapCellHistory_1__hO this (UnitWaypointBehavior2__uget_wanderPathsList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_visitIfAtMidPoint_1__hU this (jm_getCurrentPathGeographicMapCellPosition_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateCurrentPathGeographicMapCellPosition_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_trackTo_1__hS (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (jgetf_NEXT_PATH_NODE (UnitWaypointBehavior2__uget_unitWaypointStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_visitIfAtMidPoint_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn UnitWaypointBehavior2__m_visitIfAtMidPoint_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_unitLayer : i64 = (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)
    if (jt (jb ((jt (jb ((deref l_geographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jb ((UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this) == (deref l_geographicMapCellPosition)))))))
        local l_point : i64 = (jm_getMidPoint_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_afterNextPoint : i64 = (jm_getMidPoint_0 (UnitWaypointBehavior2__uget_afterNextUnvisitedPathGeographicMapCellPosition this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_beyondMidPoint : i64 = 1:i64
        if (jt (jb ((jm_getColumn_0 (deref l_geographicMapCellPosition)) == (jm_getColumn_0 (UnitWaypointBehavior2__uget_afterNextUnvisitedPathGeographicMapCellPosition this)))))
            _;
        else
            if (jt (jb ((jm_getX_0 (deref l_point)) < (jm_getX_0 (deref l_afterNextPoint)))))
                if (jt (jb ((ji ((jm_getXP_0 (deref l_unitLayer)) + (jm_getHalfWidth_0 (deref l_unitLayer)))) < (jm_getX_0 (deref l_point)))))
                    l_beyondMidPoint = 0:i64
                    _;
                _;
            else
                if (jt (jb ((ji ((jm_getXP_0 (deref l_unitLayer)) + (jm_getHalfWidth_0 (deref l_unitLayer)))) > (jm_getX_0 (deref l_point)))))
                    l_beyondMidPoint = 0:i64
                    _;
                _;
            _;
        if (jt (jb ((jm_getRow_0 (deref l_geographicMapCellPosition)) == (jm_getRow_0 (UnitWaypointBehavior2__uget_afterNextUnvisitedPathGeographicMapCellPosition this)))))
            _;
        else
            if (jt (jb ((jm_getY_0 (deref l_point)) < (jm_getY_0 (deref l_afterNextPoint)))))
                if (jt (jb ((ji ((jm_getYP_0 (deref l_unitLayer)) + (jm_getHalfHeight_0 (deref l_unitLayer)))) < (jm_getY_0 (deref l_point)))))
                    l_beyondMidPoint = 0:i64
                    _;
                _;
            else
                if (jt (jb ((ji ((jm_getYP_0 (deref l_unitLayer)) + (jm_getHalfHeight_0 (deref l_unitLayer)))) > (jm_getY_0 (deref l_point)))))
                    l_beyondMidPoint = 0:i64
                    _;
                _;
            _;
        if (jt (deref l_beyondMidPoint))
            return (jm_visit_1__hO__xGeographicMapCellPosition (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this) (deref l_geographicMapCellPosition))
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_processTargetList_0 i64 -> i64
fn UnitWaypointBehavior2__m_processTargetList_0 (this)
    returning i64
    let this = (jI this)
    (UnitWaypointBehavior2__uset_targetWithoutCachedPathLayerInterface this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (jm_getPossibleTargetList_0 this)) - 1:i64))
    local jfirst_N88535 : bool = true
    loop ()
        if (not (deref jfirst_N88535))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N88535 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_layerInterface : i64 = (jm_get_1__hI (jm_getPossibleTargetList_0 this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDestroyed_0 (deref l_layerInterface)))
            (jm_remove_1__hO__xAdvancedRTSGameLayer (jm_getPossibleTargetList_0 this) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_onEnemyMovement_1__hO__xAdvancedRTSGameLayer this (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((UnitWaypointBehavior2__uget_targetWithoutCachedPathLayerInterface this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (UnitWaypointBehavior2__uset_waitingOnTargetPath this 1:i64)
        (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_THINKING_ABOUT_TARGET (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_GREEN (UnitWaypointBehavior2__uget_basicColorFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_runWaypointPathTask_1__hO__xAdvancedRTSGameLayer this (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_clear_0 (jm_getPossibleTargetList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_processTargeting_0 i64 -> i64
fn UnitWaypointBehavior2__m_processTargeting_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0)))) and (jt (jb ((jt (jm_isInSensorRange_2__hUI this (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) (jm_getCurrentTargetDistance_0 this))) or (jt (jm_isTrackingWaypoint_0 this))))))))
        if (jt (jm_isDestroyed_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)))
            (jm_targetDestroyed_1__hU (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_KILL (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_ORANGE (UnitWaypointBehavior2__uget_basicColorFactory this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_clearTarget_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        local l_dx : i64 = 0:i64
        local l_dy : i64 = 0:i64
        if (jt (jm_isTrackingWaypoint_0 this))
            (jm_updateCurrentPathGeographicMapCellPosition_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_point : i64 = (jm_getMidPoint_0 (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_dx = (ji ((ji ((jm_getXP_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) + (jm_getHalfWidth_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))) - (jm_getX_0 (deref l_point))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_dy = (ji ((ji ((jm_getYP_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) + (jm_getHalfHeight_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))) - (jm_getY_0 (deref l_point))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_processTargeting_3__hUII (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_dx) (deref l_dy))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_processTargetingNonWayPoint_3__hUII (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_dx) (deref l_dy))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_dx = (ji ((ji ((jm_getXP_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) + (jm_getHalfWidth_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))) - (ji ((jm_getXP_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)) + (jm_getHalfWidth_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_dy = (ji ((ji ((jm_getYP_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) + (jm_getHalfHeight_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))) - (ji ((jm_getYP_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)) + (jm_getHalfHeight_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this))))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_trackToDXY_2__hII (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_dx) (deref l_dy))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_isDestroyed_0 (jm_getParentLayer_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))))
            (jm_wander_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jgetf_showMoreCaptionStates (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))
                (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_STOP (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_YELLOW (UnitWaypointBehavior2__uget_basicColorFactory this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_allStop_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_updateCurrentPathGeographicMapCellPosition_0 i64 -> i64
fn UnitWaypointBehavior2__m_updateCurrentPathGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    (jm_setLastPathGeographicMapCellPosition_1__hU this (jm_getCurrentPathGeographicMapCellPosition_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPathGeographicMapCellPosition_1__hO this (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_nextUnvisitedPathGeographicMapCellPosition this (jm_getFirstUnvisited_0 (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UnitWaypointBehavior2__uset_afterNextUnvisitedPathGeographicMapCellPosition this (jm_getAfterIfNotLast_1__hO (UnitWaypointBehavior2__uget_currentGeographicMapCellHistoryP this) (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getCurrentPathGeographicMapCellPosition_0 this) != (UnitWaypointBehavior2__uget_nextUnvisitedPathGeographicMapCellPosition this))))
        (jm_setStartTimeTNT_0 (UnitWaypointBehavior2__uget_progressTimeDelayHelper this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_setWaypointPath_1__pO__xAdvancedRTSGameLayer i64 i64 -> i64
fn UnitWaypointBehavior2__m_setWaypointPath_1__pO__xAdvancedRTSGameLayer (this p_waypointLayer)
    returning i64
    let this = (jI this)
    let p_waypointLayer = (jI p_waypointLayer)
    local l_waypointLayer : i64 = p_waypointLayer
    if (jt (jb ((jm_size_0 (UnitWaypointBehavior2__uget_waypointPathsListP this)) != 0:i64)))
        (jm_setCurrentTargetLayerInterface_1__hO__xAdvancedRTSGameLayer this (deref l_waypointLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_MAX : i64 = (Integer__sget_MAX_VALUE)
        (jm_setCurrentTargetDistance_1__hI this (deref l_MAX))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRandomGeographicMapCellHistory_1__hU this (UnitWaypointBehavior2__uget_waypointPathsListP this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_visit_1__hU (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (deref l_waypointLayer))) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_update_2__hSU (jm_getCaptionAnimationHelper_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (jgetf_ALREADY_THERE_SHORT (UnitWaypointBehavior2__uget_unitWaypointStrings this)) (jgetf_YELLOW (UnitWaypointBehavior2__uget_basicColorFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_removeWaypoint_2__hOS__xAdvancedRTSGameLayer_String this (deref l_waypointLayer) (jgetf_ALREADY_THERE (UnitWaypointBehavior2__uget_unitWaypointStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_runWaypointPathTask_1__pO__xAdvancedRTSGameLayer i64 i64 -> i64
fn UnitWaypointBehavior2__m_runWaypointPathTask_1__pO__xAdvancedRTSGameLayer (this p_waypointLayer)
    returning i64
    let this = (jI this)
    let p_waypointLayer = (jI p_waypointLayer)
    local l_waypointLayer : i64 = p_waypointLayer
    (jm_setWaypointPathsList_1__hO this (UnitWaypointBehavior2__sget_runningWaypointPathList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isRunning_0 (UnitWaypointBehavior2__uget_waypointPathRunnable this)))
        (jthrow (Exception__new_1 (jr_str "Should never be running here")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setRunning_1__hZ (UnitWaypointBehavior2__uget_waypointPathRunnable this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUnitLayer_1__hU (UnitWaypointBehavior2__uget_waypointPathRunnable this) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTargetLayer_1__hO__xAdvancedRTSGameLayer (UnitWaypointBehavior2__uget_waypointPathRunnable this) (deref l_waypointLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_runTask_1__hO (UnitWaypointBehavior2__uget_pathFindingThreadPool this) (UnitWaypointBehavior2__uget_waypointPathRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_removeWaypoint_2__pOS__xRTSLayer_String i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_removeWaypoint_2__pOS__xRTSLayer_String (this p_waypointLayer p_reason)
    returning i64
    let this = (jI this)
    let p_waypointLayer = (jI p_waypointLayer)
    let p_reason = (jI p_reason)
    local l_waypointLayer : i64 = p_waypointLayer
    local l_reason : i64 = p_reason
    (jm_removeWaypoint_4__hUOOS (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (deref l_waypointLayer) (deref l_reason))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_remove_1__hO__xRTSLayer (UnitWaypointBehavior2__uget_targetList this) (deref l_waypointLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeWaypointList_3__hUOU (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) this (UnitWaypointBehavior2__uget_targetList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) == (deref l_waypointLayer))))
        (jm_removeWaypointClear_1__hU (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_clearTarget_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_clearTarget_0 i64 -> i64
fn UnitWaypointBehavior2__m_clearTarget_0 (this)
    returning i64
    let this = (jI this)
    (jm_clearTarget_1__hU (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentTargetLayerInterface_1__hU this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTrackingWaypoint_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_MAX : i64 = (Integer__sget_MAX_VALUE)
    (jm_setCurrentTargetDistance_1__hI this (deref l_MAX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hU (TrackingEventHandler__s_getInstance_0) (jm_getTrackingEvent_0 (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_isWaypointListEmptyOrOnlyTargets_0 i64 -> i64
fn UnitWaypointBehavior2__m_isWaypointListEmptyOrOnlyTargets_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (UnitWaypointBehavior2__uget_targetList this)
    if (jt (jb ((jm_size_0 (deref l_list)) == 0:i64)))
        return 1:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N91955 : bool = true
    loop ()
        if (not (deref jfirst_N91955))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N91955 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_layerInterface : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isWaypointListEmptyOrOnlyTargets_0 (deref l_layerInterface)))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig UnitWaypointBehavior2__m_isCloseRange_2__pOI__xAdvancedRTSGameLayer_int i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_isCloseRange_2__pOI__xAdvancedRTSGameLayer_int (this p_layerInterface p_targetDistance)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_targetDistance = (jI p_targetDistance)
    local l_layerInterface : i64 = p_layerInterface
    local l_targetDistance : i64 = p_targetDistance
    return (jb ((deref l_targetDistance) < (ji ((UnitWaypointBehavior2__uget_closeRange this) + (jm_getHalfHeight_0 (deref l_layerInterface))))))
# jsig UnitWaypointBehavior2__m_isInSensorRange_2__pOI__xCollidableDestroyableDamageableLayer_int i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_isInSensorRange_2__pOI__xCollidableDestroyableDamageableLayer_int (this p_layerInterface p_targetDistance)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_targetDistance = (jI p_targetDistance)
    local l_layerInterface : i64 = p_layerInterface
    local l_targetDistance : i64 = p_targetDistance
    return (jb ((deref l_targetDistance) < (ji ((UnitWaypointBehavior2__uget_sensorRange this) + (jm_getHalfHeight_0 (deref l_layerInterface))))))
# jsig UnitWaypointBehavior2__m_getCurrentTargetingStateString_0 i64 -> i64
fn UnitWaypointBehavior2__m_getCurrentTargetingStateString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this) != (CollidableDestroyableDamageableLayer__s_getNullInstance_0))))
        (jm_append_1__hS (deref l_stringBuffer) (UnitWaypointBehavior2__sget_TARGET_LAYER))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (UnitWaypointBehavior2__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (UnitWaypointBehavior2__uget_currentTargetLayerInterfaceP this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " with "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (UnitWaypointBehavior2__sget_TARGET_DISTANCE))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (UnitWaypointBehavior2__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_getCurrentTargetDistance_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig UnitWaypointBehavior2__m_addWaypointFromUser_1__pO__xAdvancedRTSGameLayer i64 i64 -> i64
fn UnitWaypointBehavior2__m_addWaypointFromUser_1__pO__xAdvancedRTSGameLayer (this p_advancedRTSGameLayer)
    returning i64
    let this = (jI this)
    let p_advancedRTSGameLayer = (jI p_advancedRTSGameLayer)
    local l_advancedRTSGameLayer : i64 = p_advancedRTSGameLayer
    if (jt (jm_isDestroyed_0 (deref l_advancedRTSGameLayer)))
        (jthrow (Exception__new_1 (jr_concat (jr_str "Trying to add a dead: ") (jr_strOf (deref l_advancedRTSGameLayer)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_addWaypointFromUser_2__hUO (jgetf_waypoint2LogHelperP (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this)) (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_advancedRTSGameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (UnitWaypointBehavior2__uget_targetList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xAdvancedRTSGameLayer (UnitWaypointBehavior2__uget_targetList this) (deref l_advancedRTSGameLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clearTarget_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UnitWaypointBehavior2__m_addBuildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_addBuildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition (this p_allbinaryLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    local l_cellPosition : i64 = p_cellPosition
    if (jt (jnot (jm_contains_1__hO__xAllBinaryLayer (jm_getList_0 (UnitWaypointBehavior2__uget_buildingSteeringVisitor this)) (deref l_allbinaryLayer))))
        (jm_add_1__hO__xAllBinaryLayer (jm_getList_0 (UnitWaypointBehavior2__uget_buildingSteeringVisitor this)) (deref l_allbinaryLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xGeographicMapCellPosition (jm_getPositionList_0 (UnitWaypointBehavior2__uget_buildingSteeringVisitor this)) (deref l_cellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_contains_1__hO (jm_getSteeringVisitorList_0 this) (UnitWaypointBehavior2__uget_buildingSteeringVisitor this))))
        (jm_add_1__hO (jm_getSteeringVisitorList_0 this) (UnitWaypointBehavior2__uget_buildingSteeringVisitor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UnitWaypointBehavior2__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition i64 i64 i64 -> i64
fn UnitWaypointBehavior2__m_buildingChase_2__pOO__xAllBinaryLayer_GeographicMapCellPosition (this p_allbinaryLayer p_cellPosition)
    returning i64
    let this = (jI this)
    let p_allbinaryLayer = (jI p_allbinaryLayer)
    let p_cellPosition = (jI p_cellPosition)
    local l_allbinaryLayer : i64 = p_allbinaryLayer
    local l_cellPosition : i64 = p_cellPosition
    return (jm_buildingChase_2__hOO__xAllBinaryLayer_GeographicMapCellPosition (UnitWaypointBehavior2__uget_associatedAdvancedRTSGameLayer this) (deref l_allbinaryLayer) (deref l_cellPosition))
# jclass BuildingSteeringVisitor extends SteeringVisitor
# jfield BuildingSteeringVisitor jouter positionList
# jouter BuildingSteeringVisitor UnitWaypointBehavior2
global BuildingSteeringVisitor__sinit = 0:i64
# jsig BuildingSteeringVisitor__clinit -> i64
fn BuildingSteeringVisitor__clinit ()
    returning i64
    if ((deref BuildingSteeringVisitor__sinit) != 0:i64)
        return 0:i64
    BuildingSteeringVisitor__sinit = 1:i64
    (SteeringVisitor__clinit)
    return 0:i64
# jsig BuildingSteeringVisitor__initFields i64 -> i64
fn BuildingSteeringVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (BuildingSteeringVisitor__uset_positionList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingSteeringVisitor__init_1 i64 i64 -> i64
fn BuildingSteeringVisitor__init_1 (this p_jouter)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    (BuildingSteeringVisitor__uset_jouter this p_jouter)
    (SteeringVisitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BuildingSteeringVisitor__initFields this)
# jsig BuildingSteeringVisitor__new_1 i64 -> i64
fn BuildingSteeringVisitor__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    (BuildingSteeringVisitor__clinit)
    local this : i64 = (jnew (deref jcid_BuildingSteeringVisitor) (deref jsize_BuildingSteeringVisitor))
    (BuildingSteeringVisitor__init_1 (deref this) p_jouter)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingSteeringVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn BuildingSteeringVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((jm_size_0 (jm_getList_0 this)) > 0:i64)))
            local l_allbinaryLayer : i64 = (jm_get_1__hI (jm_getList_0 this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_cellPosition : i64 = (jm_get_1__hI (jm_getPositionList_0 this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_clear : i64 = (jm_buildingChase_2__hOO__xAllBinaryLayer_GeographicMapCellPosition (BuildingSteeringVisitor__uget_jouter this) (deref l_allbinaryLayer) (deref l_cellPosition))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (deref l_clear))
                (jm_clear_0 (jm_getList_0 this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_clear_0 (BuildingSteeringVisitor__uget_positionList this))
                if ((deref jexc) != 0:i64)
                    break;
                return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
            return (jgetf_FALSE (BooleanFactory__s_getInstance_0))
        return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "visit") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BuildingSteeringVisitor__m_getPositionList_0 i64 -> i64
fn BuildingSteeringVisitor__m_getPositionList_0 (this)
    returning i64
    let this = (jI this)
    return (BuildingSteeringVisitor__uget_positionList this)

