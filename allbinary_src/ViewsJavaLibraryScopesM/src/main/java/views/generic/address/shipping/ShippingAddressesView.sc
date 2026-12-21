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
# jpackage views.generic.address.shipping
# jclass ShippingAddressesView extends HttpStoreComponentView implements DomNodeInterface
# jfield ShippingAddressesView logUtil request streetAddressList
global ShippingAddressesView__sinit = 0:i64
# jsig ShippingAddressesView__clinit -> i64
fn ShippingAddressesView__clinit ()
    returning i64
    if ((deref ShippingAddressesView__sinit) != 0:i64)
        return 0:i64
    ShippingAddressesView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig ShippingAddressesView__initFields i64 -> i64
fn ShippingAddressesView__initFields (this)
    returning i64
    let this = (jI this)
    (ShippingAddressesView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingAddressesView__init_1 i64 i64 -> i64
fn ShippingAddressesView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingAddressesView__initFields this)
    local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingAddressesView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 (deref l_httpTransformInfoInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingAddressesView__new_1 i64 -> i64
fn ShippingAddressesView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (ShippingAddressesView__clinit)
    local this : i64 = (jnew (deref jcid_ShippingAddressesView) (deref jsize_ShippingAddressesView))
    (ShippingAddressesView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingAddressesView__m_getRequest_0 i64 -> i64
fn ShippingAddressesView__m_getRequest_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingAddressesView__uget_request this)
# jsig ShippingAddressesView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ShippingAddressesView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_billingAddressesNode : i64 = (jm_createElement_1__hU (deref l_document) (ShippingAddressData__sget_MULTIPLE))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (ShippingAddressesView__uget_streetAddressList this))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N72490 : bool = true
        loop ()
            if (not (deref jfirst_N72490))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72490 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_streetAddress : i64 = (jm_get_1__hI (ShippingAddressesView__uget_streetAddressList this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendChild_1__hU (deref l_billingAddressesNode) (jm_toXmlNode_1__hO__xDocument (deref l_streetAddress) (deref l_document)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_billingAddressesNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (StreetAddressData__sget_NUMBEROFADDRESSES) (jm_toString_0 (Integer__new_1 (jm_size_0 (ShippingAddressesView__uget_streetAddressList this))))))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_billingAddressesNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ShippingAddressesView__uget_logUtil this) (jgetf_FAILURE (ShippingAddressesView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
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
# jsig ShippingAddressesView__m_addDomNodeInterfaces_0 i64 -> i64
fn ShippingAddressesView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingAddressesView__m_view_0 i64 -> i64
fn ShippingAddressesView__m_view_0 (this)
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
            (jm_put_4__hSOSU (ShippingAddressesView__uget_logUtil this) (jgetf_EXCEPTION (ShippingAddressesView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

