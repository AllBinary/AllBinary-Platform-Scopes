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
# jclass PaymentTransactionInterfaceFactory extends Object
# jfield PaymentTransactionInterfaceFactory logUtil
global PaymentTransactionInterfaceFactory__sinit = 0:i64
global PaymentTransactionInterfaceFactory__sv_instance = 0:i64
# jsig PaymentTransactionInterfaceFactory__sget_instance -> i64
fn PaymentTransactionInterfaceFactory__sget_instance ()
    returning i64
    (PaymentTransactionInterfaceFactory__clinit)
    return (deref PaymentTransactionInterfaceFactory__sv_instance)
# jsig PaymentTransactionInterfaceFactory__sset_instance i64 -> i64
fn PaymentTransactionInterfaceFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaymentTransactionInterfaceFactory__clinit)
    PaymentTransactionInterfaceFactory__sv_instance = v
    return v
# jsig PaymentTransactionInterfaceFactory__clinit -> i64
fn PaymentTransactionInterfaceFactory__clinit ()
    returning i64
    if ((deref PaymentTransactionInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    PaymentTransactionInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    PaymentTransactionInterfaceFactory__sv_instance = (PaymentTransactionInterfaceFactory__new_0)
    return 0:i64
# jsig PaymentTransactionInterfaceFactory__initFields i64 -> i64
fn PaymentTransactionInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentTransactionInterfaceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentTransactionInterfaceFactory__s_getInstance_0 -> i64
fn PaymentTransactionInterfaceFactory__s_getInstance_0 ()
    returning i64
    (PaymentTransactionInterfaceFactory__clinit)
    return (PaymentTransactionInterfaceFactory__sget_instance)
# jsig PaymentTransactionInterfaceFactory__init_0 i64 -> i64
fn PaymentTransactionInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionInterfaceFactory__initFields this)
    return 0:i64
# jsig PaymentTransactionInterfaceFactory__new_0 -> i64
fn PaymentTransactionInterfaceFactory__new_0 ()
    returning i64
    (PaymentTransactionInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTransactionInterfaceFactory) (deref jsize_PaymentTransactionInterfaceFactory))
    (PaymentTransactionInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentTransactionInterfaceFactory__m_getInstance_1__pO__xOrderHistory i64 i64 -> i64
fn PaymentTransactionInterfaceFactory__m_getInstance_1__pO__xOrderHistory (this p_orderReview)
    returning i64
    let this = (jI this)
    let p_orderReview = (jI p_orderReview)
    local l_orderReview : i64 = p_orderReview
    loop ()
        local l_gatewayName : i64 = (jm_getPaymentMethod_0 (deref l_orderReview))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gatewayName) != 0:i64)))
            local l_paymentType : i64 = (jm_get_1__hS (PaymentTypeUtil__s_getInstance_0) (deref l_gatewayName))
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentTransactionInterfaceFactoryInterface : i64 = (jm_getPaymentTransactionInterfaceFactoryInterface_0 (deref l_paymentType))
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentTransactionInterface : i64 = (jm_getInstance_1__hO__xOrderHistory (deref l_paymentTransactionInterfaceFactoryInterface) (deref l_orderReview))
            if ((deref jexc) != 0:i64)
                break;
            return (deref l_paymentTransactionInterface)
        (jthrow (Exception__new_1 (jr_concat (jr_concat (jr_str "Failed to create PaymentTransactionInterface: ") (jr_str "GatewayName is: ")) (deref l_gatewayName))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENTERROR (LogConfigTypeFactory__s_getInstance_0))))
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_put_4__hSOSU (PaymentTransactionInterfaceFactory__uget_logUtil this) (jr_str "Failed to generate test data") this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

