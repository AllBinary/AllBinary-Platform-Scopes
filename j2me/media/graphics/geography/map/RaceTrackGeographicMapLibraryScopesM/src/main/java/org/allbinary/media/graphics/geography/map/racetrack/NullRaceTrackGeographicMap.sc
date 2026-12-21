#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullRaceTrackGeographicMap extends Object implements RaceTrackGeographicMapInterface
global NullRaceTrackGeographicMap__sinit = 0:i64
global NullRaceTrackGeographicMap__sv_NULL_RACE_TRACK_GEOGRAPHIC_MAP = 0:i64
# jsig NullRaceTrackGeographicMap__sget_NULL_RACE_TRACK_GEOGRAPHIC_MAP -> i64
fn NullRaceTrackGeographicMap__sget_NULL_RACE_TRACK_GEOGRAPHIC_MAP ()
    returning i64
    (NullRaceTrackGeographicMap__clinit)
    return (deref NullRaceTrackGeographicMap__sv_NULL_RACE_TRACK_GEOGRAPHIC_MAP)
# jsig NullRaceTrackGeographicMap__sset_NULL_RACE_TRACK_GEOGRAPHIC_MAP i64 -> i64
fn NullRaceTrackGeographicMap__sset_NULL_RACE_TRACK_GEOGRAPHIC_MAP (v)
    returning i64
    let v = (jI v)
    (NullRaceTrackGeographicMap__clinit)
    NullRaceTrackGeographicMap__sv_NULL_RACE_TRACK_GEOGRAPHIC_MAP = v
    return v
# jsig NullRaceTrackGeographicMap__clinit -> i64
fn NullRaceTrackGeographicMap__clinit ()
    returning i64
    if ((deref NullRaceTrackGeographicMap__sinit) != 0:i64)
        return 0:i64
    NullRaceTrackGeographicMap__sinit = 1:i64
    (Object__clinit)
    NullRaceTrackGeographicMap__sv_NULL_RACE_TRACK_GEOGRAPHIC_MAP = (NullRaceTrackGeographicMap__new_0)
    return 0:i64
# jsig NullRaceTrackGeographicMap__initFields i64 -> i64
fn NullRaceTrackGeographicMap__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRaceTrackGeographicMap__init_0 i64 -> i64
fn NullRaceTrackGeographicMap__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullRaceTrackGeographicMap__initFields this)
# jsig NullRaceTrackGeographicMap__new_0 -> i64
fn NullRaceTrackGeographicMap__new_0 ()
    returning i64
    (NullRaceTrackGeographicMap__clinit)
    local this : i64 = (jnew (deref jcid_NullRaceTrackGeographicMap) (deref jsize_NullRaceTrackGeographicMap))
    (NullRaceTrackGeographicMap__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRaceTrackGeographicMap__m_getId_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getId_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getName_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getName_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_reset_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getAllBinaryTiledLayer_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getAllBinaryTiledLayer_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getCellPositionsAt_3__pOAA__xLayer_GeographicMapCellPositionAA_GeographicMapCellPositionAA i64 i64 i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_getCellPositionsAt_3__pOAA__xLayer_GeographicMapCellPositionAA_GeographicMapCellPositionAA (this p_layer p_currentCellPositionArray p_cellPositionArray)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_currentCellPositionArray = (jI p_currentCellPositionArray)
    let p_cellPositionArray = (jI p_cellPositionArray)
    local l_layer : i64 = p_layer
    local l_currentCellPositionArray : i64 = p_currentCellPositionArray
    local l_cellPositionArray : i64 = p_cellPositionArray
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getCellPositionAtXY_2__pII i64 i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_getCellPositionAtXY_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getCellPositionAtXYNoThrow_2__pII i64 i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_getCellPositionAtXYNoThrow_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI (this p_cellTypeId)
    returning i64
    let this = (jI this)
    let p_cellTypeId = (jI p_cellTypeId)
    local l_cellTypeId : i64 = p_cellTypeId
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getCellTypeAtXY_2__pII i64 i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_getCellTypeAtXY_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getGeographicMapCellPositionFactory_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getGeographicMapCellPositionFactory_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getGeographicMapCellPositionFactoryInterface_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getGeographicMapCellPositionFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getForegroundBasicColor_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getBackgroundBasicColor_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getRaceTrackInfo_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getRaceTrackInfo_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_setRaceTrackInfo_1__pO__xRaceTrackInfo i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_setRaceTrackInfo_1__pO__xRaceTrackInfo (this p_aRaceTrackInfo)
    returning i64
    let this = (jI this)
    let p_aRaceTrackInfo = (jI p_aRaceTrackInfo)
    local l_aRaceTrackInfo : i64 = p_aRaceTrackInfo
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_getRaceTrackData_0 i64 -> i64
fn NullRaceTrackGeographicMap__m_getRaceTrackData_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRaceTrackGeographicMap__m_setRaceTrackData_1__pO__xRaceTrackData i64 i64 -> i64
fn NullRaceTrackGeographicMap__m_setRaceTrackData_1__pO__xRaceTrackData (this p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackData : i64 = p_raceTrackData
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

