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
# jclass HtmlInput extends HtmlTag
# jfield HtmlInput END STARTINPUT ENDINPUT TYPE NAME before type name after
global HtmlInput__sinit = 0:i64
# jsig HtmlInput__clinit -> i64
fn HtmlInput__clinit ()
    returning i64
    if ((deref HtmlInput__sinit) != 0:i64)
        return 0:i64
    HtmlInput__sinit = 1:i64
    (HtmlTag__clinit)
    return 0:i64
# jsig HtmlInput__initFields i64 -> i64
fn HtmlInput__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlInput__uset_END this (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInput__uset_STARTINPUT this (jr_str "<INPUT "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInput__uset_ENDINPUT this (jr_str "</INPUT>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInput__uset_TYPE this (jr_str "TYPE=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInput__uset_NAME this (jr_str "NAME=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlInput__init_4 i64 i64 i64 i64 i64 -> i64
fn HtmlInput__init_4 (this p_before p_type p_name p_after)
    returning i64
    let this = (jI this)
    let p_before = (jI p_before)
    let p_type = (jI p_type)
    let p_name = (jI p_name)
    let p_after = (jI p_after)
    local l_before : i64 = p_before
    local l_type : i64 = p_type
    local l_name : i64 = p_name
    local l_after : i64 = p_after
    (HtmlTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlInput__initFields this)
    (HtmlInput__uset_before this (deref l_before))
    (HtmlInput__uset_type this (deref l_type))
    (HtmlInput__uset_name this (deref l_name))
    (HtmlInput__uset_after this (deref l_after))
    return 0:i64
# jsig HtmlInput__new_4 i64 i64 i64 i64 -> i64
fn HtmlInput__new_4 (p_before p_type p_name p_after)
    returning i64
    let p_before = (jI p_before)
    let p_type = (jI p_type)
    let p_name = (jI p_name)
    let p_after = (jI p_after)
    (HtmlInput__clinit)
    local this : i64 = (jnew (deref jcid_HtmlInput) (deref jsize_HtmlInput))
    (HtmlInput__init_4 (deref this) p_before p_type p_name p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlInput__m_toString_0 i64 -> i64
fn HtmlInput__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_attributeKeys : i64 = (jm_toArray_0 (jm_keySet_0 (HtmlInput__uget_otherAttributes this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attributeSize : i64 = (jr_alen (deref l_attributeKeys))
    l_result = (HtmlInput__uget_before this)
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_STARTINPUT this))
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_TYPE this))
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_type this))
    l_result = (jr_concat (deref l_result) (jr_str "\" "))
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_NAME this))
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_name this))
    l_result = (jr_concat (deref l_result) (jr_str "\" "))
    local l_i : i64 = 0:i64
    local jfirst_N67178 : bool = true
    loop ()
        if (not (deref jfirst_N67178))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N67178 = false
        if (not (jt (jb ((deref l_i) < (deref l_attributeSize)))))
            break;
        local l_key : i64 = (jr_aget (deref l_attributeKeys) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (HtmlInput__uget_otherAttributes this) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_value) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_value) (jgetf_EMPTY_STRING (deref l_stringUtil))) != 0:i64))))))
            l_result = (jr_concat (deref l_result) (deref l_key))
            l_result = (jr_concat (deref l_result) (jr_str "=\""))
            l_result = (jr_concat (deref l_result) (deref l_value))
            l_result = (jr_concat (deref l_result) (jr_str "\" "))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_END this))
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_ENDINPUT this))
    l_result = (jr_concat (deref l_result) (HtmlInput__uget_after this))
    return (deref l_result)

