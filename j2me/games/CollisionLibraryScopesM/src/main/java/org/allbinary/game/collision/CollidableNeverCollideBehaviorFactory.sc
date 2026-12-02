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
# jclass CollidableNeverCollideBehaviorFactory extends CollidableBaseBehaviorFactory
# jfield CollidableNeverCollideBehaviorFactory instance
global CollidableNeverCollideBehaviorFactory__sinit = 0:i64
global CollidableNeverCollideBehaviorFactory__sv_instanceC = 0:i64
# jsig CollidableNeverCollideBehaviorFactory__sget_instanceC -> i64
fn CollidableNeverCollideBehaviorFactory__sget_instanceC ()
    returning i64
    (CollidableNeverCollideBehaviorFactory__clinit)
    return (deref CollidableNeverCollideBehaviorFactory__sv_instanceC)
# jsig CollidableNeverCollideBehaviorFactory__sset_instanceC i64 -> i64
fn CollidableNeverCollideBehaviorFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (CollidableNeverCollideBehaviorFactory__clinit)
    CollidableNeverCollideBehaviorFactory__sv_instanceC = v
    return v
# jsig CollidableNeverCollideBehaviorFactory__clinit -> i64
fn CollidableNeverCollideBehaviorFactory__clinit ()
    returning i64
    if ((deref CollidableNeverCollideBehaviorFactory__sinit) != 0:i64)
        return 0:i64
    CollidableNeverCollideBehaviorFactory__sinit = 1:i64
    (CollidableBaseBehaviorFactory__clinit)
    CollidableNeverCollideBehaviorFactory__sv_instanceC = (CollidableNeverCollideBehaviorFactory__new_0)
    return 0:i64
# jsig CollidableNeverCollideBehaviorFactory__initFields i64 -> i64
fn CollidableNeverCollideBehaviorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableNeverCollideBehaviorFactory__uset_instance this (CollidableNeverCollideBehavior__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableNeverCollideBehaviorFactory__init_0 i64 -> i64
fn CollidableNeverCollideBehaviorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (CollidableBaseBehaviorFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CollidableNeverCollideBehaviorFactory__initFields this)
# jsig CollidableNeverCollideBehaviorFactory__new_0 -> i64
fn CollidableNeverCollideBehaviorFactory__new_0 ()
    returning i64
    (CollidableNeverCollideBehaviorFactory__clinit)
    local this : i64 = (jnew (deref jcid_CollidableNeverCollideBehaviorFactory) (deref jsize_CollidableNeverCollideBehaviorFactory))
    (CollidableNeverCollideBehaviorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableNeverCollideBehaviorFactory__s_getInstance_0 -> i64
fn CollidableNeverCollideBehaviorFactory__s_getInstance_0 ()
    returning i64
    (CollidableNeverCollideBehaviorFactory__clinit)
    return (CollidableNeverCollideBehaviorFactory__sget_instanceC)
# jsig CollidableNeverCollideBehaviorFactory__m_createBehavior_0 i64 -> i64
fn CollidableNeverCollideBehaviorFactory__m_createBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableNeverCollideBehaviorFactory__uget_instance this)

