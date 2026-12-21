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
# jclass RaceTrackAdjacentDropCellPositionGenerator extends RaceTrackDropCellPositionGenerator
# jfield RaceTrackAdjacentDropCellPositionGenerator layerCoveringCellPositionsUtil groupCommonFactory surroundingCellPositions hashtable geographicMapDirectionUtil
global RaceTrackAdjacentDropCellPositionGenerator__sinit = 0:i64
global RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON = 0:i64
# jsig RaceTrackAdjacentDropCellPositionGenerator__sget_SINGLETON -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__sget_SINGLETON ()
    returning i64
    (RaceTrackAdjacentDropCellPositionGenerator__clinit)
    return (deref RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON)
# jsig RaceTrackAdjacentDropCellPositionGenerator__sset_SINGLETON i64 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (RaceTrackAdjacentDropCellPositionGenerator__clinit)
    RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON = v
    return v
# jsig RaceTrackAdjacentDropCellPositionGenerator__clinit -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__clinit ()
    returning i64
    if ((deref RaceTrackAdjacentDropCellPositionGenerator__sinit) != 0:i64)
        return 0:i64
    RaceTrackAdjacentDropCellPositionGenerator__sinit = 1:i64
    (RaceTrackDropCellPositionGenerator__clinit)
    RaceTrackAdjacentDropCellPositionGenerator__sv_SINGLETON = (RaceTrackAdjacentDropCellPositionGenerator__new_0)
    return 0:i64
# jsig RaceTrackAdjacentDropCellPositionGenerator__initFields i64 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackAdjacentDropCellPositionGenerator__uset_layerCoveringCellPositionsUtil this (LayerCoveringCellPositionsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropCellPositionGenerator__uset_groupCommonFactory this (GroupCommonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropCellPositionGenerator__uset_surroundingCellPositions this (jr_newArray 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropCellPositionGenerator__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropCellPositionGenerator__uset_geographicMapDirectionUtil this (GeographicMapDirectionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackAdjacentDropCellPositionGenerator__s_getInstance_0 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__s_getInstance_0 ()
    returning i64
    (RaceTrackAdjacentDropCellPositionGenerator__clinit)
    return (RaceTrackAdjacentDropCellPositionGenerator__sget_SINGLETON)
# jsig RaceTrackAdjacentDropCellPositionGenerator__init_0 i64 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__init_0 (this)
    returning i64
    let this = (jI this)
    (RaceTrackDropCellPositionGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackAdjacentDropCellPositionGenerator__initFields this)
    return 0:i64
# jsig RaceTrackAdjacentDropCellPositionGenerator__new_0 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__new_0 ()
    returning i64
    (RaceTrackAdjacentDropCellPositionGenerator__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackAdjacentDropCellPositionGenerator) (deref jsize_RaceTrackAdjacentDropCellPositionGenerator))
    (RaceTrackAdjacentDropCellPositionGenerator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackAdjacentDropCellPositionGenerator__m_getFirstNonRoadAdjacentCellPosition_2__pII i64 i64 i64 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__m_getFirstNonRoadAdjacentCellPosition_2__pII (this p_column p_row)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    local l_nonRoadGeographicMapCellPosition : i64 = (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions this) 0:i64 (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (ji ((deref l_row) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions this) 1:i64 (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (ji ((deref l_row) + 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions this) 2:i64 (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((deref l_column) - 1:i64)) (deref l_row)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions this) 3:i64 (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((deref l_column) + 1:i64)) (deref l_row)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_baseRaceTrackGeographicMap : i64 = (RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap this)
    local l_raceTrackGeographicMapCellTypeFactory : i64 = (jm_getGeographicMapCellTypeFactory_0 (deref l_baseRaceTrackGeographicMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = 0:i64
    local l_raceTrackGeographicMapCellType : i64 = 0:i64
    local l_index : i64 = (jr_alen (RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions this))
    local jfirst_N75534 : bool = true
    loop ()
        jfirst_N75534 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_geographicMapCellPosition = (jr_aget (RaceTrackAdjacentDropCellPositionGenerator__uget_surroundingCellPositions this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_raceTrackGeographicMapCellType = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap this) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isPath_1__hO__xRaceTrackGeographicMapCellType (deref l_raceTrackGeographicMapCellTypeFactory) (deref l_raceTrackGeographicMapCellType))))
            l_nonRoadGeographicMapCellPosition = (deref l_geographicMapCellPosition)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_nonRoadGeographicMapCellPosition)
# jsig RaceTrackAdjacentDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap i64 i64 i64 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__m_update_2__pOO__xAllBinaryGameLayerManager_BasicGeographicMap (this p_allBinaryGameLayerManager p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (jm_put_2__hUO (RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable this) (AllBinaryGameLayerManager__sget_ID) (deref l_allBinaryGameLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackDropCellPositionGenerator__m_update_2__hOO__xAllBinaryGameLayerManager_BasicGeographicMap this (deref l_allBinaryGameLayerManager) (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackAdjacentDropCellPositionGenerator__m_drop_2__pOI__xAllBinaryLayerManager_int i64 i64 i64 -> i64
fn RaceTrackAdjacentDropCellPositionGenerator__m_drop_2__pOI__xAllBinaryLayerManager_int (this p_allBinaryLayerManager p_index)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    let p_index = (jI p_index)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_index : i64 = p_index
    local l_geographicMapCellPosition : i64 = (jm_get_1__hI (RaceTrackAdjacentDropCellPositionGenerator__uget_list this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_randomGeographicMapCellPosition : i64 = (jm_getFirstNonRoadAdjacentCellPosition_2__hII this (jm_getColumn_0 (deref l_geographicMapCellPosition)) (jm_getRow_0 (deref l_geographicMapCellPosition)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_randomGeographicMapCellPosition) == 0:i64)))
        return 0:i64
    local l_dropCellPositionHistory : i64 = (DropCellPositionHistory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isCellPositionWithDrop_1__hO__xGeographicMapCellPosition (deref l_dropCellPositionHistory) (deref l_geographicMapCellPosition))))
        local l_direction : i64 = (jm_getDirectionFromCellPositionToAdjacentCellPosition_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (RaceTrackAdjacentDropCellPositionGenerator__uget_geographicMapDirectionUtil this) (deref l_randomGeographicMapCellPosition) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_objectCanBeNull : i64 = (jm_get_1__hU (RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable this) (jgetf_ID (RaceTrackAdjacentDropCellPositionGenerator__uget_groupCommonFactory this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_objectCanBeNull) != 0:i64)))
            _;
        else
            (jm_put_2__hUU (RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable this) (jgetf_ID (RaceTrackAdjacentDropCellPositionGenerator__uget_groupCommonFactory this)) (jgetf_NONE_ARRAY (BasicGroupFactory__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_put_2__hSO__xString_Direction (RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable this) (jgetf_NAME (DirectionFactory__s_getInstance_0)) (deref l_direction))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_point : i64 = (jm_getPoint_0 (deref l_randomGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_x : i64 = (jm_getX_0 (deref l_point))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_y : i64 = (jm_getY_0 (deref l_point))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_z : i64 = (jm_getZ_0 (deref l_point))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_layerInterface : i64 = (jm_getNextInstance_4__hOIII__xABHashtable_int_int_int (jm_getRandomInstance_0 (RaceTrackAdjacentDropLayerFactory__s_getInstance_0)) (RaceTrackAdjacentDropCellPositionGenerator__uget_hashtable this) (deref l_x) (deref l_y) (deref l_z))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_baseRaceTrackGeographicMap : i64 = (RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap this)
        local l_list : i64 = (jm_getAll_4__hOOOO__xBaseRaceTrackGeographicMap_GeographicMapCellPosition_AllBinaryLayer_BasicArrayListD (RaceTrackAdjacentDropCellPositionGenerator__uget_layerCoveringCellPositionsUtil this) (deref l_baseRaceTrackGeographicMap) (deref l_randomGeographicMapCellPosition) (deref l_layerInterface) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList (deref l_dropCellPositionHistory) (deref l_list)))
            return 0:i64
        local l_geographicMapCellType : i64 = 0:i64
        local l_index2 : i64 = (jm_size_0 (deref l_list))
        local jfirst_N77290 : bool = true
        loop ()
            jfirst_N77290 = false
            if (not (jt (jb ((do (l_index2 = (ji ((deref l_index2) - 1:i64))) (deref l_index2)) >= 0:i64))))
                break;
            l_geographicMapCellType = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMap this) (jm_get_1__hI (deref l_list) (deref l_index2)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_isPath_1__hO__xGeographicMapCellType (RaceTrackAdjacentDropCellPositionGenerator__uget_raceTrackGeographicMapCellTypeFactory this) (deref l_geographicMapCellType)))
                return 0:i64
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_addAll_2__hOO__xBasicArrayList_AllBinaryLayer (deref l_dropCellPositionHistory) (deref l_list) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1 (deref l_allBinaryLayerManager) (jr_strOf (deref l_layerInterface)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

