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
# jpackage org.allbinary.game.media.graphics.geography.map.racetrack
# jclass PathFinderGraphHackVisitor extends BasePathFinderGraphVisitor
global PathFinderGraphHackVisitor__sinit = 0:i64
# jsig PathFinderGraphHackVisitor__clinit -> i64
fn PathFinderGraphHackVisitor__clinit ()
    returning i64
    if ((deref PathFinderGraphHackVisitor__sinit) != 0:i64)
        return 0:i64
    PathFinderGraphHackVisitor__sinit = 1:i64
    (BasePathFinderGraphVisitor__clinit)
    return 0:i64
# jsig PathFinderGraphHackVisitor__initFields i64 -> i64
fn PathFinderGraphHackVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFinderGraphHackVisitor__init_4 i64 i64 i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__init_4 (this p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_edgeMinimum = (jI p_edgeMinimum)
    let p_minPathWeight = (jI p_minPathWeight)
    let p_maxPathWeight = (jI p_maxPathWeight)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_edgeMinimum : i64 = p_edgeMinimum
    local l_minPathWeight : i64 = p_minPathWeight
    local l_maxPathWeight : i64 = p_maxPathWeight
    (BasePathFinderGraphVisitor__init_4 this (deref l_geographicMapInterface) (deref l_edgeMinimum) (deref l_minPathWeight) (deref l_maxPathWeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinderGraphHackVisitor__initFields this)
    return 0:i64
# jsig PathFinderGraphHackVisitor__new_4 i64 i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__new_4 (p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_edgeMinimum = (jI p_edgeMinimum)
    let p_minPathWeight = (jI p_minPathWeight)
    let p_maxPathWeight = (jI p_maxPathWeight)
    (PathFinderGraphHackVisitor__clinit)
    local this : i64 = (jnew (deref jcid_PathFinderGraphHackVisitor) (deref jsize_PathFinderGraphHackVisitor))
    (PathFinderGraphHackVisitor__init_4 (deref this) p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFinderGraphHackVisitor__m_visit_3__pOOO__xAny_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_visit_3__pOOO__xAny_BasicArrayList_BasicArrayList (this p_graph p_startPathFindingNodeList p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    (jm_fixStart_2__hOO__xAny_BasicArrayList this (deref l_graph) (deref l_startPathFindingNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fixEnd_2__hOO__xAny_BasicArrayList this (deref l_graph) (deref l_endPathFindingNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fixOverPassEdges_1__hO__xAny this (deref l_graph))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixStart_2__pOO__xAny_BasicArrayList i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixStart_2__pOO__xAny_BasicArrayList (this p_graph p_startPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixEnd_2__pOO__xAny_BasicArrayList i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixEnd_2__pOO__xAny_BasicArrayList (this p_graph p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixOverPassEdges_1__pO__xAny i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixOverPassEdges_1__pO__xAny (this p_graph)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    local l_graph : i64 = p_graph
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixPath_3__pOOO__xBasicArrayList_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixPath_3__pOOO__xBasicArrayList_BasicArrayList_BasicArrayList (this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_pathList = (jI p_pathList)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_pathList : i64 = p_pathList
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_removeOverPassEdges_1__pO__xBasicArrayList i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_removeOverPassEdges_1__pO__xBasicArrayList (this p_pathList)
    returning i64
    let this = (jI this)
    let p_pathList = (jI p_pathList)
    local l_pathList : i64 = p_pathList
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_isValid_1__pO__xAny i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_isValid_1__pO__xAny (this p_graphPath)
    returning i64
    let this = (jI this)
    let p_graphPath = (jI p_graphPath)
    local l_graphPath : i64 = p_graphPath
    return 0:i64

