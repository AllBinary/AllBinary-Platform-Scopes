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
# jpackage org.allbinary.game.gd.resource
# jclass GDResources extends Object
# jfield GDResources resourceStringArray currentLayoutRequiredTotal
global GDResources__sinit = 0:i64
global GDResources__sv_instance = 0:i64
# jsig GDResources__sget_instance -> i64
fn GDResources__sget_instance ()
    returning i64
    (GDResources__clinit)
    return (deref GDResources__sv_instance)
# jsig GDResources__sset_instance i64 -> i64
fn GDResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (GDResources__clinit)
    GDResources__sv_instance = v
    return v
# jsig GDResources__clinit -> i64
fn GDResources__clinit ()
    returning i64
    if ((deref GDResources__sinit) != 0:i64)
        return 0:i64
    GDResources__sinit = 1:i64
    (Object__clinit)
    GDResources__sv_instance = (GDResources__new_0)
    return 0:i64
# jsig GDResources__initFields i64 -> i64
fn GDResources__initFields (this)
    returning i64
    let this = (jI this)
    (GDResources__uset_resourceStringArray this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GDResources__init_0 i64 -> i64
fn GDResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GDResources__initFields this)
# jsig GDResources__new_0 -> i64
fn GDResources__new_0 ()
    returning i64
    (GDResources__clinit)
    local this : i64 = (jnew (deref jcid_GDResources) (deref jsize_GDResources))
    (GDResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GDResources__s_getInstance_0 -> i64
fn GDResources__s_getInstance_0 ()
    returning i64
    (GDResources__clinit)
    return (GDResources__sget_instance)

