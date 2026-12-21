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
# jpackage org.allbinary.game.layer.drop
# jclass DropLayerProcessor extends BasicLayerProcessor
global DropLayerProcessor__sinit = 0:i64
global DropLayerProcessor__sv_LAYER_PROCESSOR = 0:i64
# jsig DropLayerProcessor__sget_LAYER_PROCESSOR -> i64
fn DropLayerProcessor__sget_LAYER_PROCESSOR ()
    returning i64
    (DropLayerProcessor__clinit)
    return (deref DropLayerProcessor__sv_LAYER_PROCESSOR)
# jsig DropLayerProcessor__sset_LAYER_PROCESSOR i64 -> i64
fn DropLayerProcessor__sset_LAYER_PROCESSOR (v)
    returning i64
    let v = (jI v)
    (DropLayerProcessor__clinit)
    DropLayerProcessor__sv_LAYER_PROCESSOR = v
    return v
# jsig DropLayerProcessor__clinit -> i64
fn DropLayerProcessor__clinit ()
    returning i64
    if ((deref DropLayerProcessor__sinit) != 0:i64)
        return 0:i64
    DropLayerProcessor__sinit = 1:i64
    (BasicLayerProcessor__clinit)
    DropLayerProcessor__sv_LAYER_PROCESSOR = (DropLayerProcessor__new_0)
    return 0:i64
# jsig DropLayerProcessor__initFields i64 -> i64
fn DropLayerProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DropLayerProcessor__init_0 i64 -> i64
fn DropLayerProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicLayerProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DropLayerProcessor__initFields this)
    return 0:i64
# jsig DropLayerProcessor__new_0 -> i64
fn DropLayerProcessor__new_0 ()
    returning i64
    (DropLayerProcessor__clinit)
    local this : i64 = (jnew (deref jcid_DropLayerProcessor) (deref jsize_DropLayerProcessor))
    (DropLayerProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DropLayerProcessor__s_getInstance_0 -> i64
fn DropLayerProcessor__s_getInstance_0 ()
    returning i64
    (DropLayerProcessor__clinit)
    return (DropLayerProcessor__sget_LAYER_PROCESSOR)
# jsig DropLayerProcessor__m_process_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn DropLayerProcessor__m_process_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    local l_list : i64 = (jm_getList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerInterface : i64 = 0:i64
    local l_dropLayerInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70152 : bool = true
    loop ()
        if (not (deref jfirst_N70152))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70152 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_layerInterface = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_dropLayerInterface = (deref l_layerInterface)
        l_layerInterface = (jm_getDroppedLayer_0 (deref l_dropLayerInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1 (deref l_allBinaryLayerManager) (jr_strOf (deref l_layerInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

