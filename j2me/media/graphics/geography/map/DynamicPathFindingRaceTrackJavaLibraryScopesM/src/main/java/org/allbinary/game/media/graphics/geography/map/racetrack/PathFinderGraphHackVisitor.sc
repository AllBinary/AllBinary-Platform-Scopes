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
# jfield PathFinderGraphHackVisitor logUtil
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
    (PathFinderGraphHackVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
# jsig PathFinderGraphHackVisitor__m_visit_3__pOOO__xSimpleWeightedGraph_BasicArrayList_BasicArrayList i64 i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_visit_3__pOOO__xSimpleWeightedGraph_BasicArrayList_BasicArrayList (this p_graph p_startPathFindingNodeList p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    (jm_fixStart_2__hOO__xSimpleWeightedGraph_BasicArrayList this (deref l_graph) (deref l_startPathFindingNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fixEnd_2__hOO__xSimpleWeightedGraph_BasicArrayList this (deref l_graph) (deref l_endPathFindingNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fixOverPassEdges_1__hO__xSimpleWeightedGraph this (deref l_graph))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixStart_2__pOO__xSimpleWeightedGraph_BasicArrayList i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixStart_2__pOO__xSimpleWeightedGraph_BasicArrayList (this p_graph p_startPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (PathFinderGraphHackVisitor__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (PathFinderGraphHackVisitor__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_startPathFindingNodeList)) - 1:i64))
    local jfirst_N72942 : bool = true
    loop ()
        if (not (deref jfirst_N72942))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N72942 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_startPathFindingNode : i64 = (jm_get_1__hI (deref l_startPathFindingNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellPosition : i64 = (jgetf_geographicMapCellPosition (deref l_startPathFindingNode))
        local l_column : i64 = (jm_getColumn_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_row : i64 = (jm_getRow_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextRow : i64 = (ji ((deref l_row) + 1:i64))
        if (jt (jm_isOnTileLayer_2__hII (deref l_tiledLayer) (deref l_column) (deref l_nextRow)))
            local l_geographicMapCellPositionNeighbor : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (deref l_nextRow))
            if ((deref jexc) != 0:i64)
                break;
            (jm_removeEdge_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (deref l_graph) (deref l_geographicMapCellPosition) (deref l_geographicMapCellPositionNeighbor))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixEnd_2__pOO__xSimpleWeightedGraph_BasicArrayList i64 i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixEnd_2__pOO__xSimpleWeightedGraph_BasicArrayList (this p_graph p_endPathFindingNodeList)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    local l_graph : i64 = p_graph
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (PathFinderGraphHackVisitor__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (PathFinderGraphHackVisitor__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_endPathFindingNodeList)) - 1:i64))
    local jfirst_N73599 : bool = true
    loop ()
        if (not (deref jfirst_N73599))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N73599 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_endPathFindingNode : i64 = (jm_get_1__hI (deref l_endPathFindingNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellPosition : i64 = (jgetf_geographicMapCellPosition (deref l_endPathFindingNode))
        (jm_addVertex_1__hO__xGeographicMapCellPosition (deref l_graph) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_column : i64 = (jm_getColumn_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_row : i64 = (jm_getRow_0 (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextRow : i64 = (ji ((deref l_row) + 1:i64))
        if (jt (jm_isOnTileLayer_2__hII (deref l_tiledLayer) (deref l_column) (deref l_nextRow)))
            local l_geographicMapCellPositionNeighbor : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (deref l_column) (deref l_nextRow))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addEdge_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (deref l_graph) (deref l_geographicMapCellPosition) (deref l_geographicMapCellPositionNeighbor))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_fixOverPassEdges_1__pO__xSimpleWeightedGraph i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_fixOverPassEdges_1__pO__xSimpleWeightedGraph (this p_graph)
    returning i64
    let this = (jI this)
    let p_graph = (jI p_graph)
    local l_graph : i64 = p_graph
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (PathFinderGraphHackVisitor__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMap : i64 = (PathFinderGraphHackVisitor__uget_geographicMapInterface this)
    local l_CellPositionArray : i64 = (jm_getOverPassGeographicMapCellPositionArray_0 (jm_getRaceTrackData_0 (deref l_raceTrackGeographicMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (deref l_CellPositionArray)) - 1:i64))
    local jfirst_N74347 : bool = true
    loop ()
        if (not (deref jfirst_N74347))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N74347 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_overPassGeographicMapCellPosition : i64 = (jr_aget (deref l_CellPositionArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (PathFinderGraphHackVisitor__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Fixing Over Pass: ") (jr_strOfLong (jm_getColumn_0 (deref l_overPassGeographicMapCellPosition)))) (jr_str ", ")) (jr_strOfLong (jm_getRow_0 (deref l_overPassGeographicMapCellPosition)))) this (jr_str "fixOverPassEdges"))
        if ((deref jexc) != 0:i64)
            break;
        local l_underPassGeographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (jm_getColumn_0 (deref l_overPassGeographicMapCellPosition)) (jm_getRow_0 (deref l_overPassGeographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        local l_rightUnderPassGeographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((jm_getColumn_0 (deref l_overPassGeographicMapCellPosition)) + 1:i64)) (jm_getRow_0 (deref l_overPassGeographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        local l_leftUnderPassGeographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (ji ((jm_getColumn_0 (deref l_overPassGeographicMapCellPosition)) - 1:i64)) (jm_getRow_0 (deref l_overPassGeographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeEdge_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (deref l_graph) (deref l_underPassGeographicMapCellPosition) (deref l_rightUnderPassGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        (jm_removeEdge_2__hOO__xGeographicMapCellPosition_GeographicMapCellPosition (deref l_graph) (deref l_underPassGeographicMapCellPosition) (deref l_leftUnderPassGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addVertex_1__hO__xCellPosition (deref l_graph) (deref l_overPassGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addEdge_2__hOO__xCellPosition_GeographicMapCellPosition (deref l_graph) (deref l_overPassGeographicMapCellPosition) (deref l_rightUnderPassGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addEdge_2__hOO__xCellPosition_GeographicMapCellPosition (deref l_graph) (deref l_overPassGeographicMapCellPosition) (deref l_leftUnderPassGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    local l_index : i64 = (ji ((jm_size_0 (deref l_startPathFindingNodeList)) - 1:i64))
    local jfirst_N75091 : bool = true
    loop ()
        if (not (deref jfirst_N75091))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N75091 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_endPathFindingNode : i64 = (jm_get_1__hI (deref l_endPathFindingNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_startPathFindingNode : i64 = (jm_get_1__hI (deref l_startPathFindingNodeList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isSameCellPosition_2__hUU (BasicGeographicMapUtil__s_getInstance_0) (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)) (jgetf_geographicMapCellPosition (deref l_endPathFindingNode))))
            if (jt (jm_remove_1__hU (deref l_pathList) (jgetf_geographicMapCellPosition (deref l_endPathFindingNode))))
                (jm_remove_1__hU (deref l_pathList) (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_addAt_2__hIU (deref l_pathList) 0:i64 (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeOverPassEdges_1__hO__xBasicArrayList this (deref l_pathList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_removeOverPassEdges_1__pO__xBasicArrayList i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_removeOverPassEdges_1__pO__xBasicArrayList (this p_pathList)
    returning i64
    let this = (jI this)
    let p_pathList = (jI p_pathList)
    local l_pathList : i64 = p_pathList
    local l_geographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (PathFinderGraphHackVisitor__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raceTrackGeographicMap : i64 = (PathFinderGraphHackVisitor__uget_geographicMapInterface this)
    local l_CellPositionArray : i64 = (jm_getOverPassGeographicMapCellPositionArray_0 (jm_getRaceTrackData_0 (deref l_raceTrackGeographicMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (deref l_CellPositionArray)) - 1:i64))
    local jfirst_N75792 : bool = true
    loop ()
        if (not (deref jfirst_N75792))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N75792 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_overPassGeographicMapCellPosition : i64 = (jr_aget (deref l_CellPositionArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_underPassGeographicMapCellPosition : i64 = (jm_getAt_2__hII (deref l_geographicMapCellPositionFactory) (jm_getColumn_0 (deref l_overPassGeographicMapCellPosition)) (jm_getRow_0 (deref l_overPassGeographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        local l_indexOf : i64 = (jm_indexOf_1__hO__xCellPosition (deref l_pathList) (deref l_overPassGeographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_indexOf) != -1:i64)))
            (jm_set_2__hIO__xint_GeographicMapCellPosition (deref l_pathList) (deref l_indexOf) (deref l_underPassGeographicMapCellPosition))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinderGraphHackVisitor__m_isValid_1__pO__xGraphPath i64 i64 -> i64
fn PathFinderGraphHackVisitor__m_isValid_1__pO__xGraphPath (this p_graphPath)
    returning i64
    let this = (jI this)
    let p_graphPath = (jI p_graphPath)
    local l_graphPath : i64 = p_graphPath
    if (jt (jb ((jt (jb ((jt (jb ((jm_size_0 (jm_getEdgeList_0 (deref l_graphPath))) > (PathFinderGraphHackVisitor__uget_edgeMinimum this)))) and (jt (jb ((jm_getWeight_0 (deref l_graphPath)) < (PathFinderGraphHackVisitor__uget_maxPathWeight this))))))) and (jt (jb ((jm_getWeight_0 (deref l_graphPath)) > (PathFinderGraphHackVisitor__uget_minPathWeight this)))))))
        return 1:i64
    else
        return 0:i64

