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
# jclass PaymentGatewayPageData extends Object
# jfield PaymentGatewayPageData MAKEPAYMENT CHECKOUT SHIPPING SHIPPINGADDRESS SHIPPINGADDRESSACTION BILLINGADDRESS PAYMENT AUTHORIZE FINISH
global PaymentGatewayPageData__sinit = 0:i64
global PaymentGatewayPageData__sv_EXTENSION = 0:i64
# jsig PaymentGatewayPageData__sget_EXTENSION -> i64
fn PaymentGatewayPageData__sget_EXTENSION ()
    returning i64
    (PaymentGatewayPageData__clinit)
    return (deref PaymentGatewayPageData__sv_EXTENSION)
# jsig PaymentGatewayPageData__sset_EXTENSION i64 -> i64
fn PaymentGatewayPageData__sset_EXTENSION (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayPageData__clinit)
    PaymentGatewayPageData__sv_EXTENSION = v
    return v
global PaymentGatewayPageData__sv_NAME = 0:i64
# jsig PaymentGatewayPageData__sget_NAME -> i64
fn PaymentGatewayPageData__sget_NAME ()
    returning i64
    (PaymentGatewayPageData__clinit)
    return (deref PaymentGatewayPageData__sv_NAME)
# jsig PaymentGatewayPageData__sset_NAME i64 -> i64
fn PaymentGatewayPageData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayPageData__clinit)
    PaymentGatewayPageData__sv_NAME = v
    return v
global PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT = 0:i64
# jsig PaymentGatewayPageData__sget_FORWARDMAKEPAYMENT -> i64
fn PaymentGatewayPageData__sget_FORWARDMAKEPAYMENT ()
    returning i64
    (PaymentGatewayPageData__clinit)
    return (deref PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT)
# jsig PaymentGatewayPageData__sset_FORWARDMAKEPAYMENT i64 -> i64
fn PaymentGatewayPageData__sset_FORWARDMAKEPAYMENT (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayPageData__clinit)
    PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT = v
    return v
global PaymentGatewayPageData__sv_PAYMENTOPTIONS = 0:i64
# jsig PaymentGatewayPageData__sget_PAYMENTOPTIONS -> i64
fn PaymentGatewayPageData__sget_PAYMENTOPTIONS ()
    returning i64
    (PaymentGatewayPageData__clinit)
    return (deref PaymentGatewayPageData__sv_PAYMENTOPTIONS)
# jsig PaymentGatewayPageData__sset_PAYMENTOPTIONS i64 -> i64
fn PaymentGatewayPageData__sset_PAYMENTOPTIONS (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayPageData__clinit)
    PaymentGatewayPageData__sv_PAYMENTOPTIONS = v
    return v
global PaymentGatewayPageData__sv_STARTCHECKOUT = 0:i64
# jsig PaymentGatewayPageData__sget_STARTCHECKOUT -> i64
fn PaymentGatewayPageData__sget_STARTCHECKOUT ()
    returning i64
    (PaymentGatewayPageData__clinit)
    return (deref PaymentGatewayPageData__sv_STARTCHECKOUT)
# jsig PaymentGatewayPageData__sset_STARTCHECKOUT i64 -> i64
fn PaymentGatewayPageData__sset_STARTCHECKOUT (v)
    returning i64
    let v = (jI v)
    (PaymentGatewayPageData__clinit)
    PaymentGatewayPageData__sv_STARTCHECKOUT = v
    return v
# jsig PaymentGatewayPageData__clinit -> i64
fn PaymentGatewayPageData__clinit ()
    returning i64
    if ((deref PaymentGatewayPageData__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayPageData__sinit = 1:i64
    (Object__clinit)
    PaymentGatewayPageData__sv_EXTENSION = (jr_str ".jsp")
    PaymentGatewayPageData__sv_NAME = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT = (jr_str "MakePayment.jsp")
    PaymentGatewayPageData__sv_PAYMENTOPTIONS = (jr_concat (jr_str "PaymentOptions") (PaymentGatewayPageData__sget_EXTENSION))
    PaymentGatewayPageData__sv_STARTCHECKOUT = (jr_concat (jr_str "StartCheckout") (PaymentGatewayPageData__sget_EXTENSION))
    return 0:i64
# jsig PaymentGatewayPageData__initFields i64 -> i64
fn PaymentGatewayPageData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentGatewayPageData__init_2 i64 i64 i64 -> i64
fn PaymentGatewayPageData__init_2 (this p_location p_paymentMethod)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    let p_paymentMethod = (jI p_paymentMethod)
    local l_location : i64 = p_location
    local l_paymentMethod : i64 = p_paymentMethod
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__initFields this)
    local l_paymentMethodString : i64 = (jr_concat (PaymentGatewayPageData__sget_NAME) (deref l_paymentMethod))
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_location))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "MakePayment"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_MAKEPAYMENT this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Checkout"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_CHECKOUT this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Shipping"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_SHIPPING this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "ShippingAddress"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_SHIPPINGADDRESS this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "ShippingAddressAction"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_SHIPPINGADDRESSACTION this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "BillingAddress"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_BILLINGADDRESS this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Payment"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_PAYMENT this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Authorize"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_AUTHORIZE this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_paymentMethodString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "PaymentFinish"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (PaymentGatewayPageData__sget_EXTENSION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPageData__uset_FINISH this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayPageData__new_2 i64 i64 -> i64
fn PaymentGatewayPageData__new_2 (p_location p_paymentMethod)
    returning i64
    let p_location = (jI p_location)
    let p_paymentMethod = (jI p_paymentMethod)
    (PaymentGatewayPageData__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayPageData) (deref jsize_PaymentGatewayPageData))
    (PaymentGatewayPageData__init_2 (deref this) p_location p_paymentMethod)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

