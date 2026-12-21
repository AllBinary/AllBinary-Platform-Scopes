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
# jpackage org.allbinary.data.tables.user.commerce.money.payment.gateway
# jclass PaymentGatewayEntity extends AbSqlBean implements PaymentGatewayEntityInterface
# jfield PaymentGatewayEntity logUtil tableName
global PaymentGatewayEntity__sinit = 0:i64
# jsig PaymentGatewayEntity__clinit -> i64
fn PaymentGatewayEntity__clinit ()
    returning i64
    if ((deref PaymentGatewayEntity__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig PaymentGatewayEntity__initFields i64 -> i64
fn PaymentGatewayEntity__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentGatewayEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayEntity__uset_tableName this (jr_str "paymentgateways"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayEntity__init_0 i64 -> i64
fn PaymentGatewayEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (UserDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayEntity__initFields this)
    (jm_setTableName_1__hS this (PaymentGatewayEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_CONSTRUCTOR (PaymentGatewayEntity__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (PaymentGatewayEntity__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PaymentGatewayEntity__new_0 -> i64
fn PaymentGatewayEntity__new_0 ()
    returning i64
    (PaymentGatewayEntity__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayEntity) (deref jsize_PaymentGatewayEntity))
    (PaymentGatewayEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayEntity__m_add_1__pO__xPaymentGatewayInterface i64 i64 -> i64
fn PaymentGatewayEntity__m_add_1__pO__xPaymentGatewayInterface (this p_paymentGatewayInterface)
    returning i64
    let this = (jI this)
    let p_paymentGatewayInterface = (jI p_paymentGatewayInterface)
    local l_paymentGatewayInterface : i64 = p_paymentGatewayInterface
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_START (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_vector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getNext_0 (PaymentGatewayIdGenerator__new_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAllList_1__hU (deref l_vector) (jm_toVector_0 (PaymentGatewayEncryptedMapping__new_1 (deref l_paymentGatewayInterface))))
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
        (jm_add_1__hS (deref l_vector) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_END (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "add"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayEntity__uget_logUtil this) (jgetf_FAILURE (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "add") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayEntity__m_update_1__pO__xPaymentGatewayInterface i64 i64 -> i64
fn PaymentGatewayEntity__m_update_1__pO__xPaymentGatewayInterface (this p_paymentGatewayInterface)
    returning i64
    let this = (jI this)
    let p_paymentGatewayInterface = (jI p_paymentGatewayInterface)
    local l_paymentGatewayInterface : i64 = p_paymentGatewayInterface
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setLastModified_1__hS (deref l_paymentGatewayInterface) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        local l_whereKeyValuePairs : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyValuePairs) (jm_toString_0 (jgetf_NAME (StoreFrontData__s_getInstance_0))) (jm_getStoreName_0 (deref l_paymentGatewayInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyValuePairs) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (jm_getName_0 (deref l_paymentGatewayInterface)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_get_1__hS (deref l_whereKeyValuePairs) (jgetf_TIMECREATED (EntryData__s_getInstance_0))) != 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Don't update TimeCreated for update")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_updateHashMap : i64 = (jm_toHashMap_0 (PaymentGatewayEncryptedMapping__new_1 (deref l_paymentGatewayInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereKeyValuePairs) (deref l_updateHashMap))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "update"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayEntity__uget_logUtil this) (jgetf_FAILURE (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "update") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayEntity__m_getPaymentGatewayInterface_2__pSO__xString_BasicPaymentType i64 i64 i64 -> i64
fn PaymentGatewayEntity__m_getPaymentGatewayInterface_2__pSO__xString_BasicPaymentType (this p_storeName p_paymentType)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    let p_paymentType = (jI p_paymentType)
    local l_storeName : i64 = p_storeName
    local l_paymentType : i64 = p_paymentType
    loop ()
        local l_paymentGatewayHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_whereKeyAndValue : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyAndValue) (jm_toString_0 (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereKeyAndValue) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (jm_getName_0 (deref l_paymentType)))
        if ((deref jexc) != 0:i64)
            break;
        l_paymentGatewayHashMap = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_whereKeyAndValue))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_paymentGatewayHashMap) != 0:i64)))
            local l_userName : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (UserData__sget_USERNAME)))
            if ((deref jexc) != 0:i64)
                break;
            local l_password : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (UserData__sget_PASSWORD)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special1 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL1)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special2 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL2)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special3 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL3)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special4 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL4)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special5 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL5)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special6 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL6)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special7 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL7)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special8 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL8)))
            if ((deref jexc) != 0:i64)
                break;
            local l_special9 : i64 = (jm_get_1__hS (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL9)))
            if ((deref jexc) != 0:i64)
                break;
            local l_superCrypt : i64 = (SuperCrypt__new_1 (PaymentGatewayData__sget_CRYPTNUM))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (UserData__sget_USERNAME)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_userName)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (UserData__sget_PASSWORD)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_password)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL1)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special1)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL2)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special2)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL3)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special3)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL4)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special4)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL5)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special5)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL6)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special6)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL7)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special7)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL8)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special8)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSU (deref l_paymentGatewayHashMap) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL9)) (jm_decrypt_1__hS (deref l_superCrypt) (deref l_special9)))
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentGatewayInterface : i64 = (jm_getInstance_1__hO__xHashMap (PaymentGatewayInterfaceFactory__new_0) (deref l_paymentGatewayHashMap))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "getPaymentGatewayInterface()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_paymentGatewayInterface)
        else
            return (jm_getInstance_1__hO__xBasicPaymentType (PaymentGatewayInterfaceFactory__new_0) (deref l_paymentType))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayEntity__uget_logUtil this) (jr_concat (jr_str "Command Failed for paymentType: ") (jm_getName_0 (deref l_paymentType))) this (jr_str "getPaymentGatewayInterface") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayEntity__m_findPaymentTypeVectorByStore_1__pS i64 i64 -> i64
fn PaymentGatewayEntity__m_findPaymentTypeVectorByStore_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    loop ()
        local l_paymentGatewayNameVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        l_paymentGatewayNameVector = (AbSqlBean__m_getColumnWhere_3__hSSS this (jm_toString_0 (PaymentGatewayData__sget_NAME)) (jm_toString_0 (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_paymentGatewayNameVector) != 0:i64)))
            local l_paymentGatewayVector : i64 = (BasicArrayListD__new_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_paymentGatewayNameVector))
            if ((deref jexc) != 0:i64)
                break;
            local l_i : i64 = 0:i64
            local jfirst_N80618 : bool = true
            loop ()
                if (not (deref jfirst_N80618))
                    l_i = (ji ((deref l_i) + 1:i64))
                    _;
                jfirst_N80618 = false
                if (not (jt (jb ((deref l_i) < (deref l_size)))))
                    break;
                local l_paymentTypeString : i64 = (jm_get_1__hI (deref l_paymentGatewayNameVector) (deref l_i))
                if ((deref jexc) != 0:i64)
                    break;
                local l_paymentType : i64 = (jm_get_1__hS (BasicPaymentTypeUtil__s_getInstance_0) (deref l_paymentTypeString))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_add_1__hO__xBasicPaymentType (deref l_paymentGatewayVector) (deref l_paymentType))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "findPaymentTypeVectorByStore()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_paymentGatewayVector)
        else
            return (BasicArrayListD__new_0)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayEntity__uget_logUtil this) (jgetf_FAILURE (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "findPaymentTypeVectorByStore") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayEntity__m_remove_2__pSO__xString_BasicPaymentType i64 i64 i64 -> i64
fn PaymentGatewayEntity__m_remove_2__pSO__xString_BasicPaymentType (this p_storeName p_paymentType)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    let p_paymentType = (jI p_paymentType)
    local l_storeName : i64 = p_storeName
    local l_paymentType : i64 = p_paymentType
    loop ()
        local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (jm_toString_0 (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_storeName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (jm_getName_0 (deref l_paymentType)))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_deleteWhere_1__hO__xHashMap this (deref l_whereHashMap))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayEntity__uget_logUtil this) (jgetf_SUCCESS (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "remove"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayEntity__uget_logUtil this) (jgetf_FAILURE (PaymentGatewayEntity__uget_commonStrings this)) this (jr_str "remove") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayEntity__m_createTableStatement_0 i64 -> i64
fn PaymentGatewayEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CREATE_TABLE (PaymentGatewayEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_START (PaymentGatewayEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ENABLE (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentData__sget_METHOD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_MODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_TESTPROTOCOL)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_TESTSERVER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_TESTPORT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_TESTPATH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SERVERPROTOCOL)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SERVER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SERVERPORT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SERVERPATH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UserData__sget_USERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UserData__sget_PASSWORD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_TIMEOUT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYPROTOCOL)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYSERVER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYPORT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYPATH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYUSERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYPASSWORD)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_PROXYTIMEOUT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL1)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL2)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL3)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL4)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL5)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL6)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL7)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL8)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_SPECIAL9)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TIMECREATED (EntryData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (PaymentGatewayEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_PRIMARY_KEY (PaymentGatewayEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PaymentGatewayData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_END (PaymentGatewayEntity__uget_sqlStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig PaymentGatewayEntity__m_createTable_0 i64 -> i64
fn PaymentGatewayEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig PaymentGatewayEntity__m_dropTable_0 i64 -> i64
fn PaymentGatewayEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)

