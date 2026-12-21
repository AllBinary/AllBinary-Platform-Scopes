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
# jpackage views.generic.shipping
# jclass ShippingMethodsView extends HttpStoreComponentView implements DomNodeInterface
# jfield ShippingMethodsView logUtil shippingMethods storeFrontInterface
global ShippingMethodsView__sinit = 0:i64
# jsig ShippingMethodsView__clinit -> i64
fn ShippingMethodsView__clinit ()
    returning i64
    if ((deref ShippingMethodsView__sinit) != 0:i64)
        return 0:i64
    ShippingMethodsView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig ShippingMethodsView__initFields i64 -> i64
fn ShippingMethodsView__initFields (this)
    returning i64
    let this = (jI this)
    (ShippingMethodsView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingMethodsView__init_1 i64 i64 -> i64
fn ShippingMethodsView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsView__initFields this)
    (ShippingMethodsView__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getTransformInfoInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethodsView__uset_shippingMethods this (ShippingMethods__new_2 (ShippingMethodsView__uget_abeClientInformation this) (ShippingMethodsView__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingMethodsView__new_1 i64 -> i64
fn ShippingMethodsView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (ShippingMethodsView__clinit)
    local this : i64 = (jnew (deref jcid_ShippingMethodsView) (deref jsize_ShippingMethodsView))
    (ShippingMethodsView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingMethodsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ShippingMethodsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_shippingMethodsNode : i64 = (jm_createElement_1__hS (deref l_document) (ShippingMethodsData__sget_SHIPPINGMETHODSORDERSUMMARIES))
        if ((deref jexc) != 0:i64)
            break;
        local l_order : i64 = (jm_getOrder_0 (jm_getWeblisketSession_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_basket : i64 = (jm_getBasket_0 (jm_getOrder_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingAddressesEntityInterface : i64 = (jm_getInstance_1__hS (ShippingAddressesEntityFactory__s_getInstance_0) (jm_getUserName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_streetAddress : i64 = (jm_getDefault_0 (deref l_shippingAddressesEntityInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_shippingVector : i64 = (jm_get_0 (ShippingMethodsView__uget_shippingMethods this))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_shippingVector))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N74878 : bool = true
        loop ()
            if (not (deref jfirst_N74878))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74878 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_shippingMethodNode : i64 = (jm_createElement_1__hS (deref l_document) (ShippingMethodsData__sget_SHIPPINGMETHODORDERSUMMARY))
            if ((deref jexc) != 0:i64)
                break;
            local l_shipping : i64 = (jm_get_1__hI (deref l_shippingVector) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_shippingView : i64 = (deref l_shipping)
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (jm_toXmlNode_1__hO__xDocument (deref l_shippingView) (deref l_document)))
            if ((deref jexc) != 0:i64)
                break;
            local l_shippingCost : i64 = (jm_getCost_1__hO__xOrderInterface (deref l_shipping) (deref l_order))
            if ((deref jexc) != 0:i64)
                break;
            local l_subTotal : i64 = (jm_getSubTotal_0 (deref l_basket))
            if ((deref jexc) != 0:i64)
                break;
            local l_taxRate : i64 = (jm_getTaxRate_2__hOO__xStreetAddress_StoreFrontInterface (jm_getInstance_2__hUO (TaxFactory__s_getInstance_0) (ShippingMethodsView__uget_abeClientInformation this) (ShippingMethodsView__uget_storeFrontInterface this)) (deref l_streetAddress) (ShippingMethodsView__uget_storeFrontInterface this))
            if ((deref jexc) != 0:i64)
                break;
            local l_tax : i64 = (Money__new_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_total : i64 = (Money__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_total) (jm_toString_0 (deref l_shippingCost)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_total) (jm_toString_0 (deref l_subTotal)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_tax) (jm_toString_0 (deref l_total)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_multiply_1__hO__xFloat (deref l_tax) (deref l_taxRate))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_total) (jm_toString_0 (deref l_tax)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (ShippingMethodsData__sget_SHIPPINGCOST) (jm_toString_0 (deref l_shippingCost))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (ShippingMethodsData__sget_TAXRATE) (jm_toString_0 (deref l_taxRate))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (ShippingMethodsData__sget_SUBTOTAL) (jm_toString_0 (deref l_subTotal))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOUS (deref l_document) (ShippingMethodsData__sget_TAX) (jm_toString_0 (deref l_tax))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (ShippingMethodsData__sget_TOTAL) (jm_toString_0 (deref l_total))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_DEFAULT (EntryData__s_getInstance_0)) (jm_getName_0 (jm_getDefault_0 (ShippingMethodsView__uget_shippingMethods this)))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hO__xNode (deref l_shippingMethodsNode) (deref l_shippingMethodNode))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_shippingMethodsNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ShippingMethodsView__uget_logUtil this) (jgetf_FAILURE (ShippingMethodsView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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
# jsig ShippingMethodsView__m_addDomNodeInterfaces_0 i64 -> i64
fn ShippingMethodsView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingMethodsView__m_view_0 i64 -> i64
fn ShippingMethodsView__m_view_0 (this)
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
        local l_error : i64 = (jr_str "Failed to view ShippingMethods")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ShippingMethodsView__uget_logUtil this) (jgetf_EXCEPTION (ShippingMethodsView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

