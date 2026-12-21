#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.input.form
# jclass NullRTSGameLayerPositionFinder extends Object implements LayerPositionFinderInterface
global NullRTSGameLayerPositionFinder__sinit = 0:i64
global NullRTSGameLayerPositionFinder__sv_instance = 0:i64
# jsig NullRTSGameLayerPositionFinder__sget_instance -> i64
fn NullRTSGameLayerPositionFinder__sget_instance ()
    returning i64
    (NullRTSGameLayerPositionFinder__clinit)
    return (deref NullRTSGameLayerPositionFinder__sv_instance)
# jsig NullRTSGameLayerPositionFinder__sset_instance i64 -> i64
fn NullRTSGameLayerPositionFinder__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullRTSGameLayerPositionFinder__clinit)
    NullRTSGameLayerPositionFinder__sv_instance = v
    return v
# jsig NullRTSGameLayerPositionFinder__clinit -> i64
fn NullRTSGameLayerPositionFinder__clinit ()
    returning i64
    if ((deref NullRTSGameLayerPositionFinder__sinit) != 0:i64)
        return 0:i64
    NullRTSGameLayerPositionFinder__sinit = 1:i64
    (Object__clinit)
    NullRTSGameLayerPositionFinder__sv_instance = (NullRTSGameLayerPositionFinder__new_0)
    return 0:i64
# jsig NullRTSGameLayerPositionFinder__initFields i64 -> i64
fn NullRTSGameLayerPositionFinder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRTSGameLayerPositionFinder__s_getInstance_0 -> i64
fn NullRTSGameLayerPositionFinder__s_getInstance_0 ()
    returning i64
    (NullRTSGameLayerPositionFinder__clinit)
    return (NullRTSGameLayerPositionFinder__sget_instance)
# jsig NullRTSGameLayerPositionFinder__init_0 i64 -> i64
fn NullRTSGameLayerPositionFinder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullRTSGameLayerPositionFinder__initFields this)
    return 0:i64
# jsig NullRTSGameLayerPositionFinder__new_0 -> i64
fn NullRTSGameLayerPositionFinder__new_0 ()
    returning i64
    (NullRTSGameLayerPositionFinder__clinit)
    local this : i64 = (jnew (deref jcid_NullRTSGameLayerPositionFinder) (deref jsize_NullRTSGameLayerPositionFinder))
    (NullRTSGameLayerPositionFinder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRTSGameLayerPositionFinder__m_getLayerInterface_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn NullRTSGameLayerPositionFinder__m_getLayerInterface_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_layerInterface : i64 = (jm_getLayerInterface_1__hO__xGeographicMapCellPosition (DropCellPositionHistory__s_getInstance_0) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_layerInterface)

