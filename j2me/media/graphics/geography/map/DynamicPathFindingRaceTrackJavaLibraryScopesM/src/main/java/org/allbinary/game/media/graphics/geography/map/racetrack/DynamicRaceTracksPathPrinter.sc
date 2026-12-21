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
# jpackage org.allbinary.game.media.graphics.geography.map.racetrack
# jclass DynamicRaceTracksPathPrinter extends RaceTracksPathPrinter
# jfield DynamicRaceTracksPathPrinter logUtil
global DynamicRaceTracksPathPrinter__sinit = 0:i64
# jsig DynamicRaceTracksPathPrinter__clinit -> i64
fn DynamicRaceTracksPathPrinter__clinit ()
    returning i64
    if ((deref DynamicRaceTracksPathPrinter__sinit) != 0:i64)
        return 0:i64
    DynamicRaceTracksPathPrinter__sinit = 1:i64
    (RaceTracksPathPrinter__clinit)
    return 0:i64
# jsig DynamicRaceTracksPathPrinter__initFields i64 -> i64
fn DynamicRaceTracksPathPrinter__initFields (this)
    returning i64
    let this = (jI this)
    (DynamicRaceTracksPathPrinter__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DynamicRaceTracksPathPrinter__init_0 i64 -> i64
fn DynamicRaceTracksPathPrinter__init_0 (this)
    returning i64
    let this = (jI this)
    (RaceTracksPathPrinter__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DynamicRaceTracksPathPrinter__initFields this)
# jsig DynamicRaceTracksPathPrinter__new_0 -> i64
fn DynamicRaceTracksPathPrinter__new_0 ()
    returning i64
    (DynamicRaceTracksPathPrinter__clinit)
    local this : i64 = (jnew (deref jcid_DynamicRaceTracksPathPrinter) (deref jsize_DynamicRaceTracksPathPrinter))
    (DynamicRaceTracksPathPrinter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DynamicRaceTracksPathPrinter__m_printAllPaths_3__pOOI__xRaceTrackGeographicMapInterfaceFactoryInterface_PathFindingInfo_int i64 i64 i64 i64 -> i64
fn DynamicRaceTracksPathPrinter__m_printAllPaths_3__pOOI__xRaceTrackGeographicMapInterfaceFactoryInterface_PathFindingInfo_int (this p_raceTrackGeographicMapInterfaceFactoryInterface p_pathFindingInfo p_size)
    returning i64
    let this = (jI this)
    let p_raceTrackGeographicMapInterfaceFactoryInterface = (jI p_raceTrackGeographicMapInterfaceFactoryInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_size = (jI p_size)
    local l_raceTrackGeographicMapInterfaceFactoryInterface : i64 = p_raceTrackGeographicMapInterfaceFactoryInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_size : i64 = p_size
    loop ()
        local l_index : i64 = 0:i64
        local jfirst_N70585 : bool = true
        loop ()
            if (not (deref jfirst_N70585))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70585 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_geographicMapInterface : i64 = (jm_getTrackInstance_1__hU (deref l_raceTrackGeographicMapInterfaceFactoryInterface) (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_list : i64 = (jm_createList_4__hOUOI (PathGenerator__s_getInstance_0) (deref l_geographicMapInterface) (RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0) (deref l_pathFindingInfo) 10:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_println (jr_concat (jr_str "Track ") (jr_strOfLong (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_printPaths_1__hO__xBasicArrayList this (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (DynamicRaceTracksPathPrinter__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_PROCESS (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

