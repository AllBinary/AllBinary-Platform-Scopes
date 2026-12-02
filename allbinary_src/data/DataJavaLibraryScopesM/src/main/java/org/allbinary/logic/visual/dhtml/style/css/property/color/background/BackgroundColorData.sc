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
# jpackage org.allbinary.logic.visual.dhtml.style.css.property.color.background
# jclass BackgroundColorData extends Object
# jfield BackgroundColorData VALUE
global BackgroundColorData__sinit = 0:i64
global BackgroundColorData__sv_instance = 0:i64
# jsig BackgroundColorData__sget_instance -> i64
fn BackgroundColorData__sget_instance ()
    returning i64
    (BackgroundColorData__clinit)
    return (deref BackgroundColorData__sv_instance)
# jsig BackgroundColorData__sset_instance i64 -> i64
fn BackgroundColorData__sset_instance (v)
    returning i64
    let v = (jI v)
    (BackgroundColorData__clinit)
    BackgroundColorData__sv_instance = v
    return v
# jsig BackgroundColorData__clinit -> i64
fn BackgroundColorData__clinit ()
    returning i64
    if ((deref BackgroundColorData__sinit) != 0:i64)
        return 0:i64
    BackgroundColorData__sinit = 1:i64
    (Object__clinit)
    BackgroundColorData__sv_instance = (BackgroundColorData__new_0)
    return 0:i64
# jsig BackgroundColorData__initFields i64 -> i64
fn BackgroundColorData__initFields (this)
    returning i64
    let this = (jI this)
    (BackgroundColorData__uset_VALUE this (jr_str "background-color"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BackgroundColorData__s_getInstance_0 -> i64
fn BackgroundColorData__s_getInstance_0 ()
    returning i64
    (BackgroundColorData__clinit)
    return (BackgroundColorData__sget_instance)
# jsig BackgroundColorData__init_0 i64 -> i64
fn BackgroundColorData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BackgroundColorData__initFields this)
    return 0:i64
# jsig BackgroundColorData__new_0 -> i64
fn BackgroundColorData__new_0 ()
    returning i64
    (BackgroundColorData__clinit)
    local this : i64 = (jnew (deref jcid_BackgroundColorData) (deref jsize_BackgroundColorData))
    (BackgroundColorData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

