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
# jclass SecondaryThreadPool extends ThreadPool
global SecondaryThreadPool__sinit = 0:i64
global SecondaryThreadPool__sv_instance = 0:i64
# jsig SecondaryThreadPool__sget_instance -> i64
fn SecondaryThreadPool__sget_instance ()
    returning i64
    (SecondaryThreadPool__clinit)
    return (deref SecondaryThreadPool__sv_instance)
# jsig SecondaryThreadPool__sset_instance i64 -> i64
fn SecondaryThreadPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (SecondaryThreadPool__clinit)
    SecondaryThreadPool__sv_instance = v
    return v
# jsig SecondaryThreadPool__clinit -> i64
fn SecondaryThreadPool__clinit ()
    returning i64
    if ((deref SecondaryThreadPool__sinit) != 0:i64)
        return 0:i64
    SecondaryThreadPool__sinit = 1:i64
    (ThreadPool__clinit)
    SecondaryThreadPool__sv_instance = (SecondaryThreadPool__new_3 (jr_str "Secondary") 1:i64 (ThreadPool__sget_NORMAL_PRIORITY))
    return 0:i64
# jsig SecondaryThreadPool__initFields i64 -> i64
fn SecondaryThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SecondaryThreadPool__s_getInstance_0 -> i64
fn SecondaryThreadPool__s_getInstance_0 ()
    returning i64
    (SecondaryThreadPool__clinit)
    return (SecondaryThreadPool__sget_instance)
# jsig SecondaryThreadPool__init_3 i64 i64 i64 i64 -> i64
fn SecondaryThreadPool__init_3 (this p_poolName p_numThreads p_priority)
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
    (SecondaryThreadPool__initFields this)
    return 0:i64
# jsig SecondaryThreadPool__new_3 i64 i64 i64 -> i64
fn SecondaryThreadPool__new_3 (p_poolName p_numThreads p_priority)
    returning i64
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    (SecondaryThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_SecondaryThreadPool) (deref jsize_SecondaryThreadPool))
    (SecondaryThreadPool__init_3 (deref this) p_poolName p_numThreads p_priority)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SecondaryThreadPool__m_runTask_1__pO__xRunnable i64 i64 -> i64
fn SecondaryThreadPool__m_runTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (SecondaryThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_ADD_TASK (SecondaryThreadPool__uget_threadPoolStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__m_runTask_1__hO__xRunnable this (deref l_task))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SecondaryThreadPool__m_startTask_1__pO__xRunnable i64 i64 -> i64
fn SecondaryThreadPool__m_startTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (SecondaryThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START_TASK (SecondaryThreadPool__uget_threadPoolStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_RUN (SecondaryThreadPool__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SecondaryThreadPool__m_completedTask_1__pO__xRunnable i64 i64 -> i64
fn SecondaryThreadPool__m_completedTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (jm_putF_3__hSOS (SecondaryThreadPool__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_COMPLETE_TASK (SecondaryThreadPool__uget_threadPoolStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task))) (System__s_currentTimeMillis_0))) this (jgetf_RUN (SecondaryThreadPool__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

