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
# * III
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.visual.transform.template.customizer.includes.meta
# jclass MetaValidation extends Validation implements DomNodeInterface
# jfield MetaValidation logUtil label name httpEquiv content
global MetaValidation__sinit = 0:i64
# jsig MetaValidation__clinit -> i64
fn MetaValidation__clinit ()
    returning i64
    if ((deref MetaValidation__sinit) != 0:i64)
        return 0:i64
    MetaValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig MetaValidation__initFields i64 -> i64
fn MetaValidation__initFields (this)
    returning i64
    let this = (jI this)
    (MetaValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetaValidation__init_4 i64 i64 i64 i64 i64 -> i64
fn MetaValidation__init_4 (this p_htmlMetaAttributeData p_label p_attributeValue p_contentValue)
    returning i64
    let this = (jI this)
    let p_htmlMetaAttributeData = (jI p_htmlMetaAttributeData)
    let p_label = (jI p_label)
    let p_attributeValue = (jI p_attributeValue)
    let p_contentValue = (jI p_contentValue)
    local l_htmlMetaAttributeData : i64 = p_htmlMetaAttributeData
    local l_label : i64 = p_label
    local l_attributeValue : i64 = p_attributeValue
    local l_contentValue : i64 = p_contentValue
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MetaValidation__initFields this)
    (MetaValidation__uset_label this (deref l_label))
    if (jt (jm_equals_1__hU (deref l_htmlMetaAttributeData) (jgetf_HTTP_EQUIV (HtmlMetaAttributeDataFactory__s_getInstance_0))))
        (MetaValidation__uset_httpEquiv this (deref l_attributeValue))
        _;
    else
        if (jt (jm_equals_1__hU (deref l_htmlMetaAttributeData) (jgetf_NAME (HtmlMetaAttributeDataFactory__s_getInstance_0))))
            (MetaValidation__uset_name this (deref l_attributeValue))
            _;
        _;
    (MetaValidation__uset_content this (deref l_contentValue))
    return 0:i64
# jsig MetaValidation__new_4 i64 i64 i64 i64 -> i64
fn MetaValidation__new_4 (p_htmlMetaAttributeData p_label p_attributeValue p_contentValue)
    returning i64
    let p_htmlMetaAttributeData = (jI p_htmlMetaAttributeData)
    let p_label = (jI p_label)
    let p_attributeValue = (jI p_attributeValue)
    let p_contentValue = (jI p_contentValue)
    (MetaValidation__clinit)
    local this : i64 = (jnew (deref jcid_MetaValidation) (deref jsize_MetaValidation))
    (MetaValidation__init_4 (deref this) p_htmlMetaAttributeData p_label p_attributeValue p_contentValue)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MetaValidation__init_1 i64 i64 -> i64
fn MetaValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MetaValidation__initFields this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetaValidation__new_1 i64 -> i64
fn MetaValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (MetaValidation__clinit)
    local this : i64 = (jnew (deref jcid_MetaValidation) (deref jsize_MetaValidation))
    (MetaValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MetaValidation__m_isValid_0 i64 -> i64
fn MetaValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        return (deref l_valid)
# jsig MetaValidation__m_validationInfo_0 i64 -> i64
fn MetaValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (MetaValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetaValidation__m_toValidationInfoDoc_0 i64 -> i64
fn MetaValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MetaValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn MetaValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig MetaValidation__m_toHashMap_0 i64 -> i64
fn MetaValidation__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_htmlMetaAttributeDataFactory : i64 = (HtmlMetaAttributeDataFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (jgetf_LABEL (HtmlMetaData__s_getInstance_0))) (MetaValidation__uget_label this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (jgetf_NAME (deref l_htmlMetaAttributeDataFactory))) (MetaValidation__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (jgetf_HTTP_EQUIV (deref l_htmlMetaAttributeDataFactory))) (MetaValidation__uget_httpEquiv this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jm_toString_0 (jgetf_CONTENT (deref l_htmlMetaAttributeDataFactory))) (MetaValidation__uget_content this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig MetaValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn MetaValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO (deref l_document) (jm_toString_0 (jgetf_NAME (HtmlMetaData__s_getInstance_0))) (jm_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

