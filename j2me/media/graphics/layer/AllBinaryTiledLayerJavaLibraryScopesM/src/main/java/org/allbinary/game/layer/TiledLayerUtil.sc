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
# jpackage org.allbinary.game.layer
# jclass TiledLayerUtil extends Object
global TiledLayerUtil__sinit = 0:i64
global TiledLayerUtil__sv_instance = 0:i64
# jsig TiledLayerUtil__sget_instance -> i64
fn TiledLayerUtil__sget_instance ()
    returning i64
    (TiledLayerUtil__clinit)
    return (deref TiledLayerUtil__sv_instance)
# jsig TiledLayerUtil__sset_instance i64 -> i64
fn TiledLayerUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TiledLayerUtil__clinit)
    TiledLayerUtil__sv_instance = v
    return v
# jsig TiledLayerUtil__clinit -> i64
fn TiledLayerUtil__clinit ()
    returning i64
    if ((deref TiledLayerUtil__sinit) != 0:i64)
        return 0:i64
    TiledLayerUtil__sinit = 1:i64
    (Object__clinit)
    TiledLayerUtil__sv_instance = (TiledLayerUtil__new_0)
    return 0:i64
# jsig TiledLayerUtil__initFields i64 -> i64
fn TiledLayerUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TiledLayerUtil__init_0 i64 -> i64
fn TiledLayerUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TiledLayerUtil__initFields this)
# jsig TiledLayerUtil__new_0 -> i64
fn TiledLayerUtil__new_0 ()
    returning i64
    (TiledLayerUtil__clinit)
    local this : i64 = (jnew (deref jcid_TiledLayerUtil) (deref jsize_TiledLayerUtil))
    (TiledLayerUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TiledLayerUtil__s_getInstance_0 -> i64
fn TiledLayerUtil__s_getInstance_0 ()
    returning i64
    (TiledLayerUtil__clinit)
    return (TiledLayerUtil__sget_instance)
# jsig TiledLayerUtil__m_keepOnBorderdMapX_4__pOIII__xAllBinaryTiledLayer_int_int_int i64 i64 i64 i64 i64 -> i64
fn TiledLayerUtil__m_keepOnBorderdMapX_4__pOIII__xAllBinaryTiledLayer_int_int_int (this p_terrainTiledLayer p_x p_width p_mapBorderBufferWidth)
    returning i64
    let this = (jI this)
    let p_terrainTiledLayer = (jI p_terrainTiledLayer)
    let p_x = (jI p_x)
    let p_width = (jI p_width)
    let p_mapBorderBufferWidth = (jI p_mapBorderBufferWidth)
    local l_terrainTiledLayer : i64 = p_terrainTiledLayer
    local l_x : i64 = p_x
    local l_width : i64 = p_width
    local l_mapBorderBufferWidth : i64 = p_mapBorderBufferWidth
    local l_newX : i64 = (deref l_x)
    local l_maxRight : i64 = (ji ((ji ((jm_getWidth_0 (deref l_terrainTiledLayer)) - (deref l_width))) - (deref l_mapBorderBufferWidth)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((deref l_x) + (deref l_width))) > (deref l_maxRight))))
        l_newX = (deref l_maxRight)
        _;
    if (jt (jb ((deref l_x) < (deref l_mapBorderBufferWidth))))
        l_newX = (deref l_mapBorderBufferWidth)
        _;
    return (deref l_newX)
# jsig TiledLayerUtil__m_keepOnBorderdMapY_4__pOIII__xAllBinaryTiledLayer_int_int_int i64 i64 i64 i64 i64 -> i64
fn TiledLayerUtil__m_keepOnBorderdMapY_4__pOIII__xAllBinaryTiledLayer_int_int_int (this p_terrainTiledLayer p_y p_height p_mapBorderBufferHeight)
    returning i64
    let this = (jI this)
    let p_terrainTiledLayer = (jI p_terrainTiledLayer)
    let p_y = (jI p_y)
    let p_height = (jI p_height)
    let p_mapBorderBufferHeight = (jI p_mapBorderBufferHeight)
    local l_terrainTiledLayer : i64 = p_terrainTiledLayer
    local l_y : i64 = p_y
    local l_height : i64 = p_height
    local l_mapBorderBufferHeight : i64 = p_mapBorderBufferHeight
    local l_newY : i64 = (deref l_y)
    local l_maxBottom : i64 = (ji ((ji ((jm_getHeight_0 (deref l_terrainTiledLayer)) - (deref l_height))) - (deref l_mapBorderBufferHeight)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((deref l_y) + (deref l_height))) > (deref l_maxBottom))))
        l_newY = (deref l_maxBottom)
        _;
    if (jt (jb ((deref l_y) < (deref l_mapBorderBufferHeight))))
        l_newY = (deref l_mapBorderBufferHeight)
        _;
    return (deref l_newY)
# jsig TiledLayerUtil__m_keepOnMapX_3__pOII__xAllBinaryTiledLayer_int_int i64 i64 i64 i64 -> i64
fn TiledLayerUtil__m_keepOnMapX_3__pOII__xAllBinaryTiledLayer_int_int (this p_terrainTiledLayer p_x p_width)
    returning i64
    let this = (jI this)
    let p_terrainTiledLayer = (jI p_terrainTiledLayer)
    let p_x = (jI p_x)
    let p_width = (jI p_width)
    local l_terrainTiledLayer : i64 = p_terrainTiledLayer
    local l_x : i64 = p_x
    local l_width : i64 = p_width
    local l_newX : i64 = (deref l_x)
    local l_maxRight : i64 = (ji ((jm_getWidth_0 (deref l_terrainTiledLayer)) - (deref l_width)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_x) >= (deref l_maxRight))))
        l_newX = (deref l_maxRight)
        _;
    if (jt (jb ((deref l_x) < 0:i64)))
        l_newX = 0:i64
        _;
    return (deref l_newX)
# jsig TiledLayerUtil__m_keepOnMapY_3__pOII__xAllBinaryTiledLayer_int_int i64 i64 i64 i64 -> i64
fn TiledLayerUtil__m_keepOnMapY_3__pOII__xAllBinaryTiledLayer_int_int (this p_terrainTiledLayer p_y p_height)
    returning i64
    let this = (jI this)
    let p_terrainTiledLayer = (jI p_terrainTiledLayer)
    let p_y = (jI p_y)
    let p_height = (jI p_height)
    local l_terrainTiledLayer : i64 = p_terrainTiledLayer
    local l_y : i64 = p_y
    local l_height : i64 = p_height
    local l_newY : i64 = (deref l_y)
    local l_maxBottom : i64 = (ji ((jm_getHeight_0 (deref l_terrainTiledLayer)) - (deref l_height)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_y) >= (deref l_maxBottom))))
        l_newY = (deref l_maxBottom)
        _;
    if (jt (jb ((deref l_y) < 0:i64)))
        l_newY = 0:i64
        _;
    return (deref l_newY)

