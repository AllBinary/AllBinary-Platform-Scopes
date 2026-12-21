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
# jclass BaseRaceTrackGeographicMap extends BasicGeographicMap implements RaceTrackGeographicMapInterface
# jfield BaseRaceTrackGeographicMap logUtil raceTrackInfo raceTrackData miniGeographicMap
global BaseRaceTrackGeographicMap__sinit = 0:i64
# jsig BaseRaceTrackGeographicMap__clinit -> i64
fn BaseRaceTrackGeographicMap__clinit ()
    returning i64
    if ((deref BaseRaceTrackGeographicMap__sinit) != 0:i64)
        return 0:i64
    BaseRaceTrackGeographicMap__sinit = 1:i64
    (BasicGeographicMap__clinit)
    return 0:i64
# jsig BaseRaceTrackGeographicMap__initFields i64 -> i64
fn BaseRaceTrackGeographicMap__initFields (this)
    returning i64
    let this = (jI this)
    (BaseRaceTrackGeographicMap__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseRaceTrackGeographicMap__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BaseRaceTrackGeographicMap__init_7 (this p_raceTrackInfo p_raceTrackData p_tiledLayer p_miniGeographicMap p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory)
    returning i64
    let this = (jI this)
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_miniGeographicMap = (jI p_miniGeographicMap)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellPositionBaseFactory = (jI p_geographicMapCellPositionBaseFactory)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    local l_raceTrackInfo : i64 = p_raceTrackInfo
    local l_raceTrackData : i64 = p_raceTrackData
    local l_tiledLayer : i64 = p_tiledLayer
    local l_miniGeographicMap : i64 = p_miniGeographicMap
    local l_geographicMapCellPositionFactoryInterface : i64 = p_geographicMapCellPositionFactoryInterface
    local l_geographicMapCellPositionBaseFactory : i64 = p_geographicMapCellPositionBaseFactory
    local l_geographicMapCellTypeFactory : i64 = p_geographicMapCellTypeFactory
    (BasicGeographicMap__init_9 this (jm_getId_0 (deref l_raceTrackInfo)) (jm_getName_0 (deref l_raceTrackInfo)) (jm_getCellTypeIdToGeographicMapCellTypeArray_0 (deref l_raceTrackData)) (deref l_tiledLayer) (jm_getForegroundBasicColor_0 (deref l_raceTrackInfo)) (jm_getBackgroundBasicColor_0 (deref l_raceTrackInfo)) (deref l_geographicMapCellPositionFactoryInterface) (deref l_geographicMapCellPositionBaseFactory) (deref l_geographicMapCellTypeFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseRaceTrackGeographicMap__initFields this)
    (BaseRaceTrackGeographicMap__uset_raceTrackInfo this (deref l_raceTrackInfo))
    (BaseRaceTrackGeographicMap__uset_raceTrackData this (deref l_raceTrackData))
    (BaseRaceTrackGeographicMap__uset_miniGeographicMap this (deref l_miniGeographicMap))
    local l_miniTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (BaseRaceTrackGeographicMap__uget_miniGeographicMap this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getColumns_0 (deref l_miniTiledLayer)) != (jm_getColumns_0 (jm_getGeographicMapCellPositionFactory_0 this)))))
        local l_error : i64 = (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "RaceTrackMap has incorrect Mini Map columns: ")) (jm_getColumns_0 (deref l_miniTiledLayer))) (jr_str " != ")) (jm_getColumns_0 (jm_getGeographicMapCellPositionFactory_0 this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (BaseRaceTrackGeographicMap__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (Exception__new_1 (deref l_error)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getRows_0 (deref l_miniTiledLayer)) != (jm_getRows_0 (jm_getGeographicMapCellPositionFactory_0 this)))))
        local l_error : i64 = (jr_str "RaceTrackMap has incorrect Mini Map rows")
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (BaseRaceTrackGeographicMap__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (Exception__new_1 (deref l_error)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig BaseRaceTrackGeographicMap__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BaseRaceTrackGeographicMap__new_7 (p_raceTrackInfo p_raceTrackData p_tiledLayer p_miniGeographicMap p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory)
    returning i64
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_miniGeographicMap = (jI p_miniGeographicMap)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellPositionBaseFactory = (jI p_geographicMapCellPositionBaseFactory)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    (BaseRaceTrackGeographicMap__clinit)
    local this : i64 = (jnew (deref jcid_BaseRaceTrackGeographicMap) (deref jsize_BaseRaceTrackGeographicMap))
    (BaseRaceTrackGeographicMap__init_7 (deref this) p_raceTrackInfo p_raceTrackData p_tiledLayer p_miniGeographicMap p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseRaceTrackGeographicMap__m_getRaceTrackInfo_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getRaceTrackInfo_0 (this)
    returning i64
    let this = (jI this)
    return (BaseRaceTrackGeographicMap__uget_raceTrackInfo this)
# jsig BaseRaceTrackGeographicMap__m_setRaceTrackInfo_1__pO__xRaceTrackInfo i64 i64 -> i64
fn BaseRaceTrackGeographicMap__m_setRaceTrackInfo_1__pO__xRaceTrackInfo (this p_aRaceTrackInfo)
    returning i64
    let this = (jI this)
    let p_aRaceTrackInfo = (jI p_aRaceTrackInfo)
    local l_aRaceTrackInfo : i64 = p_aRaceTrackInfo
    (BaseRaceTrackGeographicMap__uset_raceTrackInfo this (deref l_aRaceTrackInfo))
    return 0:i64
# jsig BaseRaceTrackGeographicMap__m_setMiniBasicGeographicMap_1__pO__xBasicGeographicMap i64 i64 -> i64
fn BaseRaceTrackGeographicMap__m_setMiniBasicGeographicMap_1__pO__xBasicGeographicMap (this p_miniBasicGeographicMap)
    returning i64
    let this = (jI this)
    let p_miniBasicGeographicMap = (jI p_miniBasicGeographicMap)
    local l_miniBasicGeographicMap : i64 = p_miniBasicGeographicMap
    (BaseRaceTrackGeographicMap__uset_miniGeographicMap this (deref l_miniBasicGeographicMap))
    return 0:i64
# jsig BaseRaceTrackGeographicMap__m_getMiniBasicGeographicMap_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getMiniBasicGeographicMap_0 (this)
    returning i64
    let this = (jI this)
    return (BaseRaceTrackGeographicMap__uget_miniGeographicMap this)
# jsig BaseRaceTrackGeographicMap__m_getRaceTrackData_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getRaceTrackData_0 (this)
    returning i64
    let this = (jI this)
    return (BaseRaceTrackGeographicMap__uget_raceTrackData this)
# jsig BaseRaceTrackGeographicMap__m_setRaceTrackData_1__pO__xRaceTrackData i64 i64 -> i64
fn BaseRaceTrackGeographicMap__m_setRaceTrackData_1__pO__xRaceTrackData (this p_raceTrackData)
    returning i64
    let this = (jI this)
    let p_raceTrackData = (jI p_raceTrackData)
    local l_raceTrackData : i64 = p_raceTrackData
    (BaseRaceTrackGeographicMap__uset_raceTrackData this (deref l_raceTrackData))
    return 0:i64
# jsig BaseRaceTrackGeographicMap__m_getId_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__m_getId_0 this)
# jsig BaseRaceTrackGeographicMap__m_getName_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__m_getName_0 this)
# jsig BaseRaceTrackGeographicMap__m_reset_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (BasicGeographicMap__m_reset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseRaceTrackGeographicMap__m_getAllBinaryTiledLayer_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getAllBinaryTiledLayer_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__m_getAllBinaryTiledLayer_0 this)
# jsig BaseRaceTrackGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI i64 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI (this p_cellTypeId)
    returning i64
    let this = (jI this)
    let p_cellTypeId = (jI p_cellTypeId)
    local l_cellTypeId : i64 = p_cellTypeId
    return (BasicGeographicMap__m_getCellTypeFromMapCellTypeInt_1__hI this (deref l_cellTypeId))
# jsig BaseRaceTrackGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    return (BasicGeographicMap__m_getCellTypeAt_1__hO__xGeographicMapCellPosition this (deref l_cellPosition))
# jsig BaseRaceTrackGeographicMap__m_getForegroundBasicColor_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__m_getForegroundBasicColor_0 this)
# jsig BaseRaceTrackGeographicMap__m_getBackgroundBasicColor_0 i64 -> i64
fn BaseRaceTrackGeographicMap__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__m_getBackgroundBasicColor_0 this)

