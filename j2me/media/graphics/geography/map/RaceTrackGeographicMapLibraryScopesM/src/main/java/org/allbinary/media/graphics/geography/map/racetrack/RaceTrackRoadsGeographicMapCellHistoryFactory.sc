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
# jclass RaceTrackRoadsGeographicMapCellHistoryFactory extends Object
global RaceTrackRoadsGeographicMapCellHistoryFactory__sinit = 0:i64
global RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory = 0:i64
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__sget_geographicMapCellHistory -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__sget_geographicMapCellHistory ()
    returning i64
    (RaceTrackRoadsGeographicMapCellHistoryFactory__clinit)
    return (deref RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory)
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__sset_geographicMapCellHistory i64 -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__sset_geographicMapCellHistory (v)
    returning i64
    let v = (jI v)
    (RaceTrackRoadsGeographicMapCellHistoryFactory__clinit)
    RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory = v
    return v
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__clinit -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__clinit ()
    returning i64
    if ((deref RaceTrackRoadsGeographicMapCellHistoryFactory__sinit) != 0:i64)
        return 0:i64
    RaceTrackRoadsGeographicMapCellHistoryFactory__sinit = 1:i64
    (Object__clinit)
    RaceTrackRoadsGeographicMapCellHistoryFactory__sv_geographicMapCellHistory = (GeographicMapCellHistory__new_0)
    return 0:i64
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__initFields i64 -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__init_0 i64 -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackRoadsGeographicMapCellHistoryFactory__initFields this)
    return 0:i64
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__new_0 -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__new_0 ()
    returning i64
    (RaceTrackRoadsGeographicMapCellHistoryFactory__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackRoadsGeographicMapCellHistoryFactory) (deref jsize_RaceTrackRoadsGeographicMapCellHistoryFactory))
    (RaceTrackRoadsGeographicMapCellHistoryFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0 -> i64
fn RaceTrackRoadsGeographicMapCellHistoryFactory__s_getInstance_0 ()
    returning i64
    (RaceTrackRoadsGeographicMapCellHistoryFactory__clinit)
    return (RaceTrackRoadsGeographicMapCellHistoryFactory__sget_geographicMapCellHistory)

