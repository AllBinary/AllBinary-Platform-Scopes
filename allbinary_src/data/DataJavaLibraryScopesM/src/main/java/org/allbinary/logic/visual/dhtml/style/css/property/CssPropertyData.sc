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
# jclass CssPropertyData extends Object
# jfield CssPropertyData NAME VALUES
global CssPropertyData__sinit = 0:i64
global CssPropertyData__sv_instance = 0:i64
# jsig CssPropertyData__sget_instance -> i64
fn CssPropertyData__sget_instance ()
    returning i64
    (CssPropertyData__clinit)
    return (deref CssPropertyData__sv_instance)
# jsig CssPropertyData__sset_instance i64 -> i64
fn CssPropertyData__sset_instance (v)
    returning i64
    let v = (jI v)
    (CssPropertyData__clinit)
    CssPropertyData__sv_instance = v
    return v
# jsig CssPropertyData__clinit -> i64
fn CssPropertyData__clinit ()
    returning i64
    if ((deref CssPropertyData__sinit) != 0:i64)
        return 0:i64
    CssPropertyData__sinit = 1:i64
    (Object__clinit)
    CssPropertyData__sv_instance = (CssPropertyData__new_0)
    return 0:i64
# jsig CssPropertyData__initFields i64 -> i64
fn CssPropertyData__initFields (this)
    returning i64
    let this = (jI this)
    (CssPropertyData__uset_NAME this (jr_str "CSS_PROPERTY_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyData__uset_VALUES this (jr_str "CSS_PROPERTY_VALUES"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssPropertyData__s_getInstance_0 -> i64
fn CssPropertyData__s_getInstance_0 ()
    returning i64
    (CssPropertyData__clinit)
    return (CssPropertyData__sget_instance)
# jsig CssPropertyData__init_0 i64 -> i64
fn CssPropertyData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssPropertyData__initFields this)
    return 0:i64
# jsig CssPropertyData__new_0 -> i64
fn CssPropertyData__new_0 ()
    returning i64
    (CssPropertyData__clinit)
    local this : i64 = (jnew (deref jcid_CssPropertyData) (deref jsize_CssPropertyData))
    (CssPropertyData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

