#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.game.layer.geological.resources
# jclass GeologicalGeographicMapCellPositionFactory extends Object implements GeographicMapCellPositionFactoryInterface
# jfield GeologicalGeographicMapCellPositionFactory resourcePerMapCellType
global GeologicalGeographicMapCellPositionFactory__sinit = 0:i64
# jsig GeologicalGeographicMapCellPositionFactory__clinit -> i64
fn GeologicalGeographicMapCellPositionFactory__clinit ()
    returning i64
    if ((deref GeologicalGeographicMapCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    GeologicalGeographicMapCellPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeologicalGeographicMapCellPositionFactory__initFields i64 -> i64
fn GeologicalGeographicMapCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeologicalGeographicMapCellPositionFactory__init_1 i64 i64 -> i64
fn GeologicalGeographicMapCellPositionFactory__init_1 (this p_resourcePerMapCellType)
    returning i64
    let this = (jI this)
    let p_resourcePerMapCellType = (jI p_resourcePerMapCellType)
    local l_resourcePerMapCellType : i64 = p_resourcePerMapCellType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeologicalGeographicMapCellPositionFactory__initFields this)
    (GeologicalGeographicMapCellPositionFactory__uset_resourcePerMapCellType this (deref l_resourcePerMapCellType))
    return 0:i64
# jsig GeologicalGeographicMapCellPositionFactory__new_1 i64 -> i64
fn GeologicalGeographicMapCellPositionFactory__new_1 (p_resourcePerMapCellType)
    returning i64
    let p_resourcePerMapCellType = (jI p_resourcePerMapCellType)
    (GeologicalGeographicMapCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_GeologicalGeographicMapCellPositionFactory) (deref jsize_GeologicalGeographicMapCellPositionFactory))
    (GeologicalGeographicMapCellPositionFactory__init_1 (deref this) p_resourcePerMapCellType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeologicalGeographicMapCellPositionFactory__m_getInstance_7__pOIIIIII__xBasicGeographicMap_int_int_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeologicalGeographicMapCellPositionFactory__m_getInstance_7__pOIIIIII__xBasicGeographicMap_int_int_int_int_int_int (this p_geographicMapInterface p_i_column p_i_row p_columns p_rows p_width p_height)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    local l_columns : i64 = p_columns
    local l_rows : i64 = p_rows
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resources : i64 = (ji ((jr_aget (GeologicalGeographicMapCellPositionFactory__uget_resourcePerMapCellType this) (jm_getCell_2__hII (deref l_tiledLayer) (deref l_i_column) (deref l_i_row))) + (jm_getAbsoluteNextInt_1__hI (MyRandomFactory__s_getInstance_0) 1000:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeologicalGeographicMapCellPosition__new_7 (deref l_i_column) (deref l_i_row) (deref l_columns) (deref l_rows) (deref l_width) (deref l_height) (GeologicalResource__new_1 (deref l_resources)))

