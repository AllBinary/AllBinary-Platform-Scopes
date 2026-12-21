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
# jclass PathFinderGraphVisitorBase extends Object
global PathFinderGraphVisitorBase__sinit = 0:i64
# jsig PathFinderGraphVisitorBase__clinit -> i64
fn PathFinderGraphVisitorBase__clinit ()
    returning i64
    if ((deref PathFinderGraphVisitorBase__sinit) != 0:i64)
        return 0:i64
    PathFinderGraphVisitorBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PathFinderGraphVisitorBase__initFields i64 -> i64
fn PathFinderGraphVisitorBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFinderGraphVisitorBase__init_0 i64 -> i64
fn PathFinderGraphVisitorBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PathFinderGraphVisitorBase__initFields this)
# jsig PathFinderGraphVisitorBase__new_0 -> i64
fn PathFinderGraphVisitorBase__new_0 ()
    returning i64
    (PathFinderGraphVisitorBase__clinit)
    local this : i64 = (jnew (deref jcid_PathFinderGraphVisitorBase) (deref jsize_PathFinderGraphVisitorBase))
    (PathFinderGraphVisitorBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFinderGraphVisitorBase__m_visit_3__pOOO__xAny_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn PathFinderGraphVisitorBase__m_visit_3__pOOO__xAny_BasicArrayList_BasicArrayList (this p_graph p_startPathFindingNodeList p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphVisitorBase__m_fixPath_3__pOOO__xBasicArrayList_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn PathFinderGraphVisitorBase__m_fixPath_3__pOOO__xBasicArrayList_BasicArrayList_BasicArrayList (this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_pathList = (jI p_pathList)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_pathList : i64 = p_pathList
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphVisitorBase__m_isValid_1__pO__xAny i64 i64 -> i64
fn PathFinderGraphVisitorBase__m_isValid_1__pO__xAny (this p_graphPath)
    returning i64
    let this = (jI this)
    let p_graphPath = (jI p_graphPath)
    local l_graphPath : i64 = p_graphPath
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphVisitorBase__m_getInvalidReason_1__pO__xAny i64 i64 -> i64
fn PathFinderGraphVisitorBase__m_getInvalidReason_1__pO__xAny (this p_graphPath)
    returning i64
    let this = (jI this)
    let p_graphPath = (jI p_graphPath)
    local l_graphPath : i64 = p_graphPath
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

