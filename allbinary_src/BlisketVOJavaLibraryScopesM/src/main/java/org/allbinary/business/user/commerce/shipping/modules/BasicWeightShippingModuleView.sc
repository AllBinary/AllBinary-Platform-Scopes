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
# jclass BasicWeightShippingModuleView extends BasicWeightShippingModule implements DomNodeInterface
# jfield BasicWeightShippingModuleView logUtil
global BasicWeightShippingModuleView__sinit = 0:i64
# jsig BasicWeightShippingModuleView__clinit -> i64
fn BasicWeightShippingModuleView__clinit ()
    returning i64
    if ((deref BasicWeightShippingModuleView__sinit) != 0:i64)
        return 0:i64
    BasicWeightShippingModuleView__sinit = 1:i64
    (BasicWeightShippingModule__clinit)
    return 0:i64
# jsig BasicWeightShippingModuleView__initFields i64 -> i64
fn BasicWeightShippingModuleView__initFields (this)
    returning i64
    let this = (jI this)
    (BasicWeightShippingModuleView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeightShippingModuleView__init_0 i64 -> i64
fn BasicWeightShippingModuleView__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicWeightShippingModule__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicWeightShippingModuleView__initFields this)
    return 0:i64
# jsig BasicWeightShippingModuleView__new_0 -> i64
fn BasicWeightShippingModuleView__new_0 ()
    returning i64
    (BasicWeightShippingModuleView__clinit)
    local this : i64 = (jnew (deref jcid_BasicWeightShippingModuleView) (deref jsize_BasicWeightShippingModuleView))
    (BasicWeightShippingModuleView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicWeightShippingModuleView__m_isValid_0 i64 -> i64
fn BasicWeightShippingModuleView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicWeightShippingModuleView__m_toValidationInfoDoc_0 i64 -> i64
fn BasicWeightShippingModuleView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicWeightShippingModuleView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn BasicWeightShippingModuleView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig BasicWeightShippingModuleView__m_validationInfo_0 i64 -> i64
fn BasicWeightShippingModuleView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicWeightShippingModuleView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicWeightShippingModuleView__m_toXmlNode_1__pO__xDocument (this p_document)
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
            (jm_put_4__hSOSU (BasicWeightShippingModuleView__uget_logUtil this) (jgetf_EXCEPTION (BasicWeightShippingModuleView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeightShippingModuleView__m_toXmlDoc_0 i64 -> i64
fn BasicWeightShippingModuleView__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_document : i64 = (DomDocumentHelper__s_create_0)
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_document)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicWeightShippingModuleView__uget_logUtil this) (jgetf_EXCEPTION (BasicWeightShippingModuleView__uget_commonStrings this)) this (jr_str "toXmlDoc") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicWeightShippingModuleView__m_view_0 i64 -> i64
fn BasicWeightShippingModuleView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jgetf_NOT_IMPLEMENTED (BasicWeightShippingModuleView__uget_commonStrings this))

