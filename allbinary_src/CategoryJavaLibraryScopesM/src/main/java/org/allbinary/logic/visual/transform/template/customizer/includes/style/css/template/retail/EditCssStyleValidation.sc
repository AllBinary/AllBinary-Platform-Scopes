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
# jclass EditCssStyleValidation extends CssStyleValidation implements ValidationInterface DomNodeInterface
global EditCssStyleValidation__sinit = 0:i64
# jsig EditCssStyleValidation__clinit -> i64
fn EditCssStyleValidation__clinit ()
    returning i64
    if ((deref EditCssStyleValidation__sinit) != 0:i64)
        return 0:i64
    EditCssStyleValidation__sinit = 1:i64
    (CssStyleValidation__clinit)
    return 0:i64
# jsig EditCssStyleValidation__initFields i64 -> i64
fn EditCssStyleValidation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EditCssStyleValidation__init_0 i64 -> i64
fn EditCssStyleValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (CssStyleValidation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditCssStyleValidation__initFields this)
    return 0:i64
# jsig EditCssStyleValidation__new_0 -> i64
fn EditCssStyleValidation__new_0 ()
    returning i64
    (EditCssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_EditCssStyleValidation) (deref jsize_EditCssStyleValidation))
    (EditCssStyleValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EditCssStyleValidation__init_1 i64 i64 -> i64
fn EditCssStyleValidation__init_1 (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    (CssStyleValidation__init_1 this (deref l_document))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditCssStyleValidation__initFields this)
    return 0:i64
# jsig EditCssStyleValidation__new_1 i64 -> i64
fn EditCssStyleValidation__new_1 (p_document)
    returning i64
    let p_document = (jI p_document)
    (EditCssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_EditCssStyleValidation) (deref jsize_EditCssStyleValidation))
    (EditCssStyleValidation__init_1 (deref this) p_document)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EditCssStyleValidation__init_b_1 i64 i64 -> i64
fn EditCssStyleValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (CssStyleValidation__init_1 this (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EditCssStyleValidation__initFields this)
    return 0:i64
# jsig EditCssStyleValidation__new_b_1 i64 -> i64
fn EditCssStyleValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (EditCssStyleValidation__clinit)
    local this : i64 = (jnew (deref jcid_EditCssStyleValidation) (deref jsize_EditCssStyleValidation))
    (EditCssStyleValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EditCssStyleValidation__m_isValid_0 i64 -> i64
fn EditCssStyleValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return (CssStyleValidation__m_isValid_0 this)
# jsig EditCssStyleValidation__m_validationInfo_0 i64 -> i64
fn EditCssStyleValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (CssStyleValidation__m_validationInfo_0 this)
# jsig EditCssStyleValidation__m_toValidationInfoDoc_0 i64 -> i64
fn EditCssStyleValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EditCssStyleValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn EditCssStyleValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig EditCssStyleValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn EditCssStyleValidation__m_toXmlNode_1__pO__xDocument (this p_document)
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
    (jm_appendChild_1__hU (deref l_styleNode) (jm_toXmlNode_1__hO__xDocument (ColorsView__new_0) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (EditCssStyleValidation__uget_cssStyleElementVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N69724 : bool = true
    loop ()
        if (not (deref jfirst_N69724))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N69724 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_styleDomNodeInterface : i64 = (jm_get_1__hI (EditCssStyleValidation__uget_cssStyleElementVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_styleNode) (jm_toXmlNode_1__hO__xDocument (deref l_styleDomNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

