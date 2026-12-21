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
# jpackage org.allbinary.logic.visual.transform.template.customizer.hedges.heading
# jclass HeadingValidation extends Validation implements DomNodeInterface
# jfield HeadingValidation logUtil title logo
global HeadingValidation__sinit = 0:i64
# jsig HeadingValidation__clinit -> i64
fn HeadingValidation__clinit ()
    returning i64
    if ((deref HeadingValidation__sinit) != 0:i64)
        return 0:i64
    HeadingValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig HeadingValidation__initFields i64 -> i64
fn HeadingValidation__initFields (this)
    returning i64
    let this = (jI this)
    (HeadingValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__init_0 i64 -> i64
fn HeadingValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__initFields this)
    (HeadingValidation__uset_title this (TitleValidation__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__uset_logo this (LogoValidation__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__new_0 -> i64
fn HeadingValidation__new_0 ()
    returning i64
    (HeadingValidation__clinit)
    local this : i64 = (jnew (deref jcid_HeadingValidation) (deref jsize_HeadingValidation))
    (HeadingValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HeadingValidation__init_1 i64 i64 -> i64
fn HeadingValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__initFields this)
    local l_headingNodeList : i64 = (jm_getElementsByTagName_1__hS (deref l_document) (HeadingData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_titleNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (TitleData__s_getInstance_0)) (jm_getChildNodes_0 (jm_item_1__hI (deref l_headingNodeList) 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_logoNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (LogoData__s_getInstance_0)) (jm_getChildNodes_0 (jm_item_1__hI (deref l_headingNodeList) 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__uset_title this (TitleValidation__new_1 (deref l_titleNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__uset_logo this (LogoValidation__new_1 (deref l_logoNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__new_1 i64 -> i64
fn HeadingValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (HeadingValidation__clinit)
    local this : i64 = (jnew (deref jcid_HeadingValidation) (deref jsize_HeadingValidation))
    (HeadingValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HeadingValidation__init_b_1 i64 i64 -> i64
fn HeadingValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__initFields this)
    (jm_getFormData_1__hO__xHashMap this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__new_b_1 i64 -> i64
fn HeadingValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (HeadingValidation__clinit)
    local this : i64 = (jnew (deref jcid_HeadingValidation) (deref jsize_HeadingValidation))
    (HeadingValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HeadingValidation__m_getFormData_1__pO__xHashMap i64 i64 -> i64
fn HeadingValidation__m_getFormData_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (HeadingValidation__uset_title this (TitleValidation__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HeadingValidation__uset_logo this (LogoValidation__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__m_isValid_0 i64 -> i64
fn HeadingValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        local l_titleValid : i64 = 1:i64
        local l_logoValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (HeadingValidation__uget_logUtil this) (jgetf_START (HeadingValidation__uget_commonStrings this)) this (jgetf_IS_VALID (HeadingValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (HeadingValidation__uget_title this)))))
            l_titleValid = 0:i64
            _;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (HeadingValidation__uget_logo this)))))
            l_logoValid = 0:i64
            _;
        else
            (jm_processLogoFile_0 (HeadingValidation__uget_logo this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jnot (jm_booleanValue_0 (deref l_titleValid)))) and (jt (jnot (jm_booleanValue_0 (deref l_logoValid)))))))
            l_valid = 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (HeadingValidation__uget_logUtil this) (jr_concat (jr_str "HeadingValidation: ") (jr_strOf (deref l_valid))) this (jgetf_IS_VALID (HeadingValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (HeadingValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (HeadingValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__m_validationInfo_0 i64 -> i64
fn HeadingValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        local l_titleValid : i64 = 1:i64
        local l_logoValid : i64 = 1:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (HeadingValidation__uget_title this)))))
            l_titleValid = 0:i64
            _;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (HeadingValidation__uget_logo this)))))
            l_logoValid = 0:i64
            _;
        if (jt (jb ((jt (jnot (jm_booleanValue_0 (deref l_titleValid)))) and (jt (jnot (jm_booleanValue_0 (deref l_logoValid)))))))
            l_valid = 0:i64
            _;
        if (jt (jnot (jm_booleanValue_0 (deref l_valid))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Include a title and/or logo for the header."))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (HeadingValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HeadingValidation__m_toValidationInfoDoc_0 i64 -> i64
fn HeadingValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HeadingValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn HeadingValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig HeadingValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn HeadingValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (HeadingData__sget_NAME))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (HeadingValidation__uget_logo this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (HeadingValidation__uget_title this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

