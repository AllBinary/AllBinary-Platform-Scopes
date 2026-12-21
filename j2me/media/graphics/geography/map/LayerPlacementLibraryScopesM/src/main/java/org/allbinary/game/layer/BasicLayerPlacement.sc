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
# jpackage org.allbinary.game.layer
# jclass BasicLayerPlacement extends Object
# jfield BasicLayerPlacement layerType width height
global BasicLayerPlacement__sinit = 0:i64
# jsig BasicLayerPlacement__clinit -> i64
fn BasicLayerPlacement__clinit ()
    returning i64
    if ((deref BasicLayerPlacement__sinit) != 0:i64)
        return 0:i64
    BasicLayerPlacement__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicLayerPlacement__initFields i64 -> i64
fn BasicLayerPlacement__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicLayerPlacement__init_3 i64 i64 i64 i64 -> i64
fn BasicLayerPlacement__init_3 (this p_layerType p_width p_height)
    returning i64
    let this = (jI this)
    let p_layerType = (jI p_layerType)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_layerType : i64 = p_layerType
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicLayerPlacement__initFields this)
    (BasicLayerPlacement__uset_layerType this (deref l_layerType))
    (BasicLayerPlacement__uset_width this (deref l_width))
    (BasicLayerPlacement__uset_height this (deref l_height))
    return 0:i64
# jsig BasicLayerPlacement__new_3 i64 i64 i64 -> i64
fn BasicLayerPlacement__new_3 (p_layerType p_width p_height)
    returning i64
    let p_layerType = (jI p_layerType)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    (BasicLayerPlacement__clinit)
    local this : i64 = (jnew (deref jcid_BasicLayerPlacement) (deref jsize_BasicLayerPlacement))
    (BasicLayerPlacement__init_3 (deref this) p_layerType p_width p_height)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicLayerPlacement__m_getWidth_0 i64 -> i64
fn BasicLayerPlacement__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (BasicLayerPlacement__uget_width this)
# jsig BasicLayerPlacement__m_getHeight_0 i64 -> i64
fn BasicLayerPlacement__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (BasicLayerPlacement__uget_height this)
# jsig BasicLayerPlacement__m_getLayerType_0 i64 -> i64
fn BasicLayerPlacement__m_getLayerType_0 (this)
    returning i64
    let this = (jI this)
    return (BasicLayerPlacement__uget_layerType this)
# jsig BasicLayerPlacement__m_setLayerType_1__pO__xLayerPlacementType i64 i64 -> i64
fn BasicLayerPlacement__m_setLayerType_1__pO__xLayerPlacementType (this p_layerType)
    returning i64
    let this = (jI this)
    let p_layerType = (jI p_layerType)
    local l_layerType : i64 = p_layerType
    (BasicLayerPlacement__uset_layerType this (deref l_layerType))
    return 0:i64

