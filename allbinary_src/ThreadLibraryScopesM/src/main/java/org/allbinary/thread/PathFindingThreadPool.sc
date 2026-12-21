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
# jpackage org.allbinary.thread
# jclass PathFindingThreadPool extends ThreadPool
global PathFindingThreadPool__sinit = 0:i64
global PathFindingThreadPool__sv_instance = 0:i64
# jsig PathFindingThreadPool__sget_instance -> i64
fn PathFindingThreadPool__sget_instance ()
    returning i64
    (PathFindingThreadPool__clinit)
    return (deref PathFindingThreadPool__sv_instance)
# jsig PathFindingThreadPool__sset_instance i64 -> i64
fn PathFindingThreadPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (PathFindingThreadPool__clinit)
    PathFindingThreadPool__sv_instance = v
    return v
# jsig PathFindingThreadPool__clinit -> i64
fn PathFindingThreadPool__clinit ()
    returning i64
    if ((deref PathFindingThreadPool__sinit) != 0:i64)
        return 0:i64
    PathFindingThreadPool__sinit = 1:i64
    (ThreadPool__clinit)
    PathFindingThreadPool__sv_instance = (PathFindingThreadPool__new_3 (jr_str "PathFinding") 1:i64 1:i64)
    return 0:i64
# jsig PathFindingThreadPool__initFields i64 -> i64
fn PathFindingThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathFindingThreadPool__s_getInstance_0 -> i64
fn PathFindingThreadPool__s_getInstance_0 ()
    returning i64
    (PathFindingThreadPool__clinit)
    return (PathFindingThreadPool__sget_instance)
# jsig PathFindingThreadPool__init_3 i64 i64 i64 i64 -> i64
fn PathFindingThreadPool__init_3 (this p_poolName p_numThreads p_priority)
    returning i64
    let this = (jI this)
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    local l_poolName : i64 = p_poolName
    local l_numThreads : i64 = p_numThreads
    local l_priority : i64 = p_priority
    (ThreadPool__init_3 this (deref l_poolName) (deref l_numThreads) (ThreadPool__sget_NORMAL_PRIORITY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PathFindingThreadPool__initFields this)
    return 0:i64
# jsig PathFindingThreadPool__new_3 i64 i64 i64 -> i64
fn PathFindingThreadPool__new_3 (p_poolName p_numThreads p_priority)
    returning i64
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    (PathFindingThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_PathFindingThreadPool) (deref jsize_PathFindingThreadPool))
    (PathFindingThreadPool__init_3 (deref this) p_poolName p_numThreads p_priority)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathFindingThreadPool__m_runTaskWithPriority_1__pO__xPriorityRunnable i64 i64 -> i64
fn PathFindingThreadPool__m_runTaskWithPriority_1__pO__xPriorityRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (ThreadPool__m_runTaskWithPriority_1__hO__xPriorityRunnable this (deref l_task))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingThreadPool__m_runTask_1__pO__xRunnable i64 i64 -> i64
fn PathFindingThreadPool__m_runTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (ThreadPool__m_runTask_1__hO__xRunnable this (deref l_task))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PathFindingThreadPool__m_startTask_1__pO__xRunnable i64 i64 -> i64
fn PathFindingThreadPool__m_startTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    return 0:i64
# jsig PathFindingThreadPool__m_completedTask_1__pO__xRunnable i64 i64 -> i64
fn PathFindingThreadPool__m_completedTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    return 0:i64

