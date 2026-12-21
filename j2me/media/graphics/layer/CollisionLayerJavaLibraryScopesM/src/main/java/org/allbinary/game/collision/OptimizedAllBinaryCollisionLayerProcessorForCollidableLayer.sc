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
# jclass OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer extends LayerProcessor
global OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__sinit = 0:i64
# jsig OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__clinit -> i64
fn OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__clinit ()
    returning i64
    if ((deref OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__sinit) != 0:i64)
        return 0:i64
    OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__sinit = 1:i64
    (LayerProcessor__clinit)
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__initFields i64 -> i64
fn OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__init_0 i64 -> i64
fn OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerProcessor__init_1 this (OptimizedAllBinaryCollisionLayerManager__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__initFields this)
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__new_0 -> i64
fn OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__new_0 ()
    returning i64
    (OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__clinit)
    local this : i64 = (jnew (deref jcid_OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer) (deref jsize_OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer))
    (OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__m_processAt_3__pOOI__xAllBinaryLayerManager_AllBinaryLayer_int i64 i64 i64 i64 -> i64
fn OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__m_processAt_3__pOOI__xAllBinaryLayerManager_AllBinaryLayer_int (this p_allBinaryLayerManager p_layerInterface p_startIndex)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_startIndex = (jI p_startIndex)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_startIndex : i64 = p_startIndex
    local l_collidableInterfaceCompositeInterface : i64 = (deref l_layerInterface)
    local l_collidableBase : i64 = (jm_getCollidableInferface_0 (deref l_collidableInterfaceCompositeInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isCollidable_1__hO__xCollidableCompositeLayer (deref l_collidableBase) (deref l_collidableInterfaceCompositeInterface)))
        local l_layerManager : i64 = (jm_getLayerManager_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jm_getSize_0 (deref l_layerManager))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_collidableInterfaceCompositeInterface2 : i64 = 0:i64
        local l_collidableBase2 : i64 = 0:i64
        local l_index : i64 = (ji ((deref l_startIndex) + 1:i64))
        local jfirst_N70590 : bool = true
        loop ()
            if (not (deref jfirst_N70590))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70590 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_collidableInterfaceCompositeInterface2 = (jm_getLayerAt_1__hI (deref l_layerManager) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_collidableBase2 = (jm_getCollidableInferface_0 (deref l_collidableInterfaceCompositeInterface2))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jm_isCollidable_1__hO__xCollidableCompositeLayer (deref l_collidableBase2) (deref l_collidableInterfaceCompositeInterface))) and (jt (jm_isCollision_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer (deref l_collidableBase) (deref l_collidableInterfaceCompositeInterface) (deref l_collidableInterfaceCompositeInterface2))))))
                (jm_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer (deref l_collidableBase) (deref l_collidableInterfaceCompositeInterface) (deref l_collidableInterfaceCompositeInterface2))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_collide_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer (deref l_collidableBase2) (deref l_collidableInterfaceCompositeInterface2) (deref l_collidableInterfaceCompositeInterface))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__m_isProcessorLayer_1__pO__xAllBinaryLayer i64 i64 -> i64
fn OptimizedAllBinaryCollisionLayerProcessorForCollidableLayer__m_isProcessorLayer_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jm_implmentsCollidableInterface_0 (deref l_layerInterface)))
        return 1:i64
    else
        return 0:i64

