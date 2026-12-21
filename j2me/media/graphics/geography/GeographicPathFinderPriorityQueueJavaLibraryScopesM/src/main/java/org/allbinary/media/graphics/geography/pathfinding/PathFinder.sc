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
# jclass PathFinder extends GeographicPathFinderBase
# jfield PathFinder logUtil basicArrayListUtil mathUtil openPriorityQueue closedSet geographicMapInterface costArray
global PathFinder__sinit = 0:i64
# jsig PathFinder__clinit -> i64
fn PathFinder__clinit ()
    returning i64
    if ((deref PathFinder__sinit) != 0:i64)
        return 0:i64
    PathFinder__sinit = 1:i64
    (GeographicPathFinderBase__clinit)
    return 0:i64
# jsig PathFinder__initFields i64 -> i64
fn PathFinder__initFields (this)
    returning i64
    let this = (jI this)
    (PathFinder__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_openPriorityQueue this (ABPriorityQueue__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_closedSet this (ABHashSet__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_geographicMapInterface this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_costArray this (PathFindingNodeCost__sget_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinder__init_0 i64 -> i64
fn PathFinder__init_0 (this)
    returning i64
    let this = (jI this)
    (GeographicPathFinderBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PathFinder__initFields this)
# jsig PathFinder__new_0 -> i64
fn PathFinder__new_0 ()
    returning i64
    (PathFinder__clinit)
    local this : i64 = (jnew (deref jcid_PathFinder) (deref jsize_PathFinder))
    (PathFinder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFinder__m_init_1__pO__xBasicGeographicMap i64 i64 -> i64
fn PathFinder__m_init_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    (PathFinder__uset_geographicMapInterface this (deref l_geographicMapInterface))
    local l_tiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFinder__uset_costArray this (jr_newArray2 (jm_getColumns_0 (deref l_tiledLayer)) (jm_getRows_0 (deref l_tiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicGeographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = 0:i64
    local l_sizeX : i64 = (jr_alen (PathFinder__uget_costArray this))
    local l_sizeY : i64 = (jr_alen (jr_aget (PathFinder__uget_costArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = 0:i64
    local jfirst_N71817 : bool = true
    loop ()
        if (not (deref jfirst_N71817))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N71817 = false
        if (not (jt (jb ((deref l_column) < (deref l_sizeX)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N71825 : bool = true
        loop ()
            if (not (deref jfirst_N71825))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N71825 = false
            if (not (jt (jb ((deref l_row) < (deref l_sizeY)))))
                break;
            local l_geographicMapCellType : i64 = (jm_getCellTypeAt_1__hU (deref l_geographicMapInterface) (jm_getAt_2__hII (deref l_basicGeographicMapCellPositionFactory) (deref l_column) (deref l_row)))
            if ((deref jexc) != 0:i64)
                break;
            local l_raceTrackGeographicMapCellType : i64 = (deref l_geographicMapCellType)
            l_node = (PathFindingNodeCost__new_3 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)) (jm_getAt_2__hII (deref l_basicGeographicMapCellPositionFactory) (deref l_column) (deref l_row)) (PathFindingNodeCostInfo__new_2 (jm_getTravelCost_0 (deref l_raceTrackGeographicMapCellType)) -1:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (PathFinder__uget_costArray this) (deref l_column)) (deref l_row) (deref l_node))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinder__m_searchTotalPath_3__pOOI__xBasicArrayList_BasicArrayList_int i64 i64 i64 i64 -> i64
fn PathFinder__m_searchTotalPath_3__pOOI__xBasicArrayList_BasicArrayList_int (this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_totalPaths = (jI p_totalPaths)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_totalPaths : i64 = p_totalPaths
    loop ()
        return (jm_search_2__hOO__xPathFindingNode_PathFindingNode this (jm_get_1__hI (deref l_startPathFindingNodeList) 0:i64) (jm_get_1__hI (deref l_endPathFindingNodeList) 0:i64))
# jsig PathFinder__m_searchTotalPathN_4__pOOIO__xBasicArrayList_BasicArrayList_int_MultipassState i64 i64 i64 i64 i64 -> i64
fn PathFinder__m_searchTotalPathN_4__pOOIO__xBasicArrayList_BasicArrayList_int_MultipassState (this p_startPathFindingNodeList p_endPathFindingNodeList p_totalPaths p_multipassState)
    returning i64
    let this = (jI this)
    let p_startPathFindingNodeList = (jI p_startPathFindingNodeList)
    let p_endPathFindingNodeList = (jI p_endPathFindingNodeList)
    let p_totalPaths = (jI p_totalPaths)
    let p_multipassState = (jI p_multipassState)
    local l_startPathFindingNodeList : i64 = p_startPathFindingNodeList
    local l_endPathFindingNodeList : i64 = p_endPathFindingNodeList
    local l_totalPaths : i64 = p_totalPaths
    local l_multipassState : i64 = p_multipassState
    if (jt (jb ((jgetf_step (deref l_multipassState)) == 0:i64)))
        (jsetf_step (deref l_multipassState) (ji ((jgetf_step (deref l_multipassState)) + 1:i64)))
        _;
    else
        if (jt (jb ((jgetf_step (deref l_multipassState)) == 1:i64)))
            (jm_searchStart_3__hOOO__xPathFindingNode_PathFindingNode_MultipassState this (jm_get_1__hI (deref l_startPathFindingNodeList) 0:i64) (jm_get_1__hI (deref l_endPathFindingNodeList) 0:i64) (deref l_multipassState))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jgetf_step (deref l_multipassState)) == 2:i64)))
                return (jm_searchN_3__hOOO__xPathFindingNode_PathFindingNode_MultipassState this (jm_get_1__hI (deref l_startPathFindingNodeList) 0:i64) (jm_get_1__hI (deref l_endPathFindingNodeList) 0:i64) (deref l_multipassState))
            _;
        _;
    return (jm_getImmutableInstance_0 (PathFinder__uget_basicArrayListUtil this))
# jsig PathFinder__m_search_2__pOO__xPathFindingNode_PathFindingNode i64 i64 i64 -> i64
fn PathFinder__m_search_2__pOO__xPathFindingNode_PathFindingNode (this p_startPathFindingNode p_endPathFindingNode)
    returning i64
    let this = (jI this)
    let p_startPathFindingNode = (jI p_startPathFindingNode)
    let p_endPathFindingNode = (jI p_endPathFindingNode)
    local l_startPathFindingNode : i64 = p_startPathFindingNode
    local l_endPathFindingNode : i64 = p_endPathFindingNode
    local l_list : i64 = (jm_findPath_2__hUU this (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)) (jgetf_geographicMapCellPosition (deref l_endPathFindingNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xBasicArrayList (deref l_pathList) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pathList)
# jsig PathFinder__m_searchStart_3__pOOO__xPathFindingNode_PathFindingNode_MultipassState i64 i64 i64 i64 -> i64
fn PathFinder__m_searchStart_3__pOOO__xPathFindingNode_PathFindingNode_MultipassState (this p_startPathFindingNode p_endPathFindingNode p_multipassState)
    returning i64
    let this = (jI this)
    let p_startPathFindingNode = (jI p_startPathFindingNode)
    let p_endPathFindingNode = (jI p_endPathFindingNode)
    let p_multipassState = (jI p_multipassState)
    local l_startPathFindingNode : i64 = p_startPathFindingNode
    local l_endPathFindingNode : i64 = p_endPathFindingNode
    local l_multipassState : i64 = p_multipassState
    (jm_findPathStart_3__hUUO this (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)) (jgetf_geographicMapCellPosition (deref l_endPathFindingNode)) (deref l_multipassState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinder__m_searchN_3__pOOO__xPathFindingNode_PathFindingNode_MultipassState i64 i64 i64 i64 -> i64
fn PathFinder__m_searchN_3__pOOO__xPathFindingNode_PathFindingNode_MultipassState (this p_startPathFindingNode p_endPathFindingNode p_multipassState)
    returning i64
    let this = (jI this)
    let p_startPathFindingNode = (jI p_startPathFindingNode)
    let p_endPathFindingNode = (jI p_endPathFindingNode)
    let p_multipassState = (jI p_multipassState)
    local l_startPathFindingNode : i64 = p_startPathFindingNode
    local l_endPathFindingNode : i64 = p_endPathFindingNode
    local l_multipassState : i64 = p_multipassState
    local l_list : i64 = (jm_findPathEnd_3__hUUO this (jgetf_geographicMapCellPosition (deref l_startPathFindingNode)) (jgetf_geographicMapCellPosition (deref l_endPathFindingNode)) (deref l_multipassState))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_list) == 0:i64)))
        return (jm_getImmutableInstance_0 (PathFinder__uget_basicArrayListUtil this))
    local l_pathList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xBasicArrayList (deref l_pathList) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_iteration (deref l_multipassState) 0:i64)
    (jsetf_step (deref l_multipassState) 0:i64)
    return (deref l_pathList)
# jsig PathFinder__m_findPath_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn PathFinder__m_findPath_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_start p_target)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_target = (jI p_target)
    local l_start : i64 = p_start
    local l_target : i64 = p_target
    (jm_clear_0 (PathFinder__uget_openPriorityQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (PathFinder__uget_closedSet this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_discoveryCalculation : i64 = 0:i64
    local l_node : i64 = 0:i64
    local l_targetColumn : i64 = (jm_getColumn_0 (deref l_target))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_targetRow : i64 = (jm_getRow_0 (deref l_target))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sizeX : i64 = (jr_alen (PathFinder__uget_costArray this))
    local l_sizeY : i64 = (jr_alen (jr_aget (PathFinder__uget_costArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = 0:i64
    local jfirst_N74381 : bool = true
    loop ()
        if (not (deref jfirst_N74381))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N74381 = false
        if (not (jt (jb ((deref l_column) < (deref l_sizeX)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N74389 : bool = true
        loop ()
            if (not (deref jfirst_N74389))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N74389 = false
            if (not (jt (jb ((deref l_row) < (deref l_sizeY)))))
                break;
            l_discoveryCalculation = (jladd (jm_abs_1__hI (PathFinder__uget_mathUtil this) (ji ((deref l_column) - (deref l_targetColumn)))) (jm_abs_1__hI (PathFinder__uget_mathUtil this) (ji ((deref l_row) - (deref l_targetRow)))))
            if ((deref jexc) != 0:i64)
                break;
            l_node = (jr_aget (jr_aget (PathFinder__uget_costArray this) (deref l_column)) (deref l_row))
            if ((deref jexc) != 0:i64)
                break;
            (jsetf_totalCostP (jgetf_pathFindingNodeCostInfoP (deref l_node)) 0:i64)
            (jsetf_costToEndP (jgetf_pathFindingNodeCostInfoP (deref l_node)) (deref l_discoveryCalculation))
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_startNode : i64 = (jr_aget (jr_aget (PathFinder__uget_costArray this) (jm_getColumn_0 (deref l_start))) (jm_getRow_0 (deref l_start)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_startNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapInterface : i64 = (PathFinder__uget_geographicMapInterface this)
    local l_basicGeographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_targetNode : i64 = (jr_aget (jr_aget (PathFinder__uget_costArray this) (jm_getColumn_0 (deref l_target))) (jm_getRow_0 (deref l_target)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_current : i64 = 0:i64
    local jfirst_N75163 : bool = true
    loop ()
        if ((not (deref jfirst_N75163)) and (not (jt (jnot (jm_isEmpty_0 (PathFinder__uget_openPriorityQueue this))))))
            break;
        jfirst_N75163 = false
        l_current = (jm_poll_0 (PathFinder__uget_openPriorityQueue this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xPathFindingNodeCost (PathFinder__uget_closedSet this) (deref l_current))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_equals_1__hO__xPathFindingNodeCost (deref l_current) (deref l_targetNode)))
            return (jm_extractPath_2__hOO__xGeographicMapCellPosition_PathFindingNodeCost this (deref l_start) (deref l_current))
        local l_neighbor : i64 = 0:i64
        local l_neighborInfo : i64 = 0:i64
        local l_calculatedCost : i64 = 0:i64
        local l_column : i64 = (ji ((jm_getColumn_0 (jgetf_geographicMapCellPosition (deref l_current))) - 1:i64))
        local jfirst_N75390 : bool = true
        loop ()
            if (not (deref jfirst_N75390))
                l_column = (ji ((deref l_column) + 1:i64))
                _;
            jfirst_N75390 = false
            if (not (jt (jb ((deref l_column) < (ji ((jm_getColumn_0 (jgetf_geographicMapCellPosition (deref l_current))) + 2:i64))))))
                break;
            local l_row : i64 = (ji ((jm_getRow_0 (jgetf_geographicMapCellPosition (deref l_current))) - 1:i64))
            local jfirst_N75398 : bool = true
            loop ()
                if (not (deref jfirst_N75398))
                    l_row = (ji ((deref l_row) + 1:i64))
                    _;
                jfirst_N75398 = false
                if (not (jt (jb ((deref l_row) < (ji ((jm_getRow_0 (jgetf_geographicMapCellPosition (deref l_current))) + 2:i64))))))
                    break;
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_column) > 0:i64))) and (jt (jb ((deref l_row) > 0:i64)))))) and (jt (jb ((deref l_column) < (jm_getColumns_0 (deref l_allBinaryTiledLayer)))))))) and (jt (jb ((deref l_row) < (jm_getRows_0 (deref l_allBinaryTiledLayer)))))))) and (jt (jm_isOnMap_1__hU (deref l_geographicMapInterface) (jm_getAt_2__hII (deref l_basicGeographicMapCellPositionFactory) (deref l_column) (deref l_row)))))))
                    l_neighbor = (jr_aget (jr_aget (PathFinder__uget_costArray this) (deref l_column)) (deref l_row))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hO__xPathFindingNodeCost (PathFinder__uget_closedSet this) (deref l_neighbor)))
                        repeat;
                    l_neighborInfo = (jgetf_pathFindingNodeCostInfoP (deref l_neighbor))
                    l_calculatedCost = (jladd (jladd (jgetf_costToEndP (deref l_neighborInfo)) (jgetf_costFromStartP (deref l_neighborInfo))) (jgetf_totalCostP (jgetf_pathFindingNodeCostInfoP (deref l_current))))
                    if (jt (jb ((jt (jb ((deref l_calculatedCost) < (jgetf_totalCostP (deref l_neighborInfo))))) or (jt (jnot (jm_contains_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_neighbor)))))))
                        (jsetf_totalCostP (deref l_neighborInfo) (deref l_calculatedCost))
                        (jsetf_parent (deref l_neighbor) (deref l_current))
                        if (jt (jnot (jm_contains_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_neighbor))))
                            if (jt (jm_isOfFourDirections_2__hUU (deref l_geographicMapInterface) (jgetf_geographicMapCellPosition (deref l_current)) (jgetf_geographicMapCellPosition (deref l_neighbor))))
                                (jm_add_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_neighbor))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinder__m_findPathStart_3__pOOO__xGeographicMapCellPosition_GeographicMapCellPosition_MultipassState i64 i64 i64 i64 -> i64
fn PathFinder__m_findPathStart_3__pOOO__xGeographicMapCellPosition_GeographicMapCellPosition_MultipassState (this p_start p_target p_multipassState)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_target = (jI p_target)
    let p_multipassState = (jI p_multipassState)
    local l_start : i64 = p_start
    local l_target : i64 = p_target
    local l_multipassState : i64 = p_multipassState
    (jm_clear_0 (PathFinder__uget_openPriorityQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (PathFinder__uget_closedSet this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_discoveryCalculation : i64 = 0:i64
    local l_node : i64 = 0:i64
    local l_targetColumn : i64 = (jm_getColumn_0 (deref l_target))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_targetRow : i64 = (jm_getRow_0 (deref l_target))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sizeX : i64 = (jr_alen (PathFinder__uget_costArray this))
    local l_sizeY : i64 = (jr_alen (jr_aget (PathFinder__uget_costArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_column : i64 = 0:i64
    local jfirst_N76756 : bool = true
    loop ()
        if (not (deref jfirst_N76756))
            l_column = (ji ((deref l_column) + 1:i64))
            _;
        jfirst_N76756 = false
        if (not (jt (jb ((deref l_column) < (deref l_sizeX)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N76764 : bool = true
        loop ()
            if (not (deref jfirst_N76764))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N76764 = false
            if (not (jt (jb ((deref l_row) < (deref l_sizeY)))))
                break;
            l_discoveryCalculation = (jladd (jm_abs_1__hI (PathFinder__uget_mathUtil this) (ji ((deref l_column) - (deref l_targetColumn)))) (jm_abs_1__hI (PathFinder__uget_mathUtil this) (ji ((deref l_row) - (deref l_targetRow)))))
            if ((deref jexc) != 0:i64)
                break;
            l_node = (jr_aget (jr_aget (PathFinder__uget_costArray this) (deref l_column)) (deref l_row))
            if ((deref jexc) != 0:i64)
                break;
            (jsetf_totalCostP (jgetf_pathFindingNodeCostInfoP (deref l_node)) 0:i64)
            (jsetf_costToEndP (jgetf_pathFindingNodeCostInfoP (deref l_node)) (deref l_discoveryCalculation))
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_startNode : i64 = (jr_aget (jr_aget (PathFinder__uget_costArray this) (jm_getColumn_0 (deref l_start))) (jm_getRow_0 (deref l_start)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_startNode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_step (deref l_multipassState) (ji ((jgetf_step (deref l_multipassState)) + 1:i64)))
    return 0:i64
# jsig PathFinder__m_findPathEnd_3__pOOO__xGeographicMapCellPosition_GeographicMapCellPosition_MultipassState i64 i64 i64 i64 -> i64
fn PathFinder__m_findPathEnd_3__pOOO__xGeographicMapCellPosition_GeographicMapCellPosition_MultipassState (this p_start p_target p_multipassState)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_target = (jI p_target)
    let p_multipassState = (jI p_multipassState)
    local l_start : i64 = p_start
    local l_target : i64 = p_target
    local l_multipassState : i64 = p_multipassState
    local l_geographicMapInterface : i64 = (PathFinder__uget_geographicMapInterface this)
    local l_basicGeographicMapCellPositionFactory : i64 = (jm_getGeographicMapCellPositionFactory_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_targetNode : i64 = (jr_aget (jr_aget (PathFinder__uget_costArray this) (jm_getColumn_0 (deref l_target))) (jm_getRow_0 (deref l_target)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_current : i64 = 0:i64
    local l_total : i64 = 0:i64
    local jfirst_N77709 : bool = true
    loop ()
        if ((not (deref jfirst_N77709)) and (not (jt (jnot (jm_isEmpty_0 (PathFinder__uget_openPriorityQueue this))))))
            break;
        jfirst_N77709 = false
        l_current = (jm_poll_0 (PathFinder__uget_openPriorityQueue this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xPathFindingNodeCost (PathFinder__uget_closedSet this) (deref l_current))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_equals_1__hO__xPathFindingNodeCost (deref l_current) (deref l_targetNode)))
            return (jm_extractPath_2__hOO__xGeographicMapCellPosition_PathFindingNodeCost this (deref l_start) (deref l_current))
        local l_neighbor : i64 = 0:i64
        local l_neighborInfo : i64 = 0:i64
        local l_calculatedCost : i64 = 0:i64
        local l_column : i64 = (ji ((jm_getColumn_0 (jgetf_geographicMapCellPosition (deref l_current))) - 1:i64))
        local jfirst_N77936 : bool = true
        loop ()
            if (not (deref jfirst_N77936))
                l_column = (ji ((deref l_column) + 1:i64))
                _;
            jfirst_N77936 = false
            if (not (jt (jb ((deref l_column) < (ji ((jm_getColumn_0 (jgetf_geographicMapCellPosition (deref l_current))) + 2:i64))))))
                break;
            local l_row : i64 = (ji ((jm_getRow_0 (jgetf_geographicMapCellPosition (deref l_current))) - 1:i64))
            local jfirst_N77944 : bool = true
            loop ()
                if (not (deref jfirst_N77944))
                    l_row = (ji ((deref l_row) + 1:i64))
                    _;
                jfirst_N77944 = false
                if (not (jt (jb ((deref l_row) < (ji ((jm_getRow_0 (jgetf_geographicMapCellPosition (deref l_current))) + 2:i64))))))
                    break;
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_column) > 0:i64))) and (jt (jb ((deref l_row) > 0:i64)))))) and (jt (jb ((deref l_column) < (jm_getColumns_0 (deref l_allBinaryTiledLayer)))))))) and (jt (jb ((deref l_row) < (jm_getRows_0 (deref l_allBinaryTiledLayer)))))))) and (jt (jm_isOnMap_1__hU (deref l_geographicMapInterface) (jm_getAt_2__hII (deref l_basicGeographicMapCellPositionFactory) (deref l_column) (deref l_row)))))))
                    l_neighbor = (jr_aget (jr_aget (PathFinder__uget_costArray this) (deref l_column)) (deref l_row))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_contains_1__hO__xPathFindingNodeCost (PathFinder__uget_closedSet this) (deref l_neighbor)))
                        repeat;
                    l_neighborInfo = (jgetf_pathFindingNodeCostInfoP (deref l_neighbor))
                    l_calculatedCost = (jladd (jladd (jgetf_costToEndP (deref l_neighborInfo)) (jgetf_costFromStartP (deref l_neighborInfo))) (jgetf_totalCostP (jgetf_pathFindingNodeCostInfoP (deref l_current))))
                    if (jt (jb ((jt (jb ((deref l_calculatedCost) < (jgetf_totalCostP (deref l_neighborInfo))))) or (jt (jnot (jm_contains_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_neighbor)))))))
                        (jsetf_totalCostP (deref l_neighborInfo) (deref l_calculatedCost))
                        (jsetf_parent (deref l_neighbor) (deref l_current))
                        if (jt (jnot (jm_contains_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_neighbor))))
                            if (jt (jm_isOfFourDirections_2__hUU (deref l_geographicMapInterface) (jgetf_geographicMapCellPosition (deref l_current)) (jgetf_geographicMapCellPosition (deref l_neighbor))))
                                (jm_add_1__hO__xPathFindingNodeCost (PathFinder__uget_openPriorityQueue this) (deref l_neighbor))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        l_total = (ji ((deref l_total) + 1:i64))
        if (jt (jb ((deref l_total) > 10:i64)))
            return (jm_getImmutableInstance_0 (PathFinder__uget_basicArrayListUtil this))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFinder__m_extractPath_2__pOO__xGeographicMapCellPosition_PathFindingNodeCost i64 i64 i64 -> i64
fn PathFinder__m_extractPath_2__pOO__xGeographicMapCellPosition_PathFindingNodeCost (this p_start p_current)
    returning i64
    let this = (jI this)
    let p_start = (jI p_start)
    let p_current = (jI p_current)
    local l_start : i64 = p_start
    local l_current : i64 = p_current
    local l_path : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((jgetf_parent (deref l_current)) != (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
            (jm_add_1__hU (deref l_path) (jgetf_geographicMapCellPosition (deref l_current)))
            if ((deref jexc) != 0:i64)
                break;
            l_current = (jgetf_parent (deref l_current))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xGeographicMapCellPosition (deref l_path) (deref l_start))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_reverse_1__hO__xBasicArrayList (PathFinder__uget_basicArrayListUtil this) (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_path)

