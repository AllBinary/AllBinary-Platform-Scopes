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
# jpackage org.allbinary.data.tables.user.commerce.inventory.order
# jclass OrderHistoryEntity extends AbSqlBean implements OrderHistoryEntityInterface
# jfield OrderHistoryEntity logUtil tableName
global OrderHistoryEntity__sinit = 0:i64
# jsig OrderHistoryEntity__clinit -> i64
fn OrderHistoryEntity__clinit ()
    returning i64
    if ((deref OrderHistoryEntity__sinit) != 0:i64)
        return 0:i64
    OrderHistoryEntity__sinit = 1:i64
    (AbSqlBean__clinit)
    return 0:i64
# jsig OrderHistoryEntity__initFields i64 -> i64
fn OrderHistoryEntity__initFields (this)
    returning i64
    let this = (jI this)
    (OrderHistoryEntity__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryEntity__uset_tableName this (jr_str "orderhistory"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryEntity__init_0 i64 -> i64
fn OrderHistoryEntity__init_0 (this)
    returning i64
    let this = (jI this)
    (AbSqlBean__init_1 this (HistoryDbInitInfo__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryEntity__initFields this)
    (jm_setTableName_1__hS this (OrderHistoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryEntity__new_0 -> i64
fn OrderHistoryEntity__new_0 ()
    returning i64
    (OrderHistoryEntity__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistoryEntity) (deref jsize_OrderHistoryEntity))
    (OrderHistoryEntity__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistoryEntity__m_insert_2__pSO__xString_Order i64 i64 i64 -> i64
fn OrderHistoryEntity__m_insert_2__pSO__xString_Order (this p_userName p_order)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    let p_order = (jI p_order)
    local l_userName : i64 = p_userName
    local l_order : i64 = p_order
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_paymentInterface : i64 = (jm_getDefault_1__hS (PaymentEntity__new_0) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        local l_billingAddress : i64 = (jm_getDefault_0 (BillingAddressesEntity__new_1 (deref l_userName)))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingAddress : i64 = (jm_getDefault_0 (ShippingAddressesEntity__new_1 (deref l_userName)))
        if ((deref jexc) != 0:i64)
            break;
        local l_abeClientInformation : i64 = (ServiceClientInformationInterfaceFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingInterface : i64 = (jm_getShippingInterface_1__hS (ShippingMethods__new_2 (deref l_abeClientInformation) (deref l_storeFrontInterface)) (jm_getShippingMethod_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingCost : i64 = (jm_getCost_1__hO__xOrder (deref l_shippingInterface) (deref l_order))
        if ((deref jexc) != 0:i64)
            break;
        local l_basketInterface : i64 = (jm_getBasket_0 (deref l_order))
        if ((deref jexc) != 0:i64)
            break;
        local l_subTotal : i64 = (jm_getSubTotal_0 (deref l_basketInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_taxRate : i64 = (jm_getTaxRate_2__hOO__xStreetAddress_StoreFrontInterface (jm_getInstance_2__hOO__xAbeClientInformationInterface_StoreFrontInterface (TaxFactory__s_getInstance_0) (deref l_abeClientInformation) (deref l_storeFrontInterface)) (deref l_shippingAddress) (deref l_storeFrontInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_tax : i64 = (Money__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_total : i64 = (Money__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_total) (jm_toString_0 (deref l_shippingCost)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_total) (jm_toString_0 (deref l_subTotal)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_tax) (jm_toString_0 (deref l_total)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_multiply_1__hO__xFloat (deref l_tax) (deref l_taxRate))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_total) (jm_toString_0 (deref l_tax)))
        if ((deref jexc) != 0:i64)
            break;
        local l_empty : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getNext_0 (OrderHistoryIdGenerator__new_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_ZERO : i64 = (jgetf_ZERO_STRING (TableDataFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getId_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_userName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getStoreName_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_ZERO))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_ZERO))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (deref l_ZERO))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (OrderHistoryData__sget_PREPROCESSING))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getPaymentMethod_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_paymentInterface) != 0:i64)))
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
            _;
        else
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_ZERO))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_billingAddress) != 0:i64)))
            (jm_add_1__hS (deref l_vector) (jm_getName_0 (deref l_billingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getStreet_0 (deref l_billingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCity_0 (deref l_billingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getState_0 (deref l_billingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCode_0 (deref l_billingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCountry_0 (deref l_billingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((deref l_shippingAddress) != 0:i64)))
            (jm_add_1__hS (deref l_vector) (jm_getName_0 (deref l_shippingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getStreet_0 (deref l_shippingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCity_0 (deref l_shippingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getState_0 (deref l_shippingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCode_0 (deref l_shippingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getCountry_0 (deref l_shippingAddress)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (deref l_empty))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_add_1__hS (deref l_vector) (jm_getShippingMethod_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_toString_0 (deref l_subTotal)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_toString_0 (deref l_shippingCost)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_toString_0 (deref l_tax)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_toString_0 (deref l_total)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getSpecial_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getUserComments_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getUserCancelComments_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getStoreComments_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_vector) (jm_getStoreCancelComments_0 (deref l_order)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList this (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (OrderHistoryEntity__uget_logUtil this) (jgetf_SUCCESS (OrderHistoryEntity__uget_commonStrings this)) this (OrderHistoryEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (OrderHistoryEntity__uget_logUtil this) (jr_concat (jr_str "Command Failed: ") (jr_strOf (deref l_vector))) this (OrderHistoryEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryEntity__m_insert_1__pO__xBasicArrayList i64 i64 -> i64
fn OrderHistoryEntity__m_insert_1__pO__xBasicArrayList (this p_values)
    returning i64
    let this = (jI this)
    let p_values = (jI p_values)
    local l_values : i64 = p_values
    loop ()
        (AbSqlBean__m_insert_1__hO__xBasicArrayList this (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOU (OrderHistoryEntity__uget_logUtil this) (jgetf_SUCCESS (OrderHistoryEntity__uget_commonStrings this)) this (OrderHistoryEntity__uget_INSERT this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOUU (OrderHistoryEntity__uget_logUtil this) (jgetf_FAILURE (OrderHistoryEntity__uget_commonStrings this)) this (OrderHistoryEntity__uget_INSERT this) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryEntity__m_setStatus_2__pSS i64 i64 i64 -> i64
fn OrderHistoryEntity__m_setStatus_2__pSS (this p_orderId p_status)
    returning i64
    let this = (jI this)
    let p_orderId = (jI p_orderId)
    let p_status = (jI p_status)
    local l_orderId : i64 = p_orderId
    local l_status : i64 = p_status
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        local l_updateHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateHashMap) (OrderHistoryData__sget_STATUS) (deref l_status))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_CANCELLED)) == 0:i64)))
            (jm_put_2__hSS (deref l_updateHashMap) (OrderHistoryData__sget_CANCELDATE) (deref l_time))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_SHIPPED)) == 0:i64)))
                (jm_put_2__hSS (deref l_updateHashMap) (OrderHistoryData__sget_SHIPPEDDATE) (deref l_time))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (AbSqlBean__m_updateWhere_3__hSSO__xString_String_HashMap this (OrderData__sget_ID) (deref l_orderId) (deref l_updateHashMap))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderHistoryEntity__uget_logUtil this) (jgetf_FAILURE (OrderHistoryEntity__uget_commonStrings this)) this (jr_str "setStatus") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryEntity__m_setPaymentMethod_2__pSS i64 i64 i64 -> i64
fn OrderHistoryEntity__m_setPaymentMethod_2__pSS (this p_orderId p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_orderId = (jI p_orderId)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_orderId : i64 = p_orderId
    local l_paymentMethod : i64 = p_paymentMethod
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        local l_updateHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateHashMap) (PaymentData__sget_METHOD) (deref l_paymentMethod))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_updateHashMap) (OrderHistoryData__sget_TRANSDATE) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (AbSqlBean__m_updateWhere_3__hSSO__xString_String_HashMap this (OrderData__sget_ID) (deref l_orderId) (deref l_updateHashMap))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderHistoryEntity__uget_logUtil this) (jgetf_FAILURE (OrderHistoryEntity__uget_commonStrings this)) this (jr_str "setPaymentMethod") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryEntity__m_getStoreOrders_1__pO__xStoreFrontInterface i64 i64 -> i64
fn OrderHistoryEntity__m_getStoreOrders_1__pO__xStoreFrontInterface (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_orderReviewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_whereHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (jm_getName_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_whereHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_orderHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N86374 : bool = true
    loop ()
        if (not (deref jfirst_N86374))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N86374 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_orderReviewHashMap : i64 = (jm_get_1__hI (deref l_orderHashMapVector) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderReview : i64 = (OrderHistory__new_2 (Basket__new_0) (deref l_orderReviewHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xOrderHistory (deref l_orderReviewVector) (deref l_orderReview))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_orderReviewVector)
# jsig OrderHistoryEntity__m_getOrders_1__pS i64 i64 -> i64
fn OrderHistoryEntity__m_getOrders_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    local l_orderReviewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_whereHashMap) (UserData__sget_USERNAME) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHashMapVector : i64 = (AbSqlBean__m_getRows_1__hO__xHashMap this (deref l_whereHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_orderHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N86916 : bool = true
    loop ()
        if (not (deref jfirst_N86916))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N86916 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_orderReviewHashMap : i64 = (jm_get_1__hI (deref l_orderHashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderReview : i64 = (OrderHistory__new_2 (Basket__new_0) (deref l_orderReviewHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xOrderHistory (deref l_orderReviewVector) (deref l_orderReview))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_orderReviewVector)
# jsig OrderHistoryEntity__m_getOrders_3__pSSS i64 i64 i64 i64 -> i64
fn OrderHistoryEntity__m_getOrders_3__pSSS (this p_status p_fromDate p_toDate)
    returning i64
    let this = (jI this)
    let p_status = (jI p_status)
    let p_fromDate = (jI p_fromDate)
    let p_toDate = (jI p_toDate)
    local l_status : i64 = p_status
    local l_fromDate : i64 = p_fromDate
    local l_toDate : i64 = p_toDate
    local l_orderReviewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_whereHashMap) (OrderHistoryData__sget_STATUS) (deref l_status))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHashMapVector : i64 = (AbSqlBean__m_getRowsWhereBetween_4__hOSSS__xHashMap_String_String_String this (deref l_whereHashMap) (OrderHistoryData__sget_ORDERDATE) (deref l_fromDate) (deref l_toDate))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_orderHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N87486 : bool = true
    loop ()
        if (not (deref jfirst_N87486))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N87486 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_orderReviewHashMap : i64 = (jm_get_1__hI (deref l_orderHashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderReview : i64 = (OrderHistory__new_2 (Basket__new_0) (deref l_orderReviewHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xOrderHistory (deref l_orderReviewVector) (deref l_orderReview))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_orderReviewVector)
# jsig OrderHistoryEntity__m_getOrders_2__pSS i64 i64 i64 -> i64
fn OrderHistoryEntity__m_getOrders_2__pSS (this p_fromDate p_toDate)
    returning i64
    let this = (jI this)
    let p_fromDate = (jI p_fromDate)
    let p_toDate = (jI p_toDate)
    local l_fromDate : i64 = p_fromDate
    local l_toDate : i64 = p_toDate
    local l_orderReviewVector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHashMapVector : i64 = (AbSqlBean__m_getRowsWhereBetween_3__hSSS this (OrderHistoryData__sget_ORDERDATE) (deref l_fromDate) (deref l_toDate))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_orderHashMapVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N87984 : bool = true
    loop ()
        if (not (deref jfirst_N87984))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N87984 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_orderReviewHashMap : i64 = (jm_get_1__hI (deref l_orderHashMapVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderReview : i64 = (OrderHistory__new_2 (Basket__new_0) (deref l_orderReviewHashMap))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xOrderHistory (deref l_orderReviewVector) (deref l_orderReview))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_orderReviewVector)
# jsig OrderHistoryEntity__m_getOrder_1__pS i64 i64 -> i64
fn OrderHistoryEntity__m_getOrder_1__pS (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_whereHashMap) (OrderData__sget_ID) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderReviewHashMap : i64 = (AbSqlBean__m_getRow_1__hO__xHashMap this (deref l_whereHashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_orderReviewHashMap) != 0:i64)))
        local l_orderHistory : i64 = (OrderHistory__new_2 (Basket__new_0) (deref l_orderReviewHashMap))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_orderHistory)
    else
        return 0:i64
# jsig OrderHistoryEntity__m_createTableStatement_0 i64 -> i64
fn OrderHistoryEntity__m_createTableStatement_0 (this)
    returning i64
    let this = (jI this)
    local l_entryData : i64 = (EntryData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "CREATE TABLE "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryEntity__uget_tableName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " ("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_ID))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (UserData__sget_USERNAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_SHIPPEDDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_ORDERDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_TRANSDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_CANCELDATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_STATUS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentData__sget_METHOD))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(255) ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentData__sget_TYPE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(255) ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentData__sget_EXPIRATION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(255) ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentData__sget_NUMBER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(255) ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ENCRYPTION (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BIGINT(19) UNSIGNED ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BillingAddressData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BillingAddressData__sget_STREET))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BillingAddressData__sget_CITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BillingAddressData__sget_STATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BillingAddressData__sget_CODE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (BillingAddressData__sget_COUNTRY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_STREET))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_CITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_STATE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_CODE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingAddressData__sget_COUNTRY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (ShippingMethodData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_SUBTOTAL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_SHIPPINGCOST))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hU (deref l_stringBuffer) (OrderHistoryData__sget_TAX))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderHistoryData__sget_TOTAL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_MAX_CHAR_COLUMN_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPECIAL (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VARCHAR(255) ,"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_CUSTOMERCOMMENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_CUSTOMERCANCELCOMMENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_STORECOMMENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OrderData__sget_STORECANCELCOMMENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_BLOB_NOT_NULL (OrderHistoryEntity__uget_sqlTypeStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "PRIMARY KEY("))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (deref l_entryData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str ") )"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig OrderHistoryEntity__m_createTable_0 i64 -> i64
fn OrderHistoryEntity__m_createTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_createTable_1__hO this (jm_createTableStatement_0 this))
# jsig OrderHistoryEntity__m_dropTable_0 i64 -> i64
fn OrderHistoryEntity__m_dropTable_0 (this)
    returning i64
    let this = (jI this)
    return (AbSqlBean__m_dropTable_0 this)
# jsig OrderHistoryEntity__m_update_2__pOO__xHashMap_HashMap i64 i64 i64 -> i64
fn OrderHistoryEntity__m_update_2__pOO__xHashMap_HashMap (this p_whereHashMap p_orderHashMap)
    returning i64
    let this = (jI this)
    let p_whereHashMap = (jI p_whereHashMap)
    let p_orderHashMap = (jI p_orderHashMap)
    local l_whereHashMap : i64 = p_whereHashMap
    local l_orderHashMap : i64 = p_orderHashMap
    loop ()
        (OrderHistoryEntity__u_updateWhere_2__hOO__xHashMap_HashMap this (deref l_whereHashMap) (deref l_orderHashMap))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

