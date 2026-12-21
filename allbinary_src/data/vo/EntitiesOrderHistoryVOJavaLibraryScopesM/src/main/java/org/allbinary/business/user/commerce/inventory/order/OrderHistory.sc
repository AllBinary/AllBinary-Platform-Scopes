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
# jpackage org.allbinary.business.user.commerce.inventory.order
# jclass OrderHistory extends Order implements OrderHistoryInterface
# jfield OrderHistory userName shippingAddress billingAddress payment shipDate orderDate transDate cancelDate status subTotal shippingCost taxes total
global OrderHistory__sinit = 0:i64
# jsig OrderHistory__clinit -> i64
fn OrderHistory__clinit ()
    returning i64
    if ((deref OrderHistory__sinit) != 0:i64)
        return 0:i64
    OrderHistory__sinit = 1:i64
    (Order__clinit)
    return 0:i64
# jsig OrderHistory__initFields i64 -> i64
fn OrderHistory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrderHistory__init_1 i64 i64 -> i64
fn OrderHistory__init_1 (this p_basketInterface)
    returning i64
    let this = (jI this)
    let p_basketInterface = (jI p_basketInterface)
    local l_basketInterface : i64 = p_basketInterface
    (Order__init_1 this (deref l_basketInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__initFields this)
    return 0:i64
# jsig OrderHistory__new_1 i64 -> i64
fn OrderHistory__new_1 (p_basketInterface)
    returning i64
    let p_basketInterface = (jI p_basketInterface)
    (OrderHistory__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistory) (deref jsize_OrderHistory))
    (OrderHistory__init_1 (deref this) p_basketInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistory__init_2 i64 i64 i64 -> i64
fn OrderHistory__init_2 (this p_basketInterface p_orderHistory)
    returning i64
    let this = (jI this)
    let p_basketInterface = (jI p_basketInterface)
    let p_orderHistory = (jI p_orderHistory)
    local l_basketInterface : i64 = p_basketInterface
    local l_orderHistory : i64 = p_orderHistory
    (Order__init_6 this (jm_getStoreName_0 (deref l_orderHistory)) (deref l_basketInterface) (jm_getId_0 (deref l_orderHistory)) (jm_getShippingMethod_0 (deref l_orderHistory)) (jm_getSpecial_0 (deref l_orderHistory)) (jm_getPaymentMethod_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__initFields this)
    (OrderHistory__uset_userName this (jm_getUserName_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_shippingAddress this (jm_getShippingAddress_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_billingAddress this (jm_getBillingAddress_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_payment this (jm_getPaymentInfo_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_shipDate this (jm_getShipDate_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_orderDate this (jm_getOrderDate_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_transDate this (jm_getTransDate_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_cancelDate this (jm_getCancelDate_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_status this (jm_getStatus_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_subTotal this (jm_getSubTotal_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_shippingCost this (jm_getShippingCost_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_taxes this (jm_getTaxes_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_total this (jm_getTotal_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setUserComments_1__hO__xString this (jm_getUserComments_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setUserCancelComments_1__hO__xString this (jm_getUserCancelComments_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setStoreComments_1__hO__xString this (jm_getStoreComments_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setStoreCancelComments_1__hO__xString this (jm_getStoreCancelComments_0 (deref l_orderHistory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistory__new_2 i64 i64 -> i64
fn OrderHistory__new_2 (p_basketInterface p_orderHistory)
    returning i64
    let p_basketInterface = (jI p_basketInterface)
    let p_orderHistory = (jI p_orderHistory)
    (OrderHistory__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistory) (deref jsize_OrderHistory))
    (OrderHistory__init_2 (deref this) p_basketInterface p_orderHistory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistory__init_b_2 i64 i64 i64 -> i64
fn OrderHistory__init_b_2 (this p_basketInterface p_orderHistoryHashMap)
    returning i64
    let this = (jI this)
    let p_basketInterface = (jI p_basketInterface)
    let p_orderHistoryHashMap = (jI p_orderHistoryHashMap)
    local l_basketInterface : i64 = p_basketInterface
    local l_orderHistoryHashMap : i64 = p_orderHistoryHashMap
    (Order__init_6 this (jm_get_1__hS (deref l_orderHistoryHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0))) (deref l_basketInterface) (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderData__sget_ID)) (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingMethodData__sget_NAME)) (jm_get_1__hS (deref l_orderHistoryHashMap) (jgetf_SPECIAL (EntryData__s_getInstance_0))) (jm_get_1__hS (deref l_orderHistoryHashMap) (PaymentData__sget_METHOD)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__initFields this)
    (OrderHistory__uset_shippingAddress this (StreetAddress__new_6 (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingAddressData__sget_NAME)) (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingAddressData__sget_STREET)) (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingAddressData__sget_CITY)) (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingAddressData__sget_STATE)) (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingAddressData__sget_CODE)) (jm_get_1__hS (deref l_orderHistoryHashMap) (ShippingAddressData__sget_COUNTRY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_billingAddress this (StreetAddress__new_6 (jm_get_1__hS (deref l_orderHistoryHashMap) (BillingAddressData__sget_NAME)) (jm_get_1__hS (deref l_orderHistoryHashMap) (BillingAddressData__sget_STREET)) (jm_get_1__hS (deref l_orderHistoryHashMap) (BillingAddressData__sget_CITY)) (jm_get_1__hS (deref l_orderHistoryHashMap) (BillingAddressData__sget_STATE)) (jm_get_1__hS (deref l_orderHistoryHashMap) (BillingAddressData__sget_CODE)) (jm_get_1__hS (deref l_orderHistoryHashMap) (BillingAddressData__sget_COUNTRY))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_payment this (Payment__new_1 (deref l_orderHistoryHashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_userName this (jm_get_1__hS (deref l_orderHistoryHashMap) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_orderDate this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_ORDERDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_shipDate this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_SHIPPEDDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_transDate this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_TRANSDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_cancelDate this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_CANCELDATE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_status this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_STATUS)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_subTotal this (Money__new_1 (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_SUBTOTAL))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_total this (Money__new_1 (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_TOTAL))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_shippingCost this (Money__new_1 (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_SHIPPINGCOST))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistory__uset_taxes this (Money__new_1 (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderHistoryData__sget_TAX))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setUserComments_1__hO__xString this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderData__sget_CUSTOMERCOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setUserCancelComments_1__hO__xString this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderData__sget_CUSTOMERCANCELCOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setStoreComments_1__hO__xString this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderData__sget_STORECOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Order__m_setStoreCancelComments_1__hO__xString this (jm_get_1__hS (deref l_orderHistoryHashMap) (OrderData__sget_STORECANCELCOMMENT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistory__new_b_2 i64 i64 -> i64
fn OrderHistory__new_b_2 (p_basketInterface p_orderHistoryHashMap)
    returning i64
    let p_basketInterface = (jI p_basketInterface)
    let p_orderHistoryHashMap = (jI p_orderHistoryHashMap)
    (OrderHistory__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistory) (deref jsize_OrderHistory))
    (OrderHistory__init_b_2 (deref this) p_basketInterface p_orderHistoryHashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistory__m_setUserName_1__pS i64 i64 -> i64
fn OrderHistory__m_setUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_userName this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setDefaultShippingAddress_1__pO__xStreetAddress i64 i64 -> i64
fn OrderHistory__m_setDefaultShippingAddress_1__pO__xStreetAddress (this p_shippingAddress)
    returning i64
    let this = (jI this)
    let p_shippingAddress = (jI p_shippingAddress)
    local l_shippingAddress : i64 = p_shippingAddress
    (OrderHistory__uset_shippingAddress this (deref l_shippingAddress))
    return 0:i64
# jsig OrderHistory__m_setBillingAddress_1__pO__xStreetAddress i64 i64 -> i64
fn OrderHistory__m_setBillingAddress_1__pO__xStreetAddress (this p_billingAddress)
    returning i64
    let this = (jI this)
    let p_billingAddress = (jI p_billingAddress)
    local l_billingAddress : i64 = p_billingAddress
    (OrderHistory__uset_billingAddress this (deref l_billingAddress))
    return 0:i64
# jsig OrderHistory__m_setPaymentInfo_1__pO__xPayment i64 i64 -> i64
fn OrderHistory__m_setPaymentInfo_1__pO__xPayment (this p_payment)
    returning i64
    let this = (jI this)
    let p_payment = (jI p_payment)
    local l_payment : i64 = p_payment
    (OrderHistory__uset_payment this (deref l_payment))
    return 0:i64
# jsig OrderHistory__m_setShipDate_1__pS i64 i64 -> i64
fn OrderHistory__m_setShipDate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_shipDate this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setOrderDate_1__pS i64 i64 -> i64
fn OrderHistory__m_setOrderDate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_orderDate this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setTransDate_1__pS i64 i64 -> i64
fn OrderHistory__m_setTransDate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_transDate this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setCancelDate_1__pS i64 i64 -> i64
fn OrderHistory__m_setCancelDate_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_cancelDate this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setStatus_1__pS i64 i64 -> i64
fn OrderHistory__m_setStatus_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_status this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setSubTotal_1__pO__xMoney i64 i64 -> i64
fn OrderHistory__m_setSubTotal_1__pO__xMoney (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_subTotal this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setShippingCost_1__pO__xMoney i64 i64 -> i64
fn OrderHistory__m_setShippingCost_1__pO__xMoney (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_shippingCost this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setTaxes_1__pO__xMoney i64 i64 -> i64
fn OrderHistory__m_setTaxes_1__pO__xMoney (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_taxes this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_setTotal_1__pO__xMoney i64 i64 -> i64
fn OrderHistory__m_setTotal_1__pO__xMoney (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (OrderHistory__uset_total this (deref l_value))
    return 0:i64
# jsig OrderHistory__m_getUserName_0 i64 -> i64
fn OrderHistory__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_userName this)
# jsig OrderHistory__m_getShippingAddress_0 i64 -> i64
fn OrderHistory__m_getShippingAddress_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_shippingAddress this)
# jsig OrderHistory__m_getBillingAddress_0 i64 -> i64
fn OrderHistory__m_getBillingAddress_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_billingAddress this)
# jsig OrderHistory__m_getPaymentInfo_0 i64 -> i64
fn OrderHistory__m_getPaymentInfo_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_payment this)
# jsig OrderHistory__m_getShipDate_0 i64 -> i64
fn OrderHistory__m_getShipDate_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_shipDate this)
# jsig OrderHistory__m_getOrderDate_0 i64 -> i64
fn OrderHistory__m_getOrderDate_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_orderDate this)
# jsig OrderHistory__m_getTransDate_0 i64 -> i64
fn OrderHistory__m_getTransDate_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_transDate this)
# jsig OrderHistory__m_getCancelDate_0 i64 -> i64
fn OrderHistory__m_getCancelDate_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_cancelDate this)
# jsig OrderHistory__m_getStatus_0 i64 -> i64
fn OrderHistory__m_getStatus_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_status this)
# jsig OrderHistory__m_getSubTotal_0 i64 -> i64
fn OrderHistory__m_getSubTotal_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_subTotal this)
# jsig OrderHistory__m_getShippingCost_0 i64 -> i64
fn OrderHistory__m_getShippingCost_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_shippingCost this)
# jsig OrderHistory__m_getTaxes_0 i64 -> i64
fn OrderHistory__m_getTaxes_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_taxes this)
# jsig OrderHistory__m_getTotal_0 i64 -> i64
fn OrderHistory__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (OrderHistory__uget_total this)
# jsig OrderHistory__m_toHashMap_0 i64 -> i64
fn OrderHistory__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UserData__sget_USERNAME) (OrderHistory__uget_userName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_ORDERDATE) (OrderHistory__uget_orderDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_SHIPPEDDATE) (OrderHistory__uget_shipDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_TRANSDATE) (OrderHistory__uget_transDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_CANCELDATE) (OrderHistory__uget_cancelDate this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_ORDERDATEFORMATTED) (jm_toString_0 (Date__new_1 (jm_longValue_0 (Long__new_1 (OrderHistory__uget_orderDate this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_SHIPPEDDATEFORMATTED) (jm_toString_0 (Date__new_1 (jm_longValue_0 (Long__new_1 (OrderHistory__uget_shipDate this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_TRANSDATEFORMATTED) (jm_toString_0 (Date__new_1 (jm_longValue_0 (Long__new_1 (OrderHistory__uget_transDate this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_CANCELDATEFORMATTED) (jm_toString_0 (Date__new_1 (jm_longValue_0 (Long__new_1 (OrderHistory__uget_cancelDate this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_STATUS) (OrderHistory__uget_status this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_SUBTOTAL) (jm_toString_0 (OrderHistory__uget_subTotal this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_TOTAL) (jm_toString_0 (OrderHistory__uget_total this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_SHIPPINGCOST) (jm_toString_0 (OrderHistory__uget_shippingCost this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (OrderHistoryData__sget_TAX) (jm_toString_0 (OrderHistory__uget_taxes this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig OrderHistory__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn OrderHistory__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keySet : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyArray : i64 = (jm_toArray_0 (deref l_keySet))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_keyArray))
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (OrderHistoryData__sget_ORDERHISTORY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (Order__m_toXmlNode_1__hO__xDocument this (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_billingAddressNode : i64 = (jm_createElement_1__hS (deref l_document) (BillingAddressData__sget_BILLINGADDRESS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_billingAddressNode) (jm_toXmlNode_1__hO__xDocument (OrderHistory__uget_billingAddress this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_shippingAddressNode : i64 = (jm_createElement_1__hS (deref l_document) (ShippingAddressData__sget_SHIPPINGADDRESS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_shippingAddressNode) (jm_toXmlNode_1__hO__xDocument (OrderHistory__uget_shippingAddress this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_billingAddressNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_shippingAddressNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (OrderHistory__uget_payment this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N79057 : bool = true
    loop ()
        if (not (deref jfirst_N79057))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N79057 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_name : i64 = (jr_aget (deref l_keyArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        l_value = (jm_getNonNull_1__hS (StringUtil__s_getInstance_0) (deref l_value))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (deref l_name) (deref l_value)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig OrderHistory__m_getPaymentMethod_0 i64 -> i64
fn OrderHistory__m_getPaymentMethod_0 (this)
    returning i64
    let this = (jI this)
    return (Order__m_getPaymentMethod_0 this)

