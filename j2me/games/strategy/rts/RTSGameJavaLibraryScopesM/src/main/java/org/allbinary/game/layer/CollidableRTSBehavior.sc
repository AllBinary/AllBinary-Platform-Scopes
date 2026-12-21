#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass CollidableRTSBehavior extends CollidableDestroyableDamageableBehavior
global CollidableRTSBehavior__sinit = 0:i64
# jsig CollidableRTSBehavior__clinit -> i64
fn CollidableRTSBehavior__clinit ()
    returning i64
    if ((deref CollidableRTSBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableRTSBehavior__sinit = 1:i64
    (CollidableDestroyableDamageableBehavior__clinit)
    return 0:i64
# jsig CollidableRTSBehavior__initFields i64 -> i64
fn CollidableRTSBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableRTSBehavior__init_1 i64 i64 -> i64
fn CollidableRTSBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableDestroyableDamageableBehavior__init_1 this (deref l_collidable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableRTSBehavior__initFields this)
    return 0:i64
# jsig CollidableRTSBehavior__new_1 i64 -> i64
fn CollidableRTSBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableRTSBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableRTSBehavior) (deref jsize_CollidableRTSBehavior))
    (CollidableRTSBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableRTSBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableRTSBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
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
        _;
    else
        if (jt (jb ((deref l_collisionType) == (jgetf_COLLISION (deref l_collisionTypeFactory)))))
            return (CollidableDestroyableDamageableBehavior__m_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
        else
            if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getX2_0 (deref l_collidableInterfaceCompositeInterface)) <= (jm_getXP_0 (deref l_ownerLayer))))) or (jt (jb ((jm_getY2_0 (deref l_collidableInterfaceCompositeInterface)) <= (jm_getYP_0 (deref l_ownerLayer)))))))) or (jt (jb ((jm_getYP_0 (deref l_collidableInterfaceCompositeInterface)) >= (jm_getY2_0 (deref l_ownerLayer)))))))) or (jt (jb ((jm_getXP_0 (deref l_collidableInterfaceCompositeInterface)) >= (jm_getX2_0 (deref l_ownerLayer))))))))
                return 0:i64
            else
                return 1:i64
    return 0:i64
# jsig CollidableRTSBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableRTSBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterfaceCompositeInterface)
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
        _;
    else
        if (jt (jb ((deref l_collisionType) == (jgetf_COLLISION (deref l_collisionTypeFactory)))))
            (CollidableDestroyableDamageableBehavior__m_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_collideNone_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer this (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig CollidableRTSBehavior__m_collideNone_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableRTSBehavior__m_collideNone_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collidableInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterface = (jI p_collidableInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterface : i64 = p_collidableInterface
    return 0:i64

