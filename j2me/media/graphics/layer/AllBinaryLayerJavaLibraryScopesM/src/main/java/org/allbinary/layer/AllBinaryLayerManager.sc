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
# jclass AllBinaryLayerManager extends LayerManager
# jfield AllBinaryLayerManager lockObject layerManagerEventHandler createLayerManagerEvent deleteLayerManagerEvent basicLayerProcessorArray
global AllBinaryLayerManager__sinit = 0:i64
# jsig AllBinaryLayerManager__clinit -> i64
fn AllBinaryLayerManager__clinit ()
    returning i64
    if ((deref AllBinaryLayerManager__sinit) != 0:i64)
        return 0:i64
    AllBinaryLayerManager__sinit = 1:i64
    (LayerManager__clinit)
    return 0:i64
# jsig AllBinaryLayerManager__initFields i64 -> i64
fn AllBinaryLayerManager__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayerManager__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerManager__uset_layerManagerEventHandler this (LayerManagerEventHandler__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerManager__uset_createLayerManagerEvent this (LayerManagerEvent__new_2 this (jgetf_CREATE (AllBinaryLayerManager__uget_layerManagerEventHandler this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerManager__uset_deleteLayerManagerEvent this (LayerManagerEvent__new_2 this (jgetf_DELETE (AllBinaryLayerManager__uget_layerManagerEventHandler this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerManager__uset_basicLayerProcessorArray this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayerManager__init_0 i64 -> i64
fn AllBinaryLayerManager__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerManager__init_1 this (LayerManagerNoDebug__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryLayerManager__initFields this)
    return 0:i64
# jsig AllBinaryLayerManager__new_0 -> i64
fn AllBinaryLayerManager__new_0 ()
    returning i64
    (AllBinaryLayerManager__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryLayerManager) (deref jsize_AllBinaryLayerManager))
    (AllBinaryLayerManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryLayerManager__m_getLayerProcessorArray_0 i64 -> i64
fn AllBinaryLayerManager__m_getLayerProcessorArray_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryLayerManager__uget_basicLayerProcessorArray this)
# jsig AllBinaryLayerManager__m_setLayerProcessorArray_1__pA__xLayerProcessorA i64 i64 -> i64
fn AllBinaryLayerManager__m_setLayerProcessorArray_1__pA__xLayerProcessorA (this p_layerProcessorArray)
    returning i64
    let this = (jI this)
    let p_layerProcessorArray = (jI p_layerProcessorArray)
    local l_layerProcessorArray : i64 = p_layerProcessorArray
    (AllBinaryLayerManager__uset_basicLayerProcessorArray this (deref l_layerProcessorArray))
    return 0:i64
# jsig AllBinaryLayerManager__m_log_0 i64 -> i64
fn AllBinaryLayerManager__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jr_alen (AllBinaryLayerManager__uget_basicLayerProcessorArray this))
    local l_index : i64 = 0:i64
    local jfirst_N72129 : bool = true
    loop ()
        if (not (deref jfirst_N72129))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72129 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_layerProcessorInterface : i64 = (jr_aget (AllBinaryLayerManager__uget_basicLayerProcessorArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayerManager__m_append_1__pO__xAllBinaryLayer i64 i64 -> i64
fn AllBinaryLayerManager__m_append_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jnot (jm_contains_1__hO__xAllBinaryLayer this (deref l_layerInterface))))
        (jm_appendProcessors_1__hO__xAllBinaryLayer this (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (LayerManager__m_append_1__hO__xAllBinaryLayer this (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryLayerManager__m_appendAt_2__pOI__xAllBinaryLayer_int i64 i64 i64 -> i64
fn AllBinaryLayerManager__m_appendAt_2__pOI__xAllBinaryLayer_int (this p_layerInterface p_index)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_index = (jI p_index)
    local l_layerInterface : i64 = p_layerInterface
    local l_index : i64 = p_index
    if (jt (jnot (jm_contains_1__hO__xAllBinaryLayer this (deref l_layerInterface))))
        (jm_appendProcessors_1__hO__xAllBinaryLayer this (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (LayerManager__m_appendAt_2__hOI__xAllBinaryLayer_int this (deref l_layerInterface) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryLayerManager__m_appendProcessors_1__pO__xAllBinaryLayer i64 i64 -> i64
fn AllBinaryLayerManager__m_appendProcessors_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jm_setLayerInterface_1__hO__xAllBinaryLayer (AllBinaryLayerManager__uget_createLayerManagerEvent this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (AllBinaryLayerManager__uget_layerManagerEventHandler this) (AllBinaryLayerManager__uget_createLayerManagerEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerProcessorInterface : i64 = 0:i64
    local l_index : i64 = (jr_alen (AllBinaryLayerManager__uget_basicLayerProcessorArray this))
    local jfirst_N72740 : bool = true
    loop ()
        jfirst_N72740 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_layerProcessorInterface = (jr_aget (AllBinaryLayerManager__uget_basicLayerProcessorArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isProcessorLayer_1__hO__xAllBinaryLayer (deref l_layerProcessorInterface) (deref l_layerInterface)))
            (jm_append_1__hO__xAllBinaryLayer (jm_getLayerManager_0 (deref l_layerProcessorInterface)) (deref l_layerInterface))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayerManager__m_remove_1__pO__xAllBinaryLayer i64 i64 -> i64
fn AllBinaryLayerManager__m_remove_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (jm_setLayerInterface_1__hO__xAllBinaryLayer (AllBinaryLayerManager__uget_deleteLayerManagerEvent this) (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireDeleteEvent_1__hO (AllBinaryLayerManager__uget_layerManagerEventHandler this) (AllBinaryLayerManager__uget_deleteLayerManagerEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerProcessorInterface : i64 = 0:i64
    local l_index : i64 = (jr_alen (AllBinaryLayerManager__uget_basicLayerProcessorArray this))
    local jfirst_N73116 : bool = true
    loop ()
        jfirst_N73116 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_layerProcessorInterface = (jr_aget (AllBinaryLayerManager__uget_basicLayerProcessorArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hO__xAllBinaryLayer (jm_getLayerManager_0 (deref l_layerProcessorInterface)) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__m_remove_1__hO__xAllBinaryLayer this (deref l_layerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayerManager__m_process_0 i64 -> i64
fn AllBinaryLayerManager__m_process_0 (this)
    returning i64
    let this = (jI this)
    local l_layerProcessorInterface : i64 = 0:i64
    local l_size : i64 = (jr_alen (AllBinaryLayerManager__uget_basicLayerProcessorArray this))
    local l_index : i64 = 0:i64
    local jfirst_N73456 : bool = true
    loop ()
        if (not (deref jfirst_N73456))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73456 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_layerProcessorInterface = (jr_aget (AllBinaryLayerManager__uget_basicLayerProcessorArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_1__hO (deref l_layerProcessorInterface) this)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryLayerManager__m_cleanup_0 i64 -> i64
fn AllBinaryLayerManager__m_cleanup_0 (this)
    returning i64
    let this = (jI this)
    local l_layerProcessorInterface : i64 = 0:i64
    local l_size : i64 = (jr_alen (AllBinaryLayerManager__uget_basicLayerProcessorArray this))
    local l_index : i64 = 0:i64
    local jfirst_N73713 : bool = true
    loop ()
        if (not (deref jfirst_N73713))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73713 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_layerProcessorInterface = (jr_aget (AllBinaryLayerManager__uget_basicLayerProcessorArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_cleanup_0 (jm_getLayerManager_0 (deref l_layerProcessorInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerManager__m_cleanup_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

