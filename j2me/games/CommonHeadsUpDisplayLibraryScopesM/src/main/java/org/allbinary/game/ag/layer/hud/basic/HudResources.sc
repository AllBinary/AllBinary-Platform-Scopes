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
# jpackage org.allbinary.game.ag.layer.hud.basic
# jclass HudResources extends Object
# jfield HudResources RESOURCE_LIFE RESOURCE_HEALTH
global HudResources__sinit = 0:i64
global HudResources__sv_instance = 0:i64
# jsig HudResources__sget_instance -> i64
fn HudResources__sget_instance ()
    returning i64
    (HudResources__clinit)
    return (deref HudResources__sv_instance)
# jsig HudResources__sset_instance i64 -> i64
fn HudResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (HudResources__clinit)
    HudResources__sv_instance = v
    return v
# jsig HudResources__clinit -> i64
fn HudResources__clinit ()
    returning i64
    if ((deref HudResources__sinit) != 0:i64)
        return 0:i64
    HudResources__sinit = 1:i64
    (Object__clinit)
    HudResources__sv_instance = (HudResources__new_0)
    return 0:i64
# jsig HudResources__initFields i64 -> i64
fn HudResources__initFields (this)
    returning i64
    let this = (jI this)
    (HudResources__uset_RESOURCE_LIFE this (jr_str "/hud_life_10_by_10.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudResources__uset_RESOURCE_HEALTH this (jr_str "/hud_health_10_by_10.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HudResources__s_getInstance_0 -> i64
fn HudResources__s_getInstance_0 ()
    returning i64
    (HudResources__clinit)
    return (HudResources__sget_instance)
# jsig HudResources__init_0 i64 -> i64
fn HudResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HudResources__initFields this)
    return 0:i64
# jsig HudResources__new_0 -> i64
fn HudResources__new_0 ()
    returning i64
    (HudResources__clinit)
    local this : i64 = (jnew (deref jcid_HudResources) (deref jsize_HudResources))
    (HudResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

