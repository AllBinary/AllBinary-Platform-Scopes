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
# jclass GeographicMapCellPositionTracking extends Object
# jfield GeographicMapCellPositionTracking currentGeographicMapCellPosition previousGeographicMapCellPosition newGeographicMapCellPosition currentCellType
global GeographicMapCellPositionTracking__sinit = 0:i64
# jsig GeographicMapCellPositionTracking__clinit -> i64
fn GeographicMapCellPositionTracking__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionTracking__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionTracking__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeographicMapCellPositionTracking__initFields i64 -> i64
fn GeographicMapCellPositionTracking__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPositionTracking__uset_currentGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionTracking__uset_previousGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionTracking__uset_newGeographicMapCellPosition this (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionTracking__uset_currentCellType this (GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionTracking__init_0 i64 -> i64
fn GeographicMapCellPositionTracking__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPositionTracking__initFields this)
    return 0:i64
# jsig GeographicMapCellPositionTracking__new_0 -> i64
fn GeographicMapCellPositionTracking__new_0 ()
    returning i64
    (GeographicMapCellPositionTracking__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionTracking) (deref jsize_GeographicMapCellPositionTracking))
    (GeographicMapCellPositionTracking__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionTracking__m_getCurrentOverCellType_1__pO__xBasicGeographicMap i64 i64 -> i64
fn GeographicMapCellPositionTracking__m_getCurrentOverCellType_1__pO__xBasicGeographicMap (this p_geographicMap)
    returning i64
    let this = (jI this)
    let p_geographicMap = (jI p_geographicMap)
    local l_geographicMap : i64 = p_geographicMap
    local l_geographicMapCellPosition : i64 = (GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition this)
    if (jt (jb ((deref l_geographicMapCellPosition) != (GeographicMapCellPositionTracking__uget_previousGeographicMapCellPosition this))))
        (GeographicMapCellPositionTracking__uset_currentCellType this (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (deref l_geographicMap) (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GeographicMapCellPositionTracking__uget_currentCellType this)
# jsig GeographicMapCellPositionTracking__m_updateStart_2__pOO__xAllBinaryGameCanvasInterface_AllBinaryLayer i64 i64 i64 -> i64
fn GeographicMapCellPositionTracking__m_updateStart_2__pOO__xAllBinaryGameCanvasInterface_AllBinaryLayer (this p_gameCanvasInterface p_layer)
    returning i64
    let this = (jI this)
    let p_gameCanvasInterface = (jI p_gameCanvasInterface)
    let p_layer = (jI p_layer)
    local l_gameCanvasInterface : i64 = p_gameCanvasInterface
    local l_layer : i64 = p_layer
    if (jt (jb ((deref l_gameCanvasInterface) != (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION))))
        local l_geographicMapCompositeInterface : i64 = (jm_getLayerManager_0 (deref l_gameCanvasInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (GeographicMapCellPositionTracking__uset_newGeographicMapCellPosition this (jm_getCellPositionAtXY_2__hII (deref l_geographicMapInterface) (ji ((jm_getXP_0 (deref l_layer)) + (jm_getHalfWidth_0 (deref l_layer)))) (ji ((jm_getYP_0 (deref l_layer)) + (jm_getHalfHeight_0 (deref l_layer))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((GeographicMapCellPositionTracking__uget_newGeographicMapCellPosition this) != (GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition this))))
            (GeographicMapCellPositionTracking__uset_currentGeographicMapCellPosition this (GeographicMapCellPositionTracking__uget_newGeographicMapCellPosition this))
            return 1:i64
        _;
    return 0:i64
# jsig GeographicMapCellPositionTracking__m_updateEnd_0 i64 -> i64
fn GeographicMapCellPositionTracking__m_updateEnd_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition this) != (GeographicMapCellPositionTracking__uget_previousGeographicMapCellPosition this))))
        (GeographicMapCellPositionTracking__uset_previousGeographicMapCellPosition this (GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition this))
        return 1:i64
    return 0:i64
# jsig GeographicMapCellPositionTracking__m_getPreviousGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPositionTracking__m_getPreviousGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPositionTracking__uget_previousGeographicMapCellPosition this)
# jsig GeographicMapCellPositionTracking__m_getCurrentGeographicMapCellPosition_0 i64 -> i64
fn GeographicMapCellPositionTracking__m_getCurrentGeographicMapCellPosition_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition this)

