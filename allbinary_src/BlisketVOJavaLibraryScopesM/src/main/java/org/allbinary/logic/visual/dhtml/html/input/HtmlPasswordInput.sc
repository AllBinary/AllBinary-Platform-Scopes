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
# jclass HtmlPasswordInput extends HtmlLengthInput
global HtmlPasswordInput__sinit = 0:i64
# jsig HtmlPasswordInput__clinit -> i64
fn HtmlPasswordInput__clinit ()
    returning i64
    if ((deref HtmlPasswordInput__sinit) != 0:i64)
        return 0:i64
    HtmlPasswordInput__sinit = 1:i64
    (HtmlLengthInput__clinit)
    return 0:i64
# jsig HtmlPasswordInput__initFields i64 -> i64
fn HtmlPasswordInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HtmlPasswordInput__init_4 i64 i64 i64 i64 i64 -> i64
fn HtmlPasswordInput__init_4 (this p_before p_name p_value p_after)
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
    (HtmlLengthInput__init_5 this (deref l_before) (jgetf_PASSWORD (HtmlInputData__s_getInstance_0)) (deref l_name) (deref l_value) (deref l_after))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlPasswordInput__initFields this)
    (HtmlPasswordInput__u_setSize_1__hO__xInteger this (Integer__new_1 32:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlPasswordInput__u_setMaxLength_1__hO__xInteger this (Integer__new_1 128:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlPasswordInput__new_4 i64 i64 i64 i64 -> i64
fn HtmlPasswordInput__new_4 (p_before p_name p_value p_after)
    returning i64
    let p_before = (jI p_before)
    let p_name = (jI p_name)
    let p_value = (jI p_value)
    let p_after = (jI p_after)
    (HtmlPasswordInput__clinit)
    local this : i64 = (jnew (deref jcid_HtmlPasswordInput) (deref jsize_HtmlPasswordInput))
    (HtmlPasswordInput__init_4 (deref this) p_before p_name p_value p_after)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

