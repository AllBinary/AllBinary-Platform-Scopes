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
# jclass PathFindingNodeCostInfoData extends Object
# jfield PathFindingNodeCostInfoData MAX_TOTAL_COST MAX_NODE_COST
global PathFindingNodeCostInfoData__sinit = 0:i64
global PathFindingNodeCostInfoData__sv_instance = 0:i64
# jsig PathFindingNodeCostInfoData__sget_instance -> i64
fn PathFindingNodeCostInfoData__sget_instance ()
    returning i64
    (PathFindingNodeCostInfoData__clinit)
    return (deref PathFindingNodeCostInfoData__sv_instance)
# jsig PathFindingNodeCostInfoData__sset_instance i64 -> i64
fn PathFindingNodeCostInfoData__sset_instance (v)
    returning i64
    let v = (jI v)
    (PathFindingNodeCostInfoData__clinit)
    PathFindingNodeCostInfoData__sv_instance = v
    return v
# jsig PathFindingNodeCostInfoData__clinit -> i64
fn PathFindingNodeCostInfoData__clinit ()
    returning i64
    if ((deref PathFindingNodeCostInfoData__sinit) != 0:i64)
        return 0:i64
    PathFindingNodeCostInfoData__sinit = 1:i64
    (Object__clinit)
    PathFindingNodeCostInfoData__sv_instance = (PathFindingNodeCostInfoData__new_0)
    return 0:i64
# jsig PathFindingNodeCostInfoData__initFields i64 -> i64
fn PathFindingNodeCostInfoData__initFields (this)
    returning i64
    let this = (jI this)
    (PathFindingNodeCostInfoData__uset_MAX_TOTAL_COST this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNodeCostInfoData__uset_MAX_NODE_COST this (jidiv (Integer__sget_MAX_VALUE) 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingNodeCostInfoData__s_getInstance_0 -> i64
fn PathFindingNodeCostInfoData__s_getInstance_0 ()
    returning i64
    (PathFindingNodeCostInfoData__clinit)
    return (PathFindingNodeCostInfoData__sget_instance)
# jsig PathFindingNodeCostInfoData__init_0 i64 -> i64
fn PathFindingNodeCostInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingNodeCostInfoData__initFields this)
    return 0:i64
# jsig PathFindingNodeCostInfoData__new_0 -> i64
fn PathFindingNodeCostInfoData__new_0 ()
    returning i64
    (PathFindingNodeCostInfoData__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingNodeCostInfoData) (deref jsize_PathFindingNodeCostInfoData))
    (PathFindingNodeCostInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

