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
# jpackage org.allbinary.logic.visual.dhtml.html.select
# jclass HtmlSelect extends HtmlTag
# jfield HtmlSelect END STARTSELECT ENDSELECT SIZE NAME STARTOPTION SELETED ENDOPTION before name after size selected options multiple isMultipleSelect
global HtmlSelect__sinit = 0:i64
# jsig HtmlSelect__clinit -> i64
fn HtmlSelect__clinit ()
    returning i64
    if ((deref HtmlSelect__sinit) != 0:i64)
        return 0:i64
    HtmlSelect__sinit = 1:i64
    (HtmlTag__clinit)
    return 0:i64
# jsig HtmlSelect__initFields i64 -> i64
fn HtmlSelect__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlSelect__uset_END this (jr_str ">"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_STARTSELECT this (jr_str "<SELECT "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_ENDSELECT this (jr_str "</SELECT>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_SIZE this (jr_str "SIZE=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_NAME this (jr_str "NAME=\""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_STARTOPTION this (jr_str "<OPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_SELETED this (jr_str "SELECTED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_ENDOPTION this (jr_str "</OPTION>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_multiple this (jr_str "multiple"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__uset_isMultipleSelect this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlSelect__init_4 i64 i64 i64 i64 i64 -> i64
fn HtmlSelect__init_4 (this p_before p_size p_name p_after)
    returning i64
    let this = (jI this)
    let p_before = (jI p_before)
    let p_size = (jI p_size)
    let p_name = (jI p_name)
    let p_after = (jI p_after)
    local l_before : i64 = p_before
    local l_size : i64 = p_size
    local l_name : i64 = p_name
    local l_after : i64 = p_after
    (HtmlTag__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlSelect__initFields this)
    (HtmlSelect__uset_before this (deref l_before))
    (HtmlSelect__uset_size this (deref l_size))
    (HtmlSelect__uset_name this (deref l_name))
    (HtmlSelect__uset_after this (deref l_after))
    (HtmlSelect__uset_options this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlSelect__new_4 i64 i64 i64 i64 -> i64
fn HtmlSelect__new_4 (p_before p_size p_name p_after)
    returning i64
    let p_before = (jI p_before)
    let p_size = (jI p_size)
    let p_name = (jI p_name)
    let p_after = (jI p_after)
    (HtmlSelect__clinit)
    local this : i64 = (jnew (deref jcid_HtmlSelect) (deref jsize_HtmlSelect))
    (HtmlSelect__init_4 (deref this) p_before p_size p_name p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlSelect__m_addOption_1__pS i64 i64 -> i64
fn HtmlSelect__m_addOption_1__pS (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (jm_add_1__hS (HtmlSelect__uget_options this) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlSelect__m_addOptions_1__pS i64 i64 -> i64
fn HtmlSelect__m_addOptions_1__pS (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    loop ()
        local l_lineReader : i64 = (LineReader__new_1 (deref l_fileName))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_hasNext_0 (deref l_lineReader)))
                local l_option : i64 = (jm_next_0 (deref l_lineReader))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addOption_1__hS this (deref l_option))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_addOption_1__hS this (jr_str "Error"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlSelect__m_setSelected_1__pS i64 i64 -> i64
fn HtmlSelect__m_setSelected_1__pS (this p_selected)
    returning i64
    let this = (jI this)
    let p_selected = (jI p_selected)
    local l_selected : i64 = p_selected
    (HtmlSelect__uset_selected this (deref l_selected))
    return 0:i64
# jsig HtmlSelect__m_isMultiple_0 i64 -> i64
fn HtmlSelect__m_isMultiple_0 (this)
    returning i64
    let this = (jI this)
    return (HtmlSelect__uget_isMultipleSelect this)
# jsig HtmlSelect__m_setMultiple_1__pZ i64 i64 -> i64
fn HtmlSelect__m_setMultiple_1__pZ (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (HtmlSelect__uset_isMultipleSelect this (deref l_value))
    return 0:i64
# jsig HtmlSelect__m_getOptions_0 i64 -> i64
fn HtmlSelect__m_getOptions_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_optionsArray : i64 = (jm_toArray_0 (HtmlSelect__uget_options this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_optionsSize : i64 = (jr_alen (deref l_optionsArray))
    local l_i : i64 = 0:i64
    local jfirst_N70350 : bool = true
    loop ()
        if (not (deref jfirst_N70350))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N70350 = false
        if (not (jt (jb ((deref l_i) < (deref l_optionsSize)))))
            break;
        local l_value : i64 = (jr_aget (deref l_optionsArray) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_value) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_value) (jgetf_EMPTY_STRING (deref l_stringUtil))) != 0:i64))))))
            l_result = (jr_concat (deref l_result) (HtmlSelect__uget_STARTOPTION this))
            l_result = (jr_concat (deref l_result) (HtmlSelect__uget_END this))
            l_result = (jr_concat (deref l_result) (deref l_value))
            l_result = (jr_concat (deref l_result) (HtmlSelect__uget_ENDOPTION this))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_result)
# jsig HtmlSelect__m_toString_0 i64 -> i64
fn HtmlSelect__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_result : i64 = (jgetf_EMPTY_STRING (deref l_stringUtil))
    local l_attributeKeys : i64 = (jm_toArray_0 (jm_keySet_0 (HtmlSelect__uget_otherAttributes this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_attributeSize : i64 = (jr_alen (deref l_attributeKeys))
    l_result = (HtmlSelect__uget_before this)
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_STARTSELECT this))
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_NAME this))
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_name this))
    l_result = (jr_concat (deref l_result) (jr_str "\" "))
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_SIZE this))
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_size this))
    l_result = (jr_concat (deref l_result) (jr_str "\" "))
    local l_i : i64 = 0:i64
    local jfirst_N71111 : bool = true
    loop ()
        if (not (deref jfirst_N71111))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N71111 = false
        if (not (jt (jb ((deref l_i) < (deref l_attributeSize)))))
            break;
        local l_key : i64 = (jr_aget (deref l_attributeKeys) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        local l_value : i64 = (jm_get_1__hS (HtmlSelect__uget_otherAttributes this) (deref l_key))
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
    if (jt (jm_isMultiple_0 this))
        l_result = (jr_concat (deref l_result) (jr_concat (jr_concat (jr_str " ") (HtmlSelect__uget_multiple this)) (jr_str " ")))
        _;
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_END this))
    l_result = (jr_concat (deref l_result) (jr_strOf (jm_getOptions_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_ENDSELECT this))
    l_result = (jr_concat (deref l_result) (HtmlSelect__uget_after this))
    return (deref l_result)

