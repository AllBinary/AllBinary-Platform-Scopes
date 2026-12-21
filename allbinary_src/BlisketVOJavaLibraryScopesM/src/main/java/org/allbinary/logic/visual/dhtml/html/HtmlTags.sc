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
# jpackage org.allbinary.logic.visual.dhtml.html
# jclass HtmlTags extends Object
# jfield HtmlTags htmlTagVector
global HtmlTags__sinit = 0:i64
# jsig HtmlTags__clinit -> i64
fn HtmlTags__clinit ()
    returning i64
    if ((deref HtmlTags__sinit) != 0:i64)
        return 0:i64
    HtmlTags__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HtmlTags__initFields i64 -> i64
fn HtmlTags__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HtmlTags__init_0 i64 -> i64
fn HtmlTags__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTags__initFields this)
    (HtmlTags__uset_htmlTagVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlTags__new_0 -> i64
fn HtmlTags__new_0 ()
    returning i64
    (HtmlTags__clinit)
    local this : i64 = (jnew (deref jcid_HtmlTags) (deref jsize_HtmlTags))
    (HtmlTags__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlTags__m_get_1__pI i64 i64 -> i64
fn HtmlTags__m_get_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_get_1__hI (HtmlTags__uget_htmlTagVector this) (deref l_index))
# jsig HtmlTags__m_add_1__pO__xHtmlTag i64 i64 -> i64
fn HtmlTags__m_add_1__pO__xHtmlTag (this p_htmlTag)
    returning i64
    let this = (jI this)
    let p_htmlTag = (jI p_htmlTag)
    local l_htmlTag : i64 = p_htmlTag
    (jm_add_1__hO__xHtmlTag (HtmlTags__uget_htmlTagVector this) (deref l_htmlTag))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlTags__m_size_0 i64 -> i64
fn HtmlTags__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (HtmlTags__uget_htmlTagVector this))

