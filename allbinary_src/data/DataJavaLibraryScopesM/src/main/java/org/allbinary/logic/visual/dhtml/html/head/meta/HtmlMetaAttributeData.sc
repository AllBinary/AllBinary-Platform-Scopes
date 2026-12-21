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
# jpackage org.allbinary.logic.visual.dhtml.html.head.meta
# jclass HtmlMetaAttributeData extends Object
# jfield HtmlMetaAttributeData id name
global HtmlMetaAttributeData__sinit = 0:i64
# jsig HtmlMetaAttributeData__clinit -> i64
fn HtmlMetaAttributeData__clinit ()
    returning i64
    if ((deref HtmlMetaAttributeData__sinit) != 0:i64)
        return 0:i64
    HtmlMetaAttributeData__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HtmlMetaAttributeData__initFields i64 -> i64
fn HtmlMetaAttributeData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HtmlMetaAttributeData__init_2 i64 i64 i64 -> i64
fn HtmlMetaAttributeData__init_2 (this p_id p_value)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_value = (jI p_value)
    local l_id : i64 = p_id
    local l_value : i64 = p_value
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeData__initFields this)
    (HtmlMetaAttributeData__uset_name this (deref l_value))
    (HtmlMetaAttributeData__uset_id this (deref l_id))
    return 0:i64
# jsig HtmlMetaAttributeData__new_2 i64 i64 -> i64
fn HtmlMetaAttributeData__new_2 (p_id p_value)
    returning i64
    let p_id = (jI p_id)
    let p_value = (jI p_value)
    (HtmlMetaAttributeData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlMetaAttributeData) (deref jsize_HtmlMetaAttributeData))
    (HtmlMetaAttributeData__init_2 (deref this) p_id p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlMetaAttributeData__m_equals_1__pO__xHtmlMetaAttributeData i64 i64 -> i64
fn HtmlMetaAttributeData__m_equals_1__pO__xHtmlMetaAttributeData (this p_htmlMetaAttributeData)
    returning i64
    let this = (jI this)
    let p_htmlMetaAttributeData = (jI p_htmlMetaAttributeData)
    local l_htmlMetaAttributeData : i64 = p_htmlMetaAttributeData
    if (jt (jb ((jgetf_id (deref l_htmlMetaAttributeData)) == (HtmlMetaAttributeData__uget_id this))))
        return 1:i64
    else
        return 0:i64
# jsig HtmlMetaAttributeData__m_toString_0 i64 -> i64
fn HtmlMetaAttributeData__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (HtmlMetaAttributeData__uget_name this)

