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
# jclass ColorsData extends Object
# jfield ColorsData NAME
global ColorsData__sinit = 0:i64
global ColorsData__sv_instance = 0:i64
# jsig ColorsData__sget_instance -> i64
fn ColorsData__sget_instance ()
    returning i64
    (ColorsData__clinit)
    return (deref ColorsData__sv_instance)
# jsig ColorsData__sset_instance i64 -> i64
fn ColorsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorsData__clinit)
    ColorsData__sv_instance = v
    return v
# jsig ColorsData__clinit -> i64
fn ColorsData__clinit ()
    returning i64
    if ((deref ColorsData__sinit) != 0:i64)
        return 0:i64
    ColorsData__sinit = 1:i64
    (Object__clinit)
    ColorsData__sv_instance = (ColorsData__new_0)
    return 0:i64
# jsig ColorsData__initFields i64 -> i64
fn ColorsData__initFields (this)
    returning i64
    let this = (jI this)
    (ColorsData__uset_NAME this (jr_str "COLORS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorsData__s_getInstance_0 -> i64
fn ColorsData__s_getInstance_0 ()
    returning i64
    (ColorsData__clinit)
    return (ColorsData__sget_instance)
# jsig ColorsData__init_0 i64 -> i64
fn ColorsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorsData__initFields this)
    return 0:i64
# jsig ColorsData__new_0 -> i64
fn ColorsData__new_0 ()
    returning i64
    (ColorsData__clinit)
    local this : i64 = (jnew (deref jcid_ColorsData) (deref jsize_ColorsData))
    (ColorsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

