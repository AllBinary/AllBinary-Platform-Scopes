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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass TiledLayerFactory extends Object
global TiledLayerFactory__sinit = 0:i64
# jsig TiledLayerFactory__clinit -> i64
fn TiledLayerFactory__clinit ()
    returning i64
    if ((deref TiledLayerFactory__sinit) != 0:i64)
        return 0:i64
    TiledLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TiledLayerFactory__initFields i64 -> i64
fn TiledLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TiledLayerFactory__init_0 i64 -> i64
fn TiledLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TiledLayerFactory__initFields this)
# jsig TiledLayerFactory__new_0 -> i64
fn TiledLayerFactory__new_0 ()
    returning i64
    (TiledLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_TiledLayerFactory) (deref jsize_TiledLayerFactory))
    (TiledLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TiledLayerFactory__m_getInstance_1__pO__xRaceTrackData i64 i64 -> i64
fn TiledLayerFactory__m_getInstance_1__pO__xRaceTrackData (this p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackData : i64 = p_raceTrackData
    local l_mapArray : i64 = (jm_getMapArray_0 (deref l_raceTrackData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TiledLayer__new_5 (jr_alen (jr_aget (deref l_mapArray) 0:i64)) (jr_alen (deref l_mapArray)) (jm_getTileSetImage_0 (deref l_raceTrackData)) (jm_getCellWidth_0 (deref l_raceTrackData)) (jm_getCellHeight_0 (deref l_raceTrackData)))
# jsig TiledLayerFactory__m_getMiniInstance_1__pO__xRaceTrackData i64 i64 -> i64
fn TiledLayerFactory__m_getMiniInstance_1__pO__xRaceTrackData (this p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackData : i64 = p_raceTrackData
    local l_mapArray : i64 = (jm_getMapArray_0 (deref l_raceTrackData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TiledLayer__new_5 (jr_alen (jr_aget (deref l_mapArray) 0:i64)) (jr_alen (deref l_mapArray)) (jm_getMiniTileSetImage_0 (deref l_raceTrackData)) (jm_getMiniCellWidth_0 (deref l_raceTrackData)) (jm_getMiniCellHeight_0 (deref l_raceTrackData)))

