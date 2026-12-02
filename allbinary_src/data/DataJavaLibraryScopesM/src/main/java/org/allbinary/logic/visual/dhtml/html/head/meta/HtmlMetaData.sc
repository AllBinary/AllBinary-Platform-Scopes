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
# jclass HtmlMetaData extends Object
# jfield HtmlMetaData NAME LABEL VALUE
global HtmlMetaData__sinit = 0:i64
global HtmlMetaData__sv_instance = 0:i64
# jsig HtmlMetaData__sget_instance -> i64
fn HtmlMetaData__sget_instance ()
    returning i64
    (HtmlMetaData__clinit)
    return (deref HtmlMetaData__sv_instance)
# jsig HtmlMetaData__sset_instance i64 -> i64
fn HtmlMetaData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlMetaData__clinit)
    HtmlMetaData__sv_instance = v
    return v
# jsig HtmlMetaData__clinit -> i64
fn HtmlMetaData__clinit ()
    returning i64
    if ((deref HtmlMetaData__sinit) != 0:i64)
        return 0:i64
    HtmlMetaData__sinit = 1:i64
    (Object__clinit)
    HtmlMetaData__sv_instance = (HtmlMetaData__new_0)
    return 0:i64
# jsig HtmlMetaData__initFields i64 -> i64
fn HtmlMetaData__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlMetaData__uset_NAME this (jr_str "HTMLMETA_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaData__uset_LABEL this (jr_str "HTMLMETA_LABEL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaData__uset_VALUE this (jr_str "meta"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlMetaData__init_0 i64 -> i64
fn HtmlMetaData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaData__initFields this)
    return 0:i64
# jsig HtmlMetaData__new_0 -> i64
fn HtmlMetaData__new_0 ()
    returning i64
    (HtmlMetaData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlMetaData) (deref jsize_HtmlMetaData))
    (HtmlMetaData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HtmlMetaData__s_getInstance_0 -> i64
fn HtmlMetaData__s_getInstance_0 ()
    returning i64
    (HtmlMetaData__clinit)
    return (HtmlMetaData__sget_instance)

