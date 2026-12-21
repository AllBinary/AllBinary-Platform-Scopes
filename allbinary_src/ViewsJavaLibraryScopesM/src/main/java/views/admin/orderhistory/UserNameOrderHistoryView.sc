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
# jpackage views.admin.orderhistory
# jclass UserNameOrderHistoryView extends HttpStoreComponentView implements ValidationComponentInterface DomNodeInterface
# jfield UserNameOrderHistoryView logUtil request userName shipped partiallyShipped processing preprocessing cancelled ON
global UserNameOrderHistoryView__sinit = 0:i64
# jsig UserNameOrderHistoryView__clinit -> i64
fn UserNameOrderHistoryView__clinit ()
    returning i64
    if ((deref UserNameOrderHistoryView__sinit) != 0:i64)
        return 0:i64
    UserNameOrderHistoryView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig UserNameOrderHistoryView__initFields i64 -> i64
fn UserNameOrderHistoryView__initFields (this)
    returning i64
    let this = (jI this)
    (UserNameOrderHistoryView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_ON this (jr_str "on"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserNameOrderHistoryView__init_1 i64 i64 -> i64
fn UserNameOrderHistoryView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__initFields this)
    (UserNameOrderHistoryView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_userName this (jm_getParameter_1__hS (UserNameOrderHistoryView__uget_request this) (UserData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_preprocessing this (jm_getParameter_1__hS (UserNameOrderHistoryView__uget_request this) (OrderHistoryData__sget_PREPROCESSINGNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_shipped this (jm_getParameter_1__hS (UserNameOrderHistoryView__uget_request this) (OrderHistoryData__sget_SHIPPEDNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_partiallyShipped this (jm_getParameter_1__hS (UserNameOrderHistoryView__uget_request this) (OrderHistoryData__sget_PARTIALLYSHIPPEDNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_processing this (jm_getParameter_1__hS (UserNameOrderHistoryView__uget_request this) (OrderHistoryData__sget_PROCESSINGNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserNameOrderHistoryView__uset_cancelled this (jm_getParameter_1__hS (UserNameOrderHistoryView__uget_request this) (OrderHistoryData__sget_CANCELLEDNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserNameOrderHistoryView__new_1 i64 -> i64
fn UserNameOrderHistoryView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (UserNameOrderHistoryView__clinit)
    local this : i64 = (jnew (deref jcid_UserNameOrderHistoryView) (deref jsize_UserNameOrderHistoryView))
    (UserNameOrderHistoryView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserNameOrderHistoryView__m_addDomNodeInterfaces_0 i64 -> i64
fn UserNameOrderHistoryView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserNameOrderHistoryView__m_view_0 i64 -> i64
fn UserNameOrderHistoryView__m_view_0 (this)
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
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserNameOrderHistoryView__uget_logUtil this) (jgetf_EXCEPTION (UserNameOrderHistoryView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig UserNameOrderHistoryView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn UserNameOrderHistoryView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (OrderData__sget_ORDERS))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderHistoryEntity : i64 = (OrderHistoryEntity__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_orderReviewVector : i64 = (jm_getOrders_1__hS (deref l_orderHistoryEntity) (UserNameOrderHistoryView__uget_userName this))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_orderReviewVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N78308 : bool = true
        loop ()
            if (not (deref jfirst_N78308))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N78308 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_orderHistory : i64 = (jm_get_1__hI (deref l_orderReviewVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_orderHistoryNode : i64 = (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document))
            if ((deref jexc) != 0:i64)
                break;
            local l_orderNode : i64 = (jm_createElement_1__hS (deref l_document) (jm_getPaymentMethod_0 (deref l_orderHistory)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UserNameOrderHistoryView__uget_logUtil this) (jr_str "Attempt to View a users order history") this (jr_str "view"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_PREPROCESSINGNAME) (OrderHistoryData__sget_PREPROCESSING)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_PROCESSINGNAME) (OrderHistoryData__sget_PROCESSING)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_CANCELLEDNAME) (OrderHistoryData__sget_CANCELLED)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_PARTIALLYSHIPPEDNAME) (OrderHistoryData__sget_PARTIALLYSHIPPED)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_SHIPPEDNAME) (OrderHistoryData__sget_SHIPPED)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSU (deref l_document) (GLOBALS2__sget_VIEWNAME) (GLOBALS2__sget_VIEW)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UserNameOrderHistoryView__uget_logUtil this) (jgetf_FAILURE (UserNameOrderHistoryView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserNameOrderHistoryView__m_isValid_0 i64 -> i64
fn UserNameOrderHistoryView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UserNameOrderHistoryView__uget_logUtil this) (jr_str "Started") this (jgetf_IS_VALID (UserNameOrderHistoryView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_isValid_1__hS (UserName__s_getInstance_0) (UserNameOrderHistoryView__uget_userName this)) == 1:i64)))
        return 1:i64
    return 0:i64
# jsig UserNameOrderHistoryView__m_toValidationInfoDoc_0 i64 -> i64
fn UserNameOrderHistoryView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserNameOrderHistoryView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn UserNameOrderHistoryView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig UserNameOrderHistoryView__m_validationInfo_0 i64 -> i64
fn UserNameOrderHistoryView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((UserNameOrderHistoryView__uget_userName this) == 0:i64)))
        return (jr_str "No User Name Specified<br />")
    if (jt (jb ((jm_isValid_1__hS (UserName__s_getInstance_0) (UserNameOrderHistoryView__uget_userName this)) == 0:i64)))
        return (jr_str "Invalid User Name<br />")
    return (jr_str "Unknown Error<br />")
# jsig UserNameOrderHistoryView__m_getTransformInfoInterface_0 i64 -> i64
fn UserNameOrderHistoryView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpStoreComponentView__m_getTransformInfoInterface_0 this)

