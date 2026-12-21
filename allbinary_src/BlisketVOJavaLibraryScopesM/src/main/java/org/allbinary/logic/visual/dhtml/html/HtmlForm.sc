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
# jclass HtmlForm extends Object
# jfield HtmlForm FORMBEGIN END FORMEND ACTION GET POST METHODS METHOD method action inputs
global HtmlForm__sinit = 0:i64
# jsig HtmlForm__clinit -> i64
fn HtmlForm__clinit ()
    returning i64
    if ((deref HtmlForm__sinit) != 0:i64)
        return 0:i64
    HtmlForm__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HtmlForm__initFields i64 -> i64
fn HtmlForm__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlForm__uset_FORMBEGIN this (jr_str "<form "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_END this (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_FORMEND this (jr_str "</form>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_ACTION this (jr_str "ACTION=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_GET this (jr_str "GET\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_POST this (jr_str "POST\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_METHODS this (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (HtmlForm__uget_GET this)) (jr_aput ja1 1:i64 (HtmlForm__uget_POST this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__uset_METHOD this (jr_str "METHOD=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlForm__init_1 i64 i64 -> i64
fn HtmlForm__init_1 (this p_action)
    returning i64
    let this = (jI this)
    let p_action = (jI p_action)
    local l_action : i64 = p_action
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlForm__initFields this)
    (HtmlForm__uset_action this (deref l_action))
    (HtmlForm__uset_inputs this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlForm__new_1 i64 -> i64
fn HtmlForm__new_1 (p_action)
    returning i64
    let p_action = (jI p_action)
    (HtmlForm__clinit)
    local this : i64 = (jnew (deref jcid_HtmlForm) (deref jsize_HtmlForm))
    (HtmlForm__init_1 (deref this) p_action)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlForm__m_setPost_0 i64 -> i64
fn HtmlForm__m_setPost_0 (this)
    returning i64
    let this = (jI this)
    (HtmlForm__uset_method this (HtmlForm__uget_POST this))
    return 0:i64
# jsig HtmlForm__m_setGet_0 i64 -> i64
fn HtmlForm__m_setGet_0 (this)
    returning i64
    let this = (jI this)
    (HtmlForm__uset_method this (HtmlForm__uget_GET this))
    return 0:i64
# jsig HtmlForm__m_addInput_1__pO__xHtmlInput i64 i64 -> i64
fn HtmlForm__m_addInput_1__pO__xHtmlInput (this p_htmlInput)
    returning i64
    let this = (jI this)
    let p_htmlInput = (jI p_htmlInput)
    local l_htmlInput : i64 = p_htmlInput
    (jm_add_1__hO__xHtmlInput (HtmlForm__uget_inputs this) (deref l_htmlInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlForm__m_addTable_1__pO__xHtmlTable i64 i64 -> i64
fn HtmlForm__m_addTable_1__pO__xHtmlTable (this p_htmlTable)
    returning i64
    let this = (jI this)
    let p_htmlTable = (jI p_htmlTable)
    local l_htmlTable : i64 = p_htmlTable
    (jm_add_1__hO__xHtmlTable (HtmlForm__uget_inputs this) (deref l_htmlTable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlForm__m_toString_0 i64 -> i64
fn HtmlForm__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_inputArray : i64 = (jm_toArray_0 (HtmlForm__uget_inputs this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputSize : i64 = (jr_alen (deref l_inputArray))
    l_result = (HtmlForm__uget_FORMBEGIN this)
    l_result = (jr_concat (deref l_result) (HtmlForm__uget_METHOD this))
    l_result = (jr_concat (deref l_result) (HtmlForm__uget_method this))
    l_result = (jr_concat (deref l_result) (jr_str "\" "))
    l_result = (jr_concat (deref l_result) (HtmlForm__uget_ACTION this))
    l_result = (jr_concat (deref l_result) (HtmlForm__uget_action this))
    l_result = (jr_concat (deref l_result) (jr_str "\" "))
    l_result = (jr_concat (deref l_result) (HtmlForm__uget_END this))
    local l_i : i64 = 0:i64
    local jfirst_N69034 : bool = true
    loop ()
        if (not (deref jfirst_N69034))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N69034 = false
        if (not (jt (jb ((deref l_i) < (deref l_inputSize)))))
            break;
        l_result = (jr_concat (deref l_result) (jm_toString_0 (jr_aget (deref l_inputArray) (deref l_i))))
        if ((deref jexc) != 0:i64)
            break;
        l_result = (jr_concat (deref l_result) (jr_str " "))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_result = (jr_concat (deref l_result) (HtmlForm__uget_FORMEND this))
    return (deref l_result)

