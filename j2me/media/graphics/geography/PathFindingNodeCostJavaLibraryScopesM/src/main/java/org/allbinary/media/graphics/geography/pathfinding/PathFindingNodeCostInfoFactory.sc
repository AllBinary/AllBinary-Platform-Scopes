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
# jfield PathFindingNodeCostInfoFactory pathFindingNodeCostInfoAdjacencyList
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
    (PathFindingNodeCostInfoFactory__uset_pathFindingNodeCostInfoAdjacencyList this (jr_newArray2 (deref l_max) (deref l_max)))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    (jm_getInstance_4__hOOLL__xGeographicMapCellPosition_GeographicMapCellPosition_long_long this (deref l_goingToGeographicMapCellPosition) (deref l_geographicMapCellPosition) (deref l_costFromStart) (deref l_costToEnd))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNodeCostInfoFactory__m_getInstance_4__pOOLL__xGeographicMapCellPosition_GeographicMapCellPosition_long_long i64 i64 i64 i64 i64 -> i64
fn PathFindingNodeCostInfoFactory__m_getInstance_4__pOOLL__xGeographicMapCellPosition_GeographicMapCellPosition_long_long (this p_goingToGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd)
    returning i64
    let this = (jI this)
    let p_goingToGeographicMapCellPosition = (jI p_goingToGeographicMapCellPosition)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_costFromStart = (jI p_costFromStart)
    let p_costToEnd = (jI p_costToEnd)
    local l_goingToGeographicMapCellPosition : i64 = p_goingToGeographicMapCellPosition
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_costFromStart : i64 = p_costFromStart
    local l_costToEnd : i64 = p_costToEnd
    local l_pathFindingNodeCostInfo : i64 = (jm_getInstance_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition this (deref l_goingToGeographicMapCellPosition) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_pathFindingNodeCostInfo) == 0:i64)))
        l_pathFindingNodeCostInfo = (PathFindingNodeCostInfo__new_2 (deref l_costFromStart) (deref l_costToEnd))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setCalculatedTotalCost_0 (deref l_pathFindingNodeCostInfo))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (jr_aget (PathFindingNodeCostInfoFactory__uget_pathFindingNodeCostInfoAdjacencyList this) (jm_getId_0 (deref l_geographicMapCellPosition))) (jm_getId_0 (deref l_goingToGeographicMapCellPosition)) (deref l_pathFindingNodeCostInfo))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setCostFromStart_1__hL (deref l_pathFindingNodeCostInfo) (deref l_costFromStart))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setCostToEnd_1__hL (deref l_pathFindingNodeCostInfo) (deref l_costToEnd))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setCalculatedTotalCost_0 (deref l_pathFindingNodeCostInfo))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_pathFindingNodeCostInfo)
# jsig PathFindingNodeCostInfoFactory__m_getInstance_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn PathFindingNodeCostInfoFactory__m_getInstance_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_goingToFromGeographicMapCellPosition p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_goingToFromGeographicMapCellPosition = (jI p_goingToFromGeographicMapCellPosition)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_goingToFromGeographicMapCellPosition : i64 = p_goingToFromGeographicMapCellPosition
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    return (jr_aget (jr_aget (PathFindingNodeCostInfoFactory__uget_pathFindingNodeCostInfoAdjacencyList this) (jm_getId_0 (deref l_geographicMapCellPosition))) (jm_getId_0 (deref l_goingToFromGeographicMapCellPosition)))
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
    return (jgetf_totalCostP (jm_getInstance_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition this (deref l_comingFromGeographicMapCellPosition) (deref l_geographicMapCellPosition)))

