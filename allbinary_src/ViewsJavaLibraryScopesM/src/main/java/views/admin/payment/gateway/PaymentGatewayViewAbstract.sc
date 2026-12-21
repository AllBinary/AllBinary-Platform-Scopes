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
# jpackage views.admin.payment.gateway
# jclass PaymentGatewayViewAbstract extends TransformInfoHttpComposite
# jfield PaymentGatewayViewAbstract paymentGatewayPrimaryKey
global PaymentGatewayViewAbstract__sinit = 0:i64
# jsig PaymentGatewayViewAbstract__clinit -> i64
fn PaymentGatewayViewAbstract__clinit ()
    returning i64
    if ((deref PaymentGatewayViewAbstract__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayViewAbstract__sinit = 1:i64
    (TransformInfoHttpComposite__clinit)
    return 0:i64
# jsig PaymentGatewayViewAbstract__initFields i64 -> i64
fn PaymentGatewayViewAbstract__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentGatewayViewAbstract__init_1 i64 i64 -> i64
fn PaymentGatewayViewAbstract__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TransformInfoHttpComposite__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayViewAbstract__initFields this)
    (jm_getFormData_1__hO__xHttpServletRequest this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayViewAbstract__new_1 i64 -> i64
fn PaymentGatewayViewAbstract__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (PaymentGatewayViewAbstract__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayViewAbstract) (deref jsize_PaymentGatewayViewAbstract))
    (PaymentGatewayViewAbstract__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayViewAbstract__m_getFormData_1__pO__xHttpServletRequest i64 i64 -> i64
fn PaymentGatewayViewAbstract__m_getFormData_1__pO__xHttpServletRequest (this p_request)
    returning i64
    let this = (jI this)
    let p_request = (jI p_request)
    local l_request : i64 = p_request
    local l_storeName : i64 = (jm_getStoreName_0 (jm_getWeblisketSession_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gatewayName : i64 = (jm_getParameter_1__hS (deref l_request) (jm_toString_0 (PaymentGatewayData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPaymentGatewayPrimaryKey_1__hO__xPaymentGatewayPrimaryKey this (PaymentGatewayPrimaryKey__new_2 (deref l_storeName) (deref l_gatewayName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayViewAbstract__m_getPaymentGatewayPrimaryKey_0 i64 -> i64
fn PaymentGatewayViewAbstract__m_getPaymentGatewayPrimaryKey_0 (this)
    returning i64
    let this = (jI this)
    return (PaymentGatewayViewAbstract__uget_paymentGatewayPrimaryKey this)
# jsig PaymentGatewayViewAbstract__m_setPaymentGatewayPrimaryKey_1__pO__xPaymentGatewayPrimaryKey i64 i64 -> i64
fn PaymentGatewayViewAbstract__m_setPaymentGatewayPrimaryKey_1__pO__xPaymentGatewayPrimaryKey (this p_paymentGatewayPrimaryKey)
    returning i64
    let this = (jI this)
    let p_paymentGatewayPrimaryKey = (jI p_paymentGatewayPrimaryKey)
    local l_paymentGatewayPrimaryKey : i64 = p_paymentGatewayPrimaryKey
    (PaymentGatewayViewAbstract__uset_paymentGatewayPrimaryKey this (deref l_paymentGatewayPrimaryKey))
    return 0:i64

