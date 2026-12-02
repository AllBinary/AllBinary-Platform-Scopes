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
# jclass CollidableAlwaysPickupNeverCollideBehaviorFactory extends CollidableBaseBehaviorFactory
# jfield CollidableAlwaysPickupNeverCollideBehaviorFactory instance
global CollidableAlwaysPickupNeverCollideBehaviorFactory__sinit = 0:i64
global CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC = 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__sget_instanceC -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__sget_instanceC ()
    returning i64
    (CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit)
    return (deref CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC)
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__sset_instanceC i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit)
    CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC = v
    return v
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit ()
    returning i64
    if ((deref CollidableAlwaysPickupNeverCollideBehaviorFactory__sinit) != 0:i64)
        return 0:i64
    CollidableAlwaysPickupNeverCollideBehaviorFactory__sinit = 1:i64
    (CollidableBaseBehaviorFactory__clinit)
    CollidableAlwaysPickupNeverCollideBehaviorFactory__sv_instanceC = (CollidableAlwaysPickupNeverCollideBehaviorFactory__new_0)
    return 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__initFields i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableAlwaysPickupNeverCollideBehaviorFactory__uset_instance this (CollidableAlwaysPickupNeverCollideBehavior__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__init_0 i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (CollidableBaseBehaviorFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollidableAlwaysPickupNeverCollideBehaviorFactory__initFields this)
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__new_0 -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__new_0 ()
    returning i64
    (CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit)
    local this : i64 = (jnew (deref jcid_CollidableAlwaysPickupNeverCollideBehaviorFactory) (deref jsize_CollidableAlwaysPickupNeverCollideBehaviorFactory))
    (CollidableAlwaysPickupNeverCollideBehaviorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__s_getInstance_0 -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__s_getInstance_0 ()
    returning i64
    (CollidableAlwaysPickupNeverCollideBehaviorFactory__clinit)
    return (CollidableAlwaysPickupNeverCollideBehaviorFactory__sget_instanceC)
# jsig CollidableAlwaysPickupNeverCollideBehaviorFactory__m_createBehavior_0 i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehaviorFactory__m_createBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableAlwaysPickupNeverCollideBehaviorFactory__uget_instance this)

