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
# jclass AllBinaryTiledLayerFactory extends Object implements AllBinaryTiledLayerFactoryInterface
global AllBinaryTiledLayerFactory__sinit = 0:i64
# jsig AllBinaryTiledLayerFactory__clinit -> i64
fn AllBinaryTiledLayerFactory__clinit ()
    returning i64
    if ((deref AllBinaryTiledLayerFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryTiledLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AllBinaryTiledLayerFactory__initFields i64 -> i64
fn AllBinaryTiledLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryTiledLayerFactory__init_0 i64 -> i64
fn AllBinaryTiledLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryTiledLayerFactory__initFields this)
# jsig AllBinaryTiledLayerFactory__new_0 -> i64
fn AllBinaryTiledLayerFactory__new_0 ()
    returning i64
    (AllBinaryTiledLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryTiledLayerFactory) (deref jsize_AllBinaryTiledLayerFactory))
    (AllBinaryTiledLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryTiledLayerFactory__m_getInstance_2__pOO__xRaceTrackInfo_RaceTrackData i64 i64 i64 -> i64
fn AllBinaryTiledLayerFactory__m_getInstance_2__pOO__xRaceTrackInfo_RaceTrackData (this p_raceTrackInfo p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackInfo : i64 = p_raceTrackInfo
    local l_raceTrackData : i64 = p_raceTrackData
    local l_allbinaryTiledLayer : i64 = 0:i64
    local l_tiledLayer : i64 = (jm_getInstance_1__hO__xRaceTrackData (TiledLayerFactory__new_0) (deref l_raceTrackData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_allbinaryTiledLayer = (AllBinaryJ2METiledLayer__new_4 (jm_getId_0 (deref l_raceTrackData)) (deref l_tiledLayer) (jm_getMapArray_0 (deref l_raceTrackData)) (jm_intValue_0 (jgetf_RED (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCells_1__hU (deref l_allbinaryTiledLayer) (jm_getMapArray_0 (deref l_raceTrackData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_allbinaryTiledLayer)
# jsig AllBinaryTiledLayerFactory__m_getMiniInstance_1__pO__xRaceTrackData i64 i64 -> i64
fn AllBinaryTiledLayerFactory__m_getMiniInstance_1__pO__xRaceTrackData (this p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackData : i64 = p_raceTrackData
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getMiniInstance_1__hO__xRaceTrackData (TiledLayerFactory__new_0) (deref l_raceTrackData))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allbinaryTiledLayer : i64 = (AllBinaryJ2METiledLayer__new_4 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (ji ((ji ((jm_intValue_0 (jm_getId_0 (deref l_raceTrackData))) + 100:i64)) + 1:i64))) (deref l_tiledLayer) (jm_getMapArray_0 (deref l_raceTrackData)) (jm_intValue_0 (jgetf_RED (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCells_1__hU (deref l_allbinaryTiledLayer) (jm_getMapArray_0 (deref l_raceTrackData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_allbinaryTiledLayer)

