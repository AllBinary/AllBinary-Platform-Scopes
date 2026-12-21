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
# jclass GeographicMapCellPosition extends CellPosition
# jfield GeographicMapCellPosition point midPoint
global GeographicMapCellPosition__sinit = 0:i64
# jsig GeographicMapCellPosition__clinit -> i64
fn GeographicMapCellPosition__clinit ()
    returning i64
    if ((deref GeographicMapCellPosition__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPosition__sinit = 1:i64
    (CellPosition__clinit)
    return 0:i64
# jsig GeographicMapCellPosition__initFields i64 -> i64
fn GeographicMapCellPosition__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeographicMapCellPosition__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapCellPosition__init_6 (this p_column p_row p_columns p_rows p_width p_height)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    local l_columns : i64 = p_columns
    local l_rows : i64 = p_rows
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (CellPosition__init_4 this (deref l_column) (deref l_row) (deref l_columns) (deref l_rows))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPosition__initFields this)
    local l_x : i64 = (ji ((jm_getColumn_0 this) * (deref l_width)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (ji ((jm_getRow_0 this) * (deref l_height)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pointFactory : i64 = (PointFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPosition__uset_point this (jm_createXY_2__hII (deref l_pointFactory) (deref l_x) (deref l_y)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeographicMapCellPosition__uset_midPoint this (jm_createXY_2__hII (deref l_pointFactory) (ji ((deref l_x) + (jishr (deref l_width) 1:i64))) (ji ((deref l_y) + (jishr (deref l_height) 1:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPosition__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn GeographicMapCellPosition__new_6 (p_column p_row p_columns p_rows p_width p_height)
    returning i64
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (GeographicMapCellPosition__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPosition) (deref jsize_GeographicMapCellPosition))
    (GeographicMapCellPosition__init_6 (deref this) p_column p_row p_columns p_rows p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPosition__m_getPoint_0 i64 -> i64
fn GeographicMapCellPosition__m_getPoint_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPosition__uget_point this)
# jsig GeographicMapCellPosition__m_getMidPoint_0 i64 -> i64
fn GeographicMapCellPosition__m_getMidPoint_0 (this)
    returning i64
    let this = (jI this)
    return (GeographicMapCellPosition__uget_midPoint this)
# jsig GeographicMapCellPosition__m_setMidPoint_1__pO__xGPoint i64 i64 -> i64
fn GeographicMapCellPosition__m_setMidPoint_1__pO__xGPoint (this p_midPoint)
    returning i64
    let this = (jI this)
    let p_midPoint = (jI p_midPoint)
    local l_midPoint : i64 = p_midPoint
    (GeographicMapCellPosition__uset_midPoint this (deref l_midPoint))
    return 0:i64

