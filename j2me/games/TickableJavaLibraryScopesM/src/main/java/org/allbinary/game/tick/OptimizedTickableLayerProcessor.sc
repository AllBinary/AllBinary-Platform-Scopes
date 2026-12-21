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
# jpackage org.allbinary.game.tick
# jclass OptimizedTickableLayerProcessor extends LayerProcessor
global OptimizedTickableLayerProcessor__sinit = 0:i64
# jsig OptimizedTickableLayerProcessor__clinit -> i64
fn OptimizedTickableLayerProcessor__clinit ()
    returning i64
    if ((deref OptimizedTickableLayerProcessor__sinit) != 0:i64)
        return 0:i64
    OptimizedTickableLayerProcessor__sinit = 1:i64
    (LayerProcessor__clinit)
    return 0:i64
# jsig OptimizedTickableLayerProcessor__initFields i64 -> i64
fn OptimizedTickableLayerProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OptimizedTickableLayerProcessor__init_0 i64 -> i64
fn OptimizedTickableLayerProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerProcessor__init_1 this (OptimizedTickableLayerManager__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OptimizedTickableLayerProcessor__initFields this)
    return 0:i64
# jsig OptimizedTickableLayerProcessor__new_0 -> i64
fn OptimizedTickableLayerProcessor__new_0 ()
    returning i64
    (OptimizedTickableLayerProcessor__clinit)
    local this : i64 = (jnew (deref jcid_OptimizedTickableLayerProcessor) (deref jsize_OptimizedTickableLayerProcessor))
    (OptimizedTickableLayerProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OptimizedTickableLayerProcessor__m_processAt_3__pOOI__xAllBinaryLayerManager_AllBinaryLayer_int i64 i64 i64 i64 -> i64
fn OptimizedTickableLayerProcessor__m_processAt_3__pOOI__xAllBinaryLayerManager_AllBinaryLayer_int (this p_allBinaryLayerManager p_layerInterface p_index)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_index = (jI p_index)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = p_index
    local l_tickableInterface : i64 = (deref l_layerInterface)
    (jm_processTick_1__hO__xAllBinaryLayerManager (deref l_tickableInterface) (deref l_allBinaryLayerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OptimizedTickableLayerProcessor__m_isProcessorLayer_1__pO__xAllBinaryLayer i64 i64 -> i64
fn OptimizedTickableLayerProcessor__m_isProcessorLayer_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jm_implmentsTickableInterface_0 (deref l_layerInterface)))
        return 1:i64
    else
        return 0:i64

