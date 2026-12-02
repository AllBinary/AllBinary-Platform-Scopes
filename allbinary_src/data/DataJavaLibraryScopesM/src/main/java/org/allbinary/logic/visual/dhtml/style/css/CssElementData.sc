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
# jpackage org.allbinary.logic.visual.dhtml.style.css
# jclass CssElementData extends Object
# jfield CssElementData NAME
global CssElementData__sinit = 0:i64
global CssElementData__sv_instance = 0:i64
# jsig CssElementData__sget_instance -> i64
fn CssElementData__sget_instance ()
    returning i64
    (CssElementData__clinit)
    return (deref CssElementData__sv_instance)
# jsig CssElementData__sset_instance i64 -> i64
fn CssElementData__sset_instance (v)
    returning i64
    let v = (jI v)
    (CssElementData__clinit)
    CssElementData__sv_instance = v
    return v
# jsig CssElementData__clinit -> i64
fn CssElementData__clinit ()
    returning i64
    if ((deref CssElementData__sinit) != 0:i64)
        return 0:i64
    CssElementData__sinit = 1:i64
    (Object__clinit)
    CssElementData__sv_instance = (CssElementData__new_0)
    return 0:i64
# jsig CssElementData__initFields i64 -> i64
fn CssElementData__initFields (this)
    returning i64
    let this = (jI this)
    (CssElementData__uset_NAME this (jr_str "CSS_ELEMENT_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CssElementData__s_getInstance_0 -> i64
fn CssElementData__s_getInstance_0 ()
    returning i64
    (CssElementData__clinit)
    return (CssElementData__sget_instance)
# jsig CssElementData__init_0 i64 -> i64
fn CssElementData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CssElementData__initFields this)
    return 0:i64
# jsig CssElementData__new_0 -> i64
fn CssElementData__new_0 ()
    returning i64
    (CssElementData__clinit)
    local this : i64 = (jnew (deref jcid_CssElementData) (deref jsize_CssElementData))
    (CssElementData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

