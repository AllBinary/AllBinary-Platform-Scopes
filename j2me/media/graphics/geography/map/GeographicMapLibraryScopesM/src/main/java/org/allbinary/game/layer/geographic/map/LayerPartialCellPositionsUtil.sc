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
# jclass LayerPartialCellPositionsUtil extends Object
global LayerPartialCellPositionsUtil__sinit = 0:i64
global LayerPartialCellPositionsUtil__sv_instance = 0:i64
# jsig LayerPartialCellPositionsUtil__sget_instance -> i64
fn LayerPartialCellPositionsUtil__sget_instance ()
    returning i64
    (LayerPartialCellPositionsUtil__clinit)
    return (deref LayerPartialCellPositionsUtil__sv_instance)
# jsig LayerPartialCellPositionsUtil__sset_instance i64 -> i64
fn LayerPartialCellPositionsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerPartialCellPositionsUtil__clinit)
    LayerPartialCellPositionsUtil__sv_instance = v
    return v
# jsig LayerPartialCellPositionsUtil__clinit -> i64
fn LayerPartialCellPositionsUtil__clinit ()
    returning i64
    if ((deref LayerPartialCellPositionsUtil__sinit) != 0:i64)
        return 0:i64
    LayerPartialCellPositionsUtil__sinit = 1:i64
    (Object__clinit)
    LayerPartialCellPositionsUtil__sv_instance = (LayerPartialCellPositionsUtil__new_0)
    return 0:i64
# jsig LayerPartialCellPositionsUtil__initFields i64 -> i64
fn LayerPartialCellPositionsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerPartialCellPositionsUtil__init_0 i64 -> i64
fn LayerPartialCellPositionsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerPartialCellPositionsUtil__initFields this)
# jsig LayerPartialCellPositionsUtil__new_0 -> i64
fn LayerPartialCellPositionsUtil__new_0 ()
    returning i64
    (LayerPartialCellPositionsUtil__clinit)
    local this : i64 = (jnew (deref jcid_LayerPartialCellPositionsUtil) (deref jsize_LayerPartialCellPositionsUtil))
    (LayerPartialCellPositionsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerPartialCellPositionsUtil__m_getAll_3__pOOO__xBasicGeographicMap_AllBinaryLayer_BasicArrayList i64 i64 i64 i64 -> i64
fn LayerPartialCellPositionsUtil__m_getAll_3__pOOO__xBasicGeographicMap_AllBinaryLayer_BasicArrayList (this p_geographicMapInterface p_layerInterface p_reusableList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_layerInterface = (jI p_layerInterface)
    let p_reusableList = (jI p_reusableList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_layerInterface : i64 = p_layerInterface
    local l_reusableList : i64 = p_reusableList
    (jm_clear_0 (deref l_reusableList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_topLeftGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (jm_getXP_0 (deref l_layerInterface)) (jm_getYP_0 (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_topRightGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (ji ((jm_getXP_0 (deref l_layerInterface)) + (jm_getWidth_0 (deref l_layerInterface)))) (jm_getYP_0 (deref l_layerInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bottomLeftGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (jm_getXP_0 (deref l_layerInterface)) (ji ((jm_getYP_0 (deref l_layerInterface)) + (jm_getHeight_0 (deref l_layerInterface)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bottomRightGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (ji ((jm_getXP_0 (deref l_layerInterface)) + (jm_getWidth_0 (deref l_layerInterface)))) (ji ((jm_getYP_0 (deref l_layerInterface)) + (jm_getHeight_0 (deref l_layerInterface)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_topLeftGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_topLeftGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((deref l_topRightGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jb ((deref l_topLeftGeographicMapCellPosition) != (deref l_topRightGeographicMapCellPosition)))))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_topRightGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((deref l_bottomLeftGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomLeftGeographicMapCellPosition)))))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomLeftGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((deref l_bottomRightGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomRightGeographicMapCellPosition)))))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomRightGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_reusableList)
# jsig LayerPartialCellPositionsUtil__m_getAllDXY_5__pOOIIO__xBasicGeographicMap_AllBinaryLayer_int_int_BasicArrayList i64 i64 i64 i64 i64 i64 -> i64
fn LayerPartialCellPositionsUtil__m_getAllDXY_5__pOOIIO__xBasicGeographicMap_AllBinaryLayer_int_int_BasicArrayList (this p_geographicMapInterface p_layerInterface p_dx p_dy p_reusableList)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_layerInterface = (jI p_layerInterface)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_reusableList = (jI p_reusableList)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_layerInterface : i64 = p_layerInterface
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_reusableList : i64 = p_reusableList
    (jm_clear_0 (deref l_reusableList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_topLeftGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (ji ((jm_getXP_0 (deref l_layerInterface)) + (deref l_dx))) (ji ((jm_getYP_0 (deref l_layerInterface)) + (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_topRightGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (ji ((ji ((jm_getXP_0 (deref l_layerInterface)) + (jm_getWidth_0 (deref l_layerInterface)))) + (deref l_dx))) (ji ((jm_getYP_0 (deref l_layerInterface)) + (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bottomLeftGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (ji ((jm_getXP_0 (deref l_layerInterface)) + (deref l_dx))) (ji ((ji ((jm_getYP_0 (deref l_layerInterface)) + (jm_getHeight_0 (deref l_layerInterface)))) + (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bottomRightGeographicMapCellPosition : i64 = (jm_getCellPositionAtXYNoThrow_2__hII (deref l_geographicMapInterface) (ji ((ji ((jm_getXP_0 (deref l_layerInterface)) + (jm_getWidth_0 (deref l_layerInterface)))) + (deref l_dx))) (ji ((ji ((jm_getYP_0 (deref l_layerInterface)) + (jm_getHeight_0 (deref l_layerInterface)))) + (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_topLeftGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_topLeftGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((deref l_topRightGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jb ((deref l_topLeftGeographicMapCellPosition) != (deref l_topRightGeographicMapCellPosition)))))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_topRightGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((deref l_bottomLeftGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomLeftGeographicMapCellPosition)))))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomLeftGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jt (jb ((deref l_bottomRightGeographicMapCellPosition) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)))) and (jt (jnot (jm_contains_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomRightGeographicMapCellPosition)))))))
        (jm_add_1__hO__xGeographicMapCellPosition (deref l_reusableList) (deref l_bottomRightGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_reusableList)
# jsig LayerPartialCellPositionsUtil__s_getInstance_0 -> i64
fn LayerPartialCellPositionsUtil__s_getInstance_0 ()
    returning i64
    (LayerPartialCellPositionsUtil__clinit)
    return (LayerPartialCellPositionsUtil__sget_instance)

