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
# jpackage org.allbinary.logic.visual.transform.template.customizer.includes.style.css
# jclass GenericCssStyleValidation extends Validation implements DomNodeInterface
# jfield GenericCssStyleValidation logUtil
global GenericCssStyleValidation__sinit = 0:i64
# jsig GenericCssStyleValidation__clinit -> i64
fn GenericCssStyleValidation__clinit ()
    returning i64
    if ((deref GenericCssStyleValidation__sinit) != 0:i64)
        return 0:i64
    GenericCssStyleValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig GenericCssStyleValidation__initFields i64 -> i64
fn GenericCssStyleValidation__initFields (this)
    returning i64
    let this = (jI this)
    (GenericCssStyleValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericCssStyleValidation__init_0 i64 -> i64
fn GenericCssStyleValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericCssStyleValidation__initFields this)
    return 0:i64
# jsig GenericCssStyleValidation__new_0 -> i64
fn GenericCssStyleValidation__new_0 ()
    returning i64
    (GenericCssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_GenericCssStyleValidation) (deref jsize_GenericCssStyleValidation))
    (GenericCssStyleValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericCssStyleValidation__init_1 i64 i64 -> i64
fn GenericCssStyleValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericCssStyleValidation__initFields this)
    local l_nodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (jgetf_NAME (StylesData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericCssStyleValidation__new_1 i64 -> i64
fn GenericCssStyleValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (GenericCssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_GenericCssStyleValidation) (deref jsize_GenericCssStyleValidation))
    (GenericCssStyleValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericCssStyleValidation__init_b_1 i64 i64 -> i64
fn GenericCssStyleValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericCssStyleValidation__initFields this)
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericCssStyleValidation__new_b_1 i64 -> i64
fn GenericCssStyleValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (GenericCssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_GenericCssStyleValidation) (deref jsize_GenericCssStyleValidation))
    (GenericCssStyleValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericCssStyleValidation__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn GenericCssStyleValidation__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    return 0:i64
# jsig GenericCssStyleValidation__m_isValid_0 i64 -> i64
fn GenericCssStyleValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (GenericCssStyleValidation__uget_logUtil this) (jgetf_START (GenericCssStyleValidation__uget_commonStrings this)) this (jgetf_IS_VALID (GenericCssStyleValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (GenericCssStyleValidation__uget_logUtil this) (jr_concat (jr_str "End: ") (jr_strOf (deref l_isValid))) this (jgetf_IS_VALID (GenericCssStyleValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (GenericCssStyleValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (GenericCssStyleValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericCssStyleValidation__m_validationInfo_0 i64 -> i64
fn GenericCssStyleValidation__m_validationInfo_0 (this)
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
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (GenericCssStyleValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GenericCssStyleValidation__m_toValidationInfoDoc_0 i64 -> i64
fn GenericCssStyleValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericCssStyleValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn GenericCssStyleValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig GenericCssStyleValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn GenericCssStyleValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (BodyData__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

