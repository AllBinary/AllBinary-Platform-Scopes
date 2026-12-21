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
# jpackage org.allbinary.layer
# jclass LayerProcessor extends Object implements LayerProcessorInterface
# jfield LayerProcessor commonStrings layerManager
global LayerProcessor__sinit = 0:i64
# jsig LayerProcessor__clinit -> i64
fn LayerProcessor__clinit ()
    returning i64
    if ((deref LayerProcessor__sinit) != 0:i64)
        return 0:i64
    LayerProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerProcessor__initFields i64 -> i64
fn LayerProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (LayerProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerProcessor__init_1 i64 i64 -> i64
fn LayerProcessor__init_1 (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerProcessor__initFields this)
    (LayerProcessor__uset_layerManager this (deref l_layerManager))
    return 0:i64
# jsig LayerProcessor__new_1 i64 -> i64
fn LayerProcessor__new_1 (p_layerManager)
    returning i64
    let p_layerManager = (jI p_layerManager)
    (LayerProcessor__clinit)
    local this : i64 = (jnew (deref jcid_LayerProcessor) (deref jsize_LayerProcessor))
    (LayerProcessor__init_1 (deref this) p_layerManager)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerProcessor__m_processAt_3__pOOI__xAllBinaryLayerManager_AllBinaryLayer_int i64 i64 i64 i64 -> i64
fn LayerProcessor__m_processAt_3__pOOI__xAllBinaryLayerManager_AllBinaryLayer_int (this p_allBinaryLayerManager p_layerInterface p_index)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_index = (jI p_index)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = p_index
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (LayerProcessor__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerProcessor__m_isProcessorLayer_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerProcessor__m_isProcessorLayer_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (LayerProcessor__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerProcessor__m_getLayerManager_0 i64 -> i64
fn LayerProcessor__m_getLayerManager_0 (this)
    returning i64
    let this = (jI this)
    return (LayerProcessor__uget_layerManager this)
# jsig LayerProcessor__m_process_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn LayerProcessor__m_process_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_layerManager : i64 = (jm_getLayerManager_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_getSize_0 (deref l_layerManager))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69946 : bool = true
    loop ()
        if (not (deref jfirst_N69946))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69946 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_processAt_3__hOOI__xAllBinaryLayerManager_AllBinaryLayer_int this (deref l_allBinaryLayerManager) (jm_getLayerAt_1__hI (deref l_layerManager) (deref l_index)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

