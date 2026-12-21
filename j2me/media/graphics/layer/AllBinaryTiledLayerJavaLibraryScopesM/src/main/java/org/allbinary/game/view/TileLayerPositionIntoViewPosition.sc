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
# jpackage org.allbinary.game.view
# jclass TileLayerPositionIntoViewPosition extends ViewPosition
# jfield TileLayerPositionIntoViewPosition tiledLayer
global TileLayerPositionIntoViewPosition__sinit = 0:i64
# jsig TileLayerPositionIntoViewPosition__clinit -> i64
fn TileLayerPositionIntoViewPosition__clinit ()
    returning i64
    if ((deref TileLayerPositionIntoViewPosition__sinit) != 0:i64)
        return 0:i64
    TileLayerPositionIntoViewPosition__sinit = 1:i64
    (ViewPosition__clinit)
    return 0:i64
# jsig TileLayerPositionIntoViewPosition__initFields i64 -> i64
fn TileLayerPositionIntoViewPosition__initFields (this)
    returning i64
    let this = (jI this)
    (TileLayerPositionIntoViewPosition__uset_tiledLayer this (NullLayer__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TileLayerPositionIntoViewPosition__init_0 i64 -> i64
fn TileLayerPositionIntoViewPosition__init_0 (this)
    returning i64
    let this = (jI this)
    (ViewPosition__init_3 this 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TileLayerPositionIntoViewPosition__initFields this)
    return 0:i64
# jsig TileLayerPositionIntoViewPosition__new_0 -> i64
fn TileLayerPositionIntoViewPosition__new_0 ()
    returning i64
    (TileLayerPositionIntoViewPosition__clinit)
    local this : i64 = (jnew (deref jcid_TileLayerPositionIntoViewPosition) (deref jsize_TileLayerPositionIntoViewPosition))
    (TileLayerPositionIntoViewPosition__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TileLayerPositionIntoViewPosition__m_getX_0 i64 -> i64
fn TileLayerPositionIntoViewPosition__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ViewPosition__m_getX_0 this) - (jm_getXP_0 (TileLayerPositionIntoViewPosition__uget_tiledLayer this))))
# jsig TileLayerPositionIntoViewPosition__m_getY_0 i64 -> i64
fn TileLayerPositionIntoViewPosition__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ViewPosition__m_getY_0 this) - (jm_getYP_0 (TileLayerPositionIntoViewPosition__uget_tiledLayer this))))
# jsig TileLayerPositionIntoViewPosition__m_getZ_0 i64 -> i64
fn TileLayerPositionIntoViewPosition__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ViewPosition__m_getZ_0 this) - (jm_getZP_0 (TileLayerPositionIntoViewPosition__uget_tiledLayer this))))
# jsig TileLayerPositionIntoViewPosition__m_setTiledLayer_1__pO__xAllBinaryTiledLayer i64 i64 -> i64
fn TileLayerPositionIntoViewPosition__m_setTiledLayer_1__pO__xAllBinaryTiledLayer (this p_tiledLayer)
    returning i64
    let this = (jI this)
    let p_tiledLayer = (jI p_tiledLayer)
    local l_tiledLayer : i64 = p_tiledLayer
    (TileLayerPositionIntoViewPosition__uset_tiledLayer this (deref l_tiledLayer))
    return 0:i64

