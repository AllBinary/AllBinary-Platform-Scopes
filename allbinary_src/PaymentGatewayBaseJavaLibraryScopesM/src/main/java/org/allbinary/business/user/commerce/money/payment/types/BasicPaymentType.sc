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
# jpackage org.allbinary.business.user.commerce.money.payment.types
# jclass BasicPaymentType extends Object
# jfield BasicPaymentType name value paymentGatewayInterfaceFactoryInterface paymentGatewayDomNodeFactoryInterface
global BasicPaymentType__sinit = 0:i64
# jsig BasicPaymentType__clinit -> i64
fn BasicPaymentType__clinit ()
    returning i64
    if ((deref BasicPaymentType__sinit) != 0:i64)
        return 0:i64
    BasicPaymentType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicPaymentType__initFields i64 -> i64
fn BasicPaymentType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPaymentType__init_1 i64 i64 -> i64
fn BasicPaymentType__init_1 (this p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_paymentMethod : i64 = p_paymentMethod
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaymentType__initFields this)
    (jm_init_1__hS this (deref l_paymentMethod))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPaymentType__new_1 i64 -> i64
fn BasicPaymentType__new_1 (p_paymentMethod)
    returning i64
    let p_paymentMethod = (jI p_paymentMethod)
    (BasicPaymentType__clinit)
    local this : i64 = (jnew (deref jcid_BasicPaymentType) (deref jsize_BasicPaymentType))
    (BasicPaymentType__init_1 (deref this) p_paymentMethod)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPaymentType__init_3 i64 i64 i64 i64 -> i64
fn BasicPaymentType__init_3 (this p_paymentMethod p_paymentGatewayInterfaceFactoryInterface p_paymentGatewayDomNodeFactoryInterface)
    returning i64
    let this = (jI this)
    let p_paymentMethod = (jI p_paymentMethod)
    let p_paymentGatewayInterfaceFactoryInterface = (jI p_paymentGatewayInterfaceFactoryInterface)
    let p_paymentGatewayDomNodeFactoryInterface = (jI p_paymentGatewayDomNodeFactoryInterface)
    local l_paymentMethod : i64 = p_paymentMethod
    local l_paymentGatewayInterfaceFactoryInterface : i64 = p_paymentGatewayInterfaceFactoryInterface
    local l_paymentGatewayDomNodeFactoryInterface : i64 = p_paymentGatewayDomNodeFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaymentType__initFields this)
    (jm_init_1__hS this (deref l_paymentMethod))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaymentType__uset_paymentGatewayInterfaceFactoryInterface this (deref l_paymentGatewayInterfaceFactoryInterface))
    (BasicPaymentType__uset_paymentGatewayDomNodeFactoryInterface this (deref l_paymentGatewayDomNodeFactoryInterface))
    return 0:i64
# jsig BasicPaymentType__new_3 i64 i64 i64 -> i64
fn BasicPaymentType__new_3 (p_paymentMethod p_paymentGatewayInterfaceFactoryInterface p_paymentGatewayDomNodeFactoryInterface)
    returning i64
    let p_paymentMethod = (jI p_paymentMethod)
    let p_paymentGatewayInterfaceFactoryInterface = (jI p_paymentGatewayInterfaceFactoryInterface)
    let p_paymentGatewayDomNodeFactoryInterface = (jI p_paymentGatewayDomNodeFactoryInterface)
    (BasicPaymentType__clinit)
    local this : i64 = (jnew (deref jcid_BasicPaymentType) (deref jsize_BasicPaymentType))
    (BasicPaymentType__init_3 (deref this) p_paymentMethod p_paymentGatewayInterfaceFactoryInterface p_paymentGatewayDomNodeFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPaymentType__m_init_1__pS i64 i64 -> i64
fn BasicPaymentType__m_init_1__pS (this p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_paymentMethod : i64 = p_paymentMethod
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_UNDERSCORE : i64 = (jr_str "_")
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SPACE (CommonSeps__s_getInstance_0)) (deref l_UNDERSCORE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)) (deref l_UNDERSCORE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jr_str "-") (deref l_UNDERSCORE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_replace : i64 = (Replace__new_1 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaymentType__uset_name this (jm_all_1__hS (deref l_replace) (deref l_paymentMethod)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaymentType__uset_value this (deref l_paymentMethod))
    (jm_add_1__hO (BasicPaymentTypeUtil__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPaymentType__m_getName_0 i64 -> i64
fn BasicPaymentType__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPaymentType__uget_name this)
# jsig BasicPaymentType__m_getValue_0 i64 -> i64
fn BasicPaymentType__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPaymentType__uget_value this)
# jsig BasicPaymentType__m_getPaymentGatewayInterfaceFactoryInterface_0 i64 -> i64
fn BasicPaymentType__m_getPaymentGatewayInterfaceFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((BasicPaymentType__uget_paymentGatewayInterfaceFactoryInterface this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "PaymentGatewayInterfaceFactoryInterface is Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicPaymentType__uget_paymentGatewayInterfaceFactoryInterface this)
# jsig BasicPaymentType__m_getPaymentGatewayDomNodeFactoryInterface_0 i64 -> i64
fn BasicPaymentType__m_getPaymentGatewayDomNodeFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((BasicPaymentType__uget_paymentGatewayDomNodeFactoryInterface this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "PaymentGatewayDomNodeFactoryInterface is Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicPaymentType__uget_paymentGatewayDomNodeFactoryInterface this)
# jsig BasicPaymentType__m_getKey_0 i64 -> i64
fn BasicPaymentType__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig BasicPaymentType__m_toVector_0 i64 -> i64
fn BasicPaymentType__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (BasicPaymentType__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (BasicPaymentType__uget_value this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig BasicPaymentType__m_toHashMap_0 i64 -> i64
fn BasicPaymentType__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (BasicPaymentType__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (PaymentGatewayData__sget_VALUE)) (BasicPaymentType__uget_value this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig BasicPaymentType__m_toString_0 i64 -> i64
fn BasicPaymentType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPaymentType__uget_name this)

