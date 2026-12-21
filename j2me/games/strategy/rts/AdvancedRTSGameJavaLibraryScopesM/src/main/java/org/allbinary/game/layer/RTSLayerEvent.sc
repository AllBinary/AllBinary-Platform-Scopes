#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer
# jclass RTSLayerEvent extends AllBinaryEventObject
# jfield RTSLayerEvent rtsLayer
global RTSLayerEvent__sinit = 0:i64
# jsig RTSLayerEvent__clinit -> i64
fn RTSLayerEvent__clinit ()
    returning i64
    if ((deref RTSLayerEvent__sinit) != 0:i64)
        return 0:i64
    RTSLayerEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig RTSLayerEvent__initFields i64 -> i64
fn RTSLayerEvent__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerEvent__uset_rtsLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerEvent__init_1 i64 i64 -> i64
fn RTSLayerEvent__init_1 (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (AllBinaryEventObject__init_1 this (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerEvent__initFields this)
    return 0:i64
# jsig RTSLayerEvent__new_1 i64 -> i64
fn RTSLayerEvent__new_1 (p_rtsLayer)
    returning i64
    let p_rtsLayer = (jI p_rtsLayer)
    (RTSLayerEvent__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerEvent) (deref jsize_RTSLayerEvent))
    (RTSLayerEvent__init_1 (deref this) p_rtsLayer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerEvent__m_toString_0 i64 -> i64
fn RTSLayerEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "RTSLayerEvent: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "RTSLayer: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getRtsLayer_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig RTSLayerEvent__m_getRtsLayer_0 i64 -> i64
fn RTSLayerEvent__m_getRtsLayer_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayerEvent__uget_rtsLayer this)
# jsig RTSLayerEvent__m_setRtsLayer_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn RTSLayerEvent__m_setRtsLayer_1__pO__xPathFindingLayerInterface (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (RTSLayerEvent__uset_rtsLayer this (deref l_rtsLayer))
    return 0:i64

