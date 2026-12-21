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
# jclass PaymentGatewayView extends Object implements DomNodeInterface
# jfield PaymentGatewayView logUtil commonStrings paymentGatewayInterface
global PaymentGatewayView__sinit = 0:i64
# jsig PaymentGatewayView__clinit -> i64
fn PaymentGatewayView__clinit ()
    returning i64
    if ((deref PaymentGatewayView__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentGatewayView__initFields i64 -> i64
fn PaymentGatewayView__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentGatewayView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayView__init_1 i64 i64 -> i64
fn PaymentGatewayView__init_1 (this p_paymentGatewayInterface)
    returning i64
    let this = (jI this)
    let p_paymentGatewayInterface = (jI p_paymentGatewayInterface)
    local l_paymentGatewayInterface : i64 = p_paymentGatewayInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayView__initFields this)
    (PaymentGatewayView__uset_paymentGatewayInterface this (deref l_paymentGatewayInterface))
    return 0:i64
# jsig PaymentGatewayView__new_1 i64 -> i64
fn PaymentGatewayView__new_1 (p_paymentGatewayInterface)
    returning i64
    let p_paymentGatewayInterface = (jI p_paymentGatewayInterface)
    (PaymentGatewayView__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayView) (deref jsize_PaymentGatewayView))
    (PaymentGatewayView__init_1 (deref this) p_paymentGatewayInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayView__m_getPaymentGatewayInterface_0 i64 -> i64
fn PaymentGatewayView__m_getPaymentGatewayInterface_0 (this)
    returning i64
    let this = (jI this)
    return (PaymentGatewayView__uget_paymentGatewayInterface this)
# jsig PaymentGatewayView__m_toHashMap_0 i64 -> i64
fn PaymentGatewayView__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig PaymentGatewayView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn PaymentGatewayView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PaymentGatewayView__uget_logUtil this) (jgetf_START (PaymentGatewayView__uget_commonStrings this)) this (jr_str "toXmlNode"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_hashMap : i64 = (jm_toHashMap_0 (PaymentGatewayMapping__new_1 (PaymentGatewayView__uget_paymentGatewayInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putAll_1__hO (deref l_hashMap) (jm_toHashMap_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentGatewayNode : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (deref l_hashMap))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_paymentGatewayNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewayView__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewayView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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

