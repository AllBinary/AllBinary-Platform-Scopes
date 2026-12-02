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
# jclass MultipassWaypointPathRunnable extends WaypointPathRunnableBase
# jfield MultipassWaypointPathRunnable logUtil basicArrayListUtil multipassState done list pathFindingInfo FIRST_RUNNABLE SECOND_RUNNABLE END_RUNNABLE ALREADY_ENDED_RUNNABLE currentPassRunnable
global MultipassWaypointPathRunnable__sinit = 0:i64
# jsig MultipassWaypointPathRunnable__clinit -> i64
fn MultipassWaypointPathRunnable__clinit ()
    returning i64
    if ((deref MultipassWaypointPathRunnable__sinit) != 0:i64)
        return 0:i64
    MultipassWaypointPathRunnable__sinit = 1:i64
    (WaypointPathRunnableBase__clinit)
    return 0:i64
# jsig MultipassWaypointPathRunnable__initFields i64 -> i64
fn MultipassWaypointPathRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (MultipassWaypointPathRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_multipassState this (MultipassState__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_done this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_list this (jm_getImmutableInstance_0 (MultipassWaypointPathRunnable__uget_basicArrayListUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_pathFindingInfo this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_FIRST_RUNNABLE this (FirstRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_SECOND_RUNNABLE this (SecondRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_END_RUNNABLE this (EndRunnable__new_2 this this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_ALREADY_ENDED_RUNNABLE this (MultipassWaypointPathRunnable_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_currentPassRunnable this (MultipassWaypointPathRunnable__uget_FIRST_RUNNABLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassWaypointPathRunnable__init_0 i64 -> i64
fn MultipassWaypointPathRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (WaypointPathRunnableBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__initFields this)
    return 0:i64
# jsig MultipassWaypointPathRunnable__new_0 -> i64
fn MultipassWaypointPathRunnable__new_0 ()
    returning i64
    (MultipassWaypointPathRunnable__clinit)
    local this : i64 = (jnew (deref jcid_MultipassWaypointPathRunnable) (deref jsize_MultipassWaypointPathRunnable))
    (MultipassWaypointPathRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipassWaypointPathRunnable__m_setRunning_1__pZ i64 i64 -> i64
fn MultipassWaypointPathRunnable__m_setRunning_1__pZ (this p_isRunning)
    returning i64
    let this = (jI this)
    let p_isRunning = (jI p_isRunning)
    local l_isRunning : i64 = p_isRunning
    (MultipassWaypointPathRunnable__uset_runningP this (deref l_isRunning))
    if (jt (MultipassWaypointPathRunnable__uget_runningP this))
        (jm_reset_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (MultipassWaypointPathRunnable__uset_done this 0:i64)
        _;
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_run_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_run_0 (MultipassWaypointPathRunnable__uget_currentPassRunnable this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_reset2_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_reset2_0 (this)
    returning i64
    let this = (jI this)
    (jsetf_step (MultipassWaypointPathRunnable__uget_multipassState this) 0:i64)
    (jsetf_iteration (MultipassWaypointPathRunnable__uget_multipassState this) 0:i64)
    (jsetf_iteration2 (MultipassWaypointPathRunnable__uget_multipassState this) 0:i64)
    (MultipassWaypointPathRunnable__uset_pathFindingInfo this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_finish_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_finish_0 (this)
    returning i64
    let this = (jI this)
    (jm_reset2_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_currentPassRunnable this (MultipassWaypointPathRunnable__uget_ALREADY_ENDED_RUNNABLE this))
    (MultipassWaypointPathRunnable__uset_done this 1:i64)
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_isDone_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_isDone_0 (this)
    returning i64
    let this = (jI this)
    return (MultipassWaypointPathRunnable__uget_done this)
# jsig MultipassWaypointPathRunnable__m_reset_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_reset2_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__uset_currentPassRunnable this (MultipassWaypointPathRunnable__uget_FIRST_RUNNABLE this))
    (MultipassWaypointPathRunnable__uset_done this 0:i64)
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_processFirstRunnable_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_processFirstRunnable_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_start_1__hU (jm_getWaypointRunnableLogHelper_0 (MultipassWaypointPathRunnable__uget_pathFindingLayer this)) (MultipassWaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_reset2_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 (MultipassWaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_geographicMapCellPosition) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "Should never be running here")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (MultipassWaypointPathRunnable__uset_pathFindingInfo this (jm_getPathFindingInfo_1__hO (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (MultipassWaypointPathRunnable__uget_targetPathFindingLayer this))) (deref l_geographicMapCellPosition)))
        if ((deref jexc) != 0:i64)
            break;
        local l_localPathFindingInfo : i64 = (MultipassWaypointPathRunnable__uget_pathFindingInfo this)
        (MultipassWaypointPathRunnable__uset_list this (jm_getPathsList_3__hOOO (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (MultipassWaypointPathRunnable__uget_targetPathFindingLayer this))) (deref l_geographicMapCellPosition) (deref l_localPathFindingInfo) (MultipassWaypointPathRunnable__uget_multipassState this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((MultipassWaypointPathRunnable__uget_list this) != (jm_getImmutableInstance_0 (MultipassWaypointPathRunnable__uget_basicArrayListUtil this)))))
            (jm_run_0 (MultipassWaypointPathRunnable__uget_END_RUNNABLE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (MultipassWaypointPathRunnable__uset_currentPassRunnable this (MultipassWaypointPathRunnable__uget_SECOND_RUNNABLE this))
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (MultipassWaypointPathRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_finish_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_processSecondRunnable_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_processSecondRunnable_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_geographicMapCellPosition : i64 = (jm_getCurrentGeographicMapCellPosition_0 (MultipassWaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        local l_localPathFindingInfo : i64 = (MultipassWaypointPathRunnable__uget_pathFindingInfo this)
        (MultipassWaypointPathRunnable__uset_list this (jm_getPathsList_3__hOOO (jm_getWaypoint_0 (jm_getWaypointBehavior_0 (MultipassWaypointPathRunnable__uget_targetPathFindingLayer this))) (deref l_geographicMapCellPosition) (deref l_localPathFindingInfo) (MultipassWaypointPathRunnable__uget_multipassState this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((MultipassWaypointPathRunnable__uget_list this) != (jm_getImmutableInstance_0 (MultipassWaypointPathRunnable__uget_basicArrayListUtil this)))))
            (jm_run_0 (MultipassWaypointPathRunnable__uget_END_RUNNABLE this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (MultipassWaypointPathRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_finish_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultipassWaypointPathRunnable__m_processEndRunnable_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_processEndRunnable_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_waypointBehavior : i64 = (jm_getWaypointBehavior_0 (MultipassWaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setWaypointPathsList_1__hO (deref l_waypointBehavior) (MultipassWaypointPathRunnable__uget_list this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_end_1__hU (jm_getWaypointRunnableLogHelper_0 (MultipassWaypointPathRunnable__uget_pathFindingLayer this)) (MultipassWaypointPathRunnable__uget_pathFindingLayer this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (MultipassWaypointPathRunnable__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_RUN (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRunning_1__hZ this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_finish_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass FirstRunnable extends WaypointPathRunnableBase
# jfield FirstRunnable jouter multipassWaypointPathRunnable
# jouter FirstRunnable MultipassWaypointPathRunnable
global FirstRunnable__sinit = 0:i64
# jsig FirstRunnable__clinit -> i64
fn FirstRunnable__clinit ()
    returning i64
    if ((deref FirstRunnable__sinit) != 0:i64)
        return 0:i64
    FirstRunnable__sinit = 1:i64
    (WaypointPathRunnableBase__clinit)
    return 0:i64
# jsig FirstRunnable__initFields i64 -> i64
fn FirstRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipassWaypointPathRunnable__init_1 i64 i64 -> i64
fn MultipassWaypointPathRunnable__init_1 (this p_multipassWaypointPathRunnable)
    returning i64
    let this = (jI this)
    let p_multipassWaypointPathRunnable = (jI p_multipassWaypointPathRunnable)
    local l_multipassWaypointPathRunnable : i64 = p_multipassWaypointPathRunnable
    (WaypointPathRunnableBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__initFields this)
    (MultipassWaypointPathRunnable__uset_multipassWaypointPathRunnable this (deref l_multipassWaypointPathRunnable))
    return 0:i64
# jsig MultipassWaypointPathRunnable__new_1 i64 -> i64
fn MultipassWaypointPathRunnable__new_1 (p_multipassWaypointPathRunnable)
    returning i64
    let p_multipassWaypointPathRunnable = (jI p_multipassWaypointPathRunnable)
    (MultipassWaypointPathRunnable__clinit)
    local this : i64 = (jnew (deref jcid_MultipassWaypointPathRunnable) (deref jsize_MultipassWaypointPathRunnable))
    (MultipassWaypointPathRunnable__init_1 (deref this) p_multipassWaypointPathRunnable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipassWaypointPathRunnable__m_run_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_processFirstRunnable_0 (MultipassWaypointPathRunnable__uget_multipassWaypointPathRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SecondRunnable extends WaypointPathRunnableBase
# jfield SecondRunnable jouter multipassWaypointPathRunnable
# jouter SecondRunnable MultipassWaypointPathRunnable
global SecondRunnable__sinit = 0:i64
# jsig SecondRunnable__clinit -> i64
fn SecondRunnable__clinit ()
    returning i64
    if ((deref SecondRunnable__sinit) != 0:i64)
        return 0:i64
    SecondRunnable__sinit = 1:i64
    (WaypointPathRunnableBase__clinit)
    return 0:i64
# jsig SecondRunnable__initFields i64 -> i64
fn SecondRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipassWaypointPathRunnable__init_1 i64 i64 -> i64
fn MultipassWaypointPathRunnable__init_1 (this p_multipassWaypointPathRunnable)
    returning i64
    let this = (jI this)
    let p_multipassWaypointPathRunnable = (jI p_multipassWaypointPathRunnable)
    local l_multipassWaypointPathRunnable : i64 = p_multipassWaypointPathRunnable
    (WaypointPathRunnableBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__initFields this)
    (MultipassWaypointPathRunnable__uset_multipassWaypointPathRunnable this (deref l_multipassWaypointPathRunnable))
    return 0:i64
# jsig MultipassWaypointPathRunnable__new_1 i64 -> i64
fn MultipassWaypointPathRunnable__new_1 (p_multipassWaypointPathRunnable)
    returning i64
    let p_multipassWaypointPathRunnable = (jI p_multipassWaypointPathRunnable)
    (MultipassWaypointPathRunnable__clinit)
    local this : i64 = (jnew (deref jcid_MultipassWaypointPathRunnable) (deref jsize_MultipassWaypointPathRunnable))
    (MultipassWaypointPathRunnable__init_1 (deref this) p_multipassWaypointPathRunnable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipassWaypointPathRunnable__m_run_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_processSecondRunnable_0 (MultipassWaypointPathRunnable__uget_multipassWaypointPathRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass EndRunnable extends WaypointPathRunnableBase
# jfield EndRunnable jouter multipassWaypointPathRunnable
# jouter EndRunnable MultipassWaypointPathRunnable
global EndRunnable__sinit = 0:i64
# jsig EndRunnable__clinit -> i64
fn EndRunnable__clinit ()
    returning i64
    if ((deref EndRunnable__sinit) != 0:i64)
        return 0:i64
    EndRunnable__sinit = 1:i64
    (WaypointPathRunnableBase__clinit)
    return 0:i64
# jsig EndRunnable__initFields i64 -> i64
fn EndRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipassWaypointPathRunnable__init_1 i64 i64 -> i64
fn MultipassWaypointPathRunnable__init_1 (this p_multipassWaypointPathRunnable)
    returning i64
    let this = (jI this)
    let p_multipassWaypointPathRunnable = (jI p_multipassWaypointPathRunnable)
    local l_multipassWaypointPathRunnable : i64 = p_multipassWaypointPathRunnable
    (WaypointPathRunnableBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable__initFields this)
    (MultipassWaypointPathRunnable__uset_multipassWaypointPathRunnable this (deref l_multipassWaypointPathRunnable))
    return 0:i64
# jsig MultipassWaypointPathRunnable__new_1 i64 -> i64
fn MultipassWaypointPathRunnable__new_1 (p_multipassWaypointPathRunnable)
    returning i64
    let p_multipassWaypointPathRunnable = (jI p_multipassWaypointPathRunnable)
    (MultipassWaypointPathRunnable__clinit)
    local this : i64 = (jnew (deref jcid_MultipassWaypointPathRunnable) (deref jsize_MultipassWaypointPathRunnable))
    (MultipassWaypointPathRunnable__init_1 (deref this) p_multipassWaypointPathRunnable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipassWaypointPathRunnable__m_run_0 i64 -> i64
fn MultipassWaypointPathRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_processEndRunnable_0 (MultipassWaypointPathRunnable__uget_multipassWaypointPathRunnable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass MultipassWaypointPathRunnable_1 extends ARunnable
# jfield MultipassWaypointPathRunnable_1 jouter
# jouter MultipassWaypointPathRunnable_1 MultipassWaypointPathRunnable
# jsig MultipassWaypointPathRunnable_1__clinit -> i64
fn MultipassWaypointPathRunnable_1__clinit ()
    returning i64
    return 0:i64
# jsig MultipassWaypointPathRunnable_1__initFields i64 -> i64
fn MultipassWaypointPathRunnable_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipassWaypointPathRunnable_1__new_1 i64 -> i64
fn MultipassWaypointPathRunnable_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_MultipassWaypointPathRunnable_1) (deref jsize_MultipassWaypointPathRunnable_1))
    (MultipassWaypointPathRunnable_1__uset_jouter (deref this) p_jouter)
    (ARunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipassWaypointPathRunnable_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipassWaypointPathRunnable_1__m_run_0 i64 -> i64
fn MultipassWaypointPathRunnable_1__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

