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
# jpackage org.allbinary.game.tracking
# jclass TrackingEvent extends AllBinaryEventObject
# jfield TrackingEvent layerInterface
global TrackingEvent__sinit = 0:i64
# jsig TrackingEvent__clinit -> i64
fn TrackingEvent__clinit ()
    returning i64
    if ((deref TrackingEvent__sinit) != 0:i64)
        return 0:i64
    TrackingEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig TrackingEvent__initFields i64 -> i64
fn TrackingEvent__initFields (this)
    returning i64
    let this = (jI this)
    (TrackingEvent__uset_layerInterface this (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackingEvent__init_1 i64 i64 -> i64
fn TrackingEvent__init_1 (this p_allBinaryLayerInterface)
    returning i64
    let this = (jI this)
    let p_allBinaryLayerInterface = (jI p_allBinaryLayerInterface)
    local l_allBinaryLayerInterface : i64 = p_allBinaryLayerInterface
    (AllBinaryEventObject__init_1 this (deref l_allBinaryLayerInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackingEvent__initFields this)
    if (jt (jb ((deref l_allBinaryLayerInterface) != (TrackingEventHandler__s_getInstance_0))))
        (jm_setLayerInterface_1__hO__xAllBinaryLayer this (deref l_allBinaryLayerInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig TrackingEvent__new_1 i64 -> i64
fn TrackingEvent__new_1 (p_allBinaryLayerInterface)
    returning i64
    let p_allBinaryLayerInterface = (jI p_allBinaryLayerInterface)
    (TrackingEvent__clinit)
    local this : i64 = (jnew (deref jcid_TrackingEvent) (deref jsize_TrackingEvent))
    (TrackingEvent__init_1 (deref this) p_allBinaryLayerInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrackingEvent__m_init_1__pO__xAny i64 i64 -> i64
fn TrackingEvent__m_init_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_setSource_1__hO__xAny this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackingEvent__m_getLayerInterface_0 i64 -> i64
fn TrackingEvent__m_getLayerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TrackingEvent__uget_layerInterface this)
# jsig TrackingEvent__m_setLayerInterface_1__pO__xAllBinaryLayer i64 i64 -> i64
fn TrackingEvent__m_setLayerInterface_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (TrackingEvent__uset_layerInterface this (deref l_layerInterface))
    return 0:i64
# jsig TrackingEvent__m_setLayerInterfaceForCircularStaticPool_1__pO__xAllBinaryLayer i64 i64 -> i64
fn TrackingEvent__m_setLayerInterfaceForCircularStaticPool_1__pO__xAllBinaryLayer (this p_layerInterface)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    local l_layerInterface : i64 = p_layerInterface
    (TrackingEvent__uset_layerInterface this (deref l_layerInterface))
    return 0:i64
# jsig TrackingEvent__m_toString_0 i64 -> i64
fn TrackingEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "TrackingEvent: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "LayerInterface: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (TrackingEvent__uget_layerInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

