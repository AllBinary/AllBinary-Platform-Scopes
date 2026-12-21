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
# jpackage views.admin.payment.gateways
# jclass PaymentGatewaysView extends HttpStoreComponentView implements DomNodeInterface
# jfield PaymentGatewaysView logUtil paymentGatewayVector
global PaymentGatewaysView__sinit = 0:i64
# jsig PaymentGatewaysView__clinit -> i64
fn PaymentGatewaysView__clinit ()
    returning i64
    if ((deref PaymentGatewaysView__sinit) != 0:i64)
        return 0:i64
    PaymentGatewaysView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig PaymentGatewaysView__initFields i64 -> i64
fn PaymentGatewaysView__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentGatewaysView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewaysView__init_2 i64 i64 i64 -> i64
fn PaymentGatewaysView__init_2 (this p_transformInfoInterface p_gatewayVector)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_gatewayVector = (jI p_gatewayVector)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_gatewayVector : i64 = p_gatewayVector
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewaysView__initFields this)
    (PaymentGatewaysView__uset_paymentGatewayVector this (deref l_gatewayVector))
    return 0:i64
# jsig PaymentGatewaysView__new_2 i64 i64 -> i64
fn PaymentGatewaysView__new_2 (p_transformInfoInterface p_gatewayVector)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_gatewayVector = (jI p_gatewayVector)
    (PaymentGatewaysView__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewaysView) (deref jsize_PaymentGatewaysView))
    (PaymentGatewaysView__init_2 (deref this) p_transformInfoInterface p_gatewayVector)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewaysView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn PaymentGatewaysView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_storeName : i64 = (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_paymentGatewaysNode : i64 = (jm_createElement_1__hU (deref l_document) (PaymentGatewaysData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (PaymentGatewaysView__uget_paymentGatewayVector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N72447 : bool = true
        loop ()
            if (not (deref jfirst_N72447))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72447 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_paymentType : i64 = (jm_get_1__hI (PaymentGatewaysView__uget_paymentGatewayVector this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_hashMap : i64 = (jm_toHashMap_0 (deref l_paymentType))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (deref l_hashMap) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jm_getName_0 (jm_getBasicPaymentType_0 (jm_getDefault_1__hS (PaymentTypeUtil__s_getInstance_0) (deref l_storeName)))))
            if ((deref jexc) != 0:i64)
                break;
            local l_paymentGatewayNode : i64 = (ModDomHelper__s_createNodeWithValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jm_toString_0 (PaymentGatewayData__sget_NAME)) (deref l_hashMap))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_paymentGatewaysNode) (deref l_paymentGatewayNode))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_paymentGatewaysNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewaysView__uget_logUtil this) (jgetf_FAILURE (PaymentGatewaysView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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
# jsig PaymentGatewaysView__m_addDomNodeInterfaces_0 i64 -> i64
fn PaymentGatewaysView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewaysView__m_view_0 i64 -> i64
fn PaymentGatewaysView__m_view_0 (this)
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
        local l_error : i64 = (jr_str "Failed to view payment gateways")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PaymentGatewaysView__uget_logUtil this) (jgetf_EXCEPTION (PaymentGatewaysView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

