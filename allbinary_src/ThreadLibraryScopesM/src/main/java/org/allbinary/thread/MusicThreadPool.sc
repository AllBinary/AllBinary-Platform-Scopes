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
# jpackage org.allbinary.thread
# jclass MusicThreadPool extends ThreadPool
global MusicThreadPool__sinit = 0:i64
global MusicThreadPool__sv_THREAD_POOL = 0:i64
# jsig MusicThreadPool__sget_THREAD_POOL -> i64
fn MusicThreadPool__sget_THREAD_POOL ()
    returning i64
    (MusicThreadPool__clinit)
    return (deref MusicThreadPool__sv_THREAD_POOL)
# jsig MusicThreadPool__sset_THREAD_POOL i64 -> i64
fn MusicThreadPool__sset_THREAD_POOL (v)
    returning i64
    let v = (jI v)
    (MusicThreadPool__clinit)
    MusicThreadPool__sv_THREAD_POOL = v
    return v
# jsig MusicThreadPool__clinit -> i64
fn MusicThreadPool__clinit ()
    returning i64
    if ((deref MusicThreadPool__sinit) != 0:i64)
        return 0:i64
    MusicThreadPool__sinit = 1:i64
    (ThreadPool__clinit)
    MusicThreadPool__sv_THREAD_POOL = (ThreadPool__new_3 (jr_str "Music") 2:i64 (ThreadPool__sget_NORMAL_PRIORITY))
    return 0:i64
# jsig MusicThreadPool__initFields i64 -> i64
fn MusicThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MusicThreadPool__s_getInstance_0 -> i64
fn MusicThreadPool__s_getInstance_0 ()
    returning i64
    (MusicThreadPool__clinit)
    return (MusicThreadPool__sget_THREAD_POOL)
# jsig MusicThreadPool__init_3 i64 i64 i64 i64 -> i64
fn MusicThreadPool__init_3 (this p_poolName p_numThreads p_priority)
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
    (MusicThreadPool__initFields this)
    return 0:i64
# jsig MusicThreadPool__new_3 i64 i64 i64 -> i64
fn MusicThreadPool__new_3 (p_poolName p_numThreads p_priority)
    returning i64
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    (MusicThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_MusicThreadPool) (deref jsize_MusicThreadPool))
    (MusicThreadPool__init_3 (deref this) p_poolName p_numThreads p_priority)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MusicThreadPool__m_runTask_1__pO__xRunnable i64 i64 -> i64
fn MusicThreadPool__m_runTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (MusicThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_ADD_TASK (MusicThreadPool__uget_threadPoolStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__m_runTask_1__hO__xRunnable this (deref l_task))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicThreadPool__m_startTask_1__pO__xRunnable i64 i64 -> i64
fn MusicThreadPool__m_startTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (MusicThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_TASK (MusicThreadPool__uget_threadPoolStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_RUN (MusicThreadPool__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicThreadPool__m_completedTask_1__pO__xRunnable i64 i64 -> i64
fn MusicThreadPool__m_completedTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (MusicThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_COMPLETE_TASK (MusicThreadPool__uget_threadPoolStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_RUN (MusicThreadPool__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

