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
# jclass HtmlMetaAttributeValuesData extends Object
# jfield HtmlMetaAttributeValuesData ABSTRACT DESCRIPTION KEYWORDS
global HtmlMetaAttributeValuesData__sinit = 0:i64
global HtmlMetaAttributeValuesData__sv_instance = 0:i64
# jsig HtmlMetaAttributeValuesData__sget_instance -> i64
fn HtmlMetaAttributeValuesData__sget_instance ()
    returning i64
    (HtmlMetaAttributeValuesData__clinit)
    return (deref HtmlMetaAttributeValuesData__sv_instance)
# jsig HtmlMetaAttributeValuesData__sset_instance i64 -> i64
fn HtmlMetaAttributeValuesData__sset_instance (v)
    returning i64
    let v = (jI v)
    (HtmlMetaAttributeValuesData__clinit)
    HtmlMetaAttributeValuesData__sv_instance = v
    return v
# jsig HtmlMetaAttributeValuesData__clinit -> i64
fn HtmlMetaAttributeValuesData__clinit ()
    returning i64
    if ((deref HtmlMetaAttributeValuesData__sinit) != 0:i64)
        return 0:i64
    HtmlMetaAttributeValuesData__sinit = 1:i64
    (Object__clinit)
    HtmlMetaAttributeValuesData__sv_instance = (HtmlMetaAttributeValuesData__new_0)
    return 0:i64
# jsig HtmlMetaAttributeValuesData__initFields i64 -> i64
fn HtmlMetaAttributeValuesData__initFields (this)
    returning i64
    let this = (jI this)
    (HtmlMetaAttributeValuesData__uset_ABSTRACT this (jr_str "abstract"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeValuesData__uset_DESCRIPTION this (jr_str "description"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeValuesData__uset_KEYWORDS this (jr_str "keywords"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HtmlMetaAttributeValuesData__s_getInstance_0 -> i64
fn HtmlMetaAttributeValuesData__s_getInstance_0 ()
    returning i64
    (HtmlMetaAttributeValuesData__clinit)
    return (HtmlMetaAttributeValuesData__sget_instance)
# jsig HtmlMetaAttributeValuesData__init_0 i64 -> i64
fn HtmlMetaAttributeValuesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HtmlMetaAttributeValuesData__initFields this)
    return 0:i64
# jsig HtmlMetaAttributeValuesData__new_0 -> i64
fn HtmlMetaAttributeValuesData__new_0 ()
    returning i64
    (HtmlMetaAttributeValuesData__clinit)
    local this : i64 = (jnew (deref jcid_HtmlMetaAttributeValuesData) (deref jsize_HtmlMetaAttributeValuesData))
    (HtmlMetaAttributeValuesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

