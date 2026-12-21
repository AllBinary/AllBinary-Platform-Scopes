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
# jclass ImageThreadPool extends ThreadPool
# jfield ImageThreadPool logUtil
global ImageThreadPool__sinit = 0:i64
global ImageThreadPool__sv_instance = 0:i64
# jsig ImageThreadPool__sget_instance -> i64
fn ImageThreadPool__sget_instance ()
    returning i64
    (ImageThreadPool__clinit)
    return (deref ImageThreadPool__sv_instance)
# jsig ImageThreadPool__sset_instance i64 -> i64
fn ImageThreadPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageThreadPool__clinit)
    ImageThreadPool__sv_instance = v
    return v
# jsig ImageThreadPool__clinit -> i64
fn ImageThreadPool__clinit ()
    returning i64
    if ((deref ImageThreadPool__sinit) != 0:i64)
        return 0:i64
    ImageThreadPool__sinit = 1:i64
    (ThreadPool__clinit)
    ImageThreadPool__sv_instance = (ImageThreadPool__new_3 (jr_str "ImageLoader") 1:i64 (ThreadPool__sget_NORMAL_PRIORITY))
    return 0:i64
# jsig ImageThreadPool__initFields i64 -> i64
fn ImageThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    (ImageThreadPool__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageThreadPool__s_getInstance_0 -> i64
fn ImageThreadPool__s_getInstance_0 ()
    returning i64
    (ImageThreadPool__clinit)
    return (ImageThreadPool__sget_instance)
# jsig ImageThreadPool__init_3 i64 i64 i64 i64 -> i64
fn ImageThreadPool__init_3 (this p_poolName p_numThreads p_priority)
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
    (ImageThreadPool__initFields this)
    return 0:i64
# jsig ImageThreadPool__new_3 i64 i64 i64 -> i64
fn ImageThreadPool__new_3 (p_poolName p_numThreads p_priority)
    returning i64
    let p_poolName = (jI p_poolName)
    let p_numThreads = (jI p_numThreads)
    let p_priority = (jI p_priority)
    (ImageThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_ImageThreadPool) (deref jsize_ImageThreadPool))
    (ImageThreadPool__init_3 (deref this) p_poolName p_numThreads p_priority)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageThreadPool__m_runTask_1__pO__xRunnable i64 i64 -> i64
fn ImageThreadPool__m_runTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    (ThreadPool__m_runTask_1__hO__xRunnable this (deref l_task))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageThreadPool__m_startTask_1__pO__xRunnable i64 i64 -> i64
fn ImageThreadPool__m_startTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    return 0:i64
# jsig ImageThreadPool__m_completedTask_1__pO__xRunnable i64 i64 -> i64
fn ImageThreadPool__m_completedTask_1__pO__xRunnable (this p_task)
    returning i64
    let this = (jI this)
    let p_task = (jI p_task)
    local l_task : i64 = p_task
    return 0:i64

