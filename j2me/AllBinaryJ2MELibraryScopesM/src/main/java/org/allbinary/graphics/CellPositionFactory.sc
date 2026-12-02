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
# jclass CellPositionFactory extends Object
# jfield CellPositionFactory logUtil NONE cellPositionArray columns rows
global CellPositionFactory__sinit = 0:i64
global CellPositionFactory__sv_SINGLETON = 0:i64
# jsig CellPositionFactory__sget_SINGLETON -> i64
fn CellPositionFactory__sget_SINGLETON ()
    returning i64
    (CellPositionFactory__clinit)
    return (deref CellPositionFactory__sv_SINGLETON)
# jsig CellPositionFactory__sset_SINGLETON i64 -> i64
fn CellPositionFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (CellPositionFactory__clinit)
    CellPositionFactory__sv_SINGLETON = v
    return v
# jsig CellPositionFactory__clinit -> i64
fn CellPositionFactory__clinit ()
    returning i64
    if ((deref CellPositionFactory__sinit) != 0:i64)
        return 0:i64
    CellPositionFactory__sinit = 1:i64
    (Object__clinit)
    CellPositionFactory__sv_SINGLETON = (CellPositionFactory__new_0)
    return 0:i64
# jsig CellPositionFactory__initFields i64 -> i64
fn CellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CellPositionFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPositionFactory__uset_NONE this (CellPosition__new_4 -1:i64 -1:i64 -1:i64 -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPositionFactory__uset_cellPositionArray this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CellPositionFactory__s_getInstance_0 -> i64
fn CellPositionFactory__s_getInstance_0 ()
    returning i64
    (CellPositionFactory__clinit)
    return (CellPositionFactory__sget_SINGLETON)
# jsig CellPositionFactory__init_0 i64 -> i64
fn CellPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPositionFactory__initFields this)
    return 0:i64
# jsig CellPositionFactory__new_0 -> i64
fn CellPositionFactory__new_0 ()
    returning i64
    (CellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_CellPositionFactory) (deref jsize_CellPositionFactory))
    (CellPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CellPositionFactory__m_init_2__pII i64 i64 i64 -> i64
fn CellPositionFactory__m_init_2__pII (this p_columns p_rows)
    returning i64
    let this = (jI this)
    let p_columns = (jI p_columns)
    let p_rows = (jI p_rows)
    local l_columns : i64 = p_columns
    local l_rows : i64 = p_rows
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Init: columns: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_columns))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " rows: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_rows))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CellPositionFactory__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPositionFactory__uset_cellPositionArray this (jr_newArray2 (deref l_columns) (deref l_rows)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CellPositionFactory__uset_columns this (deref l_columns))
    (CellPositionFactory__uset_rows this (deref l_rows))
    local l_column : i64 = 0:i64
    local jfirst_N68153 : bool = true
    loop ()
        if (not (deref jfirst_N68153))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N68153 = false
        if (not (jt (jb ((deref l_column) < (deref l_columns)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N68161 : bool = true
        loop ()
            if (not (deref jfirst_N68161))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N68161 = false
            if (not (jt (jb ((deref l_row) < (deref l_rows)))))
                break;
            (jm_createInstance_2__hII this (deref l_column) (deref l_row))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CellPositionFactory__m_getInstanceColRow_2__pII i64 i64 i64 -> i64
fn CellPositionFactory__m_getInstanceColRow_2__pII (this p_i_column p_i_row)
    returning i64
    let this = (jI this)
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    loop ()
        return (jr_aget (jr_aget (CellPositionFactory__uget_cellPositionArray this) (deref l_i_column)) (deref l_i_row))
# jsig CellPositionFactory__m_createInstance_2__pII i64 i64 i64 -> i64
fn CellPositionFactory__m_createInstance_2__pII (this p_i_column p_i_row)
    returning i64
    let this = (jI this)
    let p_i_column = (jI p_i_column)
    let p_i_row = (jI p_i_row)
    local l_i_column : i64 = p_i_column
    local l_i_row : i64 = p_i_row
    local l_cellPositionCanBeNull : i64 = (jr_aget (jr_aget (CellPositionFactory__uget_cellPositionArray this) (deref l_i_column)) (deref l_i_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_cellPositionCanBeNull) == 0:i64)))
        l_cellPositionCanBeNull = (CellPosition__new_4 (deref l_i_column) (deref l_i_row) (CellPositionFactory__uget_columns this) (CellPositionFactory__uget_rows this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (jr_aget (CellPositionFactory__uget_cellPositionArray this) (deref l_i_column)) (deref l_i_row) (deref l_cellPositionCanBeNull))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_cellPositionCanBeNull)
# jsig CellPositionFactory__m_getColumns_0 i64 -> i64
fn CellPositionFactory__m_getColumns_0 (this)
    returning i64
    let this = (jI this)
    return (CellPositionFactory__uget_columns this)
# jsig CellPositionFactory__m_getRows_0 i64 -> i64
fn CellPositionFactory__m_getRows_0 (this)
    returning i64
    let this = (jI this)
    return (CellPositionFactory__uget_rows this)

