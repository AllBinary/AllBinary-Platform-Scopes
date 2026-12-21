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
# jpackage views.generic.order
# jclass OrderView extends HttpStoreComponentView implements DomNodeInterface
# jfield OrderView logUtil request order orderHistory basketReview
global OrderView__sinit = 0:i64
# jsig OrderView__clinit -> i64
fn OrderView__clinit ()
    returning i64
    if ((deref OrderView__sinit) != 0:i64)
        return 0:i64
    OrderView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig OrderView__initFields i64 -> i64
fn OrderView__initFields (this)
    returning i64
    let this = (jI this)
    (OrderView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderView__init_1 i64 i64 -> i64
fn OrderView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderView__initFields this)
    (OrderView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderView__new_1 i64 -> i64
fn OrderView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (OrderView__clinit)
    local this : i64 = (jnew (deref jcid_OrderView) (deref jsize_OrderView))
    (OrderView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderView__m_getFormData_0 i64 -> i64
fn OrderView__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    local l_id : i64 = (jm_getParameter_1__hS (OrderView__uget_request this) (OrderData__sget_ID))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_id) == 0:i64)))
        l_id = (jm_getId_0 (jm_getOrder_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (OrderView__uset_order this (Order__new_1 (Basket__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setId_1__hS (OrderView__uget_order this) (deref l_id))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn OrderView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_orderHistoryNode : i64 = (jm_toXmlNode_1__hO__xDocument (OrderView__uget_orderHistory this) (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jm_getPaymentMethod_0 (OrderView__uget_orderHistory this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_orderHistoryNode) (jm_toXmlNode_1__hO__xDocument (OrderView__uget_basketReview this) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_node) (deref l_orderHistoryNode))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderView__uget_logUtil this) (jgetf_FAILURE (OrderView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderView__m_addDomNodeInterfaces_0 i64 -> i64
fn OrderView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderView__m_view_0 i64 -> i64
fn OrderView__m_view_0 (this)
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
            (jm_put_4__hSOSU (OrderView__uget_logUtil this) (jgetf_EXCEPTION (OrderView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

