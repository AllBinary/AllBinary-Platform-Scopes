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
# jpackage org.allbinary.game.view
# jclass TileLayerPositionIntoViewPositionUtil extends Object
global TileLayerPositionIntoViewPositionUtil__sinit = 0:i64
# jsig TileLayerPositionIntoViewPositionUtil__clinit -> i64
fn TileLayerPositionIntoViewPositionUtil__clinit ()
    returning i64
    if ((deref TileLayerPositionIntoViewPositionUtil__sinit) != 0:i64)
        return 0:i64
    TileLayerPositionIntoViewPositionUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TileLayerPositionIntoViewPositionUtil__initFields i64 -> i64
fn TileLayerPositionIntoViewPositionUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TileLayerPositionIntoViewPositionUtil__init_0 i64 -> i64
fn TileLayerPositionIntoViewPositionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TileLayerPositionIntoViewPositionUtil__initFields this)
# jsig TileLayerPositionIntoViewPositionUtil__new_0 -> i64
fn TileLayerPositionIntoViewPositionUtil__new_0 ()
    returning i64
    (TileLayerPositionIntoViewPositionUtil__clinit)
    local this : i64 = (jnew (deref jcid_TileLayerPositionIntoViewPositionUtil) (deref jsize_TileLayerPositionIntoViewPositionUtil))
    (TileLayerPositionIntoViewPositionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TileLayerPositionIntoViewPositionUtil__s_init_2__pOO i64 i64 -> i64
fn TileLayerPositionIntoViewPositionUtil__s_init_2__pOO (p_gameCanvasInterface p_viewPosition)
    returning i64
    let p_gameCanvasInterface = (jI p_gameCanvasInterface)
    let p_viewPosition = (jI p_viewPosition)
    (TileLayerPositionIntoViewPositionUtil__clinit)
    local l_gameCanvasInterface : i64 = p_gameCanvasInterface
    local l_viewPosition : i64 = p_viewPosition
    local l_geographicMapCompositeInterface : i64 = (jm_getLayerManager_0 (deref l_gameCanvasInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapInterface : i64 = (jr_aget (jm_getGeographicMapInterface_0 (deref l_geographicMapCompositeInterface)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTiledLayer_1__hO__xAllBinaryTiledLayer (deref l_viewPosition) (deref l_tiledLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

