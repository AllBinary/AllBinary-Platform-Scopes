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
# jclass ThreadPool extends Object
# jfield ThreadPool lockObject logUtil commonStrings NULL_RUNNABLE threadPoolStrings threadObjectUtil poolName priority isAlive taskQueue threadID numThreads runningTask
global ThreadPool__sinit = 0:i64
global ThreadPool__sv_ROOT_NAME = 0:i64
# jsig ThreadPool__sget_ROOT_NAME -> i64
fn ThreadPool__sget_ROOT_NAME ()
    returning i64
    (ThreadPool__clinit)
    return (deref ThreadPool__sv_ROOT_NAME)
# jsig ThreadPool__sset_ROOT_NAME i64 -> i64
fn ThreadPool__sset_ROOT_NAME (v)
    returning i64
    let v = (jI v)
    (ThreadPool__clinit)
    ThreadPool__sv_ROOT_NAME = v
    return v
global ThreadPool__sv_NORMAL_PRIORITY = 0:i64
# jsig ThreadPool__sget_NORMAL_PRIORITY -> i64
fn ThreadPool__sget_NORMAL_PRIORITY ()
    returning i64
    (ThreadPool__clinit)
    return (deref ThreadPool__sv_NORMAL_PRIORITY)
# jsig ThreadPool__sset_NORMAL_PRIORITY i64 -> i64
fn ThreadPool__sset_NORMAL_PRIORITY (v)
    returning i64
    let v = (jI v)
    (ThreadPool__clinit)
    ThreadPool__sv_NORMAL_PRIORITY = v
    return v
# jsig ThreadPool__clinit -> i64
fn ThreadPool__clinit ()
    returning i64
    if ((deref ThreadPool__sinit) != 0:i64)
        return 0:i64
    ThreadPool__sinit = 1:i64
    (Object__clinit)
    ThreadPool__sv_ROOT_NAME = (jr_str "-PooledThread-")
    ThreadPool__sv_NORMAL_PRIORITY = (Thread__sget_NORM_PRIORITY)
    return 0:i64
# jsig ThreadPool__initFields i64 -> i64
fn ThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    (ThreadPool__uset_lockObject this (Object__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_NULL_RUNNABLE this (NullRunnable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_threadPoolStrings this (ThreadPoolStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_threadObjectUtil this (ThreadObjectUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_isAlive this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__uset_taskQueue this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadPool__init_3 i64 i64 i64 i64 -> i64
fn ThreadPool__init_3 (this p_poolName p_numThreads p_priority)
    returning i64
    let this = (jI this)
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    local l_poolName : i64 = p_poolName
    local l_numThreads : i64 = p_numThreads
    local l_priority : i64 = p_priority
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPool__initFields this)
    (ThreadPool__uset_poolName this (deref l_poolName))
    (ThreadPool__uset_priority this (deref l_priority))
    (ThreadPool__uset_numThreads this (deref l_numThreads))
    return 0:i64
# jsig ThreadPool__new_3 i64 i64 i64 -> i64
fn ThreadPool__new_3 (p_poolName p_numThreads p_priority)
    returning i64
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    (ThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_ThreadPool) (deref jsize_ThreadPool))
    (ThreadPool__init_3 (deref this) p_poolName p_numThreads p_priority)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreadPool__m_init_0 i64 -> i64
fn ThreadPool__m_init_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (ThreadPool__uget_isAlive this)))
        (ThreadPool__uset_isAlive this 1:i64)
        (ThreadPool__uset_taskQueue this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_pooledThread : i64 = 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N68054 : bool = true
        loop ()
            if (not (deref jfirst_N68054))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N68054 = false
            if (not (jt (jb ((deref l_i) < (ThreadPool__uget_numThreads this)))))
                break;
            l_pooledThread = (PooledThread__new_1 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPriority_1__hI (deref l_pooledThread) (ThreadPool__uget_priority this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_start_0 (deref l_pooledThread))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ThreadPool__m_runAPriorityTask_0 i64 -> i64
fn ThreadPool__m_runAPriorityTask_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadPool__m_runTaskWithPriority_1__pO__xPriorityRunnable i64 i64 -> i64
fn ThreadPool__m_runTaskWithPriority_1__pO__xPriorityRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    if (jt (jnot (ThreadPool__uget_isAlive this)))
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_task) != 0:i64)))
        local l_size : i64 = (jm_size_0 (ThreadPool__uget_taskQueue this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_runnable : i64 = 0:i64
        local l_lowerPriorityRunnable : i64 = (jgetf_NULL_PRIORITY_RUNNABLE (ThreadPool__uget_threadObjectUtil this))
        local l_index : i64 = 0:i64
        local jfirst_N68500 : bool = true
        loop ()
            if (not (deref jfirst_N68500))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N68500 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_runnable = (jm_get_1__hI (ThreadPool__uget_taskQueue this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getPriority_0 (deref l_runnable)) > (jm_getPriority_0 (deref l_task)))))
                l_lowerPriorityRunnable = (deref l_runnable)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_lowerPriorityRunnable) == (jgetf_NULL_PRIORITY_RUNNABLE (ThreadPool__uget_threadObjectUtil this)))))
            (jm_add_1__hO__xPriorityRunnable (ThreadPool__uget_taskQueue this) (deref l_task))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            local l_index : i64 = (jm_indexOf_1__hO__xPriorityRunnable (ThreadPool__uget_taskQueue this) (deref l_lowerPriorityRunnable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_addAt_2__hIO__xint_PriorityRunnable (ThreadPool__uget_taskQueue this) (deref l_index) (deref l_task))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_notify_0 (ThreadPool__uget_lockObject this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ThreadPool__m_runTask_1__pO__xRunnable i64 i64 -> i64
fn ThreadPool__m_runTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    if (jt (jnot (ThreadPool__uget_isAlive this)))
        (jm_init_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_task) != 0:i64)))
        (jm_add_1__hO__xRunnable (ThreadPool__uget_taskQueue this) (deref l_task))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_notify_0 (ThreadPool__uget_lockObject this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ThreadPool__m_getTask_0 i64 -> i64
fn ThreadPool__m_getTask_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_size_0 (ThreadPool__uget_taskQueue this)) == 0:i64)))
            if (jt (jnot (ThreadPool__uget_isAlive this)))
                return (ThreadPool__uget_NULL_RUNNABLE this)
            (jm_wait_0 (ThreadPool__uget_lockObject this))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_runnable : i64 = (jm_removeAt_1__hI (ThreadPool__uget_taskQueue this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_runnable)
# jsig ThreadPool__m_clear_0 i64 -> i64
fn ThreadPool__m_clear_0 (this)
    returning i64
    let this = (jI this)
    if (jt (ThreadPool__uget_isAlive this))
        (jm_clear_0 (ThreadPool__uget_taskQueue this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ThreadPool__m_close_0 i64 -> i64
fn ThreadPool__m_close_0 (this)
    returning i64
    let this = (jI this)
    if (jt (ThreadPool__uget_isAlive this))
        (ThreadPool__uset_isAlive this 0:i64)
        (jm_clear_0 (ThreadPool__uget_taskQueue this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_notifyAll_0 (ThreadPool__uget_lockObject this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ThreadPool__m_join_0 i64 -> i64
fn ThreadPool__m_join_0 (this)
    returning i64
    let this = (jI this)
    (ThreadPool__uset_isAlive this 0:i64)
    (jm_clear_0 (ThreadPool__uget_taskQueue this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_notifyAll_0 (ThreadPool__uget_lockObject this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadPool__m_isBusy_0 i64 -> i64
fn ThreadPool__m_isBusy_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jnot (ThreadPool__uget_isAlive this)))
        return 0:i64
    if (jt (jb ((jm_size_0 (ThreadPool__uget_taskQueue this)) > 0:i64)))
        return 1:i64
    if (jt (ThreadPool__uget_runningTask this))
        return 1:i64
    return 0:i64
# jsig ThreadPool__m_threadStarted_0 i64 -> i64
fn ThreadPool__m_threadStarted_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThreadPool__m_threadStopped_0 i64 -> i64
fn ThreadPool__m_threadStopped_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((ThreadPool__uget_numThreads this) == 1:i64)))
        (ThreadPool__uset_isAlive this 0:i64)
        (jm_clear_0 (ThreadPool__uget_taskQueue this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ThreadPool__m_startTask_1__pO__xRunnable i64 i64 -> i64
fn ThreadPool__m_startTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    return 0:i64
# jsig ThreadPool__m_completedTask_1__pO__xRunnable i64 i64 -> i64
fn ThreadPool__m_completedTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    return 0:i64
# jsig ThreadPool__m_createName_0 i64 -> i64
fn ThreadPool__m_createName_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (ThreadPool__uget_poolName this)) (ThreadPool__sget_ROOT_NAME)) (ji ((ThreadPool__uset_threadID this (ji ((ThreadPool__uget_threadID this) + 1:i64))) - 1:i64))))

