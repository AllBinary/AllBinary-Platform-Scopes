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
# jpackage org.allbinary.game.combat.destroy
# jclass DestroyedLayerProcessor extends BasicLayerProcessor
global DestroyedLayerProcessor__sinit = 0:i64
global DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR = 0:i64
# jsig DestroyedLayerProcessor__sget_DESTROYED_LAYER_PROCESSOR -> i64
fn DestroyedLayerProcessor__sget_DESTROYED_LAYER_PROCESSOR ()
    returning i64
    (DestroyedLayerProcessor__clinit)
    return (deref DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR)
# jsig DestroyedLayerProcessor__sset_DESTROYED_LAYER_PROCESSOR i64 -> i64
fn DestroyedLayerProcessor__sset_DESTROYED_LAYER_PROCESSOR (v)
    returning i64
    let v = (jI v)
    (DestroyedLayerProcessor__clinit)
    DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR = v
    return v
# jsig DestroyedLayerProcessor__clinit -> i64
fn DestroyedLayerProcessor__clinit ()
    returning i64
    if ((deref DestroyedLayerProcessor__sinit) != 0:i64)
        return 0:i64
    DestroyedLayerProcessor__sinit = 1:i64
    (BasicLayerProcessor__clinit)
    DestroyedLayerProcessor__sv_DESTROYED_LAYER_PROCESSOR = (BasicLayerProcessor__sget_NULL_LAYER_PROCESSOR)
    return 0:i64
# jsig DestroyedLayerProcessor__initFields i64 -> i64
fn DestroyedLayerProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DestroyedLayerProcessor__init_0 i64 -> i64
fn DestroyedLayerProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicLayerProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DestroyedLayerProcessor__initFields this)
    return 0:i64
# jsig DestroyedLayerProcessor__new_0 -> i64
fn DestroyedLayerProcessor__new_0 ()
    returning i64
    (DestroyedLayerProcessor__clinit)
    local this : i64 = (jnew (deref jcid_DestroyedLayerProcessor) (deref jsize_DestroyedLayerProcessor))
    (DestroyedLayerProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DestroyedLayerProcessor__s_init_0 -> i64
fn DestroyedLayerProcessor__s_init_0 ()
    returning i64
    (DestroyedLayerProcessor__clinit)
    (DestroyedLayerProcessor__sset_DESTROYED_LAYER_PROCESSOR (DestroyedLayerProcessor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DestroyedLayerProcessor__s_getInstance_0 -> i64
fn DestroyedLayerProcessor__s_getInstance_0 ()
    returning i64
    (DestroyedLayerProcessor__clinit)
    return (DestroyedLayerProcessor__sget_DESTROYED_LAYER_PROCESSOR)
# jsig DestroyedLayerProcessor__m_process_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn DestroyedLayerProcessor__m_process_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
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
    local l_destroyedEventHandler : i64 = (DestroyedEventHandler__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_destroyEventCircularStaticPool : i64 = (DestroyEventCircularStaticPool__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_destroyedEvent : i64 = 0:i64
    local l_layerInterface : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74067 : bool = true
    loop ()
        if (not (deref jfirst_N74067))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74067 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_layerInterfaceCanBeNull : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_layerInterfaceCanBeNull) != 0:i64)))
            l_layerInterface = (deref l_layerInterfaceCanBeNull)
            (jm_remove_1__hO__xAllBinaryLayer (deref l_allBinaryLayerManager) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            l_destroyedEvent = (jm_getInstanceForLayer_1__hO__xAllBinaryLayer (deref l_destroyEventCircularStaticPool) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            (jm_fireEvent_1__hO__xDestroyedEvent (deref l_destroyedEventHandler) (deref l_destroyedEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_release_0 (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

