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
# jclass RaceTrackStartPointUtil extends Object
global RaceTrackStartPointUtil__sinit = 0:i64
# jsig RaceTrackStartPointUtil__clinit -> i64
fn RaceTrackStartPointUtil__clinit ()
    returning i64
    if ((deref RaceTrackStartPointUtil__sinit) != 0:i64)
        return 0:i64
    RaceTrackStartPointUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTrackStartPointUtil__initFields i64 -> i64
fn RaceTrackStartPointUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackStartPointUtil__init_0 i64 -> i64
fn RaceTrackStartPointUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RaceTrackStartPointUtil__initFields this)
# jsig RaceTrackStartPointUtil__new_0 -> i64
fn RaceTrackStartPointUtil__new_0 ()
    returning i64
    (RaceTrackStartPointUtil__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackStartPointUtil) (deref jsize_RaceTrackStartPointUtil))
    (RaceTrackStartPointUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackStartPointUtil__s_get_3__pOOI i64 i64 i64 -> i64
fn RaceTrackStartPointUtil__s_get_3__pOOI (p_geographicMapInterface p_pathFindingInfo p_index)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_pathFindingInfo = (jI p_pathFindingInfo)
    let p_index = (jI p_index)
    (RaceTrackStartPointUtil__clinit)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_pathFindingInfo : i64 = p_pathFindingInfo
    local l_index : i64 = p_index
    local l_list : i64 = (jm_getStartPathFindingNodeList_0 (deref l_pathFindingInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_startPathFindingNode : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPosition : i64 = (jgetf_geographicMapCellPosition (deref l_startPathFindingNode))
    local l_point : i64 = (jm_getPoint_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getX_0 (deref l_point)) (ji ((jm_getY_0 (deref l_point)) + (jm_getHalfCellHeight_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))))))

