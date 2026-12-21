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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property.font
# jclass FontFamilyValidation extends FontFamilyView implements ValidationInterface
# jfield FontFamilyValidation logUtil
global FontFamilyValidation__sinit = 0:i64
# jsig FontFamilyValidation__clinit -> i64
fn FontFamilyValidation__clinit ()
    returning i64
    if ((deref FontFamilyValidation__sinit) != 0:i64)
        return 0:i64
    FontFamilyValidation__sinit = 1:i64
    (FontFamilyView__clinit)
    return 0:i64
# jsig FontFamilyValidation__initFields i64 -> i64
fn FontFamilyValidation__initFields (this)
    returning i64
    let this = (jI this)
    (FontFamilyValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FontFamilyValidation__init_0 i64 -> i64
fn FontFamilyValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (FontFamilyView__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FontFamilyValidation__initFields this)
    return 0:i64
# jsig FontFamilyValidation__new_0 -> i64
fn FontFamilyValidation__new_0 ()
    returning i64
    (FontFamilyValidation__clinit)
    local this : i64 = (jnew (deref jcid_FontFamilyValidation) (deref jsize_FontFamilyValidation))
    (FontFamilyValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FontFamilyValidation__init_1 i64 i64 -> i64
fn FontFamilyValidation__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (FontFamilyView__init_1 this (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FontFamilyValidation__initFields this)
    return 0:i64
# jsig FontFamilyValidation__new_1 i64 -> i64
fn FontFamilyValidation__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (FontFamilyValidation__clinit)
    local this : i64 = (jnew (deref jcid_FontFamilyValidation) (deref jsize_FontFamilyValidation))
    (FontFamilyValidation__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FontFamilyValidation__m_isValid_0 i64 -> i64
fn FontFamilyValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (FontFamilyValidation__uget_logUtil this) (jr_str "FontFamilyValidation") this (jgetf_IS_VALID (FontFamilyValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (FontFamilyValidation__uget_logUtil this) (jr_concat (jr_str "CssValidation: ") (jr_strOf (deref l_valid))) this (jgetf_IS_VALID (FontFamilyValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FontFamilyValidation__uget_logUtil this) (jr_str "Failed to validate data") this (jgetf_IS_VALID (FontFamilyValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FontFamilyValidation__m_validationInfo_0 i64 -> i64
fn FontFamilyValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Css Font Family Property Validation Error"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (FontFamilyValidation__uget_logUtil this) (jr_str "Failed to generate validation info error") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Data")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FontFamilyValidation__m_toValidationInfoDoc_0 i64 -> i64
fn FontFamilyValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FontFamilyValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn FontFamilyValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

