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
# jclass LayerManagerLoggingBase extends Object
global LayerManagerLoggingBase__sinit = 0:i64
# jsig LayerManagerLoggingBase__clinit -> i64
fn LayerManagerLoggingBase__clinit ()
    returning i64
    if ((deref LayerManagerLoggingBase__sinit) != 0:i64)
        return 0:i64
    LayerManagerLoggingBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerManagerLoggingBase__initFields i64 -> i64
fn LayerManagerLoggingBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerManagerLoggingBase__init_0 i64 -> i64
fn LayerManagerLoggingBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerManagerLoggingBase__initFields this)
# jsig LayerManagerLoggingBase__new_0 -> i64
fn LayerManagerLoggingBase__new_0 ()
    returning i64
    (LayerManagerLoggingBase__clinit)
    local this : i64 = (jnew (deref jcid_LayerManagerLoggingBase) (deref jsize_LayerManagerLoggingBase))
    (LayerManagerLoggingBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerManagerLoggingBase__m_append_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManagerLoggingBase__m_append_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return 0:i64
# jsig LayerManagerLoggingBase__m_appendAt_2__pOI__xAllBinaryLayer_int i64 i64 i64 -> i64
fn LayerManagerLoggingBase__m_appendAt_2__pOI__xAllBinaryLayer_int (this p_layerInterface p_index)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_index = (jI p_index)
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = p_index
    return 0:i64
# jsig LayerManagerLoggingBase__m_remove_1__pO__xAllBinaryLayer i64 i64 -> i64
fn LayerManagerLoggingBase__m_remove_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    return 0:i64
# jsig LayerManagerLoggingBase__m_removeResult_3__pOOZ__xLayerManager_AllBinaryLayer_boolean i64 i64 i64 i64 -> i64
fn LayerManagerLoggingBase__m_removeResult_3__pOOZ__xLayerManager_AllBinaryLayer_boolean (this p_layerManager p_layerInterface p_result)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    let p_layerInterface = (jI p_layerInterface)
    let p_result = (jI p_result)
    local l_layerManager : i64 = p_layerManager
    local l_layerInterface : i64 = p_layerInterface
    local l_result : i64 = p_result
    return 0:i64
# jsig LayerManagerLoggingBase__m_clear_0 i64 -> i64
fn LayerManagerLoggingBase__m_clear_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

