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
# jpackage org.allbinary.logic.visual.dhtml.style.color
# jclass ColorData extends Object
# jfield ColorData NAME
global ColorData__sinit = 0:i64
global ColorData__sv_instance = 0:i64
# jsig ColorData__sget_instance -> i64
fn ColorData__sget_instance ()
    returning i64
    (ColorData__clinit)
    return (deref ColorData__sv_instance)
# jsig ColorData__sset_instance i64 -> i64
fn ColorData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorData__clinit)
    ColorData__sv_instance = v
    return v
# jsig ColorData__clinit -> i64
fn ColorData__clinit ()
    returning i64
    if ((deref ColorData__sinit) != 0:i64)
        return 0:i64
    ColorData__sinit = 1:i64
    (Object__clinit)
    ColorData__sv_instance = (ColorData__new_0)
    return 0:i64
# jsig ColorData__initFields i64 -> i64
fn ColorData__initFields (this)
    returning i64
    let this = (jI this)
    (ColorData__uset_NAME this (jr_str "COLOR_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorData__s_getInstance_0 -> i64
fn ColorData__s_getInstance_0 ()
    returning i64
    (ColorData__clinit)
    return (ColorData__sget_instance)
# jsig ColorData__init_0 i64 -> i64
fn ColorData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorData__initFields this)
    return 0:i64
# jsig ColorData__new_0 -> i64
fn ColorData__new_0 ()
    returning i64
    (ColorData__clinit)
    local this : i64 = (jnew (deref jcid_ColorData) (deref jsize_ColorData))
    (ColorData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

