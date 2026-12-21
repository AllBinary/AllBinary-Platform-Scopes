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
# jclass CollidableAlwaysPickupNeverCollideBehavior extends CollidableNeverCollideBehavior
global CollidableAlwaysPickupNeverCollideBehavior__sinit = 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehavior__clinit -> i64
fn CollidableAlwaysPickupNeverCollideBehavior__clinit ()
    returning i64
    if ((deref CollidableAlwaysPickupNeverCollideBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableAlwaysPickupNeverCollideBehavior__sinit = 1:i64
    (CollidableNeverCollideBehavior__clinit)
    return 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehavior__initFields i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehavior__init_0 i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (CollidableNeverCollideBehavior__init_1 this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableAlwaysPickupNeverCollideBehavior__initFields this)
    return 0:i64
# jsig CollidableAlwaysPickupNeverCollideBehavior__new_0 -> i64
fn CollidableAlwaysPickupNeverCollideBehavior__new_0 ()
    returning i64
    (CollidableAlwaysPickupNeverCollideBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableAlwaysPickupNeverCollideBehavior) (deref jsize_CollidableAlwaysPickupNeverCollideBehavior))
    (CollidableAlwaysPickupNeverCollideBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableAlwaysPickupNeverCollideBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer i64 i64 -> i64
fn CollidableAlwaysPickupNeverCollideBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return (jgetf_PICKUP (CollisionTypeFactory__s_getInstance_0))

