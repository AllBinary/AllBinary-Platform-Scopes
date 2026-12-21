#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.waypoint
# jclass CollidableWaypointBehavior extends CollidableRTSBehavior
global CollidableWaypointBehavior__sinit = 0:i64
# jsig CollidableWaypointBehavior__clinit -> i64
fn CollidableWaypointBehavior__clinit ()
    returning i64
    if ((deref CollidableWaypointBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableWaypointBehavior__sinit = 1:i64
    (CollidableRTSBehavior__clinit)
    return 0:i64
# jsig CollidableWaypointBehavior__initFields i64 -> i64
fn CollidableWaypointBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableWaypointBehavior__init_1 i64 i64 -> i64
fn CollidableWaypointBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableRTSBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableWaypointBehavior__initFields this)
    return 0:i64
# jsig CollidableWaypointBehavior__new_1 i64 -> i64
fn CollidableWaypointBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableWaypointBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableWaypointBehavior) (deref jsize_CollidableWaypointBehavior))
    (CollidableWaypointBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableWaypointBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableWaypointBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collisionLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collisionLayer = (jI p_collisionLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collisionLayer : i64 = p_collisionLayer
    return 0:i64
# jsig CollidableWaypointBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableWaypointBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collisionLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collisionLayer = (jI p_collisionLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collisionLayer : i64 = p_collisionLayer
    return 0:i64
# jsig CollidableWaypointBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableWaypointBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterface = (jI p_collidableInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterface : i64 = p_collidableInterface
    return 0:i64
# jsig CollidableWaypointBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableWaypointBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterface = (jI p_collidableInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterface : i64 = p_collidableInterface
    return 0:i64

