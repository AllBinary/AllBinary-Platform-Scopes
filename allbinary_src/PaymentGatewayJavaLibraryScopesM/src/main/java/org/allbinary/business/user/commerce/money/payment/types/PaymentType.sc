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
# jclass PaymentType extends Object
# jfield PaymentType basicPaymentType paymentTransactionInterfaceFactoryInterface paymentProcessorInterfaceFactoryInterface
global PaymentType__sinit = 0:i64
# jsig PaymentType__clinit -> i64
fn PaymentType__clinit ()
    returning i64
    if ((deref PaymentType__sinit) != 0:i64)
        return 0:i64
    PaymentType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentType__initFields i64 -> i64
fn PaymentType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentType__init_1 i64 i64 -> i64
fn PaymentType__init_1 (this p_basicPaymentType)
    returning i64
    let this = (jI this)
    let p_basicPaymentType = (jI p_basicPaymentType)
    local l_basicPaymentType : i64 = p_basicPaymentType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentType__initFields this)
    (PaymentType__uset_basicPaymentType this (deref l_basicPaymentType))
    (PaymentType__uset_paymentTransactionInterfaceFactoryInterface this 0:i64)
    (PaymentType__uset_paymentProcessorInterfaceFactoryInterface this 0:i64)
    (jm_add_1__hO (PaymentTypeUtil__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentType__new_1 i64 -> i64
fn PaymentType__new_1 (p_basicPaymentType)
    returning i64
    let p_basicPaymentType = (jI p_basicPaymentType)
    (PaymentType__clinit)
    local this : i64 = (jnew (deref jcid_PaymentType) (deref jsize_PaymentType))
    (PaymentType__init_1 (deref this) p_basicPaymentType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentType__init_3 i64 i64 i64 i64 -> i64
fn PaymentType__init_3 (this p_basicPaymentType p_paymentTransactionInterfaceFactoryInterface p_paymentProcessorInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_basicPaymentType = (jI p_basicPaymentType)
    let p_paymentTransactionInterfaceFactoryInterface = (jI p_paymentTransactionInterfaceFactoryInterface)
    let p_paymentProcessorInterfaceFactoryInterface = (jI p_paymentProcessorInterfaceFactoryInterface)
    local l_basicPaymentType : i64 = p_basicPaymentType
    local l_paymentTransactionInterfaceFactoryInterface : i64 = p_paymentTransactionInterfaceFactoryInterface
    local l_paymentProcessorInterfaceFactoryInterface : i64 = p_paymentProcessorInterfaceFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentType__initFields this)
    (PaymentType__uset_basicPaymentType this (deref l_basicPaymentType))
    (PaymentType__uset_paymentTransactionInterfaceFactoryInterface this (deref l_paymentTransactionInterfaceFactoryInterface))
    (PaymentType__uset_paymentProcessorInterfaceFactoryInterface this (deref l_paymentProcessorInterfaceFactoryInterface))
    (jm_add_1__hO (PaymentTypeUtil__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentType__new_3 i64 i64 i64 -> i64
fn PaymentType__new_3 (p_basicPaymentType p_paymentTransactionInterfaceFactoryInterface p_paymentProcessorInterfaceFactoryInterface)
    returning i64
    let p_basicPaymentType = (jI p_basicPaymentType)
    let p_paymentTransactionInterfaceFactoryInterface = (jI p_paymentTransactionInterfaceFactoryInterface)
    let p_paymentProcessorInterfaceFactoryInterface = (jI p_paymentProcessorInterfaceFactoryInterface)
    (PaymentType__clinit)
    local this : i64 = (jnew (deref jcid_PaymentType) (deref jsize_PaymentType))
    (PaymentType__init_3 (deref this) p_basicPaymentType p_paymentTransactionInterfaceFactoryInterface p_paymentProcessorInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentType__m_getPaymentTransactionInterfaceFactoryInterface_0 i64 -> i64
fn PaymentType__m_getPaymentTransactionInterfaceFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((PaymentType__uget_paymentTransactionInterfaceFactoryInterface this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "PaymentTransactionInterfaceFactoryInterface is Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PaymentType__uget_paymentTransactionInterfaceFactoryInterface this)
# jsig PaymentType__m_getPaymentProcessorInterfaceFactoryInterface_0 i64 -> i64
fn PaymentType__m_getPaymentProcessorInterfaceFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((PaymentType__uget_paymentProcessorInterfaceFactoryInterface this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "PaymentProcessorInterfaceFactoryInterface is Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PaymentType__uget_paymentProcessorInterfaceFactoryInterface this)
# jsig PaymentType__m_toVector_0 i64 -> i64
fn PaymentType__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addAllList_1__hU (deref l_vector) (jm_toVector_0 (jm_getBasicPaymentType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((PaymentType__uget_paymentTransactionInterfaceFactoryInterface this) != 0:i64)))
        (jm_add_1__hS (deref l_vector) (jr_classNameOf (PaymentType__uget_paymentTransactionInterfaceFactoryInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((PaymentType__uget_paymentProcessorInterfaceFactoryInterface this) != 0:i64)))
        (jm_add_1__hS (deref l_vector) (jr_classNameOf (PaymentType__uget_paymentProcessorInterfaceFactoryInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_vector)
# jsig PaymentType__m_toHashMap_0 i64 -> i64
fn PaymentType__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putAll_1__hU (deref l_hashMap) (jm_toHashMap_0 (jm_getBasicPaymentType_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((PaymentType__uget_paymentTransactionInterfaceFactoryInterface this) != 0:i64)))
        (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (PaymentGatewayData__sget_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE)) (jr_classNameOf (PaymentType__uget_paymentTransactionInterfaceFactoryInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((PaymentType__uget_paymentProcessorInterfaceFactoryInterface this) != 0:i64)))
        (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (PaymentGatewayData__sget_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE)) (jr_classNameOf (PaymentType__uget_paymentProcessorInterfaceFactoryInterface this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_hashMap)
# jsig PaymentType__m_getBasicPaymentType_0 i64 -> i64
fn PaymentType__m_getBasicPaymentType_0 (this)
    returning i64
    let this = (jI this)
    return (PaymentType__uget_basicPaymentType this)

