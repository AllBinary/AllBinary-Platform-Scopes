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
# jpackage org.allbinary.logic.visual.dhtml.style
# jclass StylesData extends Object
# jfield StylesData NAME
global StylesData__sinit = 0:i64
global StylesData__sv_instance = 0:i64
# jsig StylesData__sget_instance -> i64
fn StylesData__sget_instance ()
    returning i64
    (StylesData__clinit)
    return (deref StylesData__sv_instance)
# jsig StylesData__sset_instance i64 -> i64
fn StylesData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StylesData__clinit)
    StylesData__sv_instance = v
    return v
# jsig StylesData__clinit -> i64
fn StylesData__clinit ()
    returning i64
    if ((deref StylesData__sinit) != 0:i64)
        return 0:i64
    StylesData__sinit = 1:i64
    (Object__clinit)
    StylesData__sv_instance = (StylesData__new_0)
    return 0:i64
# jsig StylesData__initFields i64 -> i64
fn StylesData__initFields (this)
    returning i64
    let this = (jI this)
    (StylesData__uset_NAME this (jr_str "STYLES_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StylesData__s_getInstance_0 -> i64
fn StylesData__s_getInstance_0 ()
    returning i64
    (StylesData__clinit)
    return (StylesData__sget_instance)
# jsig StylesData__init_0 i64 -> i64
fn StylesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StylesData__initFields this)
    return 0:i64
# jsig StylesData__new_0 -> i64
fn StylesData__new_0 ()
    returning i64
    (StylesData__clinit)
    local this : i64 = (jnew (deref jcid_StylesData) (deref jsize_StylesData))
    (StylesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

