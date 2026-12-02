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
# jclass RaceTrackGeographicMapCellTypes extends Object
# jfield RaceTrackGeographicMapCellTypes BOTTOM_LEFT_TURN_ROAD_CELL_TYPE BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE TOP_LEFT_TURN_ROAD_CELL_TYPE TOP_RIGHT_TURN_ROAD_CELL_TYPE HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE VERTICAL_STRAIGHT_ROAD_CELL_TYPE START_LINE_ROAD_CELL_TYPE DEFAULT_FINISH_LINE_ROAD_CELL_TYPE
global RaceTrackGeographicMapCellTypes__sinit = 0:i64
global RaceTrackGeographicMapCellTypes__sv_instance = 0:i64
# jsig RaceTrackGeographicMapCellTypes__sget_instance -> i64
fn RaceTrackGeographicMapCellTypes__sget_instance ()
    returning i64
    (RaceTrackGeographicMapCellTypes__clinit)
    return (deref RaceTrackGeographicMapCellTypes__sv_instance)
# jsig RaceTrackGeographicMapCellTypes__sset_instance i64 -> i64
fn RaceTrackGeographicMapCellTypes__sset_instance (v)
    returning i64
    let v = (jI v)
    (RaceTrackGeographicMapCellTypes__clinit)
    RaceTrackGeographicMapCellTypes__sv_instance = v
    return v
# jsig RaceTrackGeographicMapCellTypes__clinit -> i64
fn RaceTrackGeographicMapCellTypes__clinit ()
    returning i64
    if ((deref RaceTrackGeographicMapCellTypes__sinit) != 0:i64)
        return 0:i64
    RaceTrackGeographicMapCellTypes__sinit = 1:i64
    (Object__clinit)
    RaceTrackGeographicMapCellTypes__sv_instance = (RaceTrackGeographicMapCellTypes__new_0)
    return 0:i64
# jsig RaceTrackGeographicMapCellTypes__initFields i64 -> i64
fn RaceTrackGeographicMapCellTypes__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackGeographicMapCellTypes__s_getInstance_0 -> i64
fn RaceTrackGeographicMapCellTypes__s_getInstance_0 ()
    returning i64
    (RaceTrackGeographicMapCellTypes__clinit)
    return (RaceTrackGeographicMapCellTypes__sget_instance)
# jsig RaceTrackGeographicMapCellTypes__init_0 i64 -> i64
fn RaceTrackGeographicMapCellTypes__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__initFields this)
    (RaceTrackGeographicMapCellTypes__uset_BOTTOM_LEFT_TURN_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Bottom Left Turn") 1:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Bottom Right Turn") 2:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_TOP_LEFT_TURN_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Top Left Turn") 3:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_TOP_RIGHT_TURN_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Top Right Turne") 4:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Horizontal Straight") 5:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_VERTICAL_STRAIGHT_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Vertical Straight") 6:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_START_LINE_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Start Line") 7:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypes__uset_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Finish Line") 8:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackGeographicMapCellTypes__new_0 -> i64
fn RaceTrackGeographicMapCellTypes__new_0 ()
    returning i64
    (RaceTrackGeographicMapCellTypes__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackGeographicMapCellTypes) (deref jsize_RaceTrackGeographicMapCellTypes))
    (RaceTrackGeographicMapCellTypes__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

