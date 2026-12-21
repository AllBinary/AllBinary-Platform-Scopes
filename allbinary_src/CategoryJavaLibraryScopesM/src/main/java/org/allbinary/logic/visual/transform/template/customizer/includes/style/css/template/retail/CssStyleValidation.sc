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
# jpackage org.allbinary.logic.visual.transform.template.customizer.includes.style.css.template.retail
# jclass CssStyleValidation extends Validation implements DomNodeInterface
# jfield CssStyleValidation logUtil cssStyleElementVector
global CssStyleValidation__sinit = 0:i64
# jsig CssStyleValidation__clinit -> i64
fn CssStyleValidation__clinit ()
    returning i64
    if ((deref CssStyleValidation__sinit) != 0:i64)
        return 0:i64
    CssStyleValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig CssStyleValidation__initFields i64 -> i64
fn CssStyleValidation__initFields (this)
    returning i64
    let this = (jI this)
    (CssStyleValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssStyleValidation__init_0 i64 -> i64
fn CssStyleValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssStyleValidation__initFields this)
    (CssStyleValidation__uset_cssStyleElementVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssStyleValidation__new_0 -> i64
fn CssStyleValidation__new_0 ()
    returning i64
    (CssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_CssStyleValidation) (deref jsize_CssStyleValidation))
    (CssStyleValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssStyleValidation__init_1 i64 i64 -> i64
fn CssStyleValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssStyleValidation__initFields this)
    (CssStyleValidation__uset_cssStyleElementVector this (jm_getInstance_1__hO__xDocument (StylesValidationFactory__s_getInstance_0) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssStyleValidation__new_1 i64 -> i64
fn CssStyleValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (CssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_CssStyleValidation) (deref jsize_CssStyleValidation))
    (CssStyleValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssStyleValidation__init_b_1 i64 i64 -> i64
fn CssStyleValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssStyleValidation__initFields this)
    (CssStyleValidation__uset_cssStyleElementVector this (StylesValidationFactory__s_getInstance_1__hO__xHashMap (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssStyleValidation__new_b_1 i64 -> i64
fn CssStyleValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (CssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_CssStyleValidation) (deref jsize_CssStyleValidation))
    (CssStyleValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssStyleValidation__m_isValid_0 i64 -> i64
fn CssStyleValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CssStyleValidation__uget_logUtil this) (jgetf_START (CssStyleValidation__uget_commonStrings this)) this (jgetf_IS_VALID (CssStyleValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_size : i64 = (jm_size_0 (CssStyleValidation__uget_cssStyleElementVector this))
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N72197 : bool = true
        loop ()
            if (not (deref jfirst_N72197))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N72197 = false
            if (not (jt (jb ((deref l_i) < (deref l_size)))))
                break;
            local l_styleValidationInterface : i64 = (jm_get_1__hI (CssStyleValidation__uget_cssStyleElementVector this) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (deref l_styleValidationInterface)))))
                l_isValid = 0:i64
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CssStyleValidation__uget_logUtil this) (jr_concat (jr_str "End: ") (jr_strOf (deref l_isValid))) this (jgetf_IS_VALID (CssStyleValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CssStyleValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (CssStyleValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssStyleValidation__m_validationInfo_0 i64 -> i64
fn CssStyleValidation__m_validationInfo_0 (this)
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
            (jm_put_4__hSOSU (CssStyleValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssStyleValidation__m_toValidationInfoDoc_0 i64 -> i64
fn CssStyleValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CssStyleValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn CssStyleValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig CssStyleValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CssStyleValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (StylesData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_styleNode : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (StyleData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hO__xNode (deref l_node) (deref l_styleNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (CssStyleValidation__uget_cssStyleElementVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N73311 : bool = true
    loop ()
        if (not (deref jfirst_N73311))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N73311 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_styleDomNodeInterface : i64 = (jm_get_1__hI (CssStyleValidation__uget_cssStyleElementVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_styleNode) (jm_toXmlNode_1__hO__xDocument (deref l_styleDomNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

