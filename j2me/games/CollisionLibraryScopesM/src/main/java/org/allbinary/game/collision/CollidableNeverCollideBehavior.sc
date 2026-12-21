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
# jclass CollidableNeverCollideBehavior extends CollidableBaseBehavior
global CollidableNeverCollideBehavior__sinit = 0:i64
# jsig CollidableNeverCollideBehavior__clinit -> i64
fn CollidableNeverCollideBehavior__clinit ()
    returning i64
    if ((deref CollidableNeverCollideBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableNeverCollideBehavior__sinit = 1:i64
    (CollidableBaseBehavior__clinit)
    return 0:i64
# jsig CollidableNeverCollideBehavior__initFields i64 -> i64
fn CollidableNeverCollideBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableNeverCollideBehavior__init_1 i64 i64 -> i64
fn CollidableNeverCollideBehavior__init_1 (this p_isCollidable)
    returning i64
    let this = (jI this)
    let p_isCollidable = (jI p_isCollidable)
    local l_isCollidable : i64 = p_isCollidable
    (CollidableBaseBehavior__init_1 this (deref l_isCollidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableNeverCollideBehavior__initFields this)
    return 0:i64
# jsig CollidableNeverCollideBehavior__new_1 i64 -> i64
fn CollidableNeverCollideBehavior__new_1 (p_isCollidable)
    returning i64
    let p_isCollidable = (jI p_isCollidable)
    (CollidableNeverCollideBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableNeverCollideBehavior) (deref jsize_CollidableNeverCollideBehavior))
    (CollidableNeverCollideBehavior__init_1 (deref this) p_isCollidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableNeverCollideBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableNeverCollideBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_allbinaryCollidableLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_allbinaryCollidableLayer = (jI p_allbinaryCollidableLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_allbinaryCollidableLayer : i64 = p_allbinaryCollidableLayer
    return 0:i64
# jsig CollidableNeverCollideBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableNeverCollideBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_allbinaryCollidableLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_allbinaryCollidableLayer = (jI p_allbinaryCollidableLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_allbinaryCollidableLayer : i64 = p_allbinaryCollidableLayer
    return 0:i64
# jsig CollidableNeverCollideBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableNeverCollideBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    return 0:i64
# jsig CollidableNeverCollideBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableNeverCollideBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    return 0:i64

