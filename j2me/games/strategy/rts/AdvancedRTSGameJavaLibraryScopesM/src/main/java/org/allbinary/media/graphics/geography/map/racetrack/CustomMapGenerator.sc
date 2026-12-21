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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass CustomMapGenerator extends CustomMapGeneratorBase
# jfield CustomMapGenerator customMapArray raceTrackGeographicMap geographicMapCellTypeFactory dropCellPositionHistory
global CustomMapGenerator__sinit = 0:i64
# jsig CustomMapGenerator__clinit -> i64
fn CustomMapGenerator__clinit ()
    returning i64
    if ((deref CustomMapGenerator__sinit) != 0:i64)
        return 0:i64
    CustomMapGenerator__sinit = 1:i64
    (CustomMapGeneratorBase__clinit)
    return 0:i64
# jsig CustomMapGenerator__initFields i64 -> i64
fn CustomMapGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (CustomMapGenerator__uset_dropCellPositionHistory this (DropCellPositionHistory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomMapGenerator__init_1 i64 i64 -> i64
fn CustomMapGenerator__init_1 (this p_raceTrackGeographicMap)
    returning i64
    let this = (jI this)
    let p_raceTrackGeographicMap = (jI p_raceTrackGeographicMap)
    local l_raceTrackGeographicMap : i64 = p_raceTrackGeographicMap
    (CustomMapGeneratorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomMapGenerator__initFields this)
    (CustomMapGenerator__uset_raceTrackGeographicMap this (deref l_raceTrackGeographicMap))
    (CustomMapGenerator__uset_geographicMapCellTypeFactory this (jm_getGeographicMapCellTypeFactory_0 (CustomMapGenerator__uget_raceTrackGeographicMap this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mapArray : i64 = (jm_getMapArray_0 (jm_getRaceTrackData_0 (deref l_raceTrackGeographicMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (jr_aget (deref l_mapArray) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomMapGenerator__uset_customMapArray this (jr_newArray2 (jr_alen (deref l_mapArray)) (deref l_size2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jr_alen (deref l_mapArray)) != (jr_alen (CustomMapGenerator__uget_customMapArray this))))) or (jt (jb ((jr_alen (jr_aget (deref l_mapArray) 0:i64)) != (jr_alen (jr_aget (CustomMapGenerator__uget_customMapArray this) 0:i64))))))))
        (jthrow (Exception__new_1 (jr_str "Array Incorrect")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CustomMapGenerator__new_1 i64 -> i64
fn CustomMapGenerator__new_1 (p_raceTrackGeographicMap)
    returning i64
    let p_raceTrackGeographicMap = (jI p_raceTrackGeographicMap)
    (CustomMapGenerator__clinit)
    local this : i64 = (jnew (deref jcid_CustomMapGenerator) (deref jsize_CustomMapGenerator))
    (CustomMapGenerator__init_1 (deref this) p_raceTrackGeographicMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomMapGenerator__m_copyMapIntoCustomMap_0 i64 -> i64
fn CustomMapGenerator__m_copyMapIntoCustomMap_0 (this)
    returning i64
    let this = (jI this)
    local l_mapArray : i64 = (jm_getMapArray_0 (jm_getRaceTrackData_0 (CustomMapGenerator__uget_raceTrackGeographicMap this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_startIndex2 : i64 = (ji ((jr_alen (jr_aget (deref l_mapArray) 0:i64)) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (deref l_mapArray)) - 1:i64))
    local jfirst_N77459 : bool = true
    loop ()
        if (not (deref jfirst_N77459))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N77459 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_index2 : i64 = (deref l_startIndex2)
        local jfirst_N77467 : bool = true
        loop ()
            if (not (deref jfirst_N77467))
                l_index2 = (ji ((deref l_index2) - 1:i64))
                _;
            jfirst_N77467 = false
            if (not (jt (jb ((deref l_index2) >= 0:i64))))
                break;
            (jr_aset (jr_aget (CustomMapGenerator__uget_customMapArray this) (deref l_index)) (deref l_index2) (jm_getCustomType_3__hIIU this (deref l_index2) (deref l_index) (jr_aget (jr_aget (deref l_mapArray) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomMapGenerator__m_getCustomType_3__pIII i64 i64 i64 i64 -> i64
fn CustomMapGenerator__m_getCustomType_3__pIII (this p_column p_row p_currentType)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_currentType = (jI p_currentType)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    local l_currentType : i64 = p_currentType
    local l_emptyType : i64 = (jm_getEmptyType_0 (CustomMapGenerator__uget_geographicMapCellTypeFactory this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (CustomMapGenerator__uget_raceTrackGeographicMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (deref l_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isCellPositionWithDrop_1__hO__xCellPosition (CustomMapGenerator__uget_dropCellPositionHistory this) (deref l_cellPosition)))
        local l_layer : i64 = (jm_getLayerInterface_1__hO__xCellPosition (CustomMapGenerator__uget_dropCellPositionHistory this) (deref l_cellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_layer) == (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))))
            return (deref l_emptyType)
        local l_rtsLayer : i64 = (deref l_layer)
        if (jt (jnot (jb ((jm_getType_0 (deref l_rtsLayer)) == (WaypointLayer__s_getStaticType_0)))))
            return (deref l_emptyType)
        _;
    return (deref l_currentType)
# jsig CustomMapGenerator__m_getCustomMapArray_0 i64 -> i64
fn CustomMapGenerator__m_getCustomMapArray_0 (this)
    returning i64
    let this = (jI this)
    return (CustomMapGenerator__uget_customMapArray this)

