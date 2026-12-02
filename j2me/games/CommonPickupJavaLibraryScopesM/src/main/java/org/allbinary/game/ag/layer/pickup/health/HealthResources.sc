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
# jpackage org.allbinary.game.ag.layer.pickup.health
# jclass HealthResources extends Object
# jfield HealthResources RESOURCE
global HealthResources__sinit = 0:i64
global HealthResources__sv_SINGLETON = 0:i64
# jsig HealthResources__sget_SINGLETON -> i64
fn HealthResources__sget_SINGLETON ()
    returning i64
    (HealthResources__clinit)
    return (deref HealthResources__sv_SINGLETON)
# jsig HealthResources__sset_SINGLETON i64 -> i64
fn HealthResources__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (HealthResources__clinit)
    HealthResources__sv_SINGLETON = v
    return v
# jsig HealthResources__clinit -> i64
fn HealthResources__clinit ()
    returning i64
    if ((deref HealthResources__sinit) != 0:i64)
        return 0:i64
    HealthResources__sinit = 1:i64
    (Object__clinit)
    HealthResources__sv_SINGLETON = (HealthResources__new_0)
    return 0:i64
# jsig HealthResources__initFields i64 -> i64
fn HealthResources__initFields (this)
    returning i64
    let this = (jI this)
    (HealthResources__uset_RESOURCE this (jr_str "health_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HealthResources__init_0 i64 -> i64
fn HealthResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthResources__initFields this)
    return 0:i64
# jsig HealthResources__new_0 -> i64
fn HealthResources__new_0 ()
    returning i64
    (HealthResources__clinit)
    local this : i64 = (jnew (deref jcid_HealthResources) (deref jsize_HealthResources))
    (HealthResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthResources__s_getInstance_0 -> i64
fn HealthResources__s_getInstance_0 ()
    returning i64
    (HealthResources__clinit)
    return (HealthResources__sget_SINGLETON)

