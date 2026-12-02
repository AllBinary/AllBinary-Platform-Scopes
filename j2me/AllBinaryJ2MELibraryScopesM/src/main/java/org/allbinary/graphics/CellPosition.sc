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
# jpackage org.allbinary.graphics
# jclass CellPosition extends V
# jfield CellPosition id column row
global CellPosition__sinit = 0:i64
# jsig CellPosition__clinit -> i64
fn CellPosition__clinit ()
    returning i64
    if ((deref CellPosition__sinit) != 0:i64)
        return 0:i64
    CellPosition__sinit = 1:i64
    (V__clinit)
    return 0:i64
# jsig CellPosition__initFields i64 -> i64
fn CellPosition__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CellPosition__init_4 i64 i64 i64 i64 i64 -> i64
fn CellPosition__init_4 (this p_column p_row p_columns p_rows)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    local l_columns : i64 = p_columns
    local l_rows : i64 = p_rows
    (V__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPosition__initFields this)
    (CellPosition__uset_column this (deref l_column))
    (CellPosition__uset_row this (deref l_row))
    (CellPosition__uset_id this (ji ((ji ((deref l_row) * (deref l_columns))) + (deref l_column))))
    return 0:i64
# jsig CellPosition__new_4 i64 i64 i64 i64 -> i64
fn CellPosition__new_4 (p_column p_row p_columns p_rows)
    returning i64
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    (CellPosition__clinit)
    local this : i64 = (jnew (deref jcid_CellPosition) (deref jsize_CellPosition))
    (CellPosition__init_4 (deref this) p_column p_row p_columns p_rows)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CellPosition__m_getColumn_0 i64 -> i64
fn CellPosition__m_getColumn_0 (this)
    returning i64
    let this = (jI this)
    return (CellPosition__uget_column this)
# jsig CellPosition__m_getRow_0 i64 -> i64
fn CellPosition__m_getRow_0 (this)
    returning i64
    let this = (jI this)
    return (CellPosition__uget_row this)
# jsig CellPosition__m_toString_0 i64 -> i64
fn CellPosition__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (CellPosition__s_toStringColRow_2__hII (jm_getColumn_0 this) (jm_getRow_0 this))
# jsig CellPosition__s_toStringCellPosition_1__pO i64 -> i64
fn CellPosition__s_toStringCellPosition_1__pO (p_basicGeographicMapCellPosition)
    returning i64
    let p_basicGeographicMapCellPosition = (jI p_basicGeographicMapCellPosition)
    (CellPosition__clinit)
    local l_basicGeographicMapCellPosition : i64 = p_basicGeographicMapCellPosition
    return (CellPosition__s_toStringColRow_2__hII (jm_getColumn_0 (deref l_basicGeographicMapCellPosition)) (jm_getRow_0 (deref l_basicGeographicMapCellPosition)))
# jsig CellPosition__s_toStringColRow_2__pII i64 i64 -> i64
fn CellPosition__s_toStringColRow_2__pII (p_i_column p_i_row)
    returning i64
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    (CellPosition__clinit)
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PARENTHESIS_OPEN (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_i_column))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_i_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PARENTHESIS_CLOSE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig CellPosition__m_getId_0 i64 -> i64
fn CellPosition__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (CellPosition__uget_id this)

