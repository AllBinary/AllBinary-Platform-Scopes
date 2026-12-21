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
# jpackage org.allbinary.game.layer
# jclass WaypointPathRunnableBase extends Object implements RunnableInterface PriorityRunnable
# jfield WaypointPathRunnableBase layerDistanceUtil pathFindingLayer targetPathFindingLayer priorityP runningP
global WaypointPathRunnableBase__sinit = 0:i64
# jsig WaypointPathRunnableBase__clinit -> i64
fn WaypointPathRunnableBase__clinit ()
    returning i64
    if ((deref WaypointPathRunnableBase__sinit) != 0:i64)
        return 0:i64
    WaypointPathRunnableBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WaypointPathRunnableBase__initFields i64 -> i64
fn WaypointPathRunnableBase__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointPathRunnableBase__uset_layerDistanceUtil this (LayerDistanceUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointPathRunnableBase__uset_pathFindingLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointPathRunnableBase__uset_targetPathFindingLayer this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointPathRunnableBase__uset_priorityP this (Integer__sget_MAX_VALUE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointPathRunnableBase__init_0 i64 -> i64
fn WaypointPathRunnableBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (WaypointPathRunnableBase__initFields this)
# jsig WaypointPathRunnableBase__new_0 -> i64
fn WaypointPathRunnableBase__new_0 ()
    returning i64
    (WaypointPathRunnableBase__clinit)
    local this : i64 = (jnew (deref jcid_WaypointPathRunnableBase) (deref jsize_WaypointPathRunnableBase))
    (WaypointPathRunnableBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointPathRunnableBase__m_isRunning_0 i64 -> i64
fn WaypointPathRunnableBase__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointPathRunnableBase__uget_runningP this)
# jsig WaypointPathRunnableBase__m_setRunning_1__pZ i64 i64 -> i64
fn WaypointPathRunnableBase__m_setRunning_1__pZ (this p_isRunning)
    returning i64
    let this = (jI this)
    let p_isRunning = (jI p_isRunning)
    local l_isRunning : i64 = p_isRunning
    (WaypointPathRunnableBase__uset_runningP this (deref l_isRunning))
    return 0:i64
# jsig WaypointPathRunnableBase__m_setThread_1__pO__xThread i64 i64 -> i64
fn WaypointPathRunnableBase__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig WaypointPathRunnableBase__m_setTargetLayer_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointPathRunnableBase__m_setTargetLayer_1__pO__xPathFindingLayerInterface (this p_waypointLayer)
    returning i64
    let this = (jI this)
    let p_waypointLayer = (jI p_waypointLayer)
    local l_waypointLayer : i64 = p_waypointLayer
    (WaypointPathRunnableBase__uset_targetPathFindingLayer this (deref l_waypointLayer))
    (jm_setPriority_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointPathRunnableBase__m_setPriority_0 i64 -> i64
fn WaypointPathRunnableBase__m_setPriority_0 (this)
    returning i64
    let this = (jI this)
    local l_pathFindingLayer : i64 = (WaypointPathRunnableBase__uget_pathFindingLayer this)
    local l_targetLayer : i64 = (WaypointPathRunnableBase__uget_targetPathFindingLayer this)
    if (jt (jb ((deref l_targetLayer) != 0:i64)))
        local l_distance : i64 = (jm_getDistance_2__hOO__xAllBinaryLayer_AllBinaryLayer (WaypointPathRunnableBase__uget_layerDistanceUtil this) (deref l_targetLayer) (deref l_pathFindingLayer))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_distanceCategory : i64 = (jidiv (deref l_distance) 70:i64)
        (WaypointPathRunnableBase__uset_priorityP this (deref l_distanceCategory))
        _;
    return 0:i64
# jsig WaypointPathRunnableBase__m_getTargetLayer_0 i64 -> i64
fn WaypointPathRunnableBase__m_getTargetLayer_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointPathRunnableBase__uget_targetPathFindingLayer this)
# jsig WaypointPathRunnableBase__m_setUnitLayer_1__pO__xPathFindingLayerInterface i64 i64 -> i64
fn WaypointPathRunnableBase__m_setUnitLayer_1__pO__xPathFindingLayerInterface (this p_unitLayer)
    returning i64
    let this = (jI this)
    let p_unitLayer = (jI p_unitLayer)
    local l_unitLayer : i64 = p_unitLayer
    (WaypointPathRunnableBase__uset_pathFindingLayer this (deref l_unitLayer))
    return 0:i64
# jsig WaypointPathRunnableBase__m_getPriority_0 i64 -> i64
fn WaypointPathRunnableBase__m_getPriority_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointPathRunnableBase__uget_priorityP this)
# jsig WaypointPathRunnableBase__m_isDone_0 i64 -> i64
fn WaypointPathRunnableBase__m_isDone_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig WaypointPathRunnableBase__m_run_0 i64 -> i64
fn WaypointPathRunnableBase__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WaypointPathRunnableBase__m_reset_0 i64 -> i64
fn WaypointPathRunnableBase__m_reset_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

