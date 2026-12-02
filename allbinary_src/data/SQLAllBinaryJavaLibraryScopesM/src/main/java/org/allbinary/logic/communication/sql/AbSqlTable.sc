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
# jclass AbSqlTable extends AbSqlBasic
# jfield AbSqlTable logUtil tableName METHOD_CREATED_TABLE METHOD_DROP_TABLE TABLE_CREATION_SUCCESS DROPPED_SUCCESS
global AbSqlTable__sinit = 0:i64
# jsig AbSqlTable__clinit -> i64
fn AbSqlTable__clinit ()
    returning i64
    if ((deref AbSqlTable__sinit) != 0:i64)
        return 0:i64
    AbSqlTable__sinit = 1:i64
    (AbSqlBasic__clinit)
    return 0:i64
# jsig AbSqlTable__initFields i64 -> i64
fn AbSqlTable__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlTable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTable__uset_METHOD_CREATED_TABLE this (jr_str "createTable()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTable__uset_METHOD_DROP_TABLE this (jr_str "dropTable()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTable__uset_TABLE_CREATION_SUCCESS this (jr_str "Table Creation Successful: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTable__uset_DROPPED_SUCCESS this (jr_str " Dropped Successfully"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTable__init_1 i64 i64 -> i64
fn AbSqlTable__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlBasic__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlTable__initFields this)
    return 0:i64
# jsig AbSqlTable__new_1 i64 -> i64
fn AbSqlTable__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbSqlTable__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlTable) (deref jsize_AbSqlTable))
    (AbSqlTable__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlTable__m_setTableName_1__pS i64 i64 -> i64
fn AbSqlTable__m_setTableName_1__pS (this p_tableName)
    returning i64
    let this = (jI this)
    let p_tableName = (jI p_tableName)
    local l_tableName : i64 = p_tableName
    (AbSqlTable__uset_tableName this (deref l_tableName))
    return 0:i64
# jsig AbSqlTable__m_getTableName_0 i64 -> i64
fn AbSqlTable__m_getTableName_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlTable__uget_tableName this)
# jsig AbSqlTable__m_createTable_1__pS i64 i64 -> i64
fn AbSqlTable__m_createTable_1__pS (this p_data)
    returning i64
    let this = (jI this)
    let p_data = (jI p_data)
    local l_data : i64 = p_data
    loop ()
        (jm_executeSQLStatement_1__hS this (deref l_data))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlTable__uget_logUtil this) (jr_concat (jr_concat (jr_concat (AbSqlTable__uget_TABLE_CREATION_SUCCESS this) (AbSqlTable__uget_tableName this)) (jr_str " with statement: ")) (deref l_data)) this (AbSqlTable__uget_METHOD_CREATED_TABLE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_concat (AbSqlTable__uget_tableName this) (jgetf_CREATE_RETURN (AbSqlTable__uget_sqlStrings this)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlTable__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Table Creation Failed: ") (AbSqlTable__uget_tableName this)) (jr_str " with statement: ")) (deref l_data)) this (AbSqlTable__uget_METHOD_CREATED_TABLE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_str "Failed to Create ") (AbSqlTable__uget_tableName this)) (jr_str " table."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlTable__m_dropTable_0 i64 -> i64
fn AbSqlTable__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    local l_sqlStatement : i64 = (jr_concat (jgetf_DROP_TABLE (AbSqlTable__uget_sqlStrings this)) (AbSqlTable__uget_tableName this))
    loop ()
        (jm_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlTable__uget_logUtil this) (jr_concat (jr_strOf (AbSqlTable__uget_SUCCESS_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlTable__uget_METHOD_DROP_TABLE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_concat (AbSqlTable__uget_tableName this) (AbSqlTable__uget_DROPPED_SUCCESS this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlTable__uget_logUtil this) (jr_concat (jr_strOf (AbSqlTable__uget_FAILED_SQL_STATEMENT this)) (deref l_sqlStatement)) this (AbSqlTable__uget_METHOD_DROP_TABLE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_str "Failed to Drop ") (AbSqlTable__uget_tableName this)) (jr_str " table."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

