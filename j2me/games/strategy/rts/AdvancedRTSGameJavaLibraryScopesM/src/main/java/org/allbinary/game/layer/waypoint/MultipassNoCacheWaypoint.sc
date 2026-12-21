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
# jpackage org.allbinary.game.layer.waypoint
# jclass MultipassNoCacheWaypoint extends WaypointBase implements BuildingEventListenerInterface
# jfield MultipassNoCacheWaypoint logUtil ownerLayer
global MultipassNoCacheWaypoint__sinit = 0:i64
# jsig MultipassNoCacheWaypoint__clinit -> i64
fn MultipassNoCacheWaypoint__clinit ()
    returning i64
    if ((deref MultipassNoCacheWaypoint__sinit) != 0:i64)
        return 0:i64
    MultipassNoCacheWaypoint__sinit = 1:i64
    (WaypointBase__clinit)
    return 0:i64
# jsig MultipassNoCacheWaypoint__initFields i64 -> i64
fn MultipassNoCacheWaypoint__initFields (this)
    returning i64
    let this = (jI this)
    (MultipassNoCacheWaypoint__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassNoCacheWaypoint__init_2 i64 i64 i64 -> i64
fn MultipassNoCacheWaypoint__init_2 (this p_ownerLayer p_sound)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_sound = (jI p_sound)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_sound : i64 = p_sound
    (WaypointBase__init_1 this (deref l_sound))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassNoCacheWaypoint__initFields this)
    (MultipassNoCacheWaypoint__uset_ownerLayer this (deref l_ownerLayer))
    return 0:i64
# jsig MultipassNoCacheWaypoint__new_2 i64 i64 -> i64
fn MultipassNoCacheWaypoint__new_2 (p_ownerLayer p_sound)
    returning i64
    let p_ownerLayer = (jI p_ownerLayer)
    let p_sound = (jI p_sound)
    (MultipassNoCacheWaypoint__clinit)
    local this : i64 = (jnew (deref jcid_MultipassNoCacheWaypoint) (deref jsize_MultipassNoCacheWaypoint))
    (MultipassNoCacheWaypoint__init_2 (deref this) p_ownerLayer p_sound)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipassNoCacheWaypoint__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_setAllBinaryGameLayerManager_1__pO__xAllBinaryGameLayerManager (this p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (WaypointBase__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager this (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassNoCacheWaypoint__m_releaseCachedPaths_0 i64 -> i64
fn MultipassNoCacheWaypoint__m_releaseCachedPaths_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipassNoCacheWaypoint__m_getPathFindingInfo_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_getPathFindingInfo_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_startGeographicMapCellPosition : i64 = (deref l_geographicMapCellPosition)
    local l_endGeographicMapCellPosition : i64 = (jm_getEndGeographicMapCellPosition_1__hO__xGeographicMapCellPosition this (deref l_startGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_endGeographicMapCellPosition) == 0:i64)))
        return (PathFindingInfo__sget_NULL_PATH_FINDING_INFO)
    if (jt (jb ((deref l_startGeographicMapCellPosition) == (deref l_endGeographicMapCellPosition))))
        if (jt (jm_shouldHandleStartSameAsEnd_0 (MultipassNoCacheWaypoint__uget_ownerLayer this)))
            return (PathFindingInfo__sget_NULL_PATH_FINDING_INFO)
        else
            (jthrow (Exception__new_1 (jr_concat (jr_str "Start should not be End: ") (jr_strOf (deref l_endGeographicMapCellPosition)))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_geographicMapCompositeInterface : i64 = (MultipassNoCacheWaypoint__uget_allBinaryGameLayerManagerP this)
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMap : i64 = (deref l_geographicMapInterface)
    local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (deref l_raceTrackGeographicMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_customMapGenerator : i64 = (jm_getCustomMapGenerator_0 (deref l_raceTrackGeographicMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_copyMapIntoCustomMap_0 (deref l_customMapGenerator))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_customMapArray : i64 = (jm_getCustomMapArray_0 (deref l_customMapGenerator))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_customMapArray) (jm_getRow_0 (deref l_startGeographicMapCellPosition))) (jm_getColumn_0 (deref l_startGeographicMapCellPosition)) (jm_getStartType_0 (deref l_raceTrackGeographicMapCellTypeFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (deref l_customMapArray) (jm_getRow_0 (deref l_endGeographicMapCellPosition))) (jm_getColumn_0 (deref l_endGeographicMapCellPosition)) (jm_getEndType_0 (deref l_raceTrackGeographicMapCellTypeFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathFindingInfo : i64 = (jm_getInstancePathFindingInfo_2__hOA__xRaceTrackGeographicMap_intAA (PathFindingInfoFactory__s_getInstance_0) (deref l_raceTrackGeographicMap) (deref l_customMapArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pathFindingInfo)
# jsig MultipassNoCacheWaypoint__m_getPathsList_3__pOOO__xGeographicMapCellPosition_PathFindingInfo_MultipassState i64 i64 i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_getPathsList_3__pOOO__xGeographicMapCellPosition_PathFindingInfo_MultipassState (this p_geographicMapCellPosition p_pathFindingInfo p_multipassState)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_multipassState = (jI p_multipassState)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_multipassState : i64 = p_multipassState
    loop ()
        if (jt (jb ((deref l_pathFindingInfo) == 0:i64)))
            (jm_putF_3__hSOS (MultipassNoCacheWaypoint__uget_logUtil this) (jr_concat (jr_str "pathFindingInfo: ") (jr_strOf (deref l_pathFindingInfo))) this (jr_str "getPathsList"))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
        local l_geographicMapCompositeInterface : i64 = (MultipassNoCacheWaypoint__uget_allBinaryGameLayerManagerP this)
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_createN_4__hOOIO__xBasicGeographicMap_PathFindingInfo_int_MultipassState (PathGenerator__s_getInstance_0) (deref l_geographicMapInterface) (deref l_pathFindingInfo) 2:i64 (deref l_multipassState))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_list) != 0:i64))) and (jt (jb ((deref l_list) != (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))))))))
            if (jt (jb ((jm_size_0 (deref l_list)) < 1:i64)))
                (jthrow (Exception__new_1 (jr_str "Path may have been cleared by clearing caching")))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_list)
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (MultipassNoCacheWaypoint__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getPathsList") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassNoCacheWaypoint__m_getEndGeographicMapCellPosition_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_getEndGeographicMapCellPosition_1__pO__xGeographicMapCellPosition (this p_startGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_startGeographicMapCellPosition = (jI p_startGeographicMapCellPosition)
    local l_startGeographicMapCellPosition : i64 = p_startGeographicMapCellPosition
    local l_endList : i64 = (jm_getEndGeographicMapCellPositionList_0 (MultipassNoCacheWaypoint__uget_ownerLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_endGeographicMapCellPosition : i64 = (jm_getRandom_1__hO__xBasicArrayList (BasicArrayListUtil__s_getInstance_0) (deref l_endList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_startGeographicMapCellPosition) == (deref l_endGeographicMapCellPosition))))
        local l_index : i64 = (ji ((jm_size_0 (deref l_endList)) - 1:i64))
        local jfirst_N82033 : bool = true
        loop ()
            if (not (deref jfirst_N82033))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N82033 = false
            if (not (jt (jb ((deref l_index) >= 0:i64))))
                break;
            l_endGeographicMapCellPosition = (jm_get_1__hI (deref l_endList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_startGeographicMapCellPosition) != (deref l_endGeographicMapCellPosition))))
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_endGeographicMapCellPosition)
# jsig MultipassNoCacheWaypoint__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassNoCacheWaypoint__m_onBuildingEvent_1__pO__xRTSLayerEvent i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_onBuildingEvent_1__pO__xRTSLayerEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    return 0:i64
# jsig MultipassNoCacheWaypoint__m_reset_0 i64 -> i64
fn MultipassNoCacheWaypoint__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (jm_getConnectedWaypointList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassNoCacheWaypoint__m_visit_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn MultipassNoCacheWaypoint__m_visit_1__pO__xPathFindingLayerInterface (this p_unitLayer)
    returning i64
    let this = (jI this)
    let p_unitLayer = (jI p_unitLayer)
    local l_unitLayer : i64 = p_unitLayer
    if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_unitLayer)) 0:i64) != (jr_aget (jm_getGroupInterface_0 (MultipassNoCacheWaypoint__uget_ownerLayer this)) 0:i64))))
        return 0:i64
    local l_size : i64 = (jm_size_0 (jm_getConnectedWaypointList_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        local l_unitWaypointBehavior : i64 = (jm_getWaypointBehavior_0 (deref l_unitLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        loop ()
            if (jt (jb ((jm_size_0 (jm_getConnectedWaypointList_0 this)) > 0:i64)))
                local l_rtsLayer : i64 = (jm_get_1__hI (jm_getConnectedWaypointList_0 this) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isDestroyed_0 (deref l_rtsLayer)))
                    (jm_remove_1__hO__xCollidableDestroyableDamageableLayer (jm_getConnectedWaypointList_0 this) (deref l_rtsLayer))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_handleCost_1__hO (deref l_unitLayer) (MultipassNoCacheWaypoint__uget_ownerLayer this))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_insertWaypoint_2__hIO__xint_CollidableDestroyableDamageableLayer (deref l_unitWaypointBehavior) 0:i64 (deref l_rtsLayer))
                    if ((deref jexc) != 0:i64)
                        break;
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

