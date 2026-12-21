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
# jclass BasicLayerProcessor extends Object
# jfield BasicLayerProcessor logUtil list
global BasicLayerProcessor__sinit = 0:i64
global BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR = 0:i64
# jsig BasicLayerProcessor__sget_NULL_LAYER_PROCESSOR -> i64
fn BasicLayerProcessor__sget_NULL_LAYER_PROCESSOR ()
    returning i64
    (BasicLayerProcessor__clinit)
    return (deref BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR)
# jsig BasicLayerProcessor__sset_NULL_LAYER_PROCESSOR i64 -> i64
fn BasicLayerProcessor__sset_NULL_LAYER_PROCESSOR (v)
    returning i64
    let v = (jI v)
    (BasicLayerProcessor__clinit)
    BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR = v
    return v
# jsig BasicLayerProcessor__clinit -> i64
fn BasicLayerProcessor__clinit ()
    returning i64
    if ((deref BasicLayerProcessor__sinit) != 0:i64)
        return 0:i64
    BasicLayerProcessor__sinit = 1:i64
    (Object__clinit)
    BasicLayerProcessor__sv_NULL_LAYER_PROCESSOR = (BasicLayerProcessor__new_0)
    return 0:i64
# jsig BasicLayerProcessor__initFields i64 -> i64
fn BasicLayerProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (BasicLayerProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicLayerProcessor__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicLayerProcessor__init_0 i64 -> i64
fn BasicLayerProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicLayerProcessor__initFields this)
    return 0:i64
# jsig BasicLayerProcessor__new_0 -> i64
fn BasicLayerProcessor__new_0 ()
    returning i64
    (BasicLayerProcessor__clinit)
    local this : i64 = (jnew (deref jcid_BasicLayerProcessor) (deref jsize_BasicLayerProcessor))
    (BasicLayerProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicLayerProcessor__m_add_1__pO__xAllBinaryLayer i64 i64 -> i64
fn BasicLayerProcessor__m_add_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    if (jt (jnot (jm_contains_1__hO__xAllBinaryLayer (BasicLayerProcessor__uget_list this) (deref l_layerInterface))))
        (jm_add_1__hO__xAllBinaryLayer (BasicLayerProcessor__uget_list this) (deref l_layerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BasicLayerProcessor__m_process_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn BasicLayerProcessor__m_process_1__pO__xAllBinaryLayerManager (this p_allBinaryLayerManager)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerManager = (jI p_allBinaryLayerManager)
    local l_allBinaryLayerManager : i64 = p_allBinaryLayerManager
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (CommonStrings__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicLayerProcessor__m_getList_0 i64 -> i64
fn BasicLayerProcessor__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (BasicLayerProcessor__uget_list this)

