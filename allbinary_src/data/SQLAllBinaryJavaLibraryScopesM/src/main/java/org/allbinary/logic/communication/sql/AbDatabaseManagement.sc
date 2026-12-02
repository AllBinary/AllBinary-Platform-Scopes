#
# * 
# * To change this license header, choose License Headers in Project Properties. 
# * To change this template file, choose Tools | Templates 
# * and open the template in the editor.  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.communication.sql
# jclass AbDatabaseManagement extends AbSqlBean
# jfield AbDatabaseManagement logUtil commonStrings sqlCommandLog GRANT_ALL DOT_STAR TO AT_LOCALHOST IDENTIFIED_BY WITH_GRANT_OPTION FAILED GET_HOST_NAME METHOD_ADD_USER METHOD_ADD_USERS METHOD_ADD_DB METHOD_ADD_DATABASES METHOD_ADD_TABLES UNABLE_TO_CREATE_USER UNABLE_TO_CREATE_DATABASE UNABLE_TO_CREATE_TABLES ADD_TABLES_RESULTS_LABEL
global AbDatabaseManagement__sinit = 0:i64
# jsig AbDatabaseManagement__clinit -> i64
fn AbDatabaseManagement__clinit ()
    returning i64
    if ((deref AbDatabaseManagement__sinit) != 0:i64)
        return 0:i64
    AbDatabaseManagement__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig AbDatabaseManagement__initFields i64 -> i64
fn AbDatabaseManagement__initFields (this)
    returning i64
    let this = (jI this)
    (AbDatabaseManagement__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_sqlCommandLog this (StringMaker__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_GRANT_ALL this (jr_str "GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, DROP, INDEX, ALTER ON "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_DOT_STAR this (jr_str ".*"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_TO this (jr_str " TO "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_AT_LOCALHOST this (jr_str "@localhost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_IDENTIFIED_BY this (jr_str " IDENTIFIED BY '"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_WITH_GRANT_OPTION this (jr_str "' WITH GRANT OPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_FAILED this (jr_str "Failed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_GET_HOST_NAME this (jr_str "getHostName()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_METHOD_ADD_USER this (jr_str "addUser()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_METHOD_ADD_USERS this (jr_str "addUsers()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_METHOD_ADD_DB this (jr_str "addDb()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_METHOD_ADD_DATABASES this (jr_str "addDatabases()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_METHOD_ADD_TABLES this (jr_str "addTables()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_UNABLE_TO_CREATE_USER this (jr_str "Unable to Create User: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_UNABLE_TO_CREATE_DATABASE this (jr_str "Unable to Create Database: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_UNABLE_TO_CREATE_TABLES this (jr_str "Unable to Create Tables"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__uset_ADD_TABLES_RESULTS_LABEL this (jr_str "Add Table Results: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbDatabaseManagement__init_1 i64 i64 -> i64
fn AbDatabaseManagement__init_1 (this p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (AbSqlBean__init_1 this (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__initFields this)
    return 0:i64
# jsig AbDatabaseManagement__new_1 i64 -> i64
fn AbDatabaseManagement__new_1 (p_databaseConnectionInfoInterface)
    returning i64
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (AbDatabaseManagement__clinit)
    local this : i64 = (jnew (deref jcid_AbDatabaseManagement) (deref jsize_AbDatabaseManagement))
    (AbDatabaseManagement__init_1 (deref this) p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbDatabaseManagement__init_b_1 i64 i64 -> i64
fn AbDatabaseManagement__init_b_1 (this p_connectionInfo)
    returning i64
    let this = (jI this)
    let p_connectionInfo = (jI p_connectionInfo)
    local l_connectionInfo : i64 = p_connectionInfo
    (AbSqlBean__init_1 this (deref l_connectionInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbDatabaseManagement__initFields this)
    return 0:i64
# jsig AbDatabaseManagement__new_b_1 i64 -> i64
fn AbDatabaseManagement__new_b_1 (p_connectionInfo)
    returning i64
    let p_connectionInfo = (jI p_connectionInfo)
    (AbDatabaseManagement__clinit)
    local this : i64 = (jnew (deref jcid_AbDatabaseManagement) (deref jsize_AbDatabaseManagement))
    (AbDatabaseManagement__init_b_1 (deref this) p_connectionInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbDatabaseManagement__m_getHostName_0 i64 -> i64
fn AbDatabaseManagement__m_getHostName_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_addr : i64 = (InetAddress__s_getLocalHost_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getHostName_0 (deref l_addr))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbDatabaseManagement__uget_logUtil this) (AbDatabaseManagement__uget_FAILED this) this (AbDatabaseManagement__uget_GET_HOST_NAME this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbDatabaseManagement__m_addDbUser_4__pSSSS i64 i64 i64 i64 i64 -> i64
fn AbDatabaseManagement__m_addDbUser_4__pSSSS (this p_hostName p_db p_userName p_password)
    returning i64
    let this = (jI this)
    let p_hostName = (jI p_hostName)
    let p_db = (jI p_db)
    let p_userName = (jI p_userName)
    let p_password = (jI p_password)
    local l_hostName : i64 = p_hostName
    local l_db : i64 = p_db
    local l_userName : i64 = p_userName
    local l_password : i64 = p_password
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbDatabaseManagement__uget_GRANT_ALL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_db))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbDatabaseManagement__uget_DOT_STAR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbDatabaseManagement__uget_TO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_hostName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbDatabaseManagement__uget_IDENTIFIED_BY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_password))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AbDatabaseManagement__uget_WITH_GRANT_OPTION this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sqlStatement : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AbDatabaseManagement__uget_sqlCommandLog this) (deref l_sqlStatement))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (AbDatabaseManagement__uget_sqlCommandLog this) (jgetf_NEW_LINE (AbDatabaseManagement__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbSqlBean__m_executeSQLStatement_1__hS this (deref l_sqlStatement))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig AbDatabaseManagement__m_addDbUser_3__pSSS i64 i64 i64 i64 -> i64
fn AbDatabaseManagement__m_addDbUser_3__pSSS (this p_db p_userName p_password)
    returning i64
    let this = (jI this)
    let p_db = (jI p_db)
    let p_userName = (jI p_userName)
    let p_password = (jI p_password)
    local l_db : i64 = p_db
    local l_userName : i64 = p_userName
    local l_password : i64 = p_password
    loop ()
        (jm_addDbUser_4__hSSSS this (AbDatabaseManagement__uget_AT_LOCALHOST this) (deref l_db) (deref l_userName) (deref l_password))
        if ((deref jexc) != 0:i64)
            break;
        local l_hostName : i64 = (jm_getHostName_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_hostName) != 0:i64)))
            (jm_addDbUser_4__hSSSS this (deref l_hostName) (deref l_db) (deref l_userName) (deref l_password))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbDatabaseManagement__uget_logUtil this) (jr_concat (AbDatabaseManagement__uget_UNABLE_TO_CREATE_USER this) (deref l_userName)) this (AbDatabaseManagement__uget_METHOD_ADD_USER this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbDatabaseManagement__m_addDb_1__pS i64 i64 -> i64
fn AbDatabaseManagement__m_addDb_1__pS (this p_db)
    returning i64
    let this = (jI this)
    let p_db = (jI p_db)
    local l_db : i64 = p_db
    loop ()
        local l_sqlStatement : i64 = (jr_concat (jgetf_CREATE_DATABASE (AbDatabaseManagement__uget_sqlStrings this)) (deref l_db))
        (jm_append_1__hS (AbDatabaseManagement__uget_sqlCommandLog this) (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (AbDatabaseManagement__uget_sqlCommandLog this) (jgetf_NEW_LINE (AbDatabaseManagement__uget_commonSeps this)))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_executeSQLStatement_1__hS this (deref l_sqlStatement))
        if ((deref jexc) != 0:i64)
            break;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AbDatabaseManagement__uget_logUtil this) (jr_concat (AbDatabaseManagement__uget_UNABLE_TO_CREATE_DATABASE this) (deref l_db)) this (AbDatabaseManagement__uget_METHOD_ADD_DB this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

