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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LockedResources extends Object
# jfield LockedResources LOCKED_DEMO_GAME_FEATURE_RESOURCE
global LockedResources__sinit = 0:i64
global LockedResources__sv_instance = 0:i64
# jsig LockedResources__sget_instance -> i64
fn LockedResources__sget_instance ()
    returning i64
    (LockedResources__clinit)
    return (deref LockedResources__sv_instance)
# jsig LockedResources__sset_instance i64 -> i64
fn LockedResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (LockedResources__clinit)
    LockedResources__sv_instance = v
    return v
# jsig LockedResources__clinit -> i64
fn LockedResources__clinit ()
    returning i64
    if ((deref LockedResources__sinit) != 0:i64)
        return 0:i64
    LockedResources__sinit = 1:i64
    (Object__clinit)
    LockedResources__sv_instance = (LockedResources__new_0)
    return 0:i64
# jsig LockedResources__initFields i64 -> i64
fn LockedResources__initFields (this)
    returning i64
    let this = (jI this)
    (LockedResources__uset_LOCKED_DEMO_GAME_FEATURE_RESOURCE this (jr_str "/locked_demo_game_feature_64_by_64.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LockedResources__init_0 i64 -> i64
fn LockedResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LockedResources__initFields this)
# jsig LockedResources__new_0 -> i64
fn LockedResources__new_0 ()
    returning i64
    (LockedResources__clinit)
    local this : i64 = (jnew (deref jcid_LockedResources) (deref jsize_LockedResources))
    (LockedResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LockedResources__s_getInstance_0 -> i64
fn LockedResources__s_getInstance_0 ()
    returning i64
    (LockedResources__clinit)
    return (LockedResources__sget_instance)

