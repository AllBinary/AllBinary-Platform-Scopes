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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.processor
# jclass PaymentProcessorInterfaceFactory extends Object
# jfield PaymentProcessorInterfaceFactory logUtil
global PaymentProcessorInterfaceFactory__sinit = 0:i64
global PaymentProcessorInterfaceFactory__sv_instance = 0:i64
# jsig PaymentProcessorInterfaceFactory__sget_instance -> i64
fn PaymentProcessorInterfaceFactory__sget_instance ()
    returning i64
    (PaymentProcessorInterfaceFactory__clinit)
    return (deref PaymentProcessorInterfaceFactory__sv_instance)
# jsig PaymentProcessorInterfaceFactory__sset_instance i64 -> i64
fn PaymentProcessorInterfaceFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaymentProcessorInterfaceFactory__clinit)
    PaymentProcessorInterfaceFactory__sv_instance = v
    return v
# jsig PaymentProcessorInterfaceFactory__clinit -> i64
fn PaymentProcessorInterfaceFactory__clinit ()
    returning i64
    if ((deref PaymentProcessorInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    PaymentProcessorInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    PaymentProcessorInterfaceFactory__sv_instance = (PaymentProcessorInterfaceFactory__new_0)
    return 0:i64
# jsig PaymentProcessorInterfaceFactory__initFields i64 -> i64
fn PaymentProcessorInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentProcessorInterfaceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentProcessorInterfaceFactory__s_getInstance_0 -> i64
fn PaymentProcessorInterfaceFactory__s_getInstance_0 ()
    returning i64
    (PaymentProcessorInterfaceFactory__clinit)
    return (PaymentProcessorInterfaceFactory__sget_instance)
# jsig PaymentProcessorInterfaceFactory__init_0 i64 -> i64
fn PaymentProcessorInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentProcessorInterfaceFactory__initFields this)
    return 0:i64
# jsig PaymentProcessorInterfaceFactory__new_0 -> i64
fn PaymentProcessorInterfaceFactory__new_0 ()
    returning i64
    (PaymentProcessorInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentProcessorInterfaceFactory) (deref jsize_PaymentProcessorInterfaceFactory))
    (PaymentProcessorInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentProcessorInterfaceFactory__m_getInstance_1__pO__xTransformInfoInterface i64 i64 -> i64
fn PaymentProcessorInterfaceFactory__m_getInstance_1__pO__xTransformInfoInterface (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    loop ()
        local l_paymentTransactionInterface : i64 = (jm_getInstance_1__hO__xTransformInfoInterface (PaymentTransactionInterfaceRequestFactory__s_getInstance_0) (deref l_transformInfoInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_gatewayName : i64 = (jm_getPaymentMethod_0 (jm_getOrderHistory_0 (deref l_paymentTransactionInterface)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_gatewayName))))
            local l_paymentType : i64 = (jm_get_1__hS (PaymentTypeUtil__s_getInstance_0) (deref l_gatewayName))
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentProcessorInterfaceFactoryInterface : i64 = (jm_getPaymentProcessorInterfaceFactoryInterface_0 (deref l_paymentType))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_getInstance_2__hOO__xTransformInfoInterface_PaymentTransactionInterface (deref l_paymentProcessorInterfaceFactoryInterface) (deref l_transformInfoInterface) (deref l_paymentTransactionInterface))
        (jthrow (Exception__new_1 (jr_str "Error Getting PaymentProcessorInterface")))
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
            (jm_put_4__hSOSU (PaymentProcessorInterfaceFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

