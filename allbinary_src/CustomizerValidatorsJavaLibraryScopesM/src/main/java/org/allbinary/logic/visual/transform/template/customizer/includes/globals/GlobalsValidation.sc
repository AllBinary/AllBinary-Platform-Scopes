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
# jpackage org.allbinary.logic.visual.transform.template.customizer.includes.globals
# jclass GlobalsValidation extends Validation implements DomNodeInterface
# jfield GlobalsValidation logUtil storeFrontInterface
global GlobalsValidation__sinit = 0:i64
# jsig GlobalsValidation__clinit -> i64
fn GlobalsValidation__clinit ()
    returning i64
    if ((deref GlobalsValidation__sinit) != 0:i64)
        return 0:i64
    GlobalsValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig GlobalsValidation__initFields i64 -> i64
fn GlobalsValidation__initFields (this)
    returning i64
    let this = (jI this)
    (GlobalsValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GlobalsValidation__init_1 i64 i64 -> i64
fn GlobalsValidation__init_1 (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GlobalsValidation__initFields this)
    (GlobalsValidation__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GlobalsValidation__new_1 i64 -> i64
fn GlobalsValidation__new_1 (p_storeName)
    returning i64
    let p_storeName = (jI p_storeName)
    (GlobalsValidation__clinit)
    local this : i64 = (jnew (deref jcid_GlobalsValidation) (deref jsize_GlobalsValidation))
    (GlobalsValidation__init_1 (deref this) p_storeName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GlobalsValidation__init_b_1 i64 i64 -> i64
fn GlobalsValidation__init_b_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GlobalsValidation__initFields this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GlobalsValidation__new_b_1 i64 -> i64
fn GlobalsValidation__new_b_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (GlobalsValidation__clinit)
    local this : i64 = (jnew (deref jcid_GlobalsValidation) (deref jsize_GlobalsValidation))
    (GlobalsValidation__init_b_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GlobalsValidation__m_isValid_0 i64 -> i64
fn GlobalsValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        return (deref l_valid)
# jsig GlobalsValidation__m_validationInfo_0 i64 -> i64
fn GlobalsValidation__m_validationInfo_0 (this)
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
            (jm_put_4__hSOSU (GlobalsValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GlobalsValidation__m_toValidationInfoDoc_0 i64 -> i64
fn GlobalsValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GlobalsValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn GlobalsValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig GlobalsValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GlobalsValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (GlobalsData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (StoreFrontView__new_1 (GlobalsValidation__uget_storeFrontInterface this)) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

