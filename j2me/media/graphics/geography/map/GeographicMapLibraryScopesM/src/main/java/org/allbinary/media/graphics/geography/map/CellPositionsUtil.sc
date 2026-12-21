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
# jpackage org.allbinary.media.graphics.geography.map
# jclass CellPositionsUtil extends Object
# jfield CellPositionsUtil reusableSingleThreadedSurroundingList surroundArray
global CellPositionsUtil__sinit = 0:i64
global CellPositionsUtil__sv_instance = 0:i64
# jsig CellPositionsUtil__sget_instance -> i64
fn CellPositionsUtil__sget_instance ()
    returning i64
    (CellPositionsUtil__clinit)
    return (deref CellPositionsUtil__sv_instance)
# jsig CellPositionsUtil__sset_instance i64 -> i64
fn CellPositionsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CellPositionsUtil__clinit)
    CellPositionsUtil__sv_instance = v
    return v
# jsig CellPositionsUtil__clinit -> i64
fn CellPositionsUtil__clinit ()
    returning i64
    if ((deref CellPositionsUtil__sinit) != 0:i64)
        return 0:i64
    CellPositionsUtil__sinit = 1:i64
    (Object__clinit)
    CellPositionsUtil__sv_instance = (CellPositionsUtil__new_0)
    return 0:i64
# jsig CellPositionsUtil__initFields i64 -> i64
fn CellPositionsUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CellPositionsUtil__uset_reusableSingleThreadedSurroundingList this (BasicArrayListS__new_1 8:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPositionsUtil__uset_surroundArray this (do (let ja9 = (jr_newArray 8:i64)) (jr_aput ja9 0:i64 (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 -1:i64) (jr_aput ja1 1:i64 -1:i64) ja1)) (jr_aput ja9 1:i64 (do (let ja2 = (jr_newArray 2:i64)) (jr_aput ja2 0:i64 0:i64) (jr_aput ja2 1:i64 -1:i64) ja2)) (jr_aput ja9 2:i64 (do (let ja3 = (jr_newArray 2:i64)) (jr_aput ja3 0:i64 1:i64) (jr_aput ja3 1:i64 -1:i64) ja3)) (jr_aput ja9 3:i64 (do (let ja4 = (jr_newArray 2:i64)) (jr_aput ja4 0:i64 -1:i64) (jr_aput ja4 1:i64 1:i64) ja4)) (jr_aput ja9 4:i64 (do (let ja5 = (jr_newArray 2:i64)) (jr_aput ja5 0:i64 0:i64) (jr_aput ja5 1:i64 1:i64) ja5)) (jr_aput ja9 5:i64 (do (let ja6 = (jr_newArray 2:i64)) (jr_aput ja6 0:i64 1:i64) (jr_aput ja6 1:i64 1:i64) ja6)) (jr_aput ja9 6:i64 (do (let ja7 = (jr_newArray 2:i64)) (jr_aput ja7 0:i64 1:i64) (jr_aput ja7 1:i64 0:i64) ja7)) (jr_aput ja9 7:i64 (do (let ja8 = (jr_newArray 2:i64)) (jr_aput ja8 0:i64 -1:i64) (jr_aput ja8 1:i64 0:i64) ja8)) ja9))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CellPositionsUtil__init_0 i64 -> i64
fn CellPositionsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CellPositionsUtil__initFields this)
# jsig CellPositionsUtil__new_0 -> i64
fn CellPositionsUtil__new_0 ()
    returning i64
    (CellPositionsUtil__clinit)
    local this : i64 = (jnew (deref jcid_CellPositionsUtil) (deref jsize_CellPositionsUtil))
    (CellPositionsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CellPositionsUtil__s_getInstance_0 -> i64
fn CellPositionsUtil__s_getInstance_0 ()
    returning i64
    (CellPositionsUtil__clinit)
    return (CellPositionsUtil__sget_instance)
# jsig CellPositionsUtil__m_getAll_5__pOOIIO__xBasicGeographicMap_GeographicMapCellPosition_int_int_BasicArrayList i64 i64 i64 i64 i64 i64 -> i64
fn CellPositionsUtil__m_getAll_5__pOOIIO__xBasicGeographicMap_GeographicMapCellPosition_int_int_BasicArrayList (this p_geographicMapInterface p_topRightGeographicMapCellPosition p_columns p_rows p_reusableList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_topRightGeographicMapCellPosition = (jI p_topRightGeographicMapCellPosition)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    let p_reusableList = (jI p_reusableList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_topRightGeographicMapCellPosition : i64 = p_topRightGeographicMapCellPosition
    local l_columns : i64 = p_columns
    local l_rows : i64 = p_rows
    local l_reusableList : i64 = p_reusableList
    (jm_clear_0 (deref l_reusableList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_lastColumn : i64 = (ji ((jm_getColumn_0 (deref l_topRightGeographicMapCellPosition)) + (deref l_columns)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_lastRow : i64 = (ji ((jm_getRow_0 (deref l_topRightGeographicMapCellPosition)) + (deref l_rows)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (jb ((deref l_columns) > 1:i64))) and (jt (jb ((deref l_lastColumn) > (jm_getColumns_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))))))))) or (jt (jb ((jt (jb ((deref l_rows) > 1:i64))) and (jt (jb ((deref l_lastRow) > (jm_getRows_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))))))))))))
        return (deref l_reusableList)
    local l_rowIndex : i64 = 0:i64
    local jfirst_N69417 : bool = true
    loop ()
        if (not (deref jfirst_N69417))
            l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
            _;
        jfirst_N69417 = false
        if (not (jt (jb ((deref l_rowIndex) < (deref l_rows)))))
            break;
        local l_columnIndex : i64 = 0:i64
        local jfirst_N69425 : bool = true
        loop ()
            if (not (deref jfirst_N69425))
                l_columnIndex = (ji ((deref l_columnIndex) + 1:i64))
                _;
            jfirst_N69425 = false
            if (not (jt (jb ((deref l_columnIndex) < (deref l_columns)))))
                break;
            local l_geographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((jm_getColumn_0 (deref l_topRightGeographicMapCellPosition)) + (deref l_columnIndex))) (ji ((jm_getRow_0 (deref l_topRightGeographicMapCellPosition)) + (deref l_rowIndex))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_reusableList)
# jsig CellPositionsUtil__m_getAllSurrounding_3__pOOO__xBasicGeographicMap_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn CellPositionsUtil__m_getAllSurrounding_3__pOOO__xBasicGeographicMap_BasicArrayList_BasicArrayList (this p_geographicMapInterface p_occupyList p_reusableList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_occupyList = (jI p_occupyList)
    let p_reusableList = (jI p_reusableList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_occupyList : i64 = p_occupyList
    local l_reusableList : i64 = p_reusableList
    (jm_clear_0 (deref l_reusableList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_occupyList)) - 1:i64))
    local jfirst_N69957 : bool = true
    loop ()
        if (not (deref jfirst_N69957))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69957 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_layerGeographicMapCellPosition : i64 = (jm_get_1__hI (deref l_occupyList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_surroundingGeographicMapCellPositionList : i64 = (jm_getAllSurroundingAt_3__hOOO this (deref l_geographicMapInterface) (deref l_layerGeographicMapCellPosition) (CellPositionsUtil__uget_reusableSingleThreadedSurroundingList this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = (ji ((jm_size_0 (deref l_surroundingGeographicMapCellPositionList)) - 1:i64))
        local jfirst_N70113 : bool = true
        loop ()
            if (not (deref jfirst_N70113))
                l_index2 = (ji ((deref l_index2) - 1:i64))
                _;
            jfirst_N70113 = false
            if (not (jt (jb ((deref l_index2) >= 0:i64))))
                break;
            local l_geographicMapCellPosition : i64 = (jm_get_1__hI (deref l_surroundingGeographicMapCellPositionList) (deref l_index2))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_geographicMapCellPosition)))) and (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_occupyList) (deref l_geographicMapCellPosition)))))))
                (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_geographicMapCellPosition))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_reusableList)
# jsig CellPositionsUtil__m_getAllSurroundingAt_3__pOOO__xBasicGeographicMap_GeographicMapCellPosition_BasicArrayList i64 i64 i64 i64 -> i64
fn CellPositionsUtil__m_getAllSurroundingAt_3__pOOO__xBasicGeographicMap_GeographicMapCellPosition_BasicArrayList (this p_geographicMapInterface p_layerGeographicMapCellPosition p_reusableSurroundingList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_layerGeographicMapCellPosition = (jI p_layerGeographicMapCellPosition)
    let p_reusableSurroundingList = (jI p_reusableSurroundingList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_layerGeographicMapCellPosition : i64 = p_layerGeographicMapCellPosition
    local l_reusableSurroundingList : i64 = p_reusableSurroundingList
    (jm_clear_0 (deref l_reusableSurroundingList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_row : i64 = 0:i64
    local l_column : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70967 : bool = true
    loop ()
        if (not (deref jfirst_N70967))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70967 = false
        if (not (jt (jb ((deref l_index) < 8:i64))))
            break;
        l_column = (ji ((jm_getColumn_0 (deref l_layerGeographicMapCellPosition)) + (jr_aget (jr_aget (CellPositionsUtil__uget_surroundArray this) (deref l_index)) 0:i64)))
        if ((deref jexc) != 0:i64)
            break;
        l_row = (ji ((jm_getRow_0 (deref l_layerGeographicMapCellPosition)) + (jr_aget (jr_aget (CellPositionsUtil__uget_surroundArray this) (deref l_index)) 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isOnTileLayer_2__hII (deref l_tiledLayer) (deref l_column) (deref l_row)))
            local l_geographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (deref l_row))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableSurroundingList) (deref l_geographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_reusableSurroundingList)

