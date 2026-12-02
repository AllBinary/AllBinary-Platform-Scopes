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
# jpackage org.allbinary.logic.visual.dhtml.html.name
# jclass HtmlNameMathData extends Object
# jfield HtmlNameMathData EQUALS PLUS MINUS DIVIDE MULTIPLY
global HtmlNameMathData__sinit = 0:i64
global HtmlNameMathData__sv_instance = 0:i64
# jsig HtmlNameMathData__sget_instance -> i64
fn HtmlNameMathData__sget_instance ()
    returning i64
    (HtmlNameMathData__clinit)
    return (deref HtmlNameMathData__sv_instance)
# jsig HtmlNameMathData__sset_instance i64 -> i64
fn HtmlNameMathData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlNameMathData__clinit)
    HtmlNameMathData__sv_instance = v
    return v
# jsig HtmlNameMathData__clinit -> i64
fn HtmlNameMathData__clinit ()
    returning i64
    if ((deref HtmlNameMathData__sinit) != 0:i64)
        return 0:i64
    HtmlNameMathData__sinit = 1:i64
    (Object__clinit)
    HtmlNameMathData__sv_instance = (HtmlNameMathData__new_0)
    return 0:i64
# jsig HtmlNameMathData__initFields i64 -> i64
fn HtmlNameMathData__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlNameMathData__uset_EQUALS this (jr_str "_EQUALS_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlNameMathData__uset_PLUS this (jr_str "_PLUS_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlNameMathData__uset_MINUS this (jr_str "_MINUS_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlNameMathData__uset_DIVIDE this (jr_str "_DIVIDE_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlNameMathData__uset_MULTIPLY this (jr_str "_MULTIPLY_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlNameMathData__s_getInstance_0 -> i64
fn HtmlNameMathData__s_getInstance_0 ()
    returning i64
    (HtmlNameMathData__clinit)
    return (HtmlNameMathData__sget_instance)
# jsig HtmlNameMathData__init_0 i64 -> i64
fn HtmlNameMathData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlNameMathData__initFields this)
    return 0:i64
# jsig HtmlNameMathData__new_0 -> i64
fn HtmlNameMathData__new_0 ()
    returning i64
    (HtmlNameMathData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlNameMathData) (deref jsize_HtmlNameMathData))
    (HtmlNameMathData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

