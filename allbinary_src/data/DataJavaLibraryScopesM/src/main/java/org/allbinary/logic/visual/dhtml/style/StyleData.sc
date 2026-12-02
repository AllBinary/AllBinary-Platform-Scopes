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
# jclass StyleData extends Object
# jfield StyleData NAME NAMEMAXLEN
global StyleData__sinit = 0:i64
global StyleData__sv_instance = 0:i64
# jsig StyleData__sget_instance -> i64
fn StyleData__sget_instance ()
    returning i64
    (StyleData__clinit)
    return (deref StyleData__sv_instance)
# jsig StyleData__sset_instance i64 -> i64
fn StyleData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StyleData__clinit)
    StyleData__sv_instance = v
    return v
# jsig StyleData__clinit -> i64
fn StyleData__clinit ()
    returning i64
    if ((deref StyleData__sinit) != 0:i64)
        return 0:i64
    StyleData__sinit = 1:i64
    (Object__clinit)
    StyleData__sv_instance = (StyleData__new_0)
    return 0:i64
# jsig StyleData__initFields i64 -> i64
fn StyleData__initFields (this)
    returning i64
    let this = (jI this)
    (StyleData__uset_NAME this (jr_str "STYLE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StyleData__uset_NAMEMAXLEN this 255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StyleData__s_getInstance_0 -> i64
fn StyleData__s_getInstance_0 ()
    returning i64
    (StyleData__clinit)
    return (StyleData__sget_instance)
# jsig StyleData__init_0 i64 -> i64
fn StyleData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StyleData__initFields this)
    return 0:i64
# jsig StyleData__new_0 -> i64
fn StyleData__new_0 ()
    returning i64
    (StyleData__clinit)
    local this : i64 = (jnew (deref jcid_StyleData) (deref jsize_StyleData))
    (StyleData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

