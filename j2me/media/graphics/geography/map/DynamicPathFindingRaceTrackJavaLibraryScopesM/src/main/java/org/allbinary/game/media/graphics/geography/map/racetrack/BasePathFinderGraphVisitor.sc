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
# jclass BasePathFinderGraphVisitor extends PathFinderGraphVisitorBase
# jfield BasePathFinderGraphVisitor geographicMapInterface edgeMinimum minPathWeight maxPathWeight
global BasePathFinderGraphVisitor__sinit = 0:i64
# jsig BasePathFinderGraphVisitor__clinit -> i64
fn BasePathFinderGraphVisitor__clinit ()
    returning i64
    if ((deref BasePathFinderGraphVisitor__sinit) != 0:i64)
        return 0:i64
    BasePathFinderGraphVisitor__sinit = 1:i64
    (PathFinderGraphVisitorBase__clinit)
    return 0:i64
# jsig BasePathFinderGraphVisitor__initFields i64 -> i64
fn BasePathFinderGraphVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasePathFinderGraphVisitor__init_4 i64 i64 i64 i64 i64 -> i64
fn BasePathFinderGraphVisitor__init_4 (this p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight)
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
    (PathFinderGraphVisitorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasePathFinderGraphVisitor__initFields this)
    (BasePathFinderGraphVisitor__uset_geographicMapInterface this (deref l_geographicMapInterface))
    (BasePathFinderGraphVisitor__uset_edgeMinimum this (deref l_edgeMinimum))
    (BasePathFinderGraphVisitor__uset_minPathWeight this (deref l_minPathWeight))
    (BasePathFinderGraphVisitor__uset_maxPathWeight this (deref l_maxPathWeight))
    return 0:i64
# jsig BasePathFinderGraphVisitor__new_4 i64 i64 i64 i64 -> i64
fn BasePathFinderGraphVisitor__new_4 (p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_edgeMinimum = (jI p_edgeMinimum)
    let p_minPathWeight = (jI p_minPathWeight)
    let p_maxPathWeight = (jI p_maxPathWeight)
    (BasePathFinderGraphVisitor__clinit)
    local this : i64 = (jnew (deref jcid_BasePathFinderGraphVisitor) (deref jsize_BasePathFinderGraphVisitor))
    (BasePathFinderGraphVisitor__init_4 (deref this) p_geographicMapInterface p_edgeMinimum p_minPathWeight p_maxPathWeight)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasePathFinderGraphVisitor__m_visit_3__pOOO__xSimpleWeightedGraph_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn BasePathFinderGraphVisitor__m_visit_3__pOOO__xSimpleWeightedGraph_BasicArrayList_BasicArrayList (this p_graph p_startPathFindingNodeList p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    return 0:i64
# jsig BasePathFinderGraphVisitor__m_fixPath_3__pOOO__xBasicArrayList_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn BasePathFinderGraphVisitor__m_fixPath_3__pOOO__xBasicArrayList_BasicArrayList_BasicArrayList (this p_startPathFindingNodeList p_endPathFindingNodeList p_pathList)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_pathList = (jI p_pathList)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_pathList : i64 = p_pathList
    local l_index : i64 = (ji ((jm_size_0 (deref l_startPathFindingNodeList)) - 1:i64))
    local jfirst_N70307 : bool = true
    loop ()
        if (not (deref jfirst_N70307))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N70307 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_startPathFindingNode : i64 = (jm_get_1__hI (deref l_startPathFindingNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_remove_1__hU (deref l_pathList) (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addAt_2__hIU (deref l_pathList) 0:i64 (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasePathFinderGraphVisitor__m_isValid_1__pO__xGraphPath i64 i64 -> i64
fn BasePathFinderGraphVisitor__m_isValid_1__pO__xGraphPath (this p_graphPath)
    returning i64
    let this = (jI this)
    let p_graphPath = (jI p_graphPath)
    local l_graphPath : i64 = p_graphPath
    if (jt (jb ((jt (jb ((jt (jb ((jm_size_0 (jm_getEdgeList_0 (deref l_graphPath))) > (BasePathFinderGraphVisitor__uget_edgeMinimum this)))) and (jt (jb ((jm_getWeight_0 (deref l_graphPath)) < (BasePathFinderGraphVisitor__uget_maxPathWeight this))))))) and (jt (jb ((jm_getWeight_0 (deref l_graphPath)) > (BasePathFinderGraphVisitor__uget_minPathWeight this)))))))
        return 1:i64
    else
        return 0:i64
# jsig BasePathFinderGraphVisitor__m_getInvalidReason_1__pO__xGraphPath i64 i64 -> i64
fn BasePathFinderGraphVisitor__m_getInvalidReason_1__pO__xGraphPath (this p_graphPath)
    returning i64
    let this = (jI this)
    let p_graphPath = (jI p_graphPath)
    local l_graphPath : i64 = p_graphPath
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_size_0 (jm_getEdgeList_0 (deref l_graphPath))) < (BasePathFinderGraphVisitor__uget_edgeMinimum this))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_str "Ignoring Small: ") (jr_strOfLong (jm_size_0 (jm_getEdgeList_0 (deref l_graphPath))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getWeight_0 (deref l_graphPath)) <= (BasePathFinderGraphVisitor__uget_minPathWeight this))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_str " Low Weighted Path: ") (jr_strOfLong (jm_getWeight_0 (deref l_graphPath)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getWeight_0 (deref l_graphPath)) >= (BasePathFinderGraphVisitor__uget_maxPathWeight this))))
        (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_str " To High Weighted Path: ") (jr_strOfLong (jm_getWeight_0 (deref l_graphPath)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))

