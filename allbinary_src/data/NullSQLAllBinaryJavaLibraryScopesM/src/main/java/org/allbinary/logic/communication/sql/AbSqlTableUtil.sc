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
# jpackage org.allbinary.logic.communication.sql
# jclass AbSqlTableUtil extends Object
# jfield AbSqlTableUtil TABLE_LABEL stringUtil commonStrings commonSeps sqlStrings
global AbSqlTableUtil__sinit = 0:i64
global AbSqlTableUtil__sv_instance = 0:i64
# jsig AbSqlTableUtil__sget_instance -> i64
fn AbSqlTableUtil__sget_instance ()
    returning i64
    (AbSqlTableUtil__clinit)
    return (deref AbSqlTableUtil__sv_instance)
# jsig AbSqlTableUtil__sset_instance i64 -> i64
fn AbSqlTableUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbSqlTableUtil__clinit)
    AbSqlTableUtil__sv_instance = v
    return v
# jsig AbSqlTableUtil__clinit -> i64
fn AbSqlTableUtil__clinit ()
    returning i64
    if ((deref AbSqlTableUtil__sinit) != 0:i64)
        return 0:i64
    AbSqlTableUtil__sinit = 1:i64
    (Object__clinit)
    AbSqlTableUtil__sv_instance = (AbSqlTableUtil__new_0)
    return 0:i64
# jsig AbSqlTableUtil__initFields i64 -> i64
fn AbSqlTableUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlTableUtil__uset_TABLE_LABEL this (jr_str "Table: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTableUtil__uset_sqlStrings this (SqlStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTableUtil__init_0 i64 -> i64
fn AbSqlTableUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbSqlTableUtil__initFields this)
# jsig AbSqlTableUtil__new_0 -> i64
fn AbSqlTableUtil__new_0 ()
    returning i64
    (AbSqlTableUtil__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlTableUtil) (deref jsize_AbSqlTableUtil))
    (AbSqlTableUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlTableUtil__s_getInstance_0 -> i64
fn AbSqlTableUtil__s_getInstance_0 ()
    returning i64
    (AbSqlTableUtil__clinit)
    return (AbSqlTableUtil__sget_instance)
# jsig AbSqlTableUtil__m_backupTable_1__pO__xAbSqlTable i64 i64 -> i64
fn AbSqlTableUtil__m_backupTable_1__pO__xAbSqlTable (this p_abSqlTable)
    returning i64
    let this = (jI this)
    let p_abSqlTable = (jI p_abSqlTable)
    local l_abSqlTable : i64 = p_abSqlTable
    local l_tableName : i64 = (jm_getTableName_0 (deref l_abSqlTable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_concat (jr_concat (AbSqlTableUtil__uget_TABLE_LABEL this) (deref l_tableName)) (jr_str " Backup Failed"))
# jsig AbSqlTableUtil__m_restoreTable_2__pOO__xAbSqlTable_Portion i64 i64 i64 -> i64
fn AbSqlTableUtil__m_restoreTable_2__pOO__xAbSqlTable_Portion (this p_abSqlTable p_portion)
    returning i64
    let this = (jI this)
    let p_abSqlTable = (jI p_abSqlTable)
    let p_portion = (jI p_portion)
    local l_abSqlTable : i64 = p_abSqlTable
    local l_portion : i64 = p_portion
    local l_tableName : i64 = (jm_getTableName_0 (deref l_abSqlTable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbSqlTableUtil__uget_TABLE_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_tableName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Restoration Failed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

