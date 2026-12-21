#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2006 AllBinary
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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass PathFindingNodeCostInfoFactory extends PathFindingNodeCostInfoFactoryBase
global PathFindingNodeCostInfoFactory__sinit = 0:i64
# jsig PathFindingNodeCostInfoFactory__clinit -> i64
fn PathFindingNodeCostInfoFactory__clinit ()
    returning i64
    if ((deref PathFindingNodeCostInfoFactory__sinit) != 0:i64)
        return 0:i64
    PathFindingNodeCostInfoFactory__sinit = 1:i64
    (PathFindingNodeCostInfoFactoryBase__clinit)
    return 0:i64
# jsig PathFindingNodeCostInfoFactory__initFields i64 -> i64
fn PathFindingNodeCostInfoFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFindingNodeCostInfoFactory__init_1 i64 i64 -> i64
fn PathFindingNodeCostInfoFactory__init_1 (this p_max)
    returning i64
    let this = (jI this)
    let p_max = (jI p_max)
    local l_max : i64 = p_max
    (PathFindingNodeCostInfoFactoryBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNodeCostInfoFactory__initFields this)
    return 0:i64
# jsig PathFindingNodeCostInfoFactory__new_1 i64 -> i64
fn PathFindingNodeCostInfoFactory__new_1 (p_max)
    returning i64
    let p_max = (jI p_max)
    (PathFindingNodeCostInfoFactory__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingNodeCostInfoFactory) (deref jsize_PathFindingNodeCostInfoFactory))
    (PathFindingNodeCostInfoFactory__init_1 (deref this) p_max)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingNodeCostInfoFactory__m_create_5__pOOOLL__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition_long_long i64 i64 i64 i64 i64 i64 -> i64
fn PathFindingNodeCostInfoFactory__m_create_5__pOOOLL__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition_long_long (this p_geographicMapInterface p_goingToGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_goingToGeographicMapCellPosition = (jI p_goingToGeographicMapCellPosition)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_costFromStart = (jI p_costFromStart)
    let p_costToEnd = (jI p_costToEnd)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_goingToGeographicMapCellPosition : i64 = p_goingToGeographicMapCellPosition
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_costFromStart : i64 = p_costFromStart
    local l_costToEnd : i64 = p_costToEnd
    return 0:i64
# jsig PathFindingNodeCostInfoFactory__m_getTotalCost_3__pOOO__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn PathFindingNodeCostInfoFactory__m_getTotalCost_3__pOOO__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition (this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_comingFromGeographicMapCellPosition = (jI p_comingFromGeographicMapCellPosition)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_comingFromGeographicMapCellPosition : i64 = p_comingFromGeographicMapCellPosition
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_geographicMapCellType : i64 = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (deref l_geographicMapInterface) (deref l_comingFromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellType2 : i64 = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (deref l_geographicMapInterface) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMapCellType : i64 = (deref l_geographicMapCellType)
    local l_raceTrackGeographicMapCellType2 : i64 = (deref l_geographicMapCellType2)
    return (jladd (jm_getTravelCost_0 (deref l_raceTrackGeographicMapCellType)) (jm_getTravelCost_0 (deref l_raceTrackGeographicMapCellType2)))

