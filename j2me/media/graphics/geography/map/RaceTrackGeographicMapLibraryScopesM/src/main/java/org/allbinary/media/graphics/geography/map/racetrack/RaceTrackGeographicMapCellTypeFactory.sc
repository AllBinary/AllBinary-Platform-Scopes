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
# jclass RaceTrackGeographicMapCellTypeFactory extends GeographicMapCellTypeFactory
# jfield RaceTrackGeographicMapCellTypeFactory EMPTY_CELL_TYPE EASY_CELL_TYPE BOTTOM_LEFT_TURN_ROAD_CELL_TYPE BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE TOP_LEFT_TURN_ROAD_CELL_TYPE TOP_RIGHT_TURN_ROAD_CELL_TYPE HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE VERTICAL_STRAIGHT_ROAD_CELL_TYPE START_LINE_ROAD_CELL_TYPE DEFAULT_FINISH_LINE_ROAD_CELL_TYPE FINISH_LINE_ROAD_CELL_TYPE
global RaceTrackGeographicMapCellTypeFactory__sinit = 0:i64
global RaceTrackGeographicMapCellTypeFactory__sv_instanceC = 0:i64
# jsig RaceTrackGeographicMapCellTypeFactory__sget_instanceC -> i64
fn RaceTrackGeographicMapCellTypeFactory__sget_instanceC ()
    returning i64
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    return (deref RaceTrackGeographicMapCellTypeFactory__sv_instanceC)
# jsig RaceTrackGeographicMapCellTypeFactory__sset_instanceC i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    RaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    return v
# jsig RaceTrackGeographicMapCellTypeFactory__clinit -> i64
fn RaceTrackGeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref RaceTrackGeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    RaceTrackGeographicMapCellTypeFactory__sinit = 1:i64
    (GeographicMapCellTypeFactory__clinit)
    RaceTrackGeographicMapCellTypeFactory__sv_instanceC = (RaceTrackGeographicMapCellTypeFactory__new_0)
    return 0:i64
# jsig RaceTrackGeographicMapCellTypeFactory__initFields i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (RaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE this (GeographicMapCellType__new_2 0:i64 -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE this (RaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE this (GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTrackGeographicMapCellTypeFactory__s_getInstance_0 -> i64
fn RaceTrackGeographicMapCellTypeFactory__s_getInstance_0 ()
    returning i64
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    return (RaceTrackGeographicMapCellTypeFactory__sget_instanceC)
# jsig RaceTrackGeographicMapCellTypeFactory__init_0 i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellTypeFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypeFactory__initFields this)
    local l_raceTrackGeographicMapCellTypes : i64 = (RaceTrackGeographicMapCellTypes__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellTypeFactory__uset_BOTTOM_LEFT_TURN_ROAD_CELL_TYPE this (jgetf_BOTTOM_LEFT_TURN_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE this (jgetf_BOTTOM_RIGHT_TURN_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_TOP_LEFT_TURN_ROAD_CELL_TYPE this (jgetf_TOP_LEFT_TURN_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_TOP_RIGHT_TURN_ROAD_CELL_TYPE this (jgetf_TOP_RIGHT_TURN_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE this (jgetf_HORIZONTAL_STRAIGHT_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_VERTICAL_STRAIGHT_ROAD_CELL_TYPE this (jgetf_VERTICAL_STRAIGHT_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_START_LINE_ROAD_CELL_TYPE this (jgetf_START_LINE_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    (RaceTrackGeographicMapCellTypeFactory__uset_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE this (jgetf_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE (deref l_raceTrackGeographicMapCellTypes)))
    return 0:i64
# jsig RaceTrackGeographicMapCellTypeFactory__new_0 -> i64
fn RaceTrackGeographicMapCellTypeFactory__new_0 ()
    returning i64
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackGeographicMapCellTypeFactory) (deref jsize_RaceTrackGeographicMapCellTypeFactory))
    (RaceTrackGeographicMapCellTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackGeographicMapCellTypeFactory__m_getStartType_0 i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__m_getStartType_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getType_0 (RaceTrackGeographicMapCellTypeFactory__uget_START_LINE_ROAD_CELL_TYPE this))
# jsig RaceTrackGeographicMapCellTypeFactory__m_getEndType_0 i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__m_getEndType_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getType_0 (RaceTrackGeographicMapCellTypeFactory__uget_FINISH_LINE_ROAD_CELL_TYPE this))
# jsig RaceTrackGeographicMapCellTypeFactory__m_getEmptyType_0 i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__m_getEmptyType_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getType_0 (RaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE this))
# jsig RaceTrackGeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType i64 i64 -> i64
fn RaceTrackGeographicMapCellTypeFactory__m_isPath_1__pO__xGeographicMapCellType (this p_cellType)
    returning i64
    let this = (jI this)
    let p_cellType = (jI p_cellType)
    local l_cellType : i64 = p_cellType
    if (jt (jb ((jt (jb ((deref l_cellType) != (RaceTrackGeographicMapCellTypeFactory__uget_EMPTY_CELL_TYPE this)))) and (jt (jb ((deref l_cellType) != (RaceTrackGeographicMapCellTypeFactory__uget_EASY_CELL_TYPE this)))))))
        return 1:i64
    return 0:i64

