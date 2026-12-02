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
# jclass EmptyRaceRaceTrackGeographicMapCellTypeFactory extends RaceTrackGeographicMapCellTypeFactory
global EmptyRaceRaceTrackGeographicMapCellTypeFactory__sinit = 0:i64
global EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC = 0:i64
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__sget_instanceC -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__sget_instanceC ()
    returning i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit)
    return (deref EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC)
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__sset_instanceC i64 -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit)
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC = v
    return v
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit ()
    returning i64
    if ((deref EmptyRaceRaceTrackGeographicMapCellTypeFactory__sinit) != 0:i64)
        return 0:i64
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__sinit = 1:i64
    (RaceTrackGeographicMapCellTypeFactory__clinit)
    EmptyRaceRaceTrackGeographicMapCellTypeFactory__sv_instanceC = (EmptyRaceRaceTrackGeographicMapCellTypeFactory__new_0)
    return 0:i64
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__initFields i64 -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0 -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__s_getInstance_0 ()
    returning i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit)
    return (EmptyRaceRaceTrackGeographicMapCellTypeFactory__sget_instanceC)
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__init_0 i64 -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (RaceTrackGeographicMapCellTypeFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__initFields this)
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__uset_EMPTY_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jgetf_EMPTY (deref l_commonStrings)) 0:i64 (jgetf_MAX_NODE_COST (PathFindingNodeCostInfoData__s_getInstance_0)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__uset_EASY_CELL_TYPE this (RaceTrackGeographicMapCellType__new_4 (jr_str "Easy") 19:i64 1:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__uset_FINISH_LINE_ROAD_CELL_TYPE this (EmptyRaceRaceTrackGeographicMapCellTypeFactory__uget_DEFAULT_FINISH_LINE_ROAD_CELL_TYPE this))
    return 0:i64
# jsig EmptyRaceRaceTrackGeographicMapCellTypeFactory__new_0 -> i64
fn EmptyRaceRaceTrackGeographicMapCellTypeFactory__new_0 ()
    returning i64
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_EmptyRaceRaceTrackGeographicMapCellTypeFactory) (deref jsize_EmptyRaceRaceTrackGeographicMapCellTypeFactory))
    (EmptyRaceRaceTrackGeographicMapCellTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

