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
# jclass AbSqlBasic extends Object
# jfield AbSqlBasic logUtil sqlConnectionPool databaseConnectionInfoInterface connectAttemptCounter conn stringUtil commonStrings commonSeps stdUtil sqlTypeStrings sqlStrings INSERT UPDATE FAILED_SQL_STATEMENT SUCCESS_SQL_STATEMENT METHOD_EXECUTED_SQL_STATEMENT METHOD_CREATE DATABASE_CREATED_LABEL DATABASE_CREATION_FAILED_LABEL SQL_CONNECTION_FAILED SQL_CONNECTION_RETRYING SQL_CONNECTION_RETRY METHOD_CREATE_CONNECTION METHOD_INITIALIZE LOAD_JDBC_DRIVER_FAILED_LABEL
global AbSqlBasic__sinit = 0:i64
# jsig AbSqlBasic__clinit -> i64
fn AbSqlBasic__clinit ()
    returning i64
    if ((deref AbSqlBasic__sinit) != 0:i64)
        return 0:i64
    AbSqlBasic__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbSqlBasic__initFields i64 -> i64
fn AbSqlBasic__initFields (this)
    returning i64
    let this = (jI this)
    (AbSqlBasic__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_sqlConnectionPool this (SqlConnectionPool__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_stdUtil this (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_sqlTypeStrings this (SqlTypeStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_sqlStrings this (SqlStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_INSERT this (jr_str "insert"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_UPDATE this (jr_str "update"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_FAILED_SQL_STATEMENT this (jr_str "Failed\x0ASQL Statement: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_SUCCESS_SQL_STATEMENT this (jr_str "Success\x0ASQL Statement: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_METHOD_EXECUTED_SQL_STATEMENT this (jr_str "executedSQLStatement"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_METHOD_CREATE this (jr_str "create"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_DATABASE_CREATED_LABEL this (jr_str "Database Created: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_DATABASE_CREATION_FAILED_LABEL this (jr_str "Database Creation Failed: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_SQL_CONNECTION_FAILED this (jr_str "SQL Connection Failed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_SQL_CONNECTION_RETRYING this (jr_str "SQL Connection Retrying"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_SQL_CONNECTION_RETRY this (jr_str "SQL Connection Retry"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_METHOD_CREATE_CONNECTION this (jr_str "createConnection()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_METHOD_INITIALIZE this (jr_str "initialize"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__uset_LOAD_JDBC_DRIVER_FAILED_LABEL this (jr_str "Load JDBC Driver Failed: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBasic__init_1 i64 i64 -> i64
fn AbSqlBasic__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBasic__initFields this)
    (AbSqlBasic__uset_databaseConnectionInfoInterface this (deref l_databaseConnectionInfoInterface))
    (AbSqlBasic__uset_connectAttemptCounter this 0:i64)
    (AbSqlBasic__uset_conn this 0:i64)
    return 0:i64
# jsig AbSqlBasic__new_1 i64 -> i64
fn AbSqlBasic__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbSqlBasic__clinit)
    local this : i64 = (jnew (deref jcid_AbSqlBasic) (deref jsize_AbSqlBasic))
    (AbSqlBasic__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbSqlBasic__m_executeSQLStatement_1__pS i64 i64 -> i64
fn AbSqlBasic__m_executeSQLStatement_1__pS (this p_statement)
    returning i64
    let this = (jI this)
    let p_statement = (jI p_statement)
    local l_statement : i64 = p_statement
    loop ()
        (jm_initialize_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_stmt : i64 = (jm_createStatement_0 (AbSqlBasic__uget_conn this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_execute_1__hS (deref l_stmt) (deref l_statement))
        if ((deref jexc) != 0:i64)
            break;
        local l_rset : i64 = (jm_getResultSet_0 (deref l_stmt))
        if ((deref jexc) != 0:i64)
            break;
        (jm_close_0 (deref l_stmt))
        if ((deref jexc) != 0:i64)
            break;
        local l_tempConnection : i64 = (AbSqlBasic__uget_conn this)
        (AbSqlBasic__uset_conn this 0:i64)
        (jm_add_2__hSO__xString_Connection (AbSqlBasic__uget_sqlConnectionPool this) (jm_getUrl_0 (jm_getDatabaseConnectionInfoInterface_0 this)) (deref l_tempConnection))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_rset)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_SQLException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBasic__uget_logUtil this) (jr_concat (AbSqlBasic__uget_FAILED_SQL_STATEMENT this) (deref l_statement)) this (AbSqlBasic__uget_METHOD_EXECUTED_SQL_STATEMENT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_close_0 (AbSqlBasic__uget_conn this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (AbSqlBasic__uset_conn this 0:i64)
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBasic__m_create_1__pS i64 i64 -> i64
fn AbSqlBasic__m_create_1__pS (this p_databaseName)
    returning i64
    let this = (jI this)
    let p_databaseName = (jI p_databaseName)
    local l_databaseName : i64 = p_databaseName
    loop ()
        (jm_executeSQLStatement_1__hS this (jr_concat (jgetf_CREATE_DATABASE (AbSqlBasic__uget_sqlStrings this)) (deref l_databaseName)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbSqlBasic__uget_logUtil this) (jr_concat (AbSqlBasic__uget_DATABASE_CREATED_LABEL this) (deref l_databaseName)) this (AbSqlBasic__uget_METHOD_CREATE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_concat (deref l_databaseName) (jgetf_CREATE_RETURN (AbSqlBasic__uget_sqlStrings this)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBasic__uget_logUtil this) (jr_concat (AbSqlBasic__uget_DATABASE_CREATION_FAILED_LABEL this) (deref l_databaseName)) this (AbSqlBasic__uget_METHOD_CREATE this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (AbSqlBasic__uget_DATABASE_CREATION_FAILED_LABEL this) (deref l_databaseName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBasic__m_createConnection_0 i64 -> i64
fn AbSqlBasic__m_createConnection_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (AbSqlBasic__uset_conn this (jm_get_1__hS (AbSqlBasic__uget_sqlConnectionPool this) (jm_getUrl_0 (jm_getDatabaseConnectionInfoInterface_0 this))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_SQLException)))
        local l_se : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBasic__uget_logUtil this) (AbSqlBasic__uget_SQL_CONNECTION_RETRYING this) this (AbSqlBasic__uget_METHOD_CREATE_CONNECTION this) (deref l_se))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        loop ()
            (jm_sleep_1__hI (Thread__s_currentThread_0) 2000:i64)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((AbSqlBasic__uget_connectAttemptCounter this) < 10:i64)))
                (AbSqlBasic__uset_connectAttemptCounter this (ji ((AbSqlBasic__uget_connectAttemptCounter this) + 1:i64)))
                (jm_initialize_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AbSqlBasic__uget_logUtil this) (jr_concat (AbSqlBasic__uget_SQL_CONNECTION_RETRY this) (jm_getMessage_0 (deref l_se))) this (AbSqlBasic__uget_METHOD_CREATE_CONNECTION this) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBasic__m_initialize_0 i64 -> i64
fn AbSqlBasic__m_initialize_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        loop ()
            local l_loader : i64 = (jm_getContextClassLoader_0 (Thread__s_currentThread_0))
            if ((deref jexc) != 0:i64)
                break;
            local l_jdbcDriverClass : i64 = (jm_loadClass_1__hS (deref l_loader) (jm_getJdbcDriver_0 (jm_getDatabaseConnectionInfoInterface_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_newInstance_0 (deref l_jdbcDriverClass))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AbSqlBasic__uget_logUtil this) (jr_concat (AbSqlBasic__uget_LOAD_JDBC_DRIVER_FAILED_LABEL this) (jm_getJdbcDriver_0 (jm_getDatabaseConnectionInfoInterface_0 this))) this (AbSqlBasic__uget_METHOD_INITIALIZE this) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if ((deref jexc) != 0:i64)
            break;
        (jm_createConnection_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_se : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbSqlBasic__uget_logUtil this) (AbSqlBasic__uget_SQL_CONNECTION_FAILED this) this (AbSqlBasic__uget_METHOD_INITIALIZE this) (deref l_se))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbSqlBasic__m_getDatabaseConnectionInfoInterface_0 i64 -> i64
fn AbSqlBasic__m_getDatabaseConnectionInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBasic__uget_databaseConnectionInfoInterface this)
# jsig AbSqlBasic__m_setDatabaseConnectionInfoInterface_1__pO__xDbConnectionInfo i64 i64 -> i64
fn AbSqlBasic__m_setDatabaseConnectionInfoInterface_1__pO__xDbConnectionInfo (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlBasic__uset_databaseConnectionInfoInterface this (deref l_databaseConnectionInfoInterface))
    return 0:i64

