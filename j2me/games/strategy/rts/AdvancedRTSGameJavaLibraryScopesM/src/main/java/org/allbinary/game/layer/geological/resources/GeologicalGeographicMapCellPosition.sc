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
# jpackage org.allbinary.game.layer.geological.resources
# jclass GeologicalGeographicMapCellPosition extends GeographicMapCellPosition
# jfield GeologicalGeographicMapCellPosition geologicalResource
global GeologicalGeographicMapCellPosition__sinit = 0:i64
# jsig GeologicalGeographicMapCellPosition__clinit -> i64
fn GeologicalGeographicMapCellPosition__clinit ()
    returning i64
    if ((deref GeologicalGeographicMapCellPosition__sinit) != 0:i64)
        return 0:i64
    GeologicalGeographicMapCellPosition__sinit = 1:i64
    (GeographicMapCellPosition__clinit)
    return 0:i64
# jsig GeologicalGeographicMapCellPosition__initFields i64 -> i64
fn GeologicalGeographicMapCellPosition__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeologicalGeographicMapCellPosition__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeologicalGeographicMapCellPosition__init_7 (this p_column p_row p_columns p_rows p_width p_height p_geologicalResource)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_geologicalResource = (jI p_geologicalResource)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    local l_columns : i64 = p_columns
    local l_rows : i64 = p_rows
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_geologicalResource : i64 = p_geologicalResource
    (GeographicMapCellPosition__init_6 this (deref l_column) (deref l_row) (deref l_columns) (deref l_rows) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeologicalGeographicMapCellPosition__initFields this)
    (GeologicalGeographicMapCellPosition__uset_geologicalResource this (deref l_geologicalResource))
    return 0:i64
# jsig GeologicalGeographicMapCellPosition__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeologicalGeographicMapCellPosition__new_7 (p_column p_row p_columns p_rows p_width p_height p_geologicalResource)
    returning i64
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_geologicalResource = (jI p_geologicalResource)
    (GeologicalGeographicMapCellPosition__clinit)
    local this : i64 = (jnew (deref jcid_GeologicalGeographicMapCellPosition) (deref jsize_GeologicalGeographicMapCellPosition))
    (GeologicalGeographicMapCellPosition__init_7 (deref this) p_column p_row p_columns p_rows p_width p_height p_geologicalResource)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeologicalGeographicMapCellPosition__m_getGeologicalResource_0 i64 -> i64
fn GeologicalGeographicMapCellPosition__m_getGeologicalResource_0 (this)
    returning i64
    let this = (jI this)
    return (GeologicalGeographicMapCellPosition__uget_geologicalResource this)

