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
# jpackage org.allbinary.logic.visual.dhtml.html.head.meta
# jclass HtmlMetasData extends Object
# jfield HtmlMetasData NAME
global HtmlMetasData__sinit = 0:i64
global HtmlMetasData__sv_instance = 0:i64
# jsig HtmlMetasData__sget_instance -> i64
fn HtmlMetasData__sget_instance ()
    returning i64
    (HtmlMetasData__clinit)
    return (deref HtmlMetasData__sv_instance)
# jsig HtmlMetasData__sset_instance i64 -> i64
fn HtmlMetasData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlMetasData__clinit)
    HtmlMetasData__sv_instance = v
    return v
# jsig HtmlMetasData__clinit -> i64
fn HtmlMetasData__clinit ()
    returning i64
    if ((deref HtmlMetasData__sinit) != 0:i64)
        return 0:i64
    HtmlMetasData__sinit = 1:i64
    (Object__clinit)
    HtmlMetasData__sv_instance = (HtmlMetasData__new_0)
    return 0:i64
# jsig HtmlMetasData__initFields i64 -> i64
fn HtmlMetasData__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlMetasData__uset_NAME this (jr_str "HTMLMETAS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlMetasData__init_0 i64 -> i64
fn HtmlMetasData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetasData__initFields this)
    return 0:i64
# jsig HtmlMetasData__new_0 -> i64
fn HtmlMetasData__new_0 ()
    returning i64
    (HtmlMetasData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlMetasData) (deref jsize_HtmlMetasData))
    (HtmlMetasData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlMetasData__s_getInstance_0 -> i64
fn HtmlMetasData__s_getInstance_0 ()
    returning i64
    (HtmlMetasData__clinit)
    return (HtmlMetasData__sget_instance)

