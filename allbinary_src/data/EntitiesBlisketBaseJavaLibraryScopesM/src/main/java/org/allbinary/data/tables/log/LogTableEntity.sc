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
# jpackage org.allbinary.data.tables.log
# jclass LogTableEntity extends AbSqlBean implements LogTableEntityInterface
# jfield LogTableEntity tableName
global LogTableEntity__sinit = 0:i64
# jsig LogTableEntity__clinit -> i64
fn LogTableEntity__clinit ()
    returning i64
    if ((deref LogTableEntity__sinit) != 0:i64)
        return 0:i64
    LogTableEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig LogTableEntity__initFields i64 -> i64
fn LogTableEntity__initFields (this)
    returning i64
    let this = (jI this)
    (LogTableEntity__uset_tableName this (jr_str "log"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogTableEntity__init_0 i64 -> i64
fn LogTableEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (LogDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogTableEntity__initFields this)
    (jm_setTableName_1__hS this (LogTableEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogTableEntity__new_0 -> i64
fn LogTableEntity__new_0 ()
    returning i64
    (LogTableEntity__clinit)
    local this : i64 = (jnew (deref jcid_LogTableEntity) (deref jsize_LogTableEntity))
    (LogTableEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogTableEntity__m_createTableStatement_0 i64 -> i64
fn LogTableEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_abeHttpRequestInfoData : i64 = (AbeHttpRequestInfoData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (LogTableEntity__uget_sqlStrings this))) (LogTableEntity__uget_tableName this)) (jgetf_START (LogTableEntity__uget_sqlStrings this))) (jgetf_ID (LogTableEntity__uget_sqlStrings this))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_HTTP_USER_AGENT (deref l_abeHttpRequestInfoData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_REMOTE_HOST (deref l_abeHttpRequestInfoData))) (jgetf_MAX_CHAR_COLUMN (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_REMOTE_ADDRESS (deref l_abeHttpRequestInfoData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_REQUEST_FILE_PATH (deref l_abeHttpRequestInfoData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_REMOTE_PORT (deref l_abeHttpRequestInfoData))) (jgetf_MAX_INT_UNSIGNED_NOT_NULL (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (LogTableEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (LogTableEntity__uget_sqlStrings this))) (jgetf_ID (LogTableEntity__uget_sqlStrings this))) (jgetf_END (LogTableEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig LogTableEntity__m_createTable_0 i64 -> i64
fn LogTableEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig LogTableEntity__m_deleteWhere_2__pSS i64 i64 i64 -> i64
fn LogTableEntity__m_deleteWhere_2__pSS (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    (AbSqlBean__m_deleteWhere_2__hSS this (deref l_key) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogTableEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn LogTableEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogTableEntity__m_dropTable_0 i64 -> i64
fn LogTableEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

