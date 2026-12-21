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
# jclass PathFindingNodeCost extends PathFindingNode implements Comparable
# jfield PathFindingNodeCost commonSeps pathFindingNodeCostInfoP
global PathFindingNodeCost__sinit = 0:i64
global PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY = 0:i64
# jsig PathFindingNodeCost__sget_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY -> i64
fn PathFindingNodeCost__sget_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY ()
    returning i64
    (PathFindingNodeCost__clinit)
    return (deref PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY)
# jsig PathFindingNodeCost__sset_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY i64 -> i64
fn PathFindingNodeCost__sset_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY (v)
    returning i64
    let v = (jI v)
    (PathFindingNodeCost__clinit)
    PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY = v
    return v
# jsig PathFindingNodeCost__clinit -> i64
fn PathFindingNodeCost__clinit ()
    returning i64
    if ((deref PathFindingNodeCost__sinit) != 0:i64)
        return 0:i64
    PathFindingNodeCost__sinit = 1:i64
    (PathFindingNode__clinit)
    PathFindingNodeCost__sv_NULL_PATH_FINDING_NODE_COST_ARRAY_ARRAY = (jr_newArray2 0:i64 0:i64)
    return 0:i64
# jsig PathFindingNodeCost__initFields i64 -> i64
fn PathFindingNodeCost__initFields (this)
    returning i64
    let this = (jI this)
    (PathFindingNodeCost__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNodeCost__init_3 i64 i64 i64 i64 -> i64
fn PathFindingNodeCost__init_3 (this p_parent p_geographicMapCellPosition p_pathFindingNodeCostInfo)
    returning i64
    let this = (jI this)
    let p_parent = (jI p_parent)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_pathFindingNodeCostInfo = (jI p_pathFindingNodeCostInfo)
    local l_parent : i64 = p_parent
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_pathFindingNodeCostInfo : i64 = p_pathFindingNodeCostInfo
    (PathFindingNode__init_2 this (deref l_parent) (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNodeCost__initFields this)
    (PathFindingNodeCost__uset_pathFindingNodeCostInfoP this (deref l_pathFindingNodeCostInfo))
    if (jt (jb ((PathFindingNodeCost__uget_geographicMapCellPosition this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "No GeographicMapCellPosition")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jm_getPathFindingNodeCostInfo_0 this) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "No PathFindingNodeCostInfo")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PathFindingNodeCost__new_3 i64 i64 i64 -> i64
fn PathFindingNodeCost__new_3 (p_parent p_geographicMapCellPosition p_pathFindingNodeCostInfo)
    returning i64
    let p_parent = (jI p_parent)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    let p_pathFindingNodeCostInfo = (jI p_pathFindingNodeCostInfo)
    (PathFindingNodeCost__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingNodeCost) (deref jsize_PathFindingNodeCost))
    (PathFindingNodeCost__init_3 (deref this) p_parent p_geographicMapCellPosition p_pathFindingNodeCostInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingNodeCost__m_getPathFindingNodeCostInfo_0 i64 -> i64
fn PathFindingNodeCost__m_getPathFindingNodeCostInfo_0 (this)
    returning i64
    let this = (jI this)
    return (PathFindingNodeCost__uget_pathFindingNodeCostInfoP this)
# jsig PathFindingNodeCost__m_setPathFindingNodeCostInfo_1__pO__xPathFindingNodeCostInfo i64 i64 -> i64
fn PathFindingNodeCost__m_setPathFindingNodeCostInfo_1__pO__xPathFindingNodeCostInfo (this p_pathFindingNodeCostInfo)
    returning i64
    let this = (jI this)
    let p_pathFindingNodeCostInfo = (jI p_pathFindingNodeCostInfo)
    local l_pathFindingNodeCostInfo : i64 = p_pathFindingNodeCostInfo
    (PathFindingNodeCost__uset_pathFindingNodeCostInfoP this (deref l_pathFindingNodeCostInfo))
    return 0:i64
# jsig PathFindingNodeCost__m_compareTo_1__pO__xPathFindingNodeCost i64 i64 -> i64
fn PathFindingNodeCost__m_compareTo_1__pO__xPathFindingNodeCost (this p_pathFindingNodeCost)
    returning i64
    let this = (jI this)
    let p_pathFindingNodeCost = (jI p_pathFindingNodeCost)
    local l_pathFindingNodeCost : i64 = p_pathFindingNodeCost
    return (jm_compareTo_1__hU (PathFindingNodeCost__uget_pathFindingNodeCostInfoP this) (jgetf_pathFindingNodeCostInfoP (deref l_pathFindingNodeCost)))
# jsig PathFindingNodeCost__m_toString_0 i64 -> i64
fn PathFindingNodeCost__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COLON_SEP (CommonLabels__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getPathFindingNodeCostInfo_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Path: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (PathFindingNodeCost__uget_geographicMapCellPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathFindingNode : i64 = (PathFindingNodeCost__uget_parent this)
    loop ()
        if (jt (jb ((deref l_pathFindingNode) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jgetf_geographicMapCellPosition (deref l_pathFindingNode))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (PathFindingNodeCost__uget_commonSeps this)))
            if ((deref jexc) != 0:i64)
                break;
            l_pathFindingNode = (jgetf_parent (deref l_pathFindingNode))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

