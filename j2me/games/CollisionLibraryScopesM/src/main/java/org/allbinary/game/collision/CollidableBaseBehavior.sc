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
# jclass CollidableBaseBehavior extends Object implements CollidableInterface
# jfield CollidableBaseBehavior logUtil commonStrings layerCollisionUtil collidable
global CollidableBaseBehavior__sinit = 0:i64
# jsig CollidableBaseBehavior__clinit -> i64
fn CollidableBaseBehavior__clinit ()
    returning i64
    if ((deref CollidableBaseBehavior__sinit) != 0:i64)
        return 0:i64
    CollidableBaseBehavior__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CollidableBaseBehavior__initFields i64 -> i64
fn CollidableBaseBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (CollidableBaseBehavior__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableBaseBehavior__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableBaseBehavior__uset_layerCollisionUtil this (LayerCollisionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableBaseBehavior__uset_collidable this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableBaseBehavior__init_1 i64 i64 -> i64
fn CollidableBaseBehavior__init_1 (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollidableBaseBehavior__initFields this)
    (CollidableBaseBehavior__uset_collidable this (deref l_collidable))
    return 0:i64
# jsig CollidableBaseBehavior__new_1 i64 -> i64
fn CollidableBaseBehavior__new_1 (p_collidable)
    returning i64
    let p_collidable = (jI p_collidable)
    (CollidableBaseBehavior__clinit)
    local this : i64 = (jnew (deref jcid_CollidableBaseBehavior) (deref jsize_CollidableBaseBehavior))
    (CollidableBaseBehavior__init_1 (deref this) p_collidable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollidableBaseBehavior__m_update_0 i64 -> i64
fn CollidableBaseBehavior__m_update_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollidableBaseBehavior__m_getName_0 i64 -> i64
fn CollidableBaseBehavior__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig CollidableBaseBehavior__m_setCollidable_1__pZ i64 i64 -> i64
fn CollidableBaseBehavior__m_setCollidable_1__pZ (this p_collidable)
    returning i64
    let this = (jI this)
    let p_collidable = (jI p_collidable)
    local l_collidable : i64 = p_collidable
    (CollidableBaseBehavior__uset_collidable this (deref l_collidable))
    return 0:i64
# jsig CollidableBaseBehavior__m_isCollidable_1__pO__xCollidableCompositeLayer i64 i64 -> i64
fn CollidableBaseBehavior__m_isCollidable_1__pO__xCollidableCompositeLayer (this p_ownerLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    return (CollidableBaseBehavior__uget_collidable this)
# jsig CollidableBaseBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableBaseBehavior__m_collide_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_allbinaryCollidableLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_allbinaryCollidableLayer = (jI p_allbinaryCollidableLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_allbinaryCollidableLayer : i64 = p_allbinaryCollidableLayer
    (jthrow (Exception__new_1 (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_NOT_IMPLEMENTED (CollidableBaseBehavior__uget_commonStrings this))) (jgetf_COLON_SEP (CommonLabels__s_getInstance_0))) (jr_classNameOf this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableBaseBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer i64 i64 i64 -> i64
fn CollidableBaseBehavior__m_isCollision_2__pOO__xCollidableCompositeLayer_CollidableCompositeLayer (this p_ownerLayer p_collisionLayer)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collisionLayer = (jI p_collisionLayer)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collisionLayer : i64 = p_collisionLayer
    return (jm_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer (CollidableBaseBehavior__uget_layerCollisionUtil this) (deref l_ownerLayer) (deref l_collisionLayer))
# jsig CollidableBaseBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableBaseBehavior__m_isCollisionInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    return (jm_isCollision_2__hOO__xCollidableCompositeLayer_AllBinaryLayer (CollidableBaseBehavior__uget_layerCollisionUtil this) (deref l_ownerLayer) (deref l_collidableInterfaceCompositeInterface))
# jsig CollidableBaseBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface i64 i64 i64 -> i64
fn CollidableBaseBehavior__m_collideInterface_2__pOO__xCollidableCompositeLayer_CollidableInterfaceCompositeInterface (this p_ownerLayer p_collidableInterfaceCompositeInterface)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_collidableInterfaceCompositeInterface = (jI p_collidableInterfaceCompositeInterface)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_collidableInterfaceCompositeInterface : i64 = p_collidableInterfaceCompositeInterface
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CollidableBaseBehavior__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CollidableBaseBehavior__m_paint_2__pOO__xCollidableCompositeLayer_Graphics i64 i64 i64 -> i64
fn CollidableBaseBehavior__m_paint_2__pOO__xCollidableCompositeLayer_Graphics (this p_ownerLayer p_graphics)
    returning i64
    let this = (jI this)
    let p_ownerLayer = (jI p_ownerLayer)
    let p_graphics = (jI p_graphics)
    local l_ownerLayer : i64 = p_ownerLayer
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig CollidableBaseBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer i64 i64 -> i64
fn CollidableBaseBehavior__m_getCollisionTypeWith_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return (jgetf_NONE (CollisionTypeFactory__s_getInstance_0))

