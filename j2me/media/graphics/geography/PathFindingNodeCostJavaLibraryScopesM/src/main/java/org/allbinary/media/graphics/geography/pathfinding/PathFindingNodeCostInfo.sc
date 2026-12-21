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
# jclass PathFindingNodeCostInfo extends Object implements Comparable
# jfield PathFindingNodeCostInfo pathFindingNodeCostInfoData costFromStartP costToEndP totalCostP
global PathFindingNodeCostInfo__sinit = 0:i64
# jsig PathFindingNodeCostInfo__clinit -> i64
fn PathFindingNodeCostInfo__clinit ()
    returning i64
    if ((deref PathFindingNodeCostInfo__sinit) != 0:i64)
        return 0:i64
    PathFindingNodeCostInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PathFindingNodeCostInfo__initFields i64 -> i64
fn PathFindingNodeCostInfo__initFields (this)
    returning i64
    let this = (jI this)
    (PathFindingNodeCostInfo__uset_pathFindingNodeCostInfoData this (PathFindingNodeCostInfoData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNodeCostInfo__init_2 i64 i64 i64 -> i64
fn PathFindingNodeCostInfo__init_2 (this p_costFromStart p_costToGoal)
    returning i64
    let this = (jI this)
    let p_costFromStart = (jI p_costFromStart)
    let p_costToGoal = (jI p_costToGoal)
    local l_costFromStart : i64 = p_costFromStart
    local l_costToGoal : i64 = p_costToGoal
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNodeCostInfo__initFields this)
    (PathFindingNodeCostInfo__uset_costFromStartP this (deref l_costFromStart))
    (PathFindingNodeCostInfo__uset_costToEndP this (deref l_costToGoal))
    (jm_setCalculatedTotalCost_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNodeCostInfo__new_2 i64 i64 -> i64
fn PathFindingNodeCostInfo__new_2 (p_costFromStart p_costToGoal)
    returning i64
    let p_costFromStart = (jI p_costFromStart)
    let p_costToGoal = (jI p_costToGoal)
    (PathFindingNodeCostInfo__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingNodeCostInfo) (deref jsize_PathFindingNodeCostInfo))
    (PathFindingNodeCostInfo__init_2 (deref this) p_costFromStart p_costToGoal)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingNodeCostInfo__m_setCostToEnd_1__pL i64 i64 -> i64
fn PathFindingNodeCostInfo__m_setCostToEnd_1__pL (this p_costToEnd)
    returning i64
    let this = (jI this)
    let p_costToEnd = (jI p_costToEnd)
    local l_costToEnd : i64 = p_costToEnd
    (PathFindingNodeCostInfo__uset_costToEndP this (deref l_costToEnd))
    return 0:i64
# jsig PathFindingNodeCostInfo__m_setTotalCost_1__pL i64 i64 -> i64
fn PathFindingNodeCostInfo__m_setTotalCost_1__pL (this p_totalCost)
    returning i64
    let this = (jI this)
    let p_totalCost = (jI p_totalCost)
    local l_totalCost : i64 = p_totalCost
    (PathFindingNodeCostInfo__uset_totalCostP this (deref l_totalCost))
    return 0:i64
# jsig PathFindingNodeCostInfo__m_setCalculatedTotalCost_0 i64 -> i64
fn PathFindingNodeCostInfo__m_setCalculatedTotalCost_0 (this)
    returning i64
    let this = (jI this)
    (PathFindingNodeCostInfo__uset_totalCostP this (jladd (PathFindingNodeCostInfo__uget_costFromStartP this) (PathFindingNodeCostInfo__uget_costToEndP this)))
    if (jt (jb ((PathFindingNodeCostInfo__uget_totalCostP this) > (jgetf_MAX_NODE_COST (PathFindingNodeCostInfo__uget_pathFindingNodeCostInfoData this)))))
        (jthrow (Exception__new_1 (jr_str "Max Cost Exceeded")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PathFindingNodeCostInfo__m_setCostFromStart_1__pL i64 i64 -> i64
fn PathFindingNodeCostInfo__m_setCostFromStart_1__pL (this p_cost)
    returning i64
    let this = (jI this)
    let p_cost = (jI p_cost)
    local l_cost : i64 = p_cost
    (PathFindingNodeCostInfo__uset_costFromStartP this (deref l_cost))
    return 0:i64
# jsig PathFindingNodeCostInfo__m_addCostFromStart_1__pL i64 i64 -> i64
fn PathFindingNodeCostInfo__m_addCostFromStart_1__pL (this p_cost)
    returning i64
    let this = (jI this)
    let p_cost = (jI p_cost)
    local l_cost : i64 = p_cost
    (PathFindingNodeCostInfo__uset_costFromStartP this (jladd (PathFindingNodeCostInfo__uget_costFromStartP this) (deref l_cost)))
    return 0:i64
# jsig PathFindingNodeCostInfo__m_compareTo_1__pO__xPathFindingNodeCostInfo i64 i64 -> i64
fn PathFindingNodeCostInfo__m_compareTo_1__pO__xPathFindingNodeCostInfo (this p_pathFindingNodeCostInfo)
    returning i64
    let this = (jI this)
    let p_pathFindingNodeCostInfo = (jI p_pathFindingNodeCostInfo)
    local l_pathFindingNodeCostInfo : i64 = p_pathFindingNodeCostInfo
    if (jt (jb ((PathFindingNodeCostInfo__uget_totalCostP this) < (jgetf_totalCostP (deref l_pathFindingNodeCostInfo)))))
        return -1:i64
    else
        if (jt (jb ((PathFindingNodeCostInfo__uget_totalCostP this) > (jgetf_totalCostP (deref l_pathFindingNodeCostInfo)))))
            return 1:i64
        _;
    return 0:i64
# jsig PathFindingNodeCostInfo__m_toString_0 i64 -> i64
fn PathFindingNodeCostInfo__m_toString_0 (this)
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
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "CostFromStart: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (PathFindingNodeCostInfo__uget_costFromStartP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " CostToEnd: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (PathFindingNodeCostInfo__uget_costToEndP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " TotalCost: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hL (deref l_stringBuffer) (PathFindingNodeCostInfo__uget_totalCostP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

