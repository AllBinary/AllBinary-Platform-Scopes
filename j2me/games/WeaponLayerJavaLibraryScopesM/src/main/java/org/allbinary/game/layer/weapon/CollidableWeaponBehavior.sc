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
# jpackage org.allbinary.game.layer.weapon
# jclass CollidableWeaponBehavior extends CollidableDestroyableDamageableBehavior
# jfield CollidableWeaponBehavior collided collisionHelper
global CollidableWeaponBehavior__sinit = 0:i64
global CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR = 0:i64
# jsig CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR -> i64
fn CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR ()
    returning i64
    (CollidableWeaponBehavior__clinit)
    return (deref CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR)
# jsig CollidableWeaponBehavior__sset_NULL_COLLIDABLE_WEAPON_BEHAVIOR i64 -> i64
fn CollidableWeaponBehavior__sset_NULL_COLLIDABLE_WEAPON_BEHAVIOR (v)
    returning i64
    let v = (jI v)
    (CollidableWeaponBehavior__clinit)
    CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR = v
    return v
# jsig CollidableWeaponBehavior__clinit -> i64
fn CollidableWeaponBehavior__clinit ()
    returning i64
    if ((deref CollidableWeaponBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableWeaponBehavior__sinit = 1:i64
    (CollidableDestroyableDamageableBehavior__clinit)
    CollidableWeaponBehavior__sv_NULL_COLLIDABLE_WEAPON_BEHAVIOR = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig CollidableWeaponBehavior__initFields i64 -> i64
fn CollidableWeaponBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableWeaponBehavior__s_getNullInstance_0 -> i64
fn CollidableWeaponBehavior__s_getNullInstance_0 ()
    returning i64
    (CollidableWeaponBehavior__clinit)
    if (jt (jb ((CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (CollidableWeaponBehavior__sset_NULL_COLLIDABLE_WEAPON_BEHAVIOR (CollidableWeaponBehavior__new_1 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (CollidableWeaponBehavior__sget_NULL_COLLIDABLE_WEAPON_BEHAVIOR)
# jsig CollidableWeaponBehavior__init_1 i64 i64 -> i64
fn CollidableWeaponBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableDestroyableDamageableBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableWeaponBehavior__initFields this)
    (jm_setCollided_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCollidable_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableWeaponBehavior__uset_collisionHelper this (CollidableHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableWeaponBehavior__new_1 i64 -> i64
fn CollidableWeaponBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableWeaponBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableWeaponBehavior) (deref jsize_CollidableWeaponBehavior))
    (CollidableWeaponBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableWeaponBehavior__m_init_1__pO__xAllBinaryLayer i64 i64 -> i64
fn CollidableWeaponBehavior__m_init_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (jm_setCollided_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOwnerLayerInterface_1__hO__xAllBinaryLayer (CollidableWeaponBehavior__uget_collisionHelper this) (deref l_sourceLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableWeaponBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableWeaponBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collisionLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collisionLayer = (jI p_collisionLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collisionLayer : i64 = p_collisionLayer
    if (jt (jm_isCollidable_1__hO__xCollidableCompositeLayer (CollidableWeaponBehavior__uget_collisionHelper this) (deref l_collisionLayer)))
        if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_ownerLayer)) 0:i64) != (jr_aget (jm_getGroupInterface_0 (deref l_collisionLayer)) 0:i64))))
            return (CollidableDestroyableDamageableBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collisionLayer))
        _;
    return 0:i64
# jsig CollidableWeaponBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableWeaponBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collisionLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collisionLayer = (jI p_collisionLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collisionLayer : i64 = p_collisionLayer
    (CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collisionLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableWeaponBehavior__uset_collided this 1:i64)
    return 0:i64
# jsig CollidableWeaponBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableWeaponBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    if (jt (jm_isCollidable_1__hO__xCollidableCompositeLayer (CollidableWeaponBehavior__uget_collisionHelper this) (deref l_collidableInterfaceCompositeInterface)))
        local l_layerInterface : i64 = (deref l_collidableInterfaceCompositeInterface)
        if (jt (jb ((jr_aget (jm_getGroupInterface_0 (deref l_ownerLayer)) 0:i64) != (jr_aget (jm_getGroupInterface_0 (deref l_layerInterface)) 0:i64))))
            if (jt (jm_isCollision_2__hOO__xCollidableCompositeLayer_AllBinaryLayer (CollidableWeaponBehavior__uget_layerCollisionUtil this) (deref l_ownerLayer) (deref l_layerInterface)))
                return 1:i64
            _;
        _;
    return 0:i64
# jsig CollidableWeaponBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableWeaponBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_ownerDamageableInterface : i64 = (deref l_ownerLayer)
    local l_damageableInterface : i64 = (deref l_collidableInterfaceCompositeInterface)
    (jm_process_2__hOO__xDamageableInterface_DamageableInterface (CollidableWeaponBehavior__uget_damageUtil this) (deref l_ownerDamageableInterface) (deref l_damageableInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableWeaponBehavior__uset_collided this 1:i64)
    return 0:i64
# jsig CollidableWeaponBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer i64 i64 -> i64
fn CollidableWeaponBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return (jgetf_COLLISION (CollisionTypeFactory__s_getInstance_0))
# jsig CollidableWeaponBehavior__m_isCollided_0 i64 -> i64
fn CollidableWeaponBehavior__m_isCollided_0 (this)
    returning i64
    let this = (jI this)
    return (CollidableWeaponBehavior__uget_collided this)
# jsig CollidableWeaponBehavior__m_setCollided_1__pZ i64 i64 -> i64
fn CollidableWeaponBehavior__m_setCollided_1__pZ (this p_collided)
    returning i64
    let this = (jI this)
    let p_collided = (jI p_collided)
    local l_collided : i64 = p_collided
    (CollidableWeaponBehavior__uset_collided this (deref l_collided))
    return 0:i64

