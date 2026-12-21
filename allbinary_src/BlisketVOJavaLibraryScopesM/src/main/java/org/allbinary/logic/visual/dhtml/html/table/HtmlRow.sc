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
# jclass HtmlRow extends HtmlTag
# jfield HtmlRow END START ENDTAG numberOfColumns before after htmlCellsVector
global HtmlRow__sinit = 0:i64
# jsig HtmlRow__clinit -> i64
fn HtmlRow__clinit ()
    returning i64
    if ((deref HtmlRow__sinit) != 0:i64)
        return 0:i64
    HtmlRow__sinit = 1:i64
    (HtmlTag__clinit)
    return 0:i64
# jsig HtmlRow__initFields i64 -> i64
fn HtmlRow__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlRow__uset_END this (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__uset_START this (jr_str "<tr "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__uset_ENDTAG this (jr_str "</tr>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__uset_numberOfColumns this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlRow__init_2 i64 i64 i64 -> i64
fn HtmlRow__init_2 (this p_before p_after)
    returning i64
    let this = (jI this)
    let p_before = (jI p_before)
    let p_after = (jI p_after)
    local l_before : i64 = p_before
    local l_after : i64 = p_after
    (HtmlTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__initFields this)
    (HtmlRow__uset_before this (jr_newString1 (deref l_before)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__uset_after this (jr_newString1 (deref l_after)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__uset_htmlCellsVector this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlRow__new_2 i64 i64 -> i64
fn HtmlRow__new_2 (p_before p_after)
    returning i64
    let p_before = (jI p_before)
    let p_after = (jI p_after)
    (HtmlRow__clinit)
    local this : i64 = (jnew (deref jcid_HtmlRow) (deref jsize_HtmlRow))
    (HtmlRow__init_2 (deref this) p_before p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlRow__m_addCell_1__pO__xHtmlCell i64 i64 -> i64
fn HtmlRow__m_addCell_1__pO__xHtmlCell (this p_htmlCell)
    returning i64
    let this = (jI this)
    let p_htmlCell = (jI p_htmlCell)
    local l_htmlCell : i64 = p_htmlCell
    (jm_add_1__hO__xHtmlCell (HtmlRow__uget_htmlCellsVector this) (deref l_htmlCell))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRow__uset_numberOfColumns this (ji ((HtmlRow__uget_numberOfColumns this) + 1:i64)))
    return 0:i64
# jsig HtmlRow__m_getNumberOfColumns_0 i64 -> i64
fn HtmlRow__m_getNumberOfColumns_0 (this)
    returning i64
    let this = (jI this)
    return (HtmlRow__uget_numberOfColumns this)
# jsig HtmlRow__m_toString_0 i64 -> i64
fn HtmlRow__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_attributeKeys : i64 = (jm_toArray_0 (jm_keySet_0 (HtmlRow__uget_otherAttributes this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attributeSize : i64 = (jr_alen (deref l_attributeKeys))
    local l_cellSize : i64 = (jm_size_0 (HtmlRow__uget_htmlCellsVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_result = (HtmlRow__uget_before this)
    l_result = (jr_concat (deref l_result) (HtmlRow__uget_START this))
    l_result = (jr_concat (deref l_result) (jr_str " "))
    local l_i : i64 = 0:i64
    local jfirst_N68501 : bool = true
    loop ()
        if (not (deref jfirst_N68501))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N68501 = false
        if (not (jt (jb ((deref l_i) < (deref l_attributeSize)))))
            break;
        local l_key : i64 = (jr_aget (deref l_attributeKeys) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (HtmlRow__uget_otherAttributes this) (deref l_key))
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
    l_result = (jr_concat (deref l_result) (HtmlRow__uget_END this))
    local l_i : i64 = 0:i64
    local jfirst_N68896 : bool = true
    loop ()
        if (not (deref jfirst_N68896))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N68896 = false
        if (not (jt (jb ((deref l_i) < (deref l_cellSize)))))
            break;
        l_result = (jr_concat (deref l_result) (jm_toString_0 (jm_get_1__hI (HtmlRow__uget_htmlCellsVector this) (deref l_i))))
        if ((deref jexc) != 0:i64)
            break;
        l_result = (jr_concat (deref l_result) (jr_str " "))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_result = (jr_concat (deref l_result) (HtmlRow__uget_ENDTAG this))
    l_result = (jr_concat (deref l_result) (HtmlRow__uget_after this))
    return (deref l_result)

