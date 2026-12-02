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
# jpackage org.allbinary.logic.visual.dhtml.html.input
# jclass HtmlValueInput extends HtmlInput
# jfield HtmlValueInput value VALUE
global HtmlValueInput__sinit = 0:i64
# jsig HtmlValueInput__clinit -> i64
fn HtmlValueInput__clinit ()
    returning i64
    if ((deref HtmlValueInput__sinit) != 0:i64)
        return 0:i64
    HtmlValueInput__sinit = 1:i64
    (HtmlInput__clinit)
    return 0:i64
# jsig HtmlValueInput__initFields i64 -> i64
fn HtmlValueInput__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlValueInput__uset_VALUE this (jr_str "VALUE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlValueInput__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn HtmlValueInput__init_5 (this p_before p_type p_name p_value p_after)
    returning i64
    let this = (jI this)
    let p_before = (jI p_before)
    let p_type = (jI p_type)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    let p_after = (jI p_after)
    local l_before : i64 = p_before
    local l_type : i64 = p_type
    local l_name : i64 = p_name
    local l_value : i64 = p_value
    local l_after : i64 = p_after
    (HtmlInput__init_4 this (deref l_before) (deref l_type) (deref l_name) (deref l_after))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlValueInput__initFields this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlValueInput__uset_value this (jgetf_EMPTY_STRING (deref l_stringUtil)))
    (HtmlValueInput__u_addAttribute_2__hSS this (HtmlValueInput__uget_VALUE this) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlValueInput__new_5 i64 i64 i64 i64 i64 -> i64
fn HtmlValueInput__new_5 (p_before p_type p_name p_value p_after)
    returning i64
    let p_before = (jI p_before)
    let p_type = (jI p_type)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    let p_after = (jI p_after)
    (HtmlValueInput__clinit)
    local this : i64 = (jnew (deref jcid_HtmlValueInput) (deref jsize_HtmlValueInput))
    (HtmlValueInput__init_5 (deref this) p_before p_type p_name p_value p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

