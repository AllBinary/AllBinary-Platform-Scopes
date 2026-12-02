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
# jclass CloseLoopRaceTrackGeographicMapCellTypeFactory extends RaceTrackGeographicMapCellTypeFactory
global CloseLoopRaceTrackGeographicMapCellTypeFactory__sinit = 0:i64
global CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC = 0:i64
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__sget_instanceC -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__sget_instanceC ()
    returning i64
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit)
    return (deref CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC)
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__sset_instanceC i64 -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit)
    CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    return v
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref CloseLoopRaceTrackGeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    CloseLoopRaceTrackGeographicMapCellTypeFactory__sinit = 1:i64
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    CloseLoopRaceTrackGeographicMapCellTypeFactory__sv_instanceC = (CloseLoopRaceTrackGeographicMapCellTypeFactory__new_0)
    return 0:i64
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__initFields i64 -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__s_getInstance_0 -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__s_getInstance_0 ()
    returning i64
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit)
    return (CloseLoopRaceTrackGeographicMapCellTypeFactory__sget_instanceC)
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__init_0 i64 -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (RaceTrackGeographicMapCellTypeFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__initFields this)
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE this (jgetf_EMPTY_CELL_TYPE (EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE this (CloseLoopRaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE this))
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE this (CloseLoopRaceTrackGeographicMapCellTypeFactory__uget_START_LINE_ROAD_CELL_TYPE this))
    return 0:i64
# jsig CloseLoopRaceTrackGeographicMapCellTypeFactory__new_0 -> i64
fn CloseLoopRaceTrackGeographicMapCellTypeFactory__new_0 ()
    returning i64
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_CloseLoopRaceTrackGeographicMapCellTypeFactory) (deref jsize_CloseLoopRaceTrackGeographicMapCellTypeFactory))
    (CloseLoopRaceTrackGeographicMapCellTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

