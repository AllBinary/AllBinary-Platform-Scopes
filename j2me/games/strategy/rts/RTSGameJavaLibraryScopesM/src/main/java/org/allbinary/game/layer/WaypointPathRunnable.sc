#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jclass WaypointPathRunnable extends WaypointPathRunnableBase
# jfield WaypointPathRunnable logUtil
global WaypointPathRunnable__sinit = 0:i64
# jsig WaypointPathRunnable__clinit -> i64
fn WaypointPathRunnable__clinit ()
    returning i64
    if ((deref WaypointPathRunnable__sinit) != 0:i64)
        return 0:i64
    WaypointPathRunnable__sinit = 1:i64
    (WaypointPathRunnableBase__clinit)
    return 0:i64
# jsig WaypointPathRunnable__initFields i64 -> i64
fn WaypointPathRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointPathRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointPathRunnable__init_0 i64 -> i64
fn WaypointPathRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (WaypointPathRunnableBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointPathRunnable__initFields this)
    return 0:i64
# jsig WaypointPathRunnable__new_0 -> i64
fn WaypointPathRunnable__new_0 ()
    returning i64
    (WaypointPathRunnable__clinit)
    local this : i64 = (jnew (deref jcid_WaypointPathRunnable) (deref jsize_WaypointPathRunnable))
    (WaypointPathRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointPathRunnable__m_run_0 i64 -> i64
fn WaypointPathRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_start_1__hU (jm_getWaypointRunnableLogHelper_0 (WaypointPathRunnable__uget_pathFindingLayer this)) (WaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        local l_waypointBehavior : i64 = (jm_getWaypointBehavior_0 (WaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 (WaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_geographicMapCellPosition) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Should never be running here")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setWaypointPathsList_1__hU (deref l_waypointBehavior) (jm_getPathsListRunnable_1__hO__xGeographicMapCellPosition (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (WaypointPathRunnable__uget_targetPathFindingLayer this))) (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_end_1__hU (jm_getWaypointRunnableLogHelper_0 (WaypointPathRunnable__uget_pathFindingLayer this)) (WaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        (Thread__s_sleep_1__hU (jladd 15:i64 (ji ((WaypointPathRunnable__uget_priorityP this) * 2:i64))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (WaypointPathRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointPathRunnable__m_isDone_0 i64 -> i64
fn WaypointPathRunnable__m_isDone_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64

