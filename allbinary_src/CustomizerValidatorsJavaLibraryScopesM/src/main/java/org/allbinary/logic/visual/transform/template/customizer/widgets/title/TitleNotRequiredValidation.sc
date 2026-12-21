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
# jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.title
# jclass TitleNotRequiredValidation extends TitleView implements ValidationInterface
# jfield TitleNotRequiredValidation logUtil
global TitleNotRequiredValidation__sinit = 0:i64
# jsig TitleNotRequiredValidation__clinit -> i64
fn TitleNotRequiredValidation__clinit ()
    returning i64
    if ((deref TitleNotRequiredValidation__sinit) != 0:i64)
        return 0:i64
    TitleNotRequiredValidation__sinit = 1:i64
    (TitleView__clinit)
    return 0:i64
# jsig TitleNotRequiredValidation__initFields i64 -> i64
fn TitleNotRequiredValidation__initFields (this)
    returning i64
    let this = (jI this)
    (TitleNotRequiredValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleNotRequiredValidation__init_0 i64 -> i64
fn TitleNotRequiredValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (TitleView__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleNotRequiredValidation__initFields this)
    return 0:i64
# jsig TitleNotRequiredValidation__new_0 -> i64
fn TitleNotRequiredValidation__new_0 ()
    returning i64
    (TitleNotRequiredValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleNotRequiredValidation) (deref jsize_TitleNotRequiredValidation))
    (TitleNotRequiredValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleNotRequiredValidation__init_1 i64 i64 -> i64
fn TitleNotRequiredValidation__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (TitleView__init_1 this (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleNotRequiredValidation__initFields this)
    return 0:i64
# jsig TitleNotRequiredValidation__new_1 i64 -> i64
fn TitleNotRequiredValidation__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TitleNotRequiredValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleNotRequiredValidation) (deref jsize_TitleNotRequiredValidation))
    (TitleNotRequiredValidation__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleNotRequiredValidation__init_b_1 i64 i64 -> i64
fn TitleNotRequiredValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (TitleView__init_1 this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleNotRequiredValidation__initFields this)
    return 0:i64
# jsig TitleNotRequiredValidation__new_b_1 i64 -> i64
fn TitleNotRequiredValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (TitleNotRequiredValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleNotRequiredValidation) (deref jsize_TitleNotRequiredValidation))
    (TitleNotRequiredValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleNotRequiredValidation__m_isValid_0 i64 -> i64
fn TitleNotRequiredValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TitleNotRequiredValidation__uget_logUtil this) (jgetf_START (TitleNotRequiredValidation__uget_commonStrings this)) this (jgetf_IS_VALID (TitleNotRequiredValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_valid : i64 = 1:i64
        if (jt (jnot (jm_isValidNotRequired_3__hUII (StringValidationUtil__s_getInstance_0) (jm_getTitle_0 this) 0:i64 (jgetf_MAXLEN (TitleData__s_getInstance_0)))))
            l_valid = 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Title: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hU (deref l_stringBuffer) (jm_getTitle_0 this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "End: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_appendboolean_1__hO__xBoolean (deref l_stringBuffer) (deref l_valid))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (TitleNotRequiredValidation__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (TitleNotRequiredValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TitleNotRequiredValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (TitleNotRequiredValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleNotRequiredValidation__m_validationInfo_0 i64 -> i64
fn TitleNotRequiredValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Title is not valid."))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TitleNotRequiredValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleNotRequiredValidation__m_toValidationInfoDoc_0 i64 -> i64
fn TitleNotRequiredValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TitleNotRequiredValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn TitleNotRequiredValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

