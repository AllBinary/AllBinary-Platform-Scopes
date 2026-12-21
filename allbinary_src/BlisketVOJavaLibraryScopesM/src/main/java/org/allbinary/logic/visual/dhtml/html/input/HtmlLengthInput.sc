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
# jclass HtmlLengthInput extends HtmlValueInput
# jfield HtmlLengthInput MAXLENGTH SIZE length size
global HtmlLengthInput__sinit = 0:i64
# jsig HtmlLengthInput__clinit -> i64
fn HtmlLengthInput__clinit ()
    returning i64
    if ((deref HtmlLengthInput__sinit) != 0:i64)
        return 0:i64
    HtmlLengthInput__sinit = 1:i64
    (HtmlValueInput__clinit)
    return 0:i64
# jsig HtmlLengthInput__initFields i64 -> i64
fn HtmlLengthInput__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlLengthInput__uset_MAXLENGTH this (jr_str "MAXLENGTH"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlLengthInput__uset_SIZE this (jr_str "SIZE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlLengthInput__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn HtmlLengthInput__init_5 (this p_before p_type p_name p_value p_after)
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
    (HtmlValueInput__init_5 this (deref l_before) (deref l_type) (deref l_name) (deref l_value) (deref l_after))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlLengthInput__initFields this)
    return 0:i64
# jsig HtmlLengthInput__new_5 i64 i64 i64 i64 i64 -> i64
fn HtmlLengthInput__new_5 (p_before p_type p_name p_value p_after)
    returning i64
    let p_before = (jI p_before)
    let p_type = (jI p_type)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    let p_after = (jI p_after)
    (HtmlLengthInput__clinit)
    local this : i64 = (jnew (deref jcid_HtmlLengthInput) (deref jsize_HtmlLengthInput))
    (HtmlLengthInput__init_5 (deref this) p_before p_type p_name p_value p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlLengthInput__m_setMaxLength_1__pO__xInteger i64 i64 -> i64
fn HtmlLengthInput__m_setMaxLength_1__pO__xInteger (this p_length)
    returning i64
    let this = (jI this)
    let p_length = (jI p_length)
    local l_length : i64 = p_length
    (HtmlLengthInput__uset_length this (jr_newString1 (jm_toString_0 (deref l_length))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlLengthInput__u_addAttribute_2__hSI this (HtmlLengthInput__uget_MAXLENGTH this) (HtmlLengthInput__uget_length this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlLengthInput__m_setSize_1__pO__xInteger i64 i64 -> i64
fn HtmlLengthInput__m_setSize_1__pO__xInteger (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    (HtmlLengthInput__uset_size this (jr_newString1 (jm_toString_0 (deref l_size))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlLengthInput__u_addAttribute_2__hSO this (HtmlLengthInput__uget_MAXLENGTH this) (HtmlLengthInput__uget_size this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

