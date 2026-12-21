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
# jpackage org.allbinary.game.input
# jclass RTSGameLayerPositionFinder extends Object implements LayerPositionFinderInterface
global RTSGameLayerPositionFinder__sinit = 0:i64
global RTSGameLayerPositionFinder__sv_instance = 0:i64
# jsig RTSGameLayerPositionFinder__sget_instance -> i64
fn RTSGameLayerPositionFinder__sget_instance ()
    returning i64
    (RTSGameLayerPositionFinder__clinit)
    return (deref RTSGameLayerPositionFinder__sv_instance)
# jsig RTSGameLayerPositionFinder__sset_instance i64 -> i64
fn RTSGameLayerPositionFinder__sset_instance (v)
    returning i64
    let v = (jI v)
    (RTSGameLayerPositionFinder__clinit)
    RTSGameLayerPositionFinder__sv_instance = v
    return v
# jsig RTSGameLayerPositionFinder__clinit -> i64
fn RTSGameLayerPositionFinder__clinit ()
    returning i64
    if ((deref RTSGameLayerPositionFinder__sinit) != 0:i64)
        return 0:i64
    RTSGameLayerPositionFinder__sinit = 1:i64
    (Object__clinit)
    RTSGameLayerPositionFinder__sv_instance = (RTSGameLayerPositionFinder__new_0)
    return 0:i64
# jsig RTSGameLayerPositionFinder__initFields i64 -> i64
fn RTSGameLayerPositionFinder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RTSGameLayerPositionFinder__s_getInstance_0 -> i64
fn RTSGameLayerPositionFinder__s_getInstance_0 ()
    returning i64
    (RTSGameLayerPositionFinder__clinit)
    return (RTSGameLayerPositionFinder__sget_instance)
# jsig RTSGameLayerPositionFinder__init_0 i64 -> i64
fn RTSGameLayerPositionFinder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSGameLayerPositionFinder__initFields this)
    return 0:i64
# jsig RTSGameLayerPositionFinder__new_0 -> i64
fn RTSGameLayerPositionFinder__new_0 ()
    returning i64
    (RTSGameLayerPositionFinder__clinit)
    local this : i64 = (jnew (deref jcid_RTSGameLayerPositionFinder) (deref jsize_RTSGameLayerPositionFinder))
    (RTSGameLayerPositionFinder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSGameLayerPositionFinder__m_getLayerInterface_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn RTSGameLayerPositionFinder__m_getLayerInterface_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    return (jm_getLayerInterface_1__hO__xGeographicMapCellPosition (DropCellPositionHistory__s_getInstance_0) (deref l_geographicMapCellPosition))

