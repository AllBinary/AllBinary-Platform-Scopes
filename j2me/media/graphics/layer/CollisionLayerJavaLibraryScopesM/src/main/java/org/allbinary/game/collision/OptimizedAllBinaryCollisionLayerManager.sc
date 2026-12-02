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
# jclass OptimizedAllBinaryCollisionLayerManager extends LayerManager
global OptimizedAllBinaryCollisionLayerManager__sinit = 0:i64
# jsig OptimizedAllBinaryCollisionLayerManager__clinit -> i64
fn OptimizedAllBinaryCollisionLayerManager__clinit ()
    returning i64
    if ((deref OptimizedAllBinaryCollisionLayerManager__sinit) != 0:i64)
        return 0:i64
    OptimizedAllBinaryCollisionLayerManager__sinit = 1:i64
    (LayerManager__clinit)
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerManager__initFields i64 -> i64
fn OptimizedAllBinaryCollisionLayerManager__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerManager__init_0 i64 -> i64
fn OptimizedAllBinaryCollisionLayerManager__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerManager__init_1 this (LayerManagerNoDebug__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OptimizedAllBinaryCollisionLayerManager__initFields this)
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerManager__new_0 -> i64
fn OptimizedAllBinaryCollisionLayerManager__new_0 ()
    returning i64
    (OptimizedAllBinaryCollisionLayerManager__clinit)
    local this : i64 = (jnew (deref jcid_OptimizedAllBinaryCollisionLayerManager) (deref jsize_OptimizedAllBinaryCollisionLayerManager))
    (OptimizedAllBinaryCollisionLayerManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

