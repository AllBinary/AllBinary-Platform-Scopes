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
# jpackage org.allbinary.game.ag.layer.pickup.life
# jclass LifeResources extends Object
# jfield LifeResources RESOURCE
global LifeResources__sinit = 0:i64
global LifeResources__sv_SINGLETON = 0:i64
# jsig LifeResources__sget_SINGLETON -> i64
fn LifeResources__sget_SINGLETON ()
    returning i64
    (LifeResources__clinit)
    return (deref LifeResources__sv_SINGLETON)
# jsig LifeResources__sset_SINGLETON i64 -> i64
fn LifeResources__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (LifeResources__clinit)
    LifeResources__sv_SINGLETON = v
    return v
# jsig LifeResources__clinit -> i64
fn LifeResources__clinit ()
    returning i64
    if ((deref LifeResources__sinit) != 0:i64)
        return 0:i64
    LifeResources__sinit = 1:i64
    (Object__clinit)
    LifeResources__sv_SINGLETON = (LifeResources__new_0)
    return 0:i64
# jsig LifeResources__initFields i64 -> i64
fn LifeResources__initFields (this)
    returning i64
    let this = (jI this)
    (LifeResources__uset_RESOURCE this (jr_str "life_drop_20_by_20.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LifeResources__init_0 i64 -> i64
fn LifeResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LifeResources__initFields this)
    return 0:i64
# jsig LifeResources__new_0 -> i64
fn LifeResources__new_0 ()
    returning i64
    (LifeResources__clinit)
    local this : i64 = (jnew (deref jcid_LifeResources) (deref jsize_LifeResources))
    (LifeResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LifeResources__s_getInstance_0 -> i64
fn LifeResources__s_getInstance_0 ()
    returning i64
    (LifeResources__clinit)
    return (LifeResources__sget_SINGLETON)

