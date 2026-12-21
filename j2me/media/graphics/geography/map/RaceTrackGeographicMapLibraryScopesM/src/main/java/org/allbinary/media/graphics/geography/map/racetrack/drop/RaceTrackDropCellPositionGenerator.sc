#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.media.graphics.geography.map.racetrack.drop
# jclass RaceTrackDropCellPositionGenerator extends BaseDropCellPositionGenerator
# jfield RaceTrackDropCellPositionGenerator list timeDelayHelper STRAIGHTAWAY raceTrackGeographicMap raceTrackGeographicMapCellTypeFactory basicArrayListUtil
global RaceTrackDropCellPositionGenerator__sinit = 0:i64
# jsig RaceTrackDropCellPositionGenerator__clinit -> i64
fn RaceTrackDropCellPositionGenerator__clinit ()
    returning i64
    if ((deref RaceTrackDropCellPositionGenerator__sinit) != 0:i64)
        return 0:i64
    RaceTrackDropCellPositionGenerator__sinit = 1:i64
    (BaseDropCellPositionGenerator__clinit)
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__initFields i64 -> i64
fn RaceTrackDropCellPositionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackDropCellPositionGenerator__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackDropCellPositionGenerator__uset_STRAIGHTAWAY this 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMap this (NullRaceTrackGeographicMap__sget_NULL_RACE_TRACK_GEOGRAPHIC_MAP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMapCellTypeFactory this (GeographicMapCellTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackDropCellPositionGenerator__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__init_0 i64 -> i64
fn RaceTrackDropCellPositionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseDropCellPositionGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackDropCellPositionGenerator__initFields this)
    (RaceTrackDropCellPositionGenerator__uset_timeDelayHelper this (TimeDelayHelper__new_1 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__new_0 -> i64
fn RaceTrackDropCellPositionGenerator__new_0 ()
    returning i64
    (RaceTrackDropCellPositionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackDropCellPositionGenerator) (deref jsize_RaceTrackDropCellPositionGenerator))
    (RaceTrackDropCellPositionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackDropCellPositionGenerator__m_init_0 i64 -> i64
fn RaceTrackDropCellPositionGenerator__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (RaceTrackDropCellPositionGenerator__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__m_isDropAllowedAt_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn RaceTrackDropCellPositionGenerator__m_isDropAllowedAt_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_raceTrackGeographicMapCellType : i64 = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (RaceTrackDropCellPositionGenerator__uget_raceTrackGeographicMap this) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMapCellTypeFactory : i64 = (RaceTrackDropCellPositionGenerator__uget_raceTrackGeographicMapCellTypeFactory this)
    if (jt (jb ((jt (jb ((deref l_raceTrackGeographicMapCellType) == (jgetf_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypeFactory))))) or (jt (jb ((deref l_raceTrackGeographicMapCellType) == (jgetf_VERTICAL_STRAIGHT_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypeFactory))))))))
        return 1:i64
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap i64 i64 i64 -> i64
fn RaceTrackDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap (this p_allBinaryGameLayerManager p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_baseRaceTrackGeographicMap : i64 = (deref l_geographicMapInterface)
    (RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMap this (deref l_baseRaceTrackGeographicMap))
    (RaceTrackDropCellPositionGenerator__uset_raceTrackGeographicMapCellTypeFactory this (jm_getGeographicMapCellTypeFactory_0 (deref l_baseRaceTrackGeographicMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_roadGeographicMapCellHistory : i64 = (RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_trackedList : i64 = (jm_getTracked_0 (deref l_roadGeographicMapCellHistory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = 0:i64
    local l_lastIndex : i64 = (ji ((jm_size_0 (deref l_trackedList)) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_total : i64 = 0:i64
    local l_ahead : i64 = 0:i64
    local l_index : i64 = (deref l_lastIndex)
    local jfirst_N72918 : bool = true
    loop ()
        if (not (deref jfirst_N72918))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N72918 = false
        if (not (jt (jb ((deref l_index) > 0:i64))))
            break;
        l_geographicMapCellPosition = (jm_get_1__hI (deref l_trackedList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_total = 0:i64
        l_ahead = (deref l_index)
        loop ()
            if (jt (jm_isDropAllowedAt_1__hO__xGeographicMapCellPosition this (jm_get_1__hI (deref l_trackedList) (deref l_ahead))))
                l_total = (ji ((deref l_total) + 1:i64))
                if (jt (jb ((deref l_total) > (RaceTrackDropCellPositionGenerator__uget_STRAIGHTAWAY this))))
                    (jm_add_1__hO__xGeographicMapCellPosition (RaceTrackDropCellPositionGenerator__uget_list this) (deref l_geographicMapCellPosition))
                    if ((deref jexc) != 0:i64)
                        break;
                    break;
                l_ahead = (ji ((deref l_ahead) + 1:i64))
                if (jt (jb ((deref l_ahead) > (deref l_lastIndex))))
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (RaceTrackDropCellPositionGenerator__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N73353 : bool = true
    loop ()
        if (not (deref jfirst_N73353))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N73353 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_drop_2__hOI__xAllBinaryGameLayerManager_int this (deref l_allBinaryGameLayerManager) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__m_processTick_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn RaceTrackDropCellPositionGenerator__m_processTick_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    if (jt (jm_isTime_1__hL (RaceTrackDropCellPositionGenerator__uget_timeDelayHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        local l_index : i64 = (jm_getRandomIndex_1__hO (RaceTrackDropCellPositionGenerator__uget_basicArrayListUtil this) (RaceTrackDropCellPositionGenerator__uget_list this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drop_2__hOI__xAllBinaryLayerManager_int this (deref l_allBinaryLayerManager) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RaceTrackDropCellPositionGenerator__m_drop_2__pOI__xAllBinaryLayerManager_int i64 i64 i64 -> i64
fn RaceTrackDropCellPositionGenerator__m_drop_2__pOI__xAllBinaryLayerManager_int (this p_allBinaryLayerManager p_index)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    let p_index = (jI p_index)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_index : i64 = p_index
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

