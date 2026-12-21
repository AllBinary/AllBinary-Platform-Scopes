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
# jclass SimpleGeographicMapCellPositionFactory extends Object implements GeographicMapCellPositionFactoryInterface
global SimpleGeographicMapCellPositionFactory__sinit = 0:i64
global SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION = 0:i64
# jsig SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION -> i64
fn SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION ()
    returning i64
    (SimpleGeographicMapCellPositionFactory__clinit)
    return (deref SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig SimpleGeographicMapCellPositionFactory__sset_NULL_GEOGRAPHIC_MAP_CELL_POSITION i64 -> i64
fn SimpleGeographicMapCellPositionFactory__sset_NULL_GEOGRAPHIC_MAP_CELL_POSITION (v)
    returning i64
    let v = (jI v)
    (SimpleGeographicMapCellPositionFactory__clinit)
    SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION = v
    return v
# jsig SimpleGeographicMapCellPositionFactory__clinit -> i64
fn SimpleGeographicMapCellPositionFactory__clinit ()
    returning i64
    if ((deref SimpleGeographicMapCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    SimpleGeographicMapCellPositionFactory__sinit = 1:i64
    (Object__clinit)
    SimpleGeographicMapCellPositionFactory__sv_NULL_GEOGRAPHIC_MAP_CELL_POSITION = (GeographicMapCellPosition__new_6 -1:i64 -1:i64 -1:i64 -1:i64 -1:i64 -1:i64)
    return 0:i64
# jsig SimpleGeographicMapCellPositionFactory__initFields i64 -> i64
fn SimpleGeographicMapCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimpleGeographicMapCellPositionFactory__init_0 i64 -> i64
fn SimpleGeographicMapCellPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SimpleGeographicMapCellPositionFactory__initFields this)
# jsig SimpleGeographicMapCellPositionFactory__new_0 -> i64
fn SimpleGeographicMapCellPositionFactory__new_0 ()
    returning i64
    (SimpleGeographicMapCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_SimpleGeographicMapCellPositionFactory) (deref jsize_SimpleGeographicMapCellPositionFactory))
    (SimpleGeographicMapCellPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleGeographicMapCellPositionFactory__m_getInstance_7__pOIIIIII__xBasicGeographicMap_int_int_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SimpleGeographicMapCellPositionFactory__m_getInstance_7__pOIIIIII__xBasicGeographicMap_int_int_int_int_int_int (this p_geographicMapInterface p_i_column p_i_row p_columns p_rows p_width p_height)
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
    return (GeographicMapCellPosition__new_6 (deref l_i_column) (deref l_i_row) (deref l_columns) (deref l_rows) (deref l_width) (deref l_height))

