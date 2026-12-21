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
# jclass BasicGeographicMapFactory extends Object
global BasicGeographicMapFactory__sinit = 0:i64
# jsig BasicGeographicMapFactory__clinit -> i64
fn BasicGeographicMapFactory__clinit ()
    returning i64
    if ((deref BasicGeographicMapFactory__sinit) != 0:i64)
        return 0:i64
    BasicGeographicMapFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicGeographicMapFactory__initFields i64 -> i64
fn BasicGeographicMapFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicGeographicMapFactory__init_0 i64 -> i64
fn BasicGeographicMapFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicGeographicMapFactory__initFields this)
# jsig BasicGeographicMapFactory__new_0 -> i64
fn BasicGeographicMapFactory__new_0 ()
    returning i64
    (BasicGeographicMapFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGeographicMapFactory) (deref jsize_BasicGeographicMapFactory))
    (BasicGeographicMapFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGeographicMapFactory__m_getInstance_5__pOOOOO__xRaceTrackInfo_RaceTrackData_AllBinaryTiledLayerFactoryInterface_GeographicMapCellPositionFactoryInterface_GeographicMapCellTypeFactory i64 i64 i64 i64 i64 i64 -> i64
fn BasicGeographicMapFactory__m_getInstance_5__pOOOOO__xRaceTrackInfo_RaceTrackData_AllBinaryTiledLayerFactoryInterface_GeographicMapCellPositionFactoryInterface_GeographicMapCellTypeFactory (this p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellTypeFactory)
    returning i64
    let this = (jI this)
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    let p_tiledLayerFactoryInterface = (jI p_tiledLayerFactoryInterface)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    local l_raceTrackInfo : i64 = p_raceTrackInfo
    local l_raceTrackData : i64 = p_raceTrackData
    local l_tiledLayerFactoryInterface : i64 = p_tiledLayerFactoryInterface
    local l_geographicMapCellPositionFactoryInterface : i64 = p_geographicMapCellPositionFactoryInterface
    local l_geographicMapCellTypeFactory : i64 = p_geographicMapCellTypeFactory
    return (BasicGeographicMap__new_9 (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (ji ((ji ((jm_intValue_0 (jm_getId_0 (deref l_raceTrackInfo))) + 100:i64)) + 1:i64))) (jm_getName_0 (deref l_raceTrackInfo)) (jm_getCellTypeIdToGeographicMapCellTypeArray_0 (deref l_raceTrackData)) (jm_getMiniInstance_1__hO__xRaceTrackData (deref l_tiledLayerFactoryInterface) (deref l_raceTrackData)) (jgetf_CLEAR_COLOR (BasicColorFactory__s_getInstance_0)) (jgetf_CLEAR_COLOR (BasicColorFactory__s_getInstance_0)) (deref l_geographicMapCellPositionFactoryInterface) (GeographicMapCellPositionBaseFactory__new_0) (deref l_geographicMapCellTypeFactory))

