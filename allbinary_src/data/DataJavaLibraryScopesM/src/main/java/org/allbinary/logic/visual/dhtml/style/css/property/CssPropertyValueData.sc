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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property
# jclass CssPropertyValueData extends Object
# jfield CssPropertyValueData NAME
global CssPropertyValueData__sinit = 0:i64
global CssPropertyValueData__sv_instance = 0:i64
# jsig CssPropertyValueData__sget_instance -> i64
fn CssPropertyValueData__sget_instance ()
    returning i64
    (CssPropertyValueData__clinit)
    return (deref CssPropertyValueData__sv_instance)
# jsig CssPropertyValueData__sset_instance i64 -> i64
fn CssPropertyValueData__sset_instance (v)
    returning i64
    let v = (jI v)
    (CssPropertyValueData__clinit)
    CssPropertyValueData__sv_instance = v
    return v
# jsig CssPropertyValueData__clinit -> i64
fn CssPropertyValueData__clinit ()
    returning i64
    if ((deref CssPropertyValueData__sinit) != 0:i64)
        return 0:i64
    CssPropertyValueData__sinit = 1:i64
    (Object__clinit)
    CssPropertyValueData__sv_instance = (CssPropertyValueData__new_0)
    return 0:i64
# jsig CssPropertyValueData__initFields i64 -> i64
fn CssPropertyValueData__initFields (this)
    returning i64
    let this = (jI this)
    (CssPropertyValueData__uset_NAME this (jr_str "CSS_PROPERTY_VALUE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyValueData__s_getInstance_0 -> i64
fn CssPropertyValueData__s_getInstance_0 ()
    returning i64
    (CssPropertyValueData__clinit)
    return (CssPropertyValueData__sget_instance)
# jsig CssPropertyValueData__init_0 i64 -> i64
fn CssPropertyValueData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyValueData__initFields this)
    return 0:i64
# jsig CssPropertyValueData__new_0 -> i64
fn CssPropertyValueData__new_0 ()
    returning i64
    (CssPropertyValueData__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyValueData) (deref jsize_CssPropertyValueData))
    (CssPropertyValueData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

