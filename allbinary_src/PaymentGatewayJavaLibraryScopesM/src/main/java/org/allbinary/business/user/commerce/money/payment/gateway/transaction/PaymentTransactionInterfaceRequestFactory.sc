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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
# jclass PaymentTransactionInterfaceRequestFactory extends Object
# jfield PaymentTransactionInterfaceRequestFactory logUtil commonStrings
global PaymentTransactionInterfaceRequestFactory__sinit = 0:i64
global PaymentTransactionInterfaceRequestFactory__sv_instance = 0:i64
# jsig PaymentTransactionInterfaceRequestFactory__sget_instance -> i64
fn PaymentTransactionInterfaceRequestFactory__sget_instance ()
    returning i64
    (PaymentTransactionInterfaceRequestFactory__clinit)
    return (deref PaymentTransactionInterfaceRequestFactory__sv_instance)
# jsig PaymentTransactionInterfaceRequestFactory__sset_instance i64 -> i64
fn PaymentTransactionInterfaceRequestFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaymentTransactionInterfaceRequestFactory__clinit)
    PaymentTransactionInterfaceRequestFactory__sv_instance = v
    return v
# jsig PaymentTransactionInterfaceRequestFactory__clinit -> i64
fn PaymentTransactionInterfaceRequestFactory__clinit ()
    returning i64
    if ((deref PaymentTransactionInterfaceRequestFactory__sinit) != 0:i64)
        return 0:i64
    PaymentTransactionInterfaceRequestFactory__sinit = 1:i64
    (Object__clinit)
    PaymentTransactionInterfaceRequestFactory__sv_instance = (PaymentTransactionInterfaceRequestFactory__new_0)
    return 0:i64
# jsig PaymentTransactionInterfaceRequestFactory__initFields i64 -> i64
fn PaymentTransactionInterfaceRequestFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentTransactionInterfaceRequestFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionInterfaceRequestFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTransactionInterfaceRequestFactory__s_getInstance_0 -> i64
fn PaymentTransactionInterfaceRequestFactory__s_getInstance_0 ()
    returning i64
    (PaymentTransactionInterfaceRequestFactory__clinit)
    return (PaymentTransactionInterfaceRequestFactory__sget_instance)
# jsig PaymentTransactionInterfaceRequestFactory__init_0 i64 -> i64
fn PaymentTransactionInterfaceRequestFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionInterfaceRequestFactory__initFields this)
    return 0:i64
# jsig PaymentTransactionInterfaceRequestFactory__new_0 -> i64
fn PaymentTransactionInterfaceRequestFactory__new_0 ()
    returning i64
    (PaymentTransactionInterfaceRequestFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTransactionInterfaceRequestFactory) (deref jsize_PaymentTransactionInterfaceRequestFactory))
    (PaymentTransactionInterfaceRequestFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentTransactionInterfaceRequestFactory__m_getInstance_1__pO__xTransformInfoInterface i64 i64 -> i64
fn PaymentTransactionInterfaceRequestFactory__m_getInstance_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    loop ()
        local l_httpTransformInfoInterface : i64 = (deref l_transformInfoInterface)
        local l_pageContext : i64 = (jm_getPageContext_0 (deref l_httpTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_httpServletRequest : i64 = (jm_getRequest_0 (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        local l_command : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (GLOBALS2__sget_ADMINCOMMAND))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_command) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_command) (GLOBALS2__sget_AUTHORIZEFORMEVALBODYONERROR)) == 0:i64))))))
            return (jm_generateFromTestData_1__hO__xTransformInfoInterface this (deref l_transformInfoInterface))
        else
            local l_propertiesHashMap : i64 = (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface))
            if ((deref jexc) != 0:i64)
                break;
            local l_weblisketSession : i64 = (WeblisketSession__new_2 (deref l_propertiesHashMap) (deref l_pageContext))
            if ((deref jexc) != 0:i64)
                break;
            local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_weblisketSession)))
            if ((deref jexc) != 0:i64)
                break;
            local l_order : i64 = (jm_getOrder_0 (deref l_weblisketSession))
            if ((deref jexc) != 0:i64)
                break;
            local l_orderId : i64 = (jm_getId_0 (deref l_order))
            if ((deref jexc) != 0:i64)
                break;
            local l_orderHistoryEntityInterface : i64 = (OrderHistoryEntityFactory__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_orderReview : i64 = (jm_getOrder_1__hS (deref l_orderHistoryEntityInterface) (deref l_orderId))
            if ((deref jexc) != 0:i64)
                break;
            local l_orderPaymentInfo : i64 = (jm_getPaymentInfo_0 (deref l_orderReview))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setTransactionType_1__hS (deref l_orderPaymentInfo) (jm_toString_0 (jgetf_SALE (TransactionTypeFactory__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setTenderType_1__hS (deref l_orderPaymentInfo) (jm_toString_0 (jgetf_CREDITCARD (TenderTypeFactory__s_getInstance_0))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPaymentInfo_1__hO__xPayment (deref l_orderReview) (deref l_orderPaymentInfo))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (PaymentTransactionInterfaceRequestFactory__uget_logUtil this) (jm_getId_0 (deref l_orderReview)) this (jr_str "getPaymentTransactionInterface()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_paymentTransactionInterface : i64 = (jm_getInstance_1__hO__xOrderHistory (PaymentTransactionInterfaceFactory__s_getInstance_0) (deref l_orderReview))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_paymentTransactionInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENTERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentTransactionInterfaceRequestFactory__uget_logUtil this) (jgetf_EXCEPTION (PaymentTransactionInterfaceRequestFactory__uget_commonStrings this)) this (jr_str "getPaymentTransactionInterface()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTransactionInterfaceRequestFactory__m_generateFromTestData_1__pO__xTransformInfoInterface i64 i64 -> i64
fn PaymentTransactionInterfaceRequestFactory__m_generateFromTestData_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    loop ()
        local l_httpTransformInfoInterface : i64 = (deref l_transformInfoInterface)
        local l_propertiesHashMap : i64 = (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_pageContext : i64 = (jm_getPageContext_0 (deref l_httpTransformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_weblisketSession : i64 = (WeblisketSession__new_2 (deref l_propertiesHashMap) (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (deref l_weblisketSession)))
        if ((deref jexc) != 0:i64)
            break;
        local l_httpServletRequest : i64 = (jm_getRequest_0 (deref l_pageContext))
        if ((deref jexc) != 0:i64)
            break;
        local l_gatewayName : i64 = (jm_getPaymentMethod_0 (deref l_weblisketSession))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_gatewayName)))
            l_gatewayName = (jm_getParameter_1__hS (deref l_httpServletRequest) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transactionType : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (PaymentData__sget_TRANSACTIONTYPE))
        if ((deref jexc) != 0:i64)
            break;
        local l_tenderType : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (PaymentData__sget_TENDERTYPE))
        if ((deref jexc) != 0:i64)
            break;
        local l_payment : i64 = (Payment__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setTransactionType_1__hS (deref l_payment) (deref l_transactionType))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setTenderType_1__hS (deref l_payment) (deref l_tenderType))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderReview : i64 = (OrderHistory__new_1 (Basket__new_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setStoreName_1__hS (deref l_orderReview) (jm_getName_0 (deref l_storeFrontInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPaymentMethod_1__hS (deref l_orderReview) (deref l_gatewayName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setUserName_1__hS (deref l_orderReview) (jr_str "testing"))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderId : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "orderNumber"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_orderId) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_orderId) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) == 0:i64))))))
            l_orderId = (jm_getNext_0 (OrderIdGenerator__new_0))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setId_1__hS (deref l_orderReview) (deref l_orderId))
            if ((deref jexc) != 0:i64)
                break;
            local l_account : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "account"))
            if ((deref jexc) != 0:i64)
                break;
            local l_expirationDate : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "expirationDate"))
            if ((deref jexc) != 0:i64)
                break;
            local l_checkNumber : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "checkNumber"))
            if ((deref jexc) != 0:i64)
                break;
            local l_driversLicense : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "driversLicense"))
            if ((deref jexc) != 0:i64)
                break;
            local l_magneticInkCheckReader : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "magneticInkCheckReader"))
            if ((deref jexc) != 0:i64)
                break;
            local l_aba : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "aba"))
            if ((deref jexc) != 0:i64)
                break;
            local l_accountType : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "accountType"))
            if ((deref jexc) != 0:i64)
                break;
            local l_name : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "name"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setName_1__hS (deref l_payment) (deref l_name))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setNumber_1__hS (deref l_payment) (deref l_account))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setExpiration_1__hS (deref l_payment) (deref l_expirationDate))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setCheckNumber_1__hS (deref l_payment) (deref l_checkNumber))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setDriversLicense_1__hS (deref l_payment) (deref l_driversLicense))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setMagneticInkCheckReader_1__hS (deref l_payment) (deref l_magneticInkCheckReader))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setAba_1__hS (deref l_payment) (deref l_aba))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setAccountType_1__hS (deref l_payment) (deref l_accountType))
            if ((deref jexc) != 0:i64)
                break;
            local l_street : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "street"))
            if ((deref jexc) != 0:i64)
                break;
            local l_city : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "city"))
            if ((deref jexc) != 0:i64)
                break;
            local l_state : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "state"))
            if ((deref jexc) != 0:i64)
                break;
            local l_zip : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "zip"))
            if ((deref jexc) != 0:i64)
                break;
            local l_streetAddress : i64 = (StreetAddress__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setName_1__hS (deref l_streetAddress) (deref l_name))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setStreet_1__hS (deref l_streetAddress) (deref l_street))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setCity_1__hS (deref l_streetAddress) (deref l_city))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setState_1__hS (deref l_streetAddress) (deref l_state))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setCode_1__hS (deref l_streetAddress) (deref l_zip))
            if ((deref jexc) != 0:i64)
                break;
            local l_email : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "email"))
            if ((deref jexc) != 0:i64)
                break;
            local l_amount : i64 = (jm_getParameter_1__hS (deref l_httpServletRequest) (jr_str "amount"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setTotal_1__hO__xMoney (deref l_orderReview) (Money__new_1 (deref l_amount)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setBillingAddress_1__hO__xStreetAddress (deref l_orderReview) (deref l_streetAddress))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_setId_1__hS (deref l_orderReview) (deref l_orderId))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setPaymentInfo_1__hO__xPayment (deref l_orderReview) (deref l_payment))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentTransactionInterface : i64 = (jm_getInstance_1__hO__xOrderHistory (PaymentTransactionInterfaceFactory__s_getInstance_0) (deref l_orderReview))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_paymentTransactionInterface)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENTERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentTransactionInterfaceRequestFactory__uget_logUtil this) (jgetf_EXCEPTION (PaymentTransactionInterfaceRequestFactory__uget_commonStrings this)) this (jr_str "generatePaymentTransactionInterfaceFromTestData()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

