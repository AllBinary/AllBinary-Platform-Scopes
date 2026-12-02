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
# jclass RaceTrackGeographicMapCellType extends GeographicMapCellType
# jfield RaceTrackGeographicMapCellType name travelCost
global RaceTrackGeographicMapCellType__sinit = 0:i64
# jsig RaceTrackGeographicMapCellType__clinit -> i64
fn RaceTrackGeographicMapCellType__clinit ()
    returning i64
    if ((deref RaceTrackGeographicMapCellType__sinit) != 0:i64)
        return 0:i64
    RaceTrackGeographicMapCellType__sinit = 1:i64
    (GeographicMapCellType__clinit)
    return 0:i64
# jsig RaceTrackGeographicMapCellType__initFields i64 -> i64
fn RaceTrackGeographicMapCellType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackGeographicMapCellType__init_4 i64 i64 i64 i64 i64 -> i64
fn RaceTrackGeographicMapCellType__init_4 (this p_name p_type p_travelCost p_reset)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    let p_travelCost = (jI p_travelCost)
    let p_reset = (jI p_reset)
    local l_name : i64 = p_name
    local l_type : i64 = p_type
    local l_travelCost : i64 = p_travelCost
    local l_reset : i64 = p_reset
    (GeographicMapCellType__init_2 this (deref l_type) (deref l_reset))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RaceTrackGeographicMapCellType__initFields this)
    (RaceTrackGeographicMapCellType__uset_name this (deref l_name))
    (RaceTrackGeographicMapCellType__uset_travelCost this (deref l_travelCost))
    return 0:i64
# jsig RaceTrackGeographicMapCellType__new_4 i64 i64 i64 i64 -> i64
fn RaceTrackGeographicMapCellType__new_4 (p_name p_type p_travelCost p_reset)
    returning i64
    let p_name = (jI p_name)
    let p_type = (jI p_type)
    let p_travelCost = (jI p_travelCost)
    let p_reset = (jI p_reset)
    (RaceTrackGeographicMapCellType__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackGeographicMapCellType) (deref jsize_RaceTrackGeographicMapCellType))
    (RaceTrackGeographicMapCellType__init_4 (deref this) p_name p_type p_travelCost p_reset)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackGeographicMapCellType__m_getTravelCost_0 i64 -> i64
fn RaceTrackGeographicMapCellType__m_getTravelCost_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackGeographicMapCellType__uget_travelCost this)

