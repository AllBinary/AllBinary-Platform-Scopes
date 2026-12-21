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
# jpackage org.allbinary.data.tables.user.quoterequest
# jclass QuoteRequestEntity extends AbSqlBean implements QuoteRequestEntityInterface
# jfield QuoteRequestEntity logUtil tableName
global QuoteRequestEntity__sinit = 0:i64
# jsig QuoteRequestEntity__clinit -> i64
fn QuoteRequestEntity__clinit ()
    returning i64
    if ((deref QuoteRequestEntity__sinit) != 0:i64)
        return 0:i64
    QuoteRequestEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig QuoteRequestEntity__initFields i64 -> i64
fn QuoteRequestEntity__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteRequestEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestEntity__uset_tableName this (jr_str "quoterequest"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestEntity__init_0 i64 -> i64
fn QuoteRequestEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestEntity__initFields this)
    (jm_setTableName_1__hS this (QuoteRequestEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestEntity__new_0 -> i64
fn QuoteRequestEntity__new_0 ()
    returning i64
    (QuoteRequestEntity__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequestEntity) (deref jsize_QuoteRequestEntity))
    (QuoteRequestEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteRequestEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn QuoteRequestEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (QuoteRequestEntity__uget_logUtil this) (jgetf_SUCCESS (QuoteRequestEntity__uget_commonStrings this)) this (QuoteRequestEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (QuoteRequestEntity__uget_logUtil this) (jgetf_FAILURE (QuoteRequestEntity__uget_commonStrings this)) this (QuoteRequestEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestEntity__m_get_2__pSI i64 i64 i64 -> i64
fn QuoteRequestEntity__m_get_2__pSI (this p_userName p_id)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_id = (jI p_id)
    local l_userName : i64 = p_userName
    local l_id : i64 = p_id
    local l_row : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_row) (UserData__sget_USERNAME) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_row) (jgetf_ID (QuoteRequestData__s_getInstance_0)) (jr_strOfLong (deref l_id)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_quoteRequestHashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_row))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_quoteRequestHashMap) != 0:i64)))
        return (QuoteRequest__new_1 (deref l_quoteRequestHashMap))
    else
        return 0:i64
# jsig QuoteRequestEntity__m_getIds_1__pS i64 i64 -> i64
fn QuoteRequestEntity__m_getIds_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    return (AbSqlBean__m_getColumnWhere_3__hSSS this (jgetf_ID (QuoteRequestData__s_getInstance_0)) (UserData__sget_USERNAME) (deref l_userName))
# jsig QuoteRequestEntity__m_deleteWhere_2__pSS i64 i64 i64 -> i64
fn QuoteRequestEntity__m_deleteWhere_2__pSS (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    loop ()
        (AbSqlBean__m_deleteWhere_2__hSS this (deref l_key) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteRequestEntity__uget_logUtil this) (jgetf_SUCCESS (QuoteRequestEntity__uget_commonStrings this)) this (jr_str "deleteWhere"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (QuoteRequestEntity__uget_logUtil this) (jgetf_FAILURE (QuoteRequestEntity__uget_commonStrings this)) this (jr_str "deleteWhere") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestEntity__m_createTableStatement_0 i64 -> i64
fn QuoteRequestEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_quoteRequestData : i64 = (QuoteRequestData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (QuoteRequestEntity__uget_sqlStrings this))) (QuoteRequestEntity__uget_tableName this)) (jgetf_START (QuoteRequestEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_quoteRequestData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UserData__sget_USERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PROJECT_INFO (deref l_quoteRequestData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CUSTOMER_COMMENTS (deref l_quoteRequestData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BUDGET (deref l_quoteRequestData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TIMEFRAME (deref l_quoteRequestData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMENTS (deref l_quoteRequestData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TIMECREATED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (QuoteRequestEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (QuoteRequestEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_quoteRequestData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (QuoteRequestEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig QuoteRequestEntity__m_createTable_0 i64 -> i64
fn QuoteRequestEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig QuoteRequestEntity__m_dropTable_0 i64 -> i64
fn QuoteRequestEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    local l_result : i64 = (jr_newString1 (AbSqlBean__m_dropTable_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_result)
# jsig QuoteRequestEntity__m_update_2__pSO__xString_HashMap i64 i64 i64 -> i64
fn QuoteRequestEntity__m_update_2__pSO__xString_HashMap (this p_userName p_updatedValues)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_updatedValues = (jI p_updatedValues)
    local l_userName : i64 = p_userName
    local l_updatedValues : i64 = p_updatedValues
    (AbSqlBean__m_updateWhere_3__hSSO__xString_String_HashMap this (UserData__sget_USERNAME) (deref l_userName) (deref l_updatedValues))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

