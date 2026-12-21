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
# jclass SingleLayerLayerProcessor extends LayerProcessor
global SingleLayerLayerProcessor__sinit = 0:i64
# jsig SingleLayerLayerProcessor__clinit -> i64
fn SingleLayerLayerProcessor__clinit ()
    returning i64
    if ((deref SingleLayerLayerProcessor__sinit) != 0:i64)
        return 0:i64
    SingleLayerLayerProcessor__sinit = 1:i64
    (LayerProcessor__clinit)
    return 0:i64
# jsig SingleLayerLayerProcessor__initFields i64 -> i64
fn SingleLayerLayerProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SingleLayerLayerProcessor__init_0 i64 -> i64
fn SingleLayerLayerProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerProcessor__init_1 this (SingleLayerLayerManager__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SingleLayerLayerProcessor__initFields this)
    return 0:i64
# jsig SingleLayerLayerProcessor__new_0 -> i64
fn SingleLayerLayerProcessor__new_0 ()
    returning i64
    (SingleLayerLayerProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SingleLayerLayerProcessor) (deref jsize_SingleLayerLayerProcessor))
    (SingleLayerLayerProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SingleLayerLayerProcessor__m_process_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn SingleLayerLayerProcessor__m_process_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_layerManager : i64 = (jm_getLayerManager_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processAt_3__hOOI__xAllBinaryLayerManager_AllBinaryLayer_int this (deref l_allBinaryLayerManager) (jm_getLayerAt_1__hI (deref l_layerManager) 0:i64) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

