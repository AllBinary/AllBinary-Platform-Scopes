#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass PathFindingNodeCostInfoFactoryBase extends Object implements PathFindingNodeCostInfoFactoryBaseInterface
global PathFindingNodeCostInfoFactoryBase__sinit = 0:i64
global PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE = 0:i64
# jsig PathFindingNodeCostInfoFactoryBase__sget_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE -> i64
fn PathFindingNodeCostInfoFactoryBase__sget_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE ()
    returning i64
    (PathFindingNodeCostInfoFactoryBase__clinit)
    return (deref PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE)
# jsig PathFindingNodeCostInfoFactoryBase__sset_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE i64 -> i64
fn PathFindingNodeCostInfoFactoryBase__sset_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE (v)
    returning i64
    let v = (jI v)
    (PathFindingNodeCostInfoFactoryBase__clinit)
    PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE = v
    return v
# jsig PathFindingNodeCostInfoFactoryBase__clinit -> i64
fn PathFindingNodeCostInfoFactoryBase__clinit ()
    returning i64
    if ((deref PathFindingNodeCostInfoFactoryBase__sinit) != 0:i64)
        return 0:i64
    PathFindingNodeCostInfoFactoryBase__sinit = 1:i64
    (Object__clinit)
    PathFindingNodeCostInfoFactoryBase__sv_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE = (PathFindingNodeCostInfoFactoryBase__new_0)
    return 0:i64
# jsig PathFindingNodeCostInfoFactoryBase__initFields i64 -> i64
fn PathFindingNodeCostInfoFactoryBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFindingNodeCostInfoFactoryBase__init_0 i64 -> i64
fn PathFindingNodeCostInfoFactoryBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PathFindingNodeCostInfoFactoryBase__initFields this)
# jsig PathFindingNodeCostInfoFactoryBase__new_0 -> i64
fn PathFindingNodeCostInfoFactoryBase__new_0 ()
    returning i64
    (PathFindingNodeCostInfoFactoryBase__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingNodeCostInfoFactoryBase) (deref jsize_PathFindingNodeCostInfoFactoryBase))
    (PathFindingNodeCostInfoFactoryBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingNodeCostInfoFactoryBase__m_create_5__pOOOLL__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition_long_long i64 i64 i64 i64 i64 i64 -> i64
fn PathFindingNodeCostInfoFactoryBase__m_create_5__pOOOLL__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition_long_long (this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition p_costFromStart p_costToEnd)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_comingFromGeographicMapCellPosition = (jI p_comingFromGeographicMapCellPosition)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_costFromStart = (jI p_costFromStart)
    let p_costToEnd = (jI p_costToEnd)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_comingFromGeographicMapCellPosition : i64 = p_comingFromGeographicMapCellPosition
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_costFromStart : i64 = p_costFromStart
    local l_costToEnd : i64 = p_costToEnd
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNodeCostInfoFactoryBase__m_getTotalCost_3__pOOO__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn PathFindingNodeCostInfoFactoryBase__m_getTotalCost_3__pOOO__xBasicGeographicMap_GeographicMapCellPosition_GeographicMapCellPosition (this p_geographicMapInterface p_comingFromGeographicMapCellPosition p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_comingFromGeographicMapCellPosition = (jI p_comingFromGeographicMapCellPosition)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_comingFromGeographicMapCellPosition : i64 = p_comingFromGeographicMapCellPosition
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

