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
# jpackage org.allbinary.game.combat.damage
# jclass ExplosionResources extends Object
# jfield ExplosionResources EXPLOSION_90_RESOURCE EXPLOSION_60_RESOURCE HALF_EXPLOSION_RESOURCE THIRD_EXPLOSION_RESOURCE
global ExplosionResources__sinit = 0:i64
global ExplosionResources__sv_instance = 0:i64
# jsig ExplosionResources__sget_instance -> i64
fn ExplosionResources__sget_instance ()
    returning i64
    (ExplosionResources__clinit)
    return (deref ExplosionResources__sv_instance)
# jsig ExplosionResources__sset_instance i64 -> i64
fn ExplosionResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (ExplosionResources__clinit)
    ExplosionResources__sv_instance = v
    return v
# jsig ExplosionResources__clinit -> i64
fn ExplosionResources__clinit ()
    returning i64
    if ((deref ExplosionResources__sinit) != 0:i64)
        return 0:i64
    ExplosionResources__sinit = 1:i64
    (Object__clinit)
    ExplosionResources__sv_instance = (ExplosionResources__new_0)
    return 0:i64
# jsig ExplosionResources__initFields i64 -> i64
fn ExplosionResources__initFields (this)
    returning i64
    let this = (jI this)
    (ExplosionResources__uset_EXPLOSION_90_RESOURCE this (jr_str "/explosion_sprite_90_by_90.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExplosionResources__uset_EXPLOSION_60_RESOURCE this (jr_str "/explosion_sprite_60_by_60.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExplosionResources__uset_HALF_EXPLOSION_RESOURCE this (jr_str "/explosion_sprite_30_by_30.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExplosionResources__uset_THIRD_EXPLOSION_RESOURCE this (jr_str "/explosion_sprite_15_by_15.png"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ExplosionResources__s_getInstance_0 -> i64
fn ExplosionResources__s_getInstance_0 ()
    returning i64
    (ExplosionResources__clinit)
    return (ExplosionResources__sget_instance)
# jsig ExplosionResources__init_0 i64 -> i64
fn ExplosionResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExplosionResources__initFields this)
    return 0:i64
# jsig ExplosionResources__new_0 -> i64
fn ExplosionResources__new_0 ()
    returning i64
    (ExplosionResources__clinit)
    local this : i64 = (jnew (deref jcid_ExplosionResources) (deref jsize_ExplosionResources))
    (ExplosionResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

