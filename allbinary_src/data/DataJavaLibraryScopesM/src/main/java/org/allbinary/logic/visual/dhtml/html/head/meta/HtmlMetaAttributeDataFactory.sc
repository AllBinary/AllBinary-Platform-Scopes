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
# jclass HtmlMetaAttributeDataFactory extends Object
# jfield HtmlMetaAttributeDataFactory NAME HTTP_EQUIV CONTENT
global HtmlMetaAttributeDataFactory__sinit = 0:i64
global HtmlMetaAttributeDataFactory__sv_instance = 0:i64
# jsig HtmlMetaAttributeDataFactory__sget_instance -> i64
fn HtmlMetaAttributeDataFactory__sget_instance ()
    returning i64
    (HtmlMetaAttributeDataFactory__clinit)
    return (deref HtmlMetaAttributeDataFactory__sv_instance)
# jsig HtmlMetaAttributeDataFactory__sset_instance i64 -> i64
fn HtmlMetaAttributeDataFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlMetaAttributeDataFactory__clinit)
    HtmlMetaAttributeDataFactory__sv_instance = v
    return v
# jsig HtmlMetaAttributeDataFactory__clinit -> i64
fn HtmlMetaAttributeDataFactory__clinit ()
    returning i64
    if ((deref HtmlMetaAttributeDataFactory__sinit) != 0:i64)
        return 0:i64
    HtmlMetaAttributeDataFactory__sinit = 1:i64
    (Object__clinit)
    HtmlMetaAttributeDataFactory__sv_instance = (HtmlMetaAttributeDataFactory__new_0)
    return 0:i64
# jsig HtmlMetaAttributeDataFactory__initFields i64 -> i64
fn HtmlMetaAttributeDataFactory__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlMetaAttributeDataFactory__uset_NAME this (HtmlMetaAttributeData__new_2 0:i64 (jr_str "HTMLMETA_ATTRIBUTE_NAME")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeDataFactory__uset_HTTP_EQUIV this (HtmlMetaAttributeData__new_2 1:i64 (jr_str "HTMLMETA_ATTRIBUTE_HTTPEQUIV")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeDataFactory__uset_CONTENT this (HtmlMetaAttributeData__new_2 2:i64 (jr_str "HTMLMETA_ATTRIBUTE_CONTENT")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlMetaAttributeDataFactory__s_getInstance_0 -> i64
fn HtmlMetaAttributeDataFactory__s_getInstance_0 ()
    returning i64
    (HtmlMetaAttributeDataFactory__clinit)
    return (HtmlMetaAttributeDataFactory__sget_instance)
# jsig HtmlMetaAttributeDataFactory__init_0 i64 -> i64
fn HtmlMetaAttributeDataFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeDataFactory__initFields this)
    return 0:i64
# jsig HtmlMetaAttributeDataFactory__new_0 -> i64
fn HtmlMetaAttributeDataFactory__new_0 ()
    returning i64
    (HtmlMetaAttributeDataFactory__clinit)
    local this : i64 = (jnew (deref jcid_HtmlMetaAttributeDataFactory) (deref jsize_HtmlMetaAttributeDataFactory))
    (HtmlMetaAttributeDataFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

