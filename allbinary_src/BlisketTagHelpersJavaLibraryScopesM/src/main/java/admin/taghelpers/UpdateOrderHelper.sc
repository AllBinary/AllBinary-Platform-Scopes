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
# jpackage admin.taghelpers
# jclass UpdateOrderHelper extends TagHelper
# jfield UpdateOrderHelper logUtil request entryId orderId userName storeName shipDate orderDate transDate cancelDate status paymentMethod name type expiration number encryption billingName billingStreet billingCity billingState billingCode billingCountry shippingName shippingStreet shippingCity shippingState shippingCode shippingCountry shippingMethodName subTotal shippingCost tax total special userComment userCancelComment storeComment storeCancelComment
global UpdateOrderHelper__sinit = 0:i64
# jsig UpdateOrderHelper__clinit -> i64
fn UpdateOrderHelper__clinit ()
    returning i64
    if ((deref UpdateOrderHelper__sinit) != 0:i64)
        return 0:i64
    UpdateOrderHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig UpdateOrderHelper__initFields i64 -> i64
fn UpdateOrderHelper__initFields (this)
    returning i64
    let this = (jI this)
    (UpdateOrderHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateOrderHelper__init_2 i64 i64 i64 -> i64
fn UpdateOrderHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__initFields this)
    (UpdateOrderHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateOrderHelper__new_2 i64 i64 -> i64
fn UpdateOrderHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (UpdateOrderHelper__clinit)
    local this : i64 = (jnew (deref jcid_UpdateOrderHelper) (deref jsize_UpdateOrderHelper))
    (UpdateOrderHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpdateOrderHelper__m_getFormData_0 i64 -> i64
fn UpdateOrderHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (UpdateOrderHelper__uset_entryId this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (jgetf_ID (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_orderId this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_userName this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_storeName this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (jgetf_NAME (StoreFrontData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shipDate this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_SHIPPEDDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_orderDate this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_ORDERDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_transDate this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_TRANSDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_cancelDate this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_CANCELDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_status this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_STATUS)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_paymentMethod this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (PaymentData__sget_METHOD)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_name this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (PaymentData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_type this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (PaymentData__sget_TYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_expiration this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (PaymentData__sget_EXPIRATION)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_number this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (PaymentData__sget_NUMBER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_encryption this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (jgetf_ENCRYPTION (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_billingName this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (BillingAddressData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_billingStreet this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (BillingAddressData__sget_STREET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_billingCity this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (BillingAddressData__sget_CITY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_billingState this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (BillingAddressData__sget_STATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_billingCode this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (BillingAddressData__sget_CODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_billingCountry this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (BillingAddressData__sget_COUNTRY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingName this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingAddressData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingStreet this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingAddressData__sget_STREET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingCity this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingAddressData__sget_CITY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingState this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingAddressData__sget_STATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingCode this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingAddressData__sget_CODE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingCountry this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingAddressData__sget_COUNTRY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingMethodName this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (ShippingMethodData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_subTotal this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_SUBTOTAL)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_shippingCost this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_SHIPPINGCOST)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_tax this (jm_getParameter_1__hU (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_TAX)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_total this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderHistoryData__sget_TOTAL)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_special this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (jgetf_SPECIAL (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_userComment this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderData__sget_CUSTOMERCOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_userCancelComment this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderData__sget_CUSTOMERCANCELCOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_storeComment this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderData__sget_STORECOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateOrderHelper__uset_storeCancelComment this (jm_getParameter_1__hS (UpdateOrderHelper__uget_request this) (OrderData__sget_STORECANCELCOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateOrderHelper__m_update_0 i64 -> i64
fn UpdateOrderHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successful update")
        local l_orderHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_whereHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (jgetf_ID (EntryData__s_getInstance_0)) (UpdateOrderHelper__uget_entryId this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderData__sget_ID) (UpdateOrderHelper__uget_orderId this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (UserData__sget_USERNAME) (UpdateOrderHelper__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)) (UpdateOrderHelper__uget_storeName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_SHIPPEDDATE) (UpdateOrderHelper__uget_shipDate this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_ORDERDATE) (UpdateOrderHelper__uget_orderDate this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_TRANSDATE) (UpdateOrderHelper__uget_transDate this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_CANCELDATE) (UpdateOrderHelper__uget_cancelDate this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_STATUS) (UpdateOrderHelper__uget_status this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (PaymentData__sget_METHOD) (UpdateOrderHelper__uget_paymentMethod this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (PaymentData__sget_NAME) (UpdateOrderHelper__uget_name this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (PaymentData__sget_TYPE) (UpdateOrderHelper__uget_type this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (PaymentData__sget_EXPIRATION) (UpdateOrderHelper__uget_expiration this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (BillingAddressData__sget_NAME) (UpdateOrderHelper__uget_billingName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (BillingAddressData__sget_STREET) (UpdateOrderHelper__uget_billingStreet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (BillingAddressData__sget_CITY) (UpdateOrderHelper__uget_billingCity this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (BillingAddressData__sget_STATE) (UpdateOrderHelper__uget_billingState this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (BillingAddressData__sget_CODE) (UpdateOrderHelper__uget_billingCode this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (BillingAddressData__sget_COUNTRY) (UpdateOrderHelper__uget_billingCountry this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingAddressData__sget_NAME) (UpdateOrderHelper__uget_shippingName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingAddressData__sget_STREET) (UpdateOrderHelper__uget_shippingStreet this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingAddressData__sget_CITY) (UpdateOrderHelper__uget_shippingCity this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingAddressData__sget_STATE) (UpdateOrderHelper__uget_shippingState this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingAddressData__sget_CODE) (UpdateOrderHelper__uget_shippingCode this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingAddressData__sget_COUNTRY) (UpdateOrderHelper__uget_shippingCountry this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (ShippingMethodData__sget_NAME) (UpdateOrderHelper__uget_shippingMethodName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_SUBTOTAL) (UpdateOrderHelper__uget_subTotal this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_SHIPPINGCOST) (UpdateOrderHelper__uget_shippingCost this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hUS (deref l_orderHashMap) (OrderHistoryData__sget_TAX) (UpdateOrderHelper__uget_tax this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderHistoryData__sget_TOTAL) (UpdateOrderHelper__uget_total this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (jgetf_SPECIAL (EntryData__s_getInstance_0)) (UpdateOrderHelper__uget_special this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderData__sget_CUSTOMERCOMMENT) (UpdateOrderHelper__uget_userComment this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderData__sget_CUSTOMERCANCELCOMMENT) (UpdateOrderHelper__uget_userCancelComment this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderData__sget_STORECOMMENT) (UpdateOrderHelper__uget_storeComment this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_orderHashMap) (OrderData__sget_STORECANCELCOMMENT) (UpdateOrderHelper__uget_storeCancelComment this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_whereHashMap) (OrderData__sget_ID) (UpdateOrderHelper__uget_orderId this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_2__hOO__xHashMap_HashMap (OrderHistoryEntityFactory__s_getInstance_0) (deref l_whereHashMap) (deref l_orderHashMap))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UpdateOrderHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update order table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UpdateOrderHelper__uget_logUtil this) (jgetf_EXCEPTION (UpdateOrderHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

