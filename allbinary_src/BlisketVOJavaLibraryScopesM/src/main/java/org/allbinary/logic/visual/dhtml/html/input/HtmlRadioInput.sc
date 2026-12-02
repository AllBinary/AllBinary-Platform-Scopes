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
# jclass HtmlRadioInput extends HtmlValueInput
# jfield HtmlRadioInput CHECKED
global HtmlRadioInput__sinit = 0:i64
# jsig HtmlRadioInput__clinit -> i64
fn HtmlRadioInput__clinit ()
    returning i64
    if ((deref HtmlRadioInput__sinit) != 0:i64)
        return 0:i64
    HtmlRadioInput__sinit = 1:i64
    (HtmlValueInput__clinit)
    return 0:i64
# jsig HtmlRadioInput__initFields i64 -> i64
fn HtmlRadioInput__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlRadioInput__uset_CHECKED this (jr_str "checked"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlRadioInput__init_4 i64 i64 i64 i64 i64 -> i64
fn HtmlRadioInput__init_4 (this p_before p_name p_value p_after)
    returning i64
    let this = (jI this)
    let p_before = (jI p_before)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    let p_after = (jI p_after)
    local l_before : i64 = p_before
    local l_name : i64 = p_name
    local l_value : i64 = p_value
    local l_after : i64 = p_after
    (HtmlValueInput__init_5 this (deref l_before) (jgetf_RADIO (HtmlInputData__s_getInstance_0)) (deref l_name) (deref l_value) (deref l_after))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlRadioInput__initFields this)
    return 0:i64
# jsig HtmlRadioInput__new_4 i64 i64 i64 i64 -> i64
fn HtmlRadioInput__new_4 (p_before p_name p_value p_after)
    returning i64
    let p_before = (jI p_before)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    let p_after = (jI p_after)
    (HtmlRadioInput__clinit)
    local this : i64 = (jnew (deref jcid_HtmlRadioInput) (deref jsize_HtmlRadioInput))
    (HtmlRadioInput__init_4 (deref this) p_before p_name p_value p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlRadioInput__m_setSelected_0 i64 -> i64
fn HtmlRadioInput__m_setSelected_0 (this)
    returning i64
    let this = (jI this)
    (HtmlValueInput__m_addAttribute_2__hSS this (HtmlRadioInput__uget_CHECKED this) (jgetf_TRUE_STRING (BooleanFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

