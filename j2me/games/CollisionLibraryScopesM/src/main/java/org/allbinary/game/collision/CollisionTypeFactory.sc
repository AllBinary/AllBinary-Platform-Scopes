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
# jpackage org.allbinary.game.collision
# jclass CollisionTypeFactory extends Object
# jfield CollisionTypeFactory NONE DAMAGE PICKUP COLLISION
global CollisionTypeFactory__sinit = 0:i64
global CollisionTypeFactory__sv_SINGLETON = 0:i64
# jsig CollisionTypeFactory__sget_SINGLETON -> i64
fn CollisionTypeFactory__sget_SINGLETON ()
    returning i64
    (CollisionTypeFactory__clinit)
    return (deref CollisionTypeFactory__sv_SINGLETON)
# jsig CollisionTypeFactory__sset_SINGLETON i64 -> i64
fn CollisionTypeFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (CollisionTypeFactory__clinit)
    CollisionTypeFactory__sv_SINGLETON = v
    return v
# jsig CollisionTypeFactory__clinit -> i64
fn CollisionTypeFactory__clinit ()
    returning i64
    if ((deref CollisionTypeFactory__sinit) != 0:i64)
        return 0:i64
    CollisionTypeFactory__sinit = 1:i64
    (Object__clinit)
    CollisionTypeFactory__sv_SINGLETON = (CollisionTypeFactory__new_0)
    return 0:i64
# jsig CollisionTypeFactory__initFields i64 -> i64
fn CollisionTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CollisionTypeFactory__uset_NONE this (CollisionType__new_1 (jr_str "None")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollisionTypeFactory__uset_DAMAGE this (CollisionType__new_1 (jr_str "Damage")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollisionTypeFactory__uset_PICKUP this (CollisionType__new_1 (jr_str "Pickup")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollisionTypeFactory__uset_COLLISION this (CollisionType__new_1 (jr_str "Collision")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollisionTypeFactory__init_0 i64 -> i64
fn CollisionTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollisionTypeFactory__initFields this)
# jsig CollisionTypeFactory__new_0 -> i64
fn CollisionTypeFactory__new_0 ()
    returning i64
    (CollisionTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_CollisionTypeFactory) (deref jsize_CollisionTypeFactory))
    (CollisionTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollisionTypeFactory__s_getInstance_0 -> i64
fn CollisionTypeFactory__s_getInstance_0 ()
    returning i64
    (CollisionTypeFactory__clinit)
    return (CollisionTypeFactory__sget_SINGLETON)

