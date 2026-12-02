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
# jclass NormalRaceTrackGeographicMapCellTypeFactory extends RaceTrackGeographicMapCellTypeFactory
global NormalRaceTrackGeographicMapCellTypeFactory__sinit = 0:i64
global NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC = 0:i64
# jsig NormalRaceTrackGeographicMapCellTypeFactory__sget_instanceC -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__sget_instanceC ()
    returning i64
    (NormalRaceTrackGeographicMapCellTypeFactory__clinit)
    return (deref NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC)
# jsig NormalRaceTrackGeographicMapCellTypeFactory__sset_instanceC i64 -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (NormalRaceTrackGeographicMapCellTypeFactory__clinit)
    NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    return v
# jsig NormalRaceTrackGeographicMapCellTypeFactory__clinit -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref NormalRaceTrackGeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    NormalRaceTrackGeographicMapCellTypeFactory__sinit = 1:i64
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    NormalRaceTrackGeographicMapCellTypeFactory__sv_instanceC = (NormalRaceTrackGeographicMapCellTypeFactory__new_0)
    return 0:i64
# jsig NormalRaceTrackGeographicMapCellTypeFactory__initFields i64 -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NormalRaceTrackGeographicMapCellTypeFactory__s_getInstance_0 -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__s_getInstance_0 ()
    returning i64
    (NormalRaceTrackGeographicMapCellTypeFactory__clinit)
    return (NormalRaceTrackGeographicMapCellTypeFactory__sget_instanceC)
# jsig NormalRaceTrackGeographicMapCellTypeFactory__init_0 i64 -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (RaceTrackGeographicMapCellTypeFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NormalRaceTrackGeographicMapCellTypeFactory__initFields this)
    (NormalRaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE this (jgetf_EMPTY_CELL_TYPE (EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NormalRaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE this (NormalRaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE this))
    (NormalRaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE this (NormalRaceTrackGeographicMapCellTypeFactory__uget_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE this))
    return 0:i64
# jsig NormalRaceTrackGeographicMapCellTypeFactory__new_0 -> i64
fn NormalRaceTrackGeographicMapCellTypeFactory__new_0 ()
    returning i64
    (NormalRaceTrackGeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_NormalRaceTrackGeographicMapCellTypeFactory) (deref jsize_NormalRaceTrackGeographicMapCellTypeFactory))
    (NormalRaceTrackGeographicMapCellTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

