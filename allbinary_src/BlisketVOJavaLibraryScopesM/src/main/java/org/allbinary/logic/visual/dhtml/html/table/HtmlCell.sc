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
# jpackage org.allbinary.logic.visual.dhtml.html.table
# jclass HtmlCell extends HtmlTag
# jfield HtmlCell END START ENDTAG HEIGHT WIDTH height width before body after
global HtmlCell__sinit = 0:i64
# jsig HtmlCell__clinit -> i64
fn HtmlCell__clinit ()
    returning i64
    if ((deref HtmlCell__sinit) != 0:i64)
        return 0:i64
    HtmlCell__sinit = 1:i64
    (HtmlTag__clinit)
    return 0:i64
# jsig HtmlCell__initFields i64 -> i64
fn HtmlCell__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlCell__uset_END this (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_START this (jr_str "<td "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_ENDTAG this (jr_str "</td>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_HEIGHT this (jr_str "height"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_WIDTH this (jr_str "width"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlCell__init_4 i64 i64 i64 i64 i64 -> i64
fn HtmlCell__init_4 (this p_before p_width p_height p_after)
    returning i64
    let this = (jI this)
    let p_before = (jI p_before)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_after = (jI p_after)
    local l_before : i64 = p_before
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_after : i64 = p_after
    (HtmlTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__initFields this)
    (HtmlCell__uset_before this (jr_newString1 (deref l_before)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_after this (jr_newString1 (deref l_after)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_height this (jr_newString1 (deref l_height)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__uset_width this (jr_newString1 (deref l_width)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__u_addAttribute_2__hSS this (HtmlCell__uget_HEIGHT this) (HtmlCell__uget_height this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCell__u_addAttribute_2__hSS this (HtmlCell__uget_WIDTH this) (HtmlCell__uget_width this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlCell__new_4 i64 i64 i64 i64 -> i64
fn HtmlCell__new_4 (p_before p_width p_height p_after)
    returning i64
    let p_before = (jI p_before)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_after = (jI p_after)
    (HtmlCell__clinit)
    local this : i64 = (jnew (deref jcid_HtmlCell) (deref jsize_HtmlCell))
    (HtmlCell__init_4 (deref this) p_before p_width p_height p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlCell__m_addText_1__pS i64 i64 -> i64
fn HtmlCell__m_addText_1__pS (this p_body)
    returning i64
    let this = (jI this)
    let p_body = (jI p_body)
    local l_body : i64 = p_body
    (HtmlCell__uset_body this (deref l_body))
    return 0:i64
# jsig HtmlCell__m_toString_0 i64 -> i64
fn HtmlCell__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_attributeKeys : i64 = (jm_toArray_0 (jm_keySet_0 (HtmlCell__uget_otherAttributes this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attributeSize : i64 = (jr_alen (deref l_attributeKeys))
    l_result = (HtmlCell__uget_before this)
    l_result = (jr_concat (deref l_result) (HtmlCell__uget_START this))
    l_result = (jr_concat (deref l_result) (jr_str " "))
    local l_i : i64 = 0:i64
    local jfirst_N67293 : bool = true
    loop ()
        if (not (deref jfirst_N67293))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N67293 = false
        if (not (jt (jb ((deref l_i) < (deref l_attributeSize)))))
            break;
        local l_key : i64 = (jr_aget (deref l_attributeKeys) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (HtmlCell__uget_otherAttributes this) (deref l_key))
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
    l_result = (jr_concat (deref l_result) (HtmlCell__uget_END this))
    l_result = (jr_concat (deref l_result) (HtmlCell__uget_body this))
    l_result = (jr_concat (deref l_result) (HtmlCell__uget_ENDTAG this))
    l_result = (jr_concat (deref l_result) (HtmlCell__uget_after this))
    return (deref l_result)

