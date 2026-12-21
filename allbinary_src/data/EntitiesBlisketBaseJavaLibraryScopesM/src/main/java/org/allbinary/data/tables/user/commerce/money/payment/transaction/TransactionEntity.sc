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
# jclass TransactionEntity extends AbSqlBean implements TransactionEntityInterface
# jfield TransactionEntity logUtil tableName
global TransactionEntity__sinit = 0:i64
# jsig TransactionEntity__clinit -> i64
fn TransactionEntity__clinit ()
    returning i64
    if ((deref TransactionEntity__sinit) != 0:i64)
        return 0:i64
    TransactionEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig TransactionEntity__initFields i64 -> i64
fn TransactionEntity__initFields (this)
    returning i64
    let this = (jI this)
    (TransactionEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionEntity__uset_tableName this (jr_str "vtrans"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionEntity__init_0 i64 -> i64
fn TransactionEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionEntity__initFields this)
    (jm_setTableName_1__hS this (TransactionEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionEntity__new_0 -> i64
fn TransactionEntity__new_0 ()
    returning i64
    (TransactionEntity__clinit)
    local this : i64 = (jnew (deref jcid_TransactionEntity) (deref jsize_TransactionEntity))
    (TransactionEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionEntity__m_remove_2__pSS i64 i64 i64 -> i64
fn TransactionEntity__m_remove_2__pSS (this p_userName p_orderNumber)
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
            (jm_putF_3__hSOS (TransactionEntity__uget_logUtil this) (jgetf_SUCCESS (TransactionEntity__uget_commonStrings this)) this (jr_str "remove"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransactionEntity__uget_logUtil this) (jgetf_FAILURE (TransactionEntity__uget_commonStrings this)) this (jr_str "remove") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionEntity__m_add_3__pSSO__xString_String_PaymentTransactionInterface i64 i64 i64 i64 -> i64
fn TransactionEntity__m_add_3__pSSO__xString_String_PaymentTransactionInterface (this p_userName p_orderNumber p_paymentTransactionInterface)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_orderNumber = (jI p_orderNumber)
    let p_paymentTransactionInterface = (jI p_paymentTransactionInterface)
    local l_userName : i64 = p_userName
    local l_orderNumber : i64 = p_orderNumber
    local l_paymentTransactionInterface : i64 = p_paymentTransactionInterface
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
        (jm_addAllList_1__hU (deref l_values) (jm_toVector_0 (deref l_paymentTransactionInterface)))
        if ((deref jexc) != 0:i64)
            break;
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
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
            (jm_putF_3__hSOS (TransactionEntity__uget_logUtil this) (jgetf_SUCCESS (TransactionEntity__uget_commonStrings this)) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransactionEntity__uget_logUtil this) (jgetf_FAILURE (TransactionEntity__uget_commonStrings this)) this (jr_str "add") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionEntity__m_createTableStatement_0 i64 -> i64
fn TransactionEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_paymentTransactionKeysFactory : i64 = (PaymentTransactionKeysFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (TransactionEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (TransactionEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (TransactionEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_ID)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (UserData__sget_USERNAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_TRXTYPE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_TENDER (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ACCT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EXPDATE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_AMT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_AUTHCODE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_MICR (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_CHECKNUM (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_NAME (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_STREET (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_CITY (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_STATE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ZIP (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_DL (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_EMAIL (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_COMMENT1 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_COMMENT2 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ORIGID (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_PONUM (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_DESC (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_DESC1TO4 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_INVNUM (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPTOZIP (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SWIPE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_TAXAMT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_COMMCARD (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_DUTYAMT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_FREIGHTAMT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ORDERDATE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_TAXEXEMPT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_COUNTRYCODE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_CUSTCODE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_CVV2 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ABA (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_ACCTTYPE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_DISCOUNT (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_FIRSTNAME (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_LASTNAME (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPFROMZIP (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_PRENOTE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_CHKTYPE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_DOB (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_PHONENUM (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SS (deref l_paymentTransactionKeysFactory)))) (jr_str " VARCHAR(30) NOT NULL,")) (jm_toString_0 (jgetf_COMPANYNAME (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_COUNTRY (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPTOCITY (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPTOFIRSTNAME (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPTOLASTNAME (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPTOSTATE (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SHIPTOSTREET (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SPECIAL1 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SPECIAL2 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jm_toString_0 (jgetf_SPECIAL3 (deref l_paymentTransactionKeysFactory)))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (TransactionEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (TransactionEntity__uget_sqlStrings this))) (OrderData__sget_ID)) (jgetf_END (TransactionEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig TransactionEntity__m_createTable_0 i64 -> i64
fn TransactionEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig TransactionEntity__m_dropTable_0 i64 -> i64
fn TransactionEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

