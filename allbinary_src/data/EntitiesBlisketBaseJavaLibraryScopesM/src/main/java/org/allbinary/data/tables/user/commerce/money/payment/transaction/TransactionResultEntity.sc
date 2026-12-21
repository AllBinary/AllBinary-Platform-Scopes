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
# jpackage org.allbinary.data.tables.user.commerce.money.payment.transaction
# jclass TransactionResultEntity extends AbSqlBean implements TransactionResultEntityInterface
# jfield TransactionResultEntity logUtil tableName
global TransactionResultEntity__sinit = 0:i64
# jsig TransactionResultEntity__clinit -> i64
fn TransactionResultEntity__clinit ()
    returning i64
    if ((deref TransactionResultEntity__sinit) != 0:i64)
        return 0:i64
    TransactionResultEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig TransactionResultEntity__initFields i64 -> i64
fn TransactionResultEntity__initFields (this)
    returning i64
    let this = (jI this)
    (TransactionResultEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionResultEntity__uset_tableName this (jr_str "vresults"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResultEntity__init_0 i64 -> i64
fn TransactionResultEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionResultEntity__initFields this)
    (jm_setTableName_1__hS this (TransactionResultEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResultEntity__new_0 -> i64
fn TransactionResultEntity__new_0 ()
    returning i64
    (TransactionResultEntity__clinit)
    local this : i64 = (jnew (deref jcid_TransactionResultEntity) (deref jsize_TransactionResultEntity))
    (TransactionResultEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionResultEntity__m_remove_2__pSS i64 i64 i64 -> i64
fn TransactionResultEntity__m_remove_2__pSS (this p_userName p_orderNumber)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_orderNumber = (jI p_orderNumber)
    local l_userName : i64 = p_userName
    local l_orderNumber : i64 = p_orderNumber
    loop ()
        local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_String (deref l_whereHashMap) (OrderData__sget_ID) (deref l_orderNumber))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (UserData__sget_USERNAME) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_deleteWhere_1__hO__xHashMap this (deref l_whereHashMap))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransactionResultEntity__uget_logUtil this) (jgetf_SUCCESS (TransactionResultEntity__uget_commonStrings this)) this (jr_str "remove"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransactionResultEntity__uget_logUtil this) (jgetf_FAILURE (TransactionResultEntity__uget_commonStrings this)) this (jr_str "remove") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResultEntity__m_add_3__pSSO__xString_String_TransactionResultInterface i64 i64 i64 i64 -> i64
fn TransactionResultEntity__m_add_3__pSSO__xString_String_TransactionResultInterface (this p_userName p_orderNumber p_transactionResultInterface)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_orderNumber = (jI p_orderNumber)
    let p_transactionResultInterface = (jI p_transactionResultInterface)
    local l_userName : i64 = p_userName
    local l_orderNumber : i64 = p_orderNumber
    local l_transactionResultInterface : i64 = p_transactionResultInterface
    loop ()
        local l_values : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_orderNumber))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hU (deref l_values) (jm_getValues_0 (deref l_transactionResultInterface)))
        if ((deref jexc) != 0:i64)
            break;
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransactionResultEntity__uget_logUtil this) (jgetf_SUCCESS (TransactionResultEntity__uget_commonStrings this)) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransactionResultEntity__uget_logUtil this) (jgetf_FAILURE (TransactionResultEntity__uget_commonStrings this)) this (jr_str "add") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResultEntity__m_getTransactionResultInterface_1__pS i64 i64 -> i64
fn TransactionResultEntity__m_getTransactionResultInterface_1__pS (this p_orderNumber)
    returning i64
    let this = (jI this)
    let p_orderNumber = (jI p_orderNumber)
    local l_orderNumber : i64 = p_orderNumber
    loop ()
        local l_resultHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_updateKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (OrderData__sget_ID) (deref l_orderNumber))
        if ((deref jexc) != 0:i64)
            break;
        l_resultHashMap = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_updateKeyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_resultHashMap) != 0:i64)))
            local l_transactionResult : i64 = (TransactionResult__new_1 (deref l_resultHashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (TransactionResultEntity__uget_logUtil this) (jgetf_SUCCESS (TransactionResultEntity__uget_commonStrings this)) this (jr_str "getTransactionResultInterface"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_transactionResult)
        else
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransactionResultEntity__uget_logUtil this) (jgetf_FAILURE (TransactionResultEntity__uget_commonStrings this)) this (jr_str "getTransactionResultInterface") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResultEntity__m_createTableStatement_0 i64 -> i64
fn TransactionResultEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_paymentTransactionKeysFactory : i64 = (PaymentTransactionKeysFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (TransactionResultEntity__uget_sqlStrings this))) (TransactionResultEntity__uget_tableName this)) (jgetf_START (TransactionResultEntity__uget_sqlStrings this))) (OrderData__sget_ID)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (UserData__sget_USERNAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_RESULT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_PNREF (deref l_paymentTransactionKeysFactory)))) (jgetf_TWELVE_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_RESPMSG (deref l_paymentTransactionKeysFactory)))) (jgetf_BLOB_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_AUTHCODE (deref l_paymentTransactionKeysFactory)))) (jgetf_SIX_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_AVSADDR (deref l_paymentTransactionKeysFactory)))) (jgetf_ONE_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_AVSZIP (deref l_paymentTransactionKeysFactory)))) (jgetf_ONE_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ORIGRESULT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_STATUS (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_FRAUDCODE (deref l_paymentTransactionKeysFactory)))) (jgetf_TWO_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_FRAUDMSG (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_ERRCODE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_SCORE (deref l_paymentTransactionKeysFactory)))) (jgetf_THREE_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_REASON1 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_REASON2 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_REASON3 (deref l_paymentTransactionKeysFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION1 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION2 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION3 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION4 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION5 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION6 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXCEPTION7 (deref l_paymentTransactionKeysFactory)))) (jgetf_FOUR_INT_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (TransactionResultEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (TransactionResultEntity__uget_sqlStrings this))) (OrderData__sget_ID)) (jgetf_END (TransactionResultEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransactionResultEntity__m_createTable_0 i64 -> i64
fn TransactionResultEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig TransactionResultEntity__m_dropTable_0 i64 -> i64
fn TransactionResultEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

