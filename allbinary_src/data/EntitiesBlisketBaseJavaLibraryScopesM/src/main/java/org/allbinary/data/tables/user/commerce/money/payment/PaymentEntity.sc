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
# jpackage org.allbinary.data.tables.user.commerce.money.payment
# jclass PaymentEntity extends AbSqlBean implements PaymentEntityInterface
# jfield PaymentEntity logUtil tableName
global PaymentEntity__sinit = 0:i64
# jsig PaymentEntity__clinit -> i64
fn PaymentEntity__clinit ()
    returning i64
    if ((deref PaymentEntity__sinit) != 0:i64)
        return 0:i64
    PaymentEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig PaymentEntity__initFields i64 -> i64
fn PaymentEntity__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentEntity__uset_tableName this (jr_str "payment"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__init_0 i64 -> i64
fn PaymentEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentEntity__initFields this)
    (jm_setTableName_1__hS this (PaymentEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__new_0 -> i64
fn PaymentEntity__new_0 ()
    returning i64
    (PaymentEntity__clinit)
    local this : i64 = (jnew (deref jcid_PaymentEntity) (deref jsize_PaymentEntity))
    (PaymentEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentEntity__m_getLastId_1__pS i64 i64 -> i64
fn PaymentEntity__m_getLastId_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    return (AbSqlBean__m_getLargestIntegerInColumnWhere_3__hSSS this (PaymentData__sget_ID) (UserData__sget_USERNAME) (deref l_userName))
# jsig PaymentEntity__m_setDefault_2__pSO__xString_Integer i64 i64 i64 -> i64
fn PaymentEntity__m_setDefault_2__pSO__xString_Integer (this p_userName p_index)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_index = (jI p_index)
    local l_userName : i64 = p_userName
    local l_index : i64 = p_index
    loop ()
        local l_updateKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_whereKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyAndValue) (UserData__sget_USERNAME) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentInterface : i64 = (jm_getDefault_1__hS this (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_paymentInterface) != 0:i64)))
            (jm_put_2__hSS (deref l_updateKeyAndValue) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (deref l_whereKeyAndValue) (PaymentData__sget_ID) (jm_getId_0 (deref l_paymentInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereKeyAndValue) (deref l_updateKeyAndValue))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jgetf_DEFAULT (EntryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyAndValue) (PaymentData__sget_ID) (jm_toString_0 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereKeyAndValue) (deref l_updateKeyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentEntity__uget_commonStrings this)) this (jr_str "setDefault"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentEntity__uget_logUtil this) (jgetf_FAILURE (PaymentEntity__uget_commonStrings this)) this (jr_str "setDefault") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__m_get_1__pS i64 i64 -> i64
fn PaymentEntity__m_get_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    loop ()
        local l_paymentVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_keyAndValue) (UserData__sget_USERNAME) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentList : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_keyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_paymentList))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N77012 : bool = true
        loop ()
            if (not (deref jfirst_N77012))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N77012 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_paymentHashMap : i64 = (jm_get_1__hI (deref l_paymentList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_payment : i64 = (Payment__new_1 (deref l_paymentHashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_payment) != 0:i64)))
                (jm_add_1__hO__xPayment (deref l_paymentVector) (deref l_payment))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_paymentVector)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentEntity__uget_logUtil this) (jgetf_FAILURE (PaymentEntity__uget_commonStrings this)) this (jgetf_GET (PaymentEntity__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__m_getDefault_1__pS i64 i64 -> i64
fn PaymentEntity__m_getDefault_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    loop ()
        local l_paymentHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_updateKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jgetf_DEFAULT (EntryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateKeyAndValue) (UserData__sget_USERNAME) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        l_paymentHashMap = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_updateKeyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_paymentHashMap) != 0:i64)))
            local l_payment : i64 = (Payment__new_1 (deref l_paymentHashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (PaymentEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentEntity__uget_commonStrings this)) this (jr_str "getDefault"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_payment)
        else
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentEntity__uget_logUtil this) (jgetf_FAILURE (PaymentEntity__uget_commonStrings this)) this (jr_str "getDefault") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__m_remove_2__pSO__xString_Integer i64 i64 i64 -> i64
fn PaymentEntity__m_remove_2__pSO__xString_Integer (this p_userName p_index)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_index = (jI p_index)
    local l_userName : i64 = p_userName
    local l_index : i64 = p_index
    loop ()
        local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (UserData__sget_USERNAME) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSO__xString_String (deref l_whereHashMap) (PaymentData__sget_ID) (jm_toString_0 (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_deleteWhere_1__hO__xHashMap this (deref l_whereHashMap))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentEntity__uget_commonStrings this)) this (jr_str "remove"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentEntity__uget_logUtil this) (jgetf_FAILURE (PaymentEntity__uget_commonStrings this)) this (jr_str "remove") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__m_add_2__pSO__xString_PaymentInterface i64 i64 i64 -> i64
fn PaymentEntity__m_add_2__pSO__xString_PaymentInterface (this p_userName p_paymentInterface)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_paymentInterface = (jI p_paymentInterface)
    local l_userName : i64 = p_userName
    local l_paymentInterface : i64 = p_paymentInterface
    loop ()
        local l_vector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getNext_0 (PaymentIdGenerator__new_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getName_0 (deref l_paymentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getType_0 (deref l_paymentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_vector) (jm_getExpiration_0 (deref l_paymentInterface)))
        if ((deref jexc) != 0:i64)
            break;
        local l_random : i64 = (jm_nextInt_1__hI (Random__new_0) (SuperCrypt__sget_KEYMAX))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (deref l_vector) (jm_encrypt_1__hS (SuperCrypt__new_1 (deref l_random)) (jm_getNumber_0 (deref l_paymentInterface))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_toString_0 (Integer__new_1 (deref l_random))))
        if ((deref jexc) != 0:i64)
            break;
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentEntity__uget_commonStrings this)) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentEntity__uget_logUtil this) (jgetf_FAILURE (PaymentEntity__uget_commonStrings this)) this (jr_str "add") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__m_createTableStatement_0 i64 -> i64
fn PaymentEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_entryData : i64 = (EntryData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (PaymentEntity__uget_sqlStrings this))) (PaymentEntity__uget_tableName this)) (jgetf_START (PaymentEntity__uget_sqlStrings this))) (PaymentData__sget_ID)) (jgetf_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (UserData__sget_USERNAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (jgetf_DEFAULT (deref l_entryData))) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (PaymentData__sget_NAME)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (PaymentData__sget_TYPE)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (PaymentData__sget_EXPIRATION)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (PaymentData__sget_NUMBER)) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (jgetf_ENCRYPTION (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (jgetf_TIMECREATED (deref l_entryData))) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (PaymentEntity__uget_sqlTypeStrings this))) (jgetf_PRIMARY_KEY (PaymentEntity__uget_sqlStrings this))) (PaymentData__sget_ID)) (jgetf_END (PaymentEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig PaymentEntity__m_createTable_0 i64 -> i64
fn PaymentEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig PaymentEntity__m_drop_0 i64 -> i64
fn PaymentEntity__m_drop_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig PaymentEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn PaymentEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntity__m_dropTable_0 i64 -> i64
fn PaymentEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

