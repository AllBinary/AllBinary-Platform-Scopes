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
# jpackage org.allbinary.game.layer.special
# jclass CollidableDestroyableDamageableBehavior extends CollidableBaseBehavior
# jfield CollidableDestroyableDamageableBehavior damageUtil
global CollidableDestroyableDamageableBehavior__sinit = 0:i64
# jsig CollidableDestroyableDamageableBehavior__clinit -> i64
fn CollidableDestroyableDamageableBehavior__clinit ()
    returning i64
    if ((deref CollidableDestroyableDamageableBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableDestroyableDamageableBehavior__sinit = 1:i64
    (CollidableBaseBehavior__clinit)
    return 0:i64
# jsig CollidableDestroyableDamageableBehavior__initFields i64 -> i64
fn CollidableDestroyableDamageableBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableDestroyableDamageableBehavior__uset_damageUtil this (DamageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableBehavior__init_1 i64 i64 -> i64
fn CollidableDestroyableDamageableBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableBaseBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableDestroyableDamageableBehavior__initFields this)
    return 0:i64
# jsig CollidableDestroyableDamageableBehavior__new_1 i64 -> i64
fn CollidableDestroyableDamageableBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableDestroyableDamageableBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableDestroyableDamageableBehavior) (deref jsize_CollidableDestroyableDamageableBehavior))
    (CollidableDestroyableDamageableBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableDestroyableDamageableBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableDestroyableDamageableBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collisionLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collisionLayer = (jI p_collisionLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collisionLayer : i64 = p_collisionLayer
    if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_ownerLayer)) 0:i64) != (jr_aget (jm_getGroupInterface_0 (deref l_collisionLayer)) 0:i64))))
        return (CollidableBaseBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collisionLayer))
    return 0:i64
# jsig CollidableDestroyableDamageableBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableDestroyableDamageableBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_ownerCollidableDestroyableDamageableLayer : i64 = (deref l_ownerLayer)
    local l_collidableDestroyableDamageableLayer : i64 = (deref l_collidableInterfaceCompositeInterface)
    (jm_damage_2__hII (deref l_ownerCollidableDestroyableDamageableLayer) (jm_getDamage_1__hI (deref l_collidableDestroyableDamageableLayer) 0:i64) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableDestroyableDamageableBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    (ForcedLogUtil__s_log_2__hSO (jr_str "No Longer Used") this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableDestroyableDamageableBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableDestroyableDamageableBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    (ForcedLogUtil__s_log_2__hSO (jr_str "No Longer Used") this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

