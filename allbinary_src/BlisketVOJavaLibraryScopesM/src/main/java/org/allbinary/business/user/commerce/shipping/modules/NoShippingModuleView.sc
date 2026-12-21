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
# jpackage org.allbinary.business.user.commerce.shipping.modules
# jclass NoShippingModuleView extends NoShippingModule implements DomNodeInterface
# jfield NoShippingModuleView logUtil
global NoShippingModuleView__sinit = 0:i64
# jsig NoShippingModuleView__clinit -> i64
fn NoShippingModuleView__clinit ()
    returning i64
    if ((deref NoShippingModuleView__sinit) != 0:i64)
        return 0:i64
    NoShippingModuleView__sinit = 1:i64
    (NoShippingModule__clinit)
    return 0:i64
# jsig NoShippingModuleView__initFields i64 -> i64
fn NoShippingModuleView__initFields (this)
    returning i64
    let this = (jI this)
    (NoShippingModuleView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoShippingModuleView__init_0 i64 -> i64
fn NoShippingModuleView__init_0 (this)
    returning i64
    let this = (jI this)
    (NoShippingModule__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoShippingModuleView__initFields this)
    return 0:i64
# jsig NoShippingModuleView__new_0 -> i64
fn NoShippingModuleView__new_0 ()
    returning i64
    (NoShippingModuleView__clinit)
    local this : i64 = (jnew (deref jcid_NoShippingModuleView) (deref jsize_NoShippingModuleView))
    (NoShippingModuleView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoShippingModuleView__m_isValid_0 i64 -> i64
fn NoShippingModuleView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoShippingModuleView__m_toValidationInfoDoc_0 i64 -> i64
fn NoShippingModuleView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoShippingModuleView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn NoShippingModuleView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig NoShippingModuleView__m_toXmlDoc_0 i64 -> i64
fn NoShippingModuleView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoShippingModuleView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn NoShippingModuleView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        local l_shippingMethodNode : i64 = (jm_createElement_1__hS (deref l_document) (ShippingMethodData__sget_NAME))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (ShippingMethodData__sget_NAME) (jm_getName_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_shippingMethodNode) (ModDomHelper__s_createNameValueNodes_3__hOSU (deref l_document) (ShippingMethodData__sget_DESCRIPTION) (jm_getDescription_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_shippingMethodNode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (NoShippingModuleView__uget_logUtil this) (jgetf_EXCEPTION (NoShippingModuleView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoShippingModuleView__m_validationInfo_0 i64 -> i64
fn NoShippingModuleView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoShippingModuleView__m_view_0 i64 -> i64
fn NoShippingModuleView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

