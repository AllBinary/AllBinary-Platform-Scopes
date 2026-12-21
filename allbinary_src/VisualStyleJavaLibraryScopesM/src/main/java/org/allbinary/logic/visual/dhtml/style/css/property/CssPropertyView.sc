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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property
# jclass CssPropertyView extends Object implements DomNodeInterface
# jfield CssPropertyView commonStrings cssProperty
global CssPropertyView__sinit = 0:i64
# jsig CssPropertyView__clinit -> i64
fn CssPropertyView__clinit ()
    returning i64
    if ((deref CssPropertyView__sinit) != 0:i64)
        return 0:i64
    CssPropertyView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssPropertyView__initFields i64 -> i64
fn CssPropertyView__initFields (this)
    returning i64
    let this = (jI this)
    (CssPropertyView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyView__init_1 i64 i64 -> i64
fn CssPropertyView__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyView__initFields this)
    (CssPropertyView__uset_cssProperty this (CssProperty__new_1 (deref l_name)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyView__new_1 i64 -> i64
fn CssPropertyView__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (CssPropertyView__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyView) (deref jsize_CssPropertyView))
    (CssPropertyView__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertyView__init_b_1 i64 i64 -> i64
fn CssPropertyView__init_b_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyView__initFields this)
    (CssPropertyView__uset_cssProperty this (CssProperty__new_1 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyView__new_b_1 i64 -> i64
fn CssPropertyView__new_b_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (CssPropertyView__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyView) (deref jsize_CssPropertyView))
    (CssPropertyView__init_b_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertyView__init_c_1 i64 i64 -> i64
fn CssPropertyView__init_c_1 (this p_cssProperty)
    returning i64
    let this = (jI this)
    let p_cssProperty = (jI p_cssProperty)
    local l_cssProperty : i64 = p_cssProperty
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyView__initFields this)
    (CssPropertyView__uset_cssProperty this (deref l_cssProperty))
    return 0:i64
# jsig CssPropertyView__new_c_1 i64 -> i64
fn CssPropertyView__new_c_1 (p_cssProperty)
    returning i64
    let p_cssProperty = (jI p_cssProperty)
    (CssPropertyView__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyView) (deref jsize_CssPropertyView))
    (CssPropertyView__init_c_1 (deref this) p_cssProperty)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssPropertyView__m_getProperty_0 i64 -> i64
fn CssPropertyView__m_getProperty_0 (this)
    returning i64
    let this = (jI this)
    return (CssPropertyView__uget_cssProperty this)
# jsig CssPropertyView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CssPropertyView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (jm_toXmlNode_1__hO__xDocument (CssPropertyView__uget_cssProperty this) (deref l_document))

