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
# jclass HtmlCheckBoxInput extends Object
global HtmlCheckBoxInput__sinit = 0:i64
# jsig HtmlCheckBoxInput__clinit -> i64
fn HtmlCheckBoxInput__clinit ()
    returning i64
    if ((deref HtmlCheckBoxInput__sinit) != 0:i64)
        return 0:i64
    HtmlCheckBoxInput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HtmlCheckBoxInput__initFields i64 -> i64
fn HtmlCheckBoxInput__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HtmlCheckBoxInput__init_0 i64 -> i64
fn HtmlCheckBoxInput__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlCheckBoxInput__initFields this)
    return 0:i64
# jsig HtmlCheckBoxInput__new_0 -> i64
fn HtmlCheckBoxInput__new_0 ()
    returning i64
    (HtmlCheckBoxInput__clinit)
    local this : i64 = (jnew (deref jcid_HtmlCheckBoxInput) (deref jsize_HtmlCheckBoxInput))
    (HtmlCheckBoxInput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

