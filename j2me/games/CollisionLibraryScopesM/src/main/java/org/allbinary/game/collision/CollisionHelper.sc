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
# jclass CollisionHelper extends Object
# jfield CollisionHelper sourceLayerInterface
global CollisionHelper__sinit = 0:i64
# jsig CollisionHelper__clinit -> i64
fn CollisionHelper__clinit ()
    returning i64
    if ((deref CollisionHelper__sinit) != 0:i64)
        return 0:i64
    CollisionHelper__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CollisionHelper__initFields i64 -> i64
fn CollisionHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CollisionHelper__init_1 i64 i64 -> i64
fn CollisionHelper__init_1 (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CollisionHelper__initFields this)
    (CollisionHelper__uset_sourceLayerInterface this (deref l_sourceLayerInterface))
    return 0:i64
# jsig CollisionHelper__new_1 i64 -> i64
fn CollisionHelper__new_1 (p_sourceLayerInterface)
    returning i64
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    (CollisionHelper__clinit)
    local this : i64 = (jnew (deref jcid_CollisionHelper) (deref jsize_CollisionHelper))
    (CollisionHelper__init_1 (deref this) p_sourceLayerInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CollisionHelper__m_isCollidable_1__pO__xCollidableCompositeLayer i64 i64 -> i64
fn CollisionHelper__m_isCollidable_1__pO__xCollidableCompositeLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return 1:i64
# jsig CollisionHelper__m_getOwnerLayerInterface_0 i64 -> i64
fn CollisionHelper__m_getOwnerLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (CollisionHelper__uget_sourceLayerInterface this)
# jsig CollisionHelper__m_setOwnerLayerInterface_1__pO__xAllBinaryLayer i64 i64 -> i64
fn CollisionHelper__m_setOwnerLayerInterface_1__pO__xAllBinaryLayer (this p_sourceLayerInterface)
    returning i64
    let this = (jI this)
    let p_sourceLayerInterface = (jI p_sourceLayerInterface)
    local l_sourceLayerInterface : i64 = p_sourceLayerInterface
    (CollisionHelper__uset_sourceLayerInterface this (deref l_sourceLayerInterface))
    return 0:i64

