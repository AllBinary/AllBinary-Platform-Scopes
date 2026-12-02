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
# jclass StaticTileLayerIntoPositionViewPosition extends ViewPosition
global StaticTileLayerIntoPositionViewPosition__sinit = 0:i64
global StaticTileLayerIntoPositionViewPosition__sv_tiledLayer = 0:i64
# jsig StaticTileLayerIntoPositionViewPosition__sget_tiledLayer -> i64
fn StaticTileLayerIntoPositionViewPosition__sget_tiledLayer ()
    returning i64
    (StaticTileLayerIntoPositionViewPosition__clinit)
    return (deref StaticTileLayerIntoPositionViewPosition__sv_tiledLayer)
# jsig StaticTileLayerIntoPositionViewPosition__sset_tiledLayer i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__sset_tiledLayer (v)
    returning i64
    let v = (jI v)
    (StaticTileLayerIntoPositionViewPosition__clinit)
    StaticTileLayerIntoPositionViewPosition__sv_tiledLayer = v
    return v
global StaticTileLayerIntoPositionViewPosition__sv_layer = 0:i64
# jsig StaticTileLayerIntoPositionViewPosition__sget_layer -> i64
fn StaticTileLayerIntoPositionViewPosition__sget_layer ()
    returning i64
    (StaticTileLayerIntoPositionViewPosition__clinit)
    return (deref StaticTileLayerIntoPositionViewPosition__sv_layer)
# jsig StaticTileLayerIntoPositionViewPosition__sset_layer i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__sset_layer (v)
    returning i64
    let v = (jI v)
    (StaticTileLayerIntoPositionViewPosition__clinit)
    StaticTileLayerIntoPositionViewPosition__sv_layer = v
    return v
# jsig StaticTileLayerIntoPositionViewPosition__clinit -> i64
fn StaticTileLayerIntoPositionViewPosition__clinit ()
    returning i64
    if ((deref StaticTileLayerIntoPositionViewPosition__sinit) != 0:i64)
        return 0:i64
    StaticTileLayerIntoPositionViewPosition__sinit = 1:i64
    (ViewPosition__clinit)
    StaticTileLayerIntoPositionViewPosition__sv_tiledLayer = (NullLayer__s_getInstance_0)
    StaticTileLayerIntoPositionViewPosition__sv_layer = (AllBinaryLayer__sget_NULL_ALLBINARY_LAYER)
    return 0:i64
# jsig StaticTileLayerIntoPositionViewPosition__initFields i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StaticTileLayerIntoPositionViewPosition__init_0 i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__init_0 (this)
    returning i64
    let this = (jI this)
    (ViewPosition__init_3 this 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticTileLayerIntoPositionViewPosition__initFields this)
    return 0:i64
# jsig StaticTileLayerIntoPositionViewPosition__new_0 -> i64
fn StaticTileLayerIntoPositionViewPosition__new_0 ()
    returning i64
    (StaticTileLayerIntoPositionViewPosition__clinit)
    local this : i64 = (jnew (deref jcid_StaticTileLayerIntoPositionViewPosition) (deref jsize_StaticTileLayerIntoPositionViewPosition))
    (StaticTileLayerIntoPositionViewPosition__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticTileLayerIntoPositionViewPosition__m_getX_0 i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ViewPosition__m_getX_0 this) - (jm_getXP_0 (StaticTileLayerIntoPositionViewPosition__sget_tiledLayer))))
# jsig StaticTileLayerIntoPositionViewPosition__m_getY_0 i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ViewPosition__m_getY_0 this) - (jm_getYP_0 (StaticTileLayerIntoPositionViewPosition__sget_tiledLayer))))
# jsig StaticTileLayerIntoPositionViewPosition__m_getZ_0 i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__m_getZ_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((ViewPosition__m_getZ_0 this) - (jm_getZP_0 (StaticTileLayerIntoPositionViewPosition__sget_tiledLayer))))
# jsig StaticTileLayerIntoPositionViewPosition__s_setTiledLayer_1__pO i64 -> i64
fn StaticTileLayerIntoPositionViewPosition__s_setTiledLayer_1__pO (p_tiledLayer)
    returning i64
    let p_tiledLayer = (jI p_tiledLayer)
    (StaticTileLayerIntoPositionViewPosition__clinit)
    local l_tiledLayer : i64 = p_tiledLayer
    (StaticTileLayerIntoPositionViewPosition__sset_tiledLayer (deref l_tiledLayer))
    return 0:i64

