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
# jclass TitleValidation extends TitleView implements ValidationInterface
# jfield TitleValidation logUtil
global TitleValidation__sinit = 0:i64
# jsig TitleValidation__clinit -> i64
fn TitleValidation__clinit ()
    returning i64
    if ((deref TitleValidation__sinit) != 0:i64)
        return 0:i64
    TitleValidation__sinit = 1:i64
    (TitleView__clinit)
    return 0:i64
# jsig TitleValidation__initFields i64 -> i64
fn TitleValidation__initFields (this)
    returning i64
    let this = (jI this)
    (TitleValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleValidation__init_0 i64 -> i64
fn TitleValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (TitleView__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleValidation__initFields this)
    return 0:i64
# jsig TitleValidation__new_0 -> i64
fn TitleValidation__new_0 ()
    returning i64
    (TitleValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleValidation) (deref jsize_TitleValidation))
    (TitleValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleValidation__init_1 i64 i64 -> i64
fn TitleValidation__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (TitleView__init_1 this (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleValidation__initFields this)
    return 0:i64
# jsig TitleValidation__new_1 i64 -> i64
fn TitleValidation__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (TitleValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleValidation) (deref jsize_TitleValidation))
    (TitleValidation__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleValidation__init_b_1 i64 i64 -> i64
fn TitleValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (TitleView__init_1 this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleValidation__initFields this)
    return 0:i64
# jsig TitleValidation__new_b_1 i64 -> i64
fn TitleValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (TitleValidation__clinit)
    local this : i64 = (jnew (deref jcid_TitleValidation) (deref jsize_TitleValidation))
    (TitleValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleValidation__m_isValid_0 i64 -> i64
fn TitleValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TitleValidation__uget_logUtil this) (jr_str "TitleValidation") this (jgetf_IS_VALID (TitleValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_valid : i64 = 1:i64
        if (jt (jnot (jm_isValidRequired_3__hUII (StringValidationUtil__s_getInstance_0) (jm_getTitle_0 this) 1:i64 (jgetf_MAXLEN (TitleData__s_getInstance_0)))))
            l_valid = 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TitleValidation__uget_logUtil this) (jr_concat (jr_str "TitleValidation: ") (jr_strOf (deref l_valid))) this (jgetf_IS_VALID (TitleValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_valid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TitleValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (TitleValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleValidation__m_validationInfo_0 i64 -> i64
fn TitleValidation__m_validationInfo_0 (this)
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
            (jm_put_4__hSOSU (TitleValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleValidation__m_toValidationInfoDoc_0 i64 -> i64
fn TitleValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TitleValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn TitleValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

