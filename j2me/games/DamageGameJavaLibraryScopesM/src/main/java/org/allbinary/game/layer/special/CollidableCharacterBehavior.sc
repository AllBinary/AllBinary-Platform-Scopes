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
# jclass CollidableCharacterBehavior extends CollidableDestroyableDamageableBehavior
global CollidableCharacterBehavior__sinit = 0:i64
# jsig CollidableCharacterBehavior__clinit -> i64
fn CollidableCharacterBehavior__clinit ()
    returning i64
    if ((deref CollidableCharacterBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableCharacterBehavior__sinit = 1:i64
    (CollidableDestroyableDamageableBehavior__clinit)
    return 0:i64
# jsig CollidableCharacterBehavior__initFields i64 -> i64
fn CollidableCharacterBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableCharacterBehavior__init_1 i64 i64 -> i64
fn CollidableCharacterBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableDestroyableDamageableBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableCharacterBehavior__initFields this)
    return 0:i64
# jsig CollidableCharacterBehavior__new_1 i64 -> i64
fn CollidableCharacterBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableCharacterBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableCharacterBehavior) (deref jsize_CollidableCharacterBehavior))
    (CollidableCharacterBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableCharacterBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableCharacterBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    local l_collisionTypeFactory : i64 = (CollisionTypeFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_collisionType : i64 = (jm_getCollisionTypeWith_1__hO__xCollidableCompositeLayer (jm_getCollidableInferface_0 (deref l_collidableInterfaceCompositeInterface)) (deref l_ownerLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_collisionType) == (jgetf_PICKUP (deref l_collisionTypeFactory)))))
        local l_collidableDestroyableDamageableLayer : i64 = (deref l_ownerLayer)
        (jm_doPickupLayer_1__hO__xPickedUpLayerInterface (jm_getPickupBehavior_0 (deref l_collidableDestroyableDamageableLayer)) (deref l_collidableInterfaceCompositeInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CollidableCharacterBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableCharacterBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (CollidableCharacterBehavior__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

