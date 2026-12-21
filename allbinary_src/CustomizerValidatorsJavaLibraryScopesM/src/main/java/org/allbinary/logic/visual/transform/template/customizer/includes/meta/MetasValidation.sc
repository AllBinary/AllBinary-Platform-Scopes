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
# * II
# * Created By: Travis Berthelot
# *  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.logic.visual.transform.template.customizer.includes.meta
# jclass MetasValidation extends Validation implements DomNodeInterface
# jfield MetasValidation logUtil storeFrontInterface metaValidationVector
global MetasValidation__sinit = 0:i64
# jsig MetasValidation__clinit -> i64
fn MetasValidation__clinit ()
    returning i64
    if ((deref MetasValidation__sinit) != 0:i64)
        return 0:i64
    MetasValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig MetasValidation__initFields i64 -> i64
fn MetasValidation__initFields (this)
    returning i64
    let this = (jI this)
    (MetasValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetasValidation__init_1 i64 i64 -> i64
fn MetasValidation__init_1 (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MetasValidation__initFields this)
    (MetasValidation__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MetasValidation__uset_metaValidationVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_contentValue : i64 = (jr_concat (jm_getName_0 (MetasValidation__uget_storeFrontInterface this)) (jr_str " E-Commerce Site"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keywordsMetaValidation : i64 = (MetaValidation__new_4 (jgetf_NAME (HtmlMetaAttributeDataFactory__s_getInstance_0)) (jr_str "Keywords") (jgetf_KEYWORDS (HtmlMetaAttributeValuesData__s_getInstance_0)) (deref l_contentValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abstractMetaValidation : i64 = (MetaValidation__new_4 (jgetf_NAME (HtmlMetaAttributeDataFactory__s_getInstance_0)) (jr_str "Abstract") (jgetf_ABSTRACT (HtmlMetaAttributeValuesData__s_getInstance_0)) (deref l_contentValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_descriptionMetaValidation : i64 = (MetaValidation__new_4 (jgetf_NAME (HtmlMetaAttributeDataFactory__s_getInstance_0)) (jr_str "Description") (jgetf_DESCRIPTION (HtmlMetaAttributeValuesData__s_getInstance_0)) (deref l_contentValue))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xMetaValidation (MetasValidation__uget_metaValidationVector this) (deref l_keywordsMetaValidation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xMetaValidation (MetasValidation__uget_metaValidationVector this) (deref l_abstractMetaValidation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xMetaValidation (MetasValidation__uget_metaValidationVector this) (deref l_descriptionMetaValidation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetasValidation__new_1 i64 -> i64
fn MetasValidation__new_1 (p_storeName)
    returning i64
    let p_storeName = (jI p_storeName)
    (MetasValidation__clinit)
    local this : i64 = (jnew (deref jcid_MetasValidation) (deref jsize_MetasValidation))
    (MetasValidation__init_1 (deref this) p_storeName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MetasValidation__init_b_1 i64 i64 -> i64
fn MetasValidation__init_b_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MetasValidation__initFields this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetasValidation__new_b_1 i64 -> i64
fn MetasValidation__new_b_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (MetasValidation__clinit)
    local this : i64 = (jnew (deref jcid_MetasValidation) (deref jsize_MetasValidation))
    (MetasValidation__init_b_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MetasValidation__m_isValid_0 i64 -> i64
fn MetasValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        return (deref l_valid)
# jsig MetasValidation__m_validationInfo_0 i64 -> i64
fn MetasValidation__m_validationInfo_0 (this)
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
            (jm_put_4__hSOSU (MetasValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MetasValidation__m_toValidationInfoDoc_0 i64 -> i64
fn MetasValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MetasValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn MetasValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig MetasValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn MetasValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (HtmlMetasData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_metaArray : i64 = (jm_toArrayType_1__hA__xMetaValidationA (MetasValidation__uget_metaValidationVector this) (jr_newArray (jm_size_0 (MetasValidation__uget_metaValidationVector this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_metaArray))
    local l_i : i64 = 0:i64
    local jfirst_N74583 : bool = true
    loop ()
        if (not (deref jfirst_N74583))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N74583 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_metaValidation : i64 = (jr_aget (deref l_metaArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_metaValidation) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

