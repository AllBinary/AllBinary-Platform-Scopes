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
# jpackage org.allbinary.media.graphics.geography.pathfinding
# jclass PathFindingInfo extends Object implements PathFindingInfoInterface
# jfield PathFindingInfo pathFinder startPathFindingNodeList endPathFindingNodeList pathFindingNodeCostInfoFactoryInterface
global PathFindingInfo__sinit = 0:i64
global PathFindingInfo__sv_NULL_PATH_FINDING_INFO = 0:i64
# jsig PathFindingInfo__sget_NULL_PATH_FINDING_INFO -> i64
fn PathFindingInfo__sget_NULL_PATH_FINDING_INFO ()
    returning i64
    (PathFindingInfo__clinit)
    return (deref PathFindingInfo__sv_NULL_PATH_FINDING_INFO)
# jsig PathFindingInfo__sset_NULL_PATH_FINDING_INFO i64 -> i64
fn PathFindingInfo__sset_NULL_PATH_FINDING_INFO (v)
    returning i64
    let v = (jI v)
    (PathFindingInfo__clinit)
    PathFindingInfo__sv_NULL_PATH_FINDING_INFO = v
    return v
# jsig PathFindingInfo__clinit -> i64
fn PathFindingInfo__clinit ()
    returning i64
    if ((deref PathFindingInfo__sinit) != 0:i64)
        return 0:i64
    PathFindingInfo__sinit = 1:i64
    (Object__clinit)
    PathFindingInfo__sv_NULL_PATH_FINDING_INFO = (PathFindingInfo__new_3 (PathFindingNodeCostInfoFactoryBase__sget_NULL_PATH_FINDING_NODE_COST_INFO_FACTORY_BASE) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    return 0:i64
# jsig PathFindingInfo__initFields i64 -> i64
fn PathFindingInfo__initFields (this)
    returning i64
    let this = (jI this)
    (PathFindingInfo__uset_pathFinder this (GeographicPathFinderBase__sget_NULL_GEOGRAPHIC_PATH_FINDER_BASE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingInfo__init_3 i64 i64 i64 i64 -> i64
fn PathFindingInfo__init_3 (this p_pathFindingNodeCostInfoFactoryInterface p_startPathFindingNodeList p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_pathFindingNodeCostInfoFactoryInterface = (jI p_pathFindingNodeCostInfoFactoryInterface)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_pathFindingNodeCostInfoFactoryInterface : i64 = p_pathFindingNodeCostInfoFactoryInterface
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingInfo__initFields this)
    (PathFindingInfo__uset_pathFindingNodeCostInfoFactoryInterface this (deref l_pathFindingNodeCostInfoFactoryInterface))
    (PathFindingInfo__uset_startPathFindingNodeList this (deref l_startPathFindingNodeList))
    (PathFindingInfo__uset_endPathFindingNodeList this (deref l_endPathFindingNodeList))
    return 0:i64
# jsig PathFindingInfo__new_3 i64 i64 i64 -> i64
fn PathFindingInfo__new_3 (p_pathFindingNodeCostInfoFactoryInterface p_startPathFindingNodeList p_endPathFindingNodeList)
    returning i64
    let p_pathFindingNodeCostInfoFactoryInterface = (jI p_pathFindingNodeCostInfoFactoryInterface)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    (PathFindingInfo__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingInfo) (deref jsize_PathFindingInfo))
    (PathFindingInfo__init_3 (deref this) p_pathFindingNodeCostInfoFactoryInterface p_startPathFindingNodeList p_endPathFindingNodeList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingInfo__m_getStartPathFindingNodeList_0 i64 -> i64
fn PathFindingInfo__m_getStartPathFindingNodeList_0 (this)
    returning i64
    let this = (jI this)
    return (PathFindingInfo__uget_startPathFindingNodeList this)
# jsig PathFindingInfo__m_getEndPathFindingNodeList_0 i64 -> i64
fn PathFindingInfo__m_getEndPathFindingNodeList_0 (this)
    returning i64
    let this = (jI this)
    return (PathFindingInfo__uget_endPathFindingNodeList this)
# jsig PathFindingInfo__m_getPathFinder_0 i64 -> i64
fn PathFindingInfo__m_getPathFinder_0 (this)
    returning i64
    let this = (jI this)
    return (PathFindingInfo__uget_pathFinder this)
# jsig PathFindingInfo__m_addStartPathFindingNode_1__pO__xPathFindingNode i64 i64 -> i64
fn PathFindingInfo__m_addStartPathFindingNode_1__pO__xPathFindingNode (this p_startPathFindingNode)
    returning i64
    let this = (jI this)
    let p_startPathFindingNode = (jI p_startPathFindingNode)
    local l_startPathFindingNode : i64 = p_startPathFindingNode
    (jm_add_1__hO__xPathFindingNode (PathFindingInfo__uget_startPathFindingNodeList this) (deref l_startPathFindingNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingInfo__m_addEndPathFindingNode_1__pO__xPathFindingNode i64 i64 -> i64
fn PathFindingInfo__m_addEndPathFindingNode_1__pO__xPathFindingNode (this p_endPathFindingNode)
    returning i64
    let this = (jI this)
    let p_endPathFindingNode = (jI p_endPathFindingNode)
    local l_endPathFindingNode : i64 = p_endPathFindingNode
    (jm_add_1__hO__xPathFindingNode (PathFindingInfo__uget_endPathFindingNodeList this) (deref l_endPathFindingNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingInfo__m_setPathFinder_1__pO__xGeographicPathFinderBase i64 i64 -> i64
fn PathFindingInfo__m_setPathFinder_1__pO__xGeographicPathFinderBase (this p_pathFinder)
    returning i64
    let this = (jI this)
    let p_pathFinder = (jI p_pathFinder)
    local l_pathFinder : i64 = p_pathFinder
    (PathFindingInfo__uset_pathFinder this (deref l_pathFinder))
    return 0:i64
# jsig PathFindingInfo__m_getPathFindingNodeCostInfoFactoryInterface_0 i64 -> i64
fn PathFindingInfo__m_getPathFindingNodeCostInfoFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (PathFindingInfo__uget_pathFindingNodeCostInfoFactoryInterface this)

