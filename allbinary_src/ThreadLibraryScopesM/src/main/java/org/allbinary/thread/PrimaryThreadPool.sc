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
# jclass PrimaryThreadPool extends ThreadPool
global PrimaryThreadPool__sinit = 0:i64
global PrimaryThreadPool__sv_THREAD_POOL = 0:i64
# jsig PrimaryThreadPool__sget_THREAD_POOL -> i64
fn PrimaryThreadPool__sget_THREAD_POOL ()
    returning i64
    (PrimaryThreadPool__clinit)
    return (deref PrimaryThreadPool__sv_THREAD_POOL)
# jsig PrimaryThreadPool__sset_THREAD_POOL i64 -> i64
fn PrimaryThreadPool__sset_THREAD_POOL (v)
    returning i64
    let v = (jI v)
    (PrimaryThreadPool__clinit)
    PrimaryThreadPool__sv_THREAD_POOL = v
    return v
# jsig PrimaryThreadPool__clinit -> i64
fn PrimaryThreadPool__clinit ()
    returning i64
    if ((deref PrimaryThreadPool__sinit) != 0:i64)
        return 0:i64
    PrimaryThreadPool__sinit = 1:i64
    (ThreadPool__clinit)
    PrimaryThreadPool__sv_THREAD_POOL = (ThreadPool__new_3 (jr_str "Primary") 1:i64 (ThreadPool__sget_NORMAL_PRIORITY))
    return 0:i64
# jsig PrimaryThreadPool__initFields i64 -> i64
fn PrimaryThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PrimaryThreadPool__s_getInstance_0 -> i64
fn PrimaryThreadPool__s_getInstance_0 ()
    returning i64
    (PrimaryThreadPool__clinit)
    return (PrimaryThreadPool__sget_THREAD_POOL)
# jsig PrimaryThreadPool__init_3 i64 i64 i64 i64 -> i64
fn PrimaryThreadPool__init_3 (this p_poolName p_numThreads p_priority)
    returning i64
    let this = (jI this)
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    local l_poolName : i64 = p_poolName
    local l_numThreads : i64 = p_numThreads
    local l_priority : i64 = p_priority
    (ThreadPool__init_3 this (deref l_poolName) (deref l_numThreads) (deref l_priority))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimaryThreadPool__initFields this)
    return 0:i64
# jsig PrimaryThreadPool__new_3 i64 i64 i64 -> i64
fn PrimaryThreadPool__new_3 (p_poolName p_numThreads p_priority)
    returning i64
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    (PrimaryThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_PrimaryThreadPool) (deref jsize_PrimaryThreadPool))
    (PrimaryThreadPool__init_3 (deref this) p_poolName p_numThreads p_priority)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimaryThreadPool__m_runTask_1__pO__xRunnable i64 i64 -> i64
fn PrimaryThreadPool__m_runTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (PrimaryThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_ADD_TASK (PrimaryThreadPool__uget_threadPoolStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__m_runTask_1__hO__xRunnable this (deref l_task))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrimaryThreadPool__m_startTask_1__pO__xRunnable i64 i64 -> i64
fn PrimaryThreadPool__m_startTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (PrimaryThreadPool__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_TASK (PrimaryThreadPool__uget_threadPoolStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task)))) this (jgetf_RUN (PrimaryThreadPool__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrimaryThreadPool__m_completedTask_1__pO__xRunnable i64 i64 -> i64
fn PrimaryThreadPool__m_completedTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (PrimaryThreadPool__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_COMPLETE_TASK (PrimaryThreadPool__uget_threadPoolStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task)))) this (jgetf_RUN (PrimaryThreadPool__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

