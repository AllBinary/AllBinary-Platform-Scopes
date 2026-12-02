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
# jclass HtmlTag extends Object
# jfield HtmlTag otherAttributes
global HtmlTag__sinit = 0:i64
# jsig HtmlTag__clinit -> i64
fn HtmlTag__clinit ()
    returning i64
    if ((deref HtmlTag__sinit) != 0:i64)
        return 0:i64
    HtmlTag__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HtmlTag__initFields i64 -> i64
fn HtmlTag__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HtmlTag__init_0 i64 -> i64
fn HtmlTag__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlTag__initFields this)
    (HtmlTag__uset_otherAttributes this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlTag__new_0 -> i64
fn HtmlTag__new_0 ()
    returning i64
    (HtmlTag__clinit)
    local this : i64 = (jnew (deref jcid_HtmlTag) (deref jsize_HtmlTag))
    (HtmlTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlTag__m_addAttribute_2__pSS i64 i64 i64 -> i64
fn HtmlTag__m_addAttribute_2__pSS (this p_key p_value)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    let p_value = (jI p_value)
    local l_key : i64 = p_key
    local l_value : i64 = p_value
    (jm_put_2__hSS (HtmlTag__uget_otherAttributes this) (deref l_key) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

