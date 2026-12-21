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
# jclass CssProperty extends Object implements DomNodeInterface
# jfield CssProperty logUtil propertyName cssPropertyValues
global CssProperty__sinit = 0:i64
# jsig CssProperty__clinit -> i64
fn CssProperty__clinit ()
    returning i64
    if ((deref CssProperty__sinit) != 0:i64)
        return 0:i64
    CssProperty__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CssProperty__initFields i64 -> i64
fn CssProperty__initFields (this)
    returning i64
    let this = (jI this)
    (CssProperty__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssProperty__init_1 i64 i64 -> i64
fn CssProperty__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssProperty__initFields this)
    (CssProperty__uset_propertyName this (deref l_name))
    (CssProperty__uset_cssPropertyValues this (CssPropertyValues__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssProperty__new_1 i64 -> i64
fn CssProperty__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (CssProperty__clinit)
    local this : i64 = (jnew (deref jcid_CssProperty) (deref jsize_CssProperty))
    (CssProperty__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssProperty__init_b_1 i64 i64 -> i64
fn CssProperty__init_b_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssProperty__initFields this)
    local l_propertyNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssProperty__uset_propertyName this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_propertyNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_STYLE (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CssProperty__uget_logUtil this) (jr_concat (jr_str "Name: ") (jm_getName_0 this)) this (jr_str "CssProperty()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_propertyValuesNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_VALUES (CssPropertyData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssProperty__uset_cssPropertyValues this (CssPropertyValues__new_1 (deref l_propertyValuesNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssProperty__new_b_1 i64 -> i64
fn CssProperty__new_b_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (CssProperty__clinit)
    local this : i64 = (jnew (deref jcid_CssProperty) (deref jsize_CssProperty))
    (CssProperty__init_b_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CssProperty__m_getName_0 i64 -> i64
fn CssProperty__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (CssProperty__uget_propertyName this)
# jsig CssProperty__m_toHashMap_0 i64 -> i64
fn CssProperty__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (CssPropertyData__s_getInstance_0)) (CssProperty__uget_propertyName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig CssProperty__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn CssProperty__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (CssProperty__uget_logUtil this) (jr_concat (jr_str "CssView HashMap: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "toXmlNode()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (CssPropertyData__s_getInstance_0)) (CssProperty__uget_propertyName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (CssProperty__uget_cssPropertyValues this) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

