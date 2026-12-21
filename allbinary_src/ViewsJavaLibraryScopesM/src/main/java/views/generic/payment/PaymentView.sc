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
# jpackage views.generic.payment
# jclass PaymentView extends HttpStoreComponentView implements DomNodeInterface
# jfield PaymentView logUtil
global PaymentView__sinit = 0:i64
# jsig PaymentView__clinit -> i64
fn PaymentView__clinit ()
    returning i64
    if ((deref PaymentView__sinit) != 0:i64)
        return 0:i64
    PaymentView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig PaymentView__initFields i64 -> i64
fn PaymentView__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentView__init_1 i64 i64 -> i64
fn PaymentView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentView__initFields this)
    return 0:i64
# jsig PaymentView__new_1 i64 -> i64
fn PaymentView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (PaymentView__clinit)
    local this : i64 = (jnew (deref jcid_PaymentView) (deref jsize_PaymentView))
    (PaymentView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn PaymentView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_paymentNode : i64 = (jm_createElement_1__hU (deref l_document) (PaymentData__sget_PAYMENT))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_document) (deref l_paymentNode))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentVector : i64 = (jm_get_1__hS (jm_getPaymentEntityInstance_0 (PaymentEntityFactory__s_getInstance_0)) (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_paymentVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N72935 : bool = true
        loop ()
            if (not (deref jfirst_N72935))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72935 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_payment : i64 = (jm_get_1__hI (deref l_paymentVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_paymentNode) (jm_toXmlNode_1__hO__xDocument (deref l_payment) (deref l_document)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_paymentNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentView__uget_logUtil this) (jgetf_FAILURE (PaymentView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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
# jsig PaymentView__m_addDomNodeInterfaces_0 i64 -> i64
fn PaymentView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentView__m_view_0 i64 -> i64
fn PaymentView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDomNodeInterfaces_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (HttpStoreComponentView__m_view_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view Payment")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentView__uget_logUtil this) (jgetf_EXCEPTION (PaymentView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

