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
# jclass RaceTrackGeographicMap extends BaseRaceTrackGeographicMap
# jfield RaceTrackGeographicMap customMapGenerator
global RaceTrackGeographicMap__sinit = 0:i64
# jsig RaceTrackGeographicMap__clinit -> i64
fn RaceTrackGeographicMap__clinit ()
    returning i64
    if ((deref RaceTrackGeographicMap__sinit) != 0:i64)
        return 0:i64
    RaceTrackGeographicMap__sinit = 1:i64
    (BaseRaceTrackGeographicMap__clinit)
    return 0:i64
# jsig RaceTrackGeographicMap__initFields i64 -> i64
fn RaceTrackGeographicMap__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackGeographicMap__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RaceTrackGeographicMap__init_7 (this p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory p_customMapGeneratorBaseFactory)
    returning i64
    let this = (jI this)
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    let p_tiledLayerFactoryInterface = (jI p_tiledLayerFactoryInterface)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellPositionBaseFactory = (jI p_geographicMapCellPositionBaseFactory)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    let p_customMapGeneratorBaseFactory = (jI p_customMapGeneratorBaseFactory)
    local l_raceTrackInfo : i64 = p_raceTrackInfo
    local l_raceTrackData : i64 = p_raceTrackData
    local l_tiledLayerFactoryInterface : i64 = p_tiledLayerFactoryInterface
    local l_geographicMapCellPositionFactoryInterface : i64 = p_geographicMapCellPositionFactoryInterface
    local l_geographicMapCellPositionBaseFactory : i64 = p_geographicMapCellPositionBaseFactory
    local l_geographicMapCellTypeFactory : i64 = p_geographicMapCellTypeFactory
    local l_customMapGeneratorBaseFactory : i64 = p_customMapGeneratorBaseFactory
    (BaseRaceTrackGeographicMap__init_7 this (deref l_raceTrackInfo) (deref l_raceTrackData) (jm_getInstance_2__hOO__xRaceTrackInfo_RaceTrackData (deref l_tiledLayerFactoryInterface) (deref l_raceTrackInfo) (deref l_raceTrackData)) (jm_getInstance_5__hOOOOO__xRaceTrackInfo_RaceTrackData_AllBinaryTiledLayerFactoryInterface_GeographicMapCellPositionFactoryInterface_GeographicMapCellTypeFactory (BasicGeographicMapFactory__new_0) (deref l_raceTrackInfo) (deref l_raceTrackData) (deref l_tiledLayerFactoryInterface) (deref l_geographicMapCellPositionFactoryInterface) (deref l_geographicMapCellTypeFactory)) (deref l_geographicMapCellPositionFactoryInterface) (deref l_geographicMapCellPositionBaseFactory) (deref l_geographicMapCellTypeFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMap__initFields this)
    (RaceTrackGeographicMap__uset_customMapGenerator this (jm_create_1__hO (deref l_customMapGeneratorBaseFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackGeographicMap__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RaceTrackGeographicMap__new_7 (p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory p_customMapGeneratorBaseFactory)
    returning i64
    let p_raceTrackInfo = (jI p_raceTrackInfo)
    let p_raceTrackData = (jI p_raceTrackData)
    let p_tiledLayerFactoryInterface = (jI p_tiledLayerFactoryInterface)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellPositionBaseFactory = (jI p_geographicMapCellPositionBaseFactory)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    let p_customMapGeneratorBaseFactory = (jI p_customMapGeneratorBaseFactory)
    (RaceTrackGeographicMap__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackGeographicMap) (deref jsize_RaceTrackGeographicMap))
    (RaceTrackGeographicMap__init_7 (deref this) p_raceTrackInfo p_raceTrackData p_tiledLayerFactoryInterface p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory p_customMapGeneratorBaseFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackGeographicMap__m_getCustomMapGenerator_0 i64 -> i64
fn RaceTrackGeographicMap__m_getCustomMapGenerator_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackGeographicMap__uget_customMapGenerator this)
# jsig RaceTrackGeographicMap__m_isValid_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn RaceTrackGeographicMap__m_isValid_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_customMapArray : i64 = (jm_getCustomMapArray_0 (RaceTrackGeographicMap__uget_customMapGenerator this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getColumn_0 (deref l_geographicMapCellPosition)) >= (jr_alen (jr_aget (deref l_customMapArray) 0:i64)))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Column: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_getColumn_0 (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " not in: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jr_alen (jr_aget (deref l_customMapArray) 0:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (RaceTrackGeographicMap__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (RaceTrackGeographicMap__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getColumn_0 (deref l_geographicMapCellPosition)) == (jr_alen (jr_aget (deref l_customMapArray) 0:i64)))))
            return 1:i64
        else
            return 0:i64
    else
        if (jt (jb ((jm_getRow_0 (deref l_geographicMapCellPosition)) > (jr_alen (deref l_customMapArray)))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Row: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jm_getRow_0 (deref l_geographicMapCellPosition)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " not in: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jr_alen (deref l_customMapArray)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (RaceTrackGeographicMap__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (RaceTrackGeographicMap__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jm_getRow_0 (deref l_geographicMapCellPosition)) == (jr_alen (deref l_customMapArray)))))
                return 1:i64
            else
                return 0:i64
        _;
    return 1:i64

