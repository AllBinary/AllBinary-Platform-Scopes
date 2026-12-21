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
# jpackage org.allbinary.logic.visual.theme
# jclass ThemesValidation extends Validation implements DomNodeInterface
# jfield ThemesValidation themeVector
global ThemesValidation__sinit = 0:i64
# jsig ThemesValidation__clinit -> i64
fn ThemesValidation__clinit ()
    returning i64
    if ((deref ThemesValidation__sinit) != 0:i64)
        return 0:i64
    ThemesValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig ThemesValidation__initFields i64 -> i64
fn ThemesValidation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThemesValidation__init_0 i64 -> i64
fn ThemesValidation__init_0 (this)
    returning i64
    let this = (jI this)
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemesValidation__initFields this)
    (ThemesValidation__uset_themeVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemesValidation__new_0 -> i64
fn ThemesValidation__new_0 ()
    returning i64
    (ThemesValidation__clinit)
    local this : i64 = (jnew (deref jcid_ThemesValidation) (deref jsize_ThemesValidation))
    (ThemesValidation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemesValidation__init_1 i64 i64 -> i64
fn ThemesValidation__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemesValidation__initFields this)
    return 0:i64
# jsig ThemesValidation__new_1 i64 -> i64
fn ThemesValidation__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (ThemesValidation__clinit)
    local this : i64 = (jnew (deref jcid_ThemesValidation) (deref jsize_ThemesValidation))
    (ThemesValidation__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemesValidation__init_b_1 i64 i64 -> i64
fn ThemesValidation__init_b_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemesValidation__initFields this)
    return 0:i64
# jsig ThemesValidation__new_b_1 i64 -> i64
fn ThemesValidation__new_b_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (ThemesValidation__clinit)
    local this : i64 = (jnew (deref jcid_ThemesValidation) (deref jsize_ThemesValidation))
    (ThemesValidation__init_b_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemesValidation__m_isValid_0 i64 -> i64
fn ThemesValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig ThemesValidation__m_validationInfo_0 i64 -> i64
fn ThemesValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThemesValidation__m_toValidationInfoDoc_0 i64 -> i64
fn ThemesValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThemesValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn ThemesValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig ThemesValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ThemesValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (ThemesData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (ThemesValidation__uget_themeVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N70219 : bool = true
    loop ()
        if (not (deref jfirst_N70219))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N70219 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        local l_themeDomNodeInterface : i64 = (jm_get_1__hI (ThemesValidation__uget_themeVector this) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_themeDomNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

