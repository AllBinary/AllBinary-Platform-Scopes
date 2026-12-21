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
# jclass SourceCollisionHelper extends CollisionHelper
global SourceCollisionHelper__sinit = 0:i64
# jsig SourceCollisionHelper__clinit -> i64
fn SourceCollisionHelper__clinit ()
    returning i64
    if ((deref SourceCollisionHelper__sinit) != 0:i64)
        return 0:i64
    SourceCollisionHelper__sinit = 1:i64
    (CollisionHelper__clinit)
    return 0:i64
# jsig SourceCollisionHelper__initFields i64 -> i64
fn SourceCollisionHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SourceCollisionHelper__init_1 i64 i64 -> i64
fn SourceCollisionHelper__init_1 (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (CollisionHelper__init_1 this (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SourceCollisionHelper__initFields this)
    return 0:i64
# jsig SourceCollisionHelper__new_1 i64 -> i64
fn SourceCollisionHelper__new_1 (p_layerInterface)
    returning i64
    let p_layerInterface = (jI p_layerInterface)
    (SourceCollisionHelper__clinit)
    local this : i64 = (jnew (deref jcid_SourceCollisionHelper) (deref jsize_SourceCollisionHelper))
    (SourceCollisionHelper__init_1 (deref this) p_layerInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SourceCollisionHelper__m_isCollidable_1__pO__xCollidableCompositeLayer i64 i64 -> i64
fn SourceCollisionHelper__m_isCollidable_1__pO__xCollidableCompositeLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jb ((SourceCollisionHelper__uget_sourceLayerInterface this) != (deref l_layerInterface))))
        return 1:i64
    return 0:i64

