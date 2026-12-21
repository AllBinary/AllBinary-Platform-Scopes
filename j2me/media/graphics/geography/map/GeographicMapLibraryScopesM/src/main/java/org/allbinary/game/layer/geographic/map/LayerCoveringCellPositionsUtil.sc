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
# jpackage org.allbinary.game.layer.geographic.map
# jclass LayerCoveringCellPositionsUtil extends Object
# jfield LayerCoveringCellPositionsUtil cellPositionsUtil
global LayerCoveringCellPositionsUtil__sinit = 0:i64
global LayerCoveringCellPositionsUtil__sv_instance = 0:i64
# jsig LayerCoveringCellPositionsUtil__sget_instance -> i64
fn LayerCoveringCellPositionsUtil__sget_instance ()
    returning i64
    (LayerCoveringCellPositionsUtil__clinit)
    return (deref LayerCoveringCellPositionsUtil__sv_instance)
# jsig LayerCoveringCellPositionsUtil__sset_instance i64 -> i64
fn LayerCoveringCellPositionsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerCoveringCellPositionsUtil__clinit)
    LayerCoveringCellPositionsUtil__sv_instance = v
    return v
# jsig LayerCoveringCellPositionsUtil__clinit -> i64
fn LayerCoveringCellPositionsUtil__clinit ()
    returning i64
    if ((deref LayerCoveringCellPositionsUtil__sinit) != 0:i64)
        return 0:i64
    LayerCoveringCellPositionsUtil__sinit = 1:i64
    (Object__clinit)
    LayerCoveringCellPositionsUtil__sv_instance = (LayerCoveringCellPositionsUtil__new_0)
    return 0:i64
# jsig LayerCoveringCellPositionsUtil__initFields i64 -> i64
fn LayerCoveringCellPositionsUtil__initFields (this)
    returning i64
    let this = (jI this)
    (LayerCoveringCellPositionsUtil__uset_cellPositionsUtil this (CellPositionsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerCoveringCellPositionsUtil__init_0 i64 -> i64
fn LayerCoveringCellPositionsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerCoveringCellPositionsUtil__initFields this)
# jsig LayerCoveringCellPositionsUtil__new_0 -> i64
fn LayerCoveringCellPositionsUtil__new_0 ()
    returning i64
    (LayerCoveringCellPositionsUtil__clinit)
    local this : i64 = (jnew (deref jcid_LayerCoveringCellPositionsUtil) (deref jsize_LayerCoveringCellPositionsUtil))
    (LayerCoveringCellPositionsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerCoveringCellPositionsUtil__s_getInstance_0 -> i64
fn LayerCoveringCellPositionsUtil__s_getInstance_0 ()
    returning i64
    (LayerCoveringCellPositionsUtil__clinit)
    return (LayerCoveringCellPositionsUtil__sget_instance)
# jsig LayerCoveringCellPositionsUtil__m_getAllXY_5__pOOIIO__xBasicGeographicMap_AllBinaryLayer_int_int_BasicArrayList i64 i64 i64 i64 i64 i64 -> i64
fn LayerCoveringCellPositionsUtil__m_getAllXY_5__pOOIIO__xBasicGeographicMap_AllBinaryLayer_int_int_BasicArrayList (this p_geographicMapInterface p_layerInterface p_x p_y p_reusableList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_layerInterface = (jI p_layerInterface)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_reusableList = (jI p_reusableList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_layerInterface : i64 = p_layerInterface
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_reusableList : i64 = p_reusableList
    local l_topLeftGeographicMapCellPosition : i64 = (jm_getCellPositionAtXY_2__hII (deref l_geographicMapInterface) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getAll_4__hOOOO__xBasicGeographicMap_GeographicMapCellPosition_AllBinaryLayer_BasicArrayList this (deref l_geographicMapInterface) (deref l_topLeftGeographicMapCellPosition) (deref l_layerInterface) (deref l_reusableList))
# jsig LayerCoveringCellPositionsUtil__m_getAll_4__pOOOO__xBasicGeographicMap_GeographicMapCellPosition_AllBinaryLayer_BasicArrayList i64 i64 i64 i64 i64 -> i64
fn LayerCoveringCellPositionsUtil__m_getAll_4__pOOOO__xBasicGeographicMap_GeographicMapCellPosition_AllBinaryLayer_BasicArrayList (this p_geographicMapInterface p_topLeftGeographicMapCellPosition p_layerInterface p_reusableList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_topLeftGeographicMapCellPosition = (jI p_topLeftGeographicMapCellPosition)
    let p_layerInterface = (jI p_layerInterface)
    let p_reusableList = (jI p_reusableList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_topLeftGeographicMapCellPosition : i64 = p_topLeftGeographicMapCellPosition
    local l_layerInterface : i64 = p_layerInterface
    local l_reusableList : i64 = p_reusableList
    (jm_clear_0 (deref l_reusableList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columns : i64 = (jidiv (jm_getWidth_0 (deref l_layerInterface)) (jm_getCellWidth_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rows : i64 = (jidiv (jm_getHeight_0 (deref l_layerInterface)) (jm_getCellHeight_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_columns) == 0:i64)))
        l_columns = 1:i64
        _;
    if (jt (jb ((deref l_rows) == 0:i64)))
        l_rows = 1:i64
        _;
    return (jm_getAll_5__hOOIIO__xBasicGeographicMap_GeographicMapCellPosition_int_int_BasicArrayList (LayerCoveringCellPositionsUtil__uget_cellPositionsUtil this) (deref l_geographicMapInterface) (deref l_topLeftGeographicMapCellPosition) (deref l_columns) (deref l_rows) (deref l_reusableList))

