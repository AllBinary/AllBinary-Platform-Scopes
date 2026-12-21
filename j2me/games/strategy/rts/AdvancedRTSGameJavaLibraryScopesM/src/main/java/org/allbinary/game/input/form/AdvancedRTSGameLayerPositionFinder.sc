#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jclass AdvancedRTSGameLayerPositionFinder extends Object implements LayerPositionFinderInterface
global AdvancedRTSGameLayerPositionFinder__sinit = 0:i64
global AdvancedRTSGameLayerPositionFinder__sv_instance = 0:i64
# jsig AdvancedRTSGameLayerPositionFinder__sget_instance -> i64
fn AdvancedRTSGameLayerPositionFinder__sget_instance ()
    returning i64
    (AdvancedRTSGameLayerPositionFinder__clinit)
    return (deref AdvancedRTSGameLayerPositionFinder__sv_instance)
# jsig AdvancedRTSGameLayerPositionFinder__sset_instance i64 -> i64
fn AdvancedRTSGameLayerPositionFinder__sset_instance (v)
    returning i64
    let v = (jI v)
    (AdvancedRTSGameLayerPositionFinder__clinit)
    AdvancedRTSGameLayerPositionFinder__sv_instance = v
    return v
# jsig AdvancedRTSGameLayerPositionFinder__clinit -> i64
fn AdvancedRTSGameLayerPositionFinder__clinit ()
    returning i64
    if ((deref AdvancedRTSGameLayerPositionFinder__sinit) != 0:i64)
        return 0:i64
    AdvancedRTSGameLayerPositionFinder__sinit = 1:i64
    (Object__clinit)
    AdvancedRTSGameLayerPositionFinder__sv_instance = (AdvancedRTSGameLayerPositionFinder__new_0)
    return 0:i64
# jsig AdvancedRTSGameLayerPositionFinder__initFields i64 -> i64
fn AdvancedRTSGameLayerPositionFinder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvancedRTSGameLayerPositionFinder__s_getInstance_0 -> i64
fn AdvancedRTSGameLayerPositionFinder__s_getInstance_0 ()
    returning i64
    (AdvancedRTSGameLayerPositionFinder__clinit)
    return (AdvancedRTSGameLayerPositionFinder__sget_instance)
# jsig AdvancedRTSGameLayerPositionFinder__init_0 i64 -> i64
fn AdvancedRTSGameLayerPositionFinder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSGameLayerPositionFinder__initFields this)
    return 0:i64
# jsig AdvancedRTSGameLayerPositionFinder__new_0 -> i64
fn AdvancedRTSGameLayerPositionFinder__new_0 ()
    returning i64
    (AdvancedRTSGameLayerPositionFinder__clinit)
    local this : i64 = (jnew (deref jcid_AdvancedRTSGameLayerPositionFinder) (deref jsize_AdvancedRTSGameLayerPositionFinder))
    (AdvancedRTSGameLayerPositionFinder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdvancedRTSGameLayerPositionFinder__m_getLayerInterface_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn AdvancedRTSGameLayerPositionFinder__m_getLayerInterface_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_layerInterface : i64 = (jm_getLayerInterface_1__hO__xGeographicMapCellPosition (DropCellPositionHistory__s_getInstance_0) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_layerInterface) == (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER))))
        l_layerInterface = (jm_getLayerInterface_1__hO__xGeographicMapCellPosition (WaypointCellPositionHistory__s_getInstance_0) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_layerInterface)

