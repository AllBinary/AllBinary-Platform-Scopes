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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway
# jclass PaymentGatewayInterfaceFactory extends Object implements PaymentGatewayInterfaceFactoryInterface
# jfield PaymentGatewayInterfaceFactory logUtil
global PaymentGatewayInterfaceFactory__sinit = 0:i64
# jsig PaymentGatewayInterfaceFactory__clinit -> i64
fn PaymentGatewayInterfaceFactory__clinit ()
    returning i64
    if ((deref PaymentGatewayInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentGatewayInterfaceFactory__initFields i64 -> i64
fn PaymentGatewayInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentGatewayInterfaceFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayInterfaceFactory__init_0 i64 -> i64
fn PaymentGatewayInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayInterfaceFactory__initFields this)
    return 0:i64
# jsig PaymentGatewayInterfaceFactory__new_0 -> i64
fn PaymentGatewayInterfaceFactory__new_0 ()
    returning i64
    (PaymentGatewayInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayInterfaceFactory) (deref jsize_PaymentGatewayInterfaceFactory))
    (PaymentGatewayInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayInterfaceFactory__m_getInstance_1__pO__xHttpServletRequest i64 i64 -> i64
fn PaymentGatewayInterfaceFactory__m_getInstance_1__pO__xHttpServletRequest (this p_httpServletRequest)
    returning i64
    let this = (jI this)
    let p_httpServletRequest = (jI p_httpServletRequest)
    local l_httpServletRequest : i64 = p_httpServletRequest
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayInterfaceFactory__uget_logUtil this) (jr_str "Getting") this (jgetf_GET_INSTANCE (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_getInstance_1__hU this (jm_toHashMap_0 (RequestParams__new_1 (deref l_httpServletRequest))))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENTERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayInterfaceFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getInstance(HttpServletRequest)") (deref l_e))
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
# jsig PaymentGatewayInterfaceFactory__m_getInstance_1__pO__xBasicPaymentType i64 i64 -> i64
fn PaymentGatewayInterfaceFactory__m_getInstance_1__pO__xBasicPaymentType (this p_paymentType)
    returning i64
    let this = (jI this)
    let p_paymentType = (jI p_paymentType)
    local l_paymentType : i64 = p_paymentType
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (jm_getName_0 (deref l_paymentType)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getInstance_1__hO__xHashMap this (deref l_hashMap))
# jsig PaymentGatewayInterfaceFactory__m_getInstance_1__pO__xHashMap i64 i64 -> i64
fn PaymentGatewayInterfaceFactory__m_getInstance_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_gatewayName : i64 = (jm_get_1__hS (deref l_hashMap) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentType : i64 = (jm_get_1__hS (BasicPaymentTypeUtil__s_getInstance_0) (deref l_gatewayName))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENT (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayInterfaceFactory__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Getting PaymentGatewayInterface for PaymentType: ") (jm_getName_0 (deref l_paymentType))) (jr_str " with: ")) (jr_strOf (deref l_hashMap))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_paymentGatewayInterfaceFactoryInterface : i64 = (jm_getPaymentGatewayInterfaceFactoryInterface_0 (deref l_paymentType))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getInstance_1__hO__xHashMap (deref l_paymentGatewayInterfaceFactoryInterface) (deref l_hashMap))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_PAYMENTERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayInterfaceFactory__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_GET_INSTANCE (deref l_commonStrings)) (deref l_e))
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

