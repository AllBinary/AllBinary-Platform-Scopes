#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass PooledThread extends Thread
# jfield PooledThread logUtil commonStrings threadObjectUtil threadPool INTERRUPT_EXCEPTION
global PooledThread__sinit = 0:i64
# jsig PooledThread__clinit -> i64
fn PooledThread__clinit ()
    returning i64
    if ((deref PooledThread__sinit) != 0:i64)
        return 0:i64
    PooledThread__sinit = 1:i64
    (Thread__clinit)
    return 0:i64
# jsig PooledThread__initFields i64 -> i64
fn PooledThread__initFields (this)
    returning i64
    let this = (jI this)
    (PooledThread__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledThread__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledThread__uset_threadObjectUtil this (ThreadObjectUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledThread__uset_INTERRUPT_EXCEPTION this (jr_str "Exit InterruptedException"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PooledThread__init_1 i64 i64 -> i64
fn PooledThread__init_1 (this p_threadPool)
    returning i64
    let this = (jI this)
    let p_threadPool = (jI p_threadPool)
    local l_threadPool : i64 = p_threadPool
    (Thread__init_1 this (jm_createName_0 (deref l_threadPool)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledThread__initFields this)
    (jm_putF_3__hSOS (PooledThread__uget_logUtil this) (jgetf_CONSTRUCTOR (PooledThread__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (PooledThread__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledThread__uset_threadPool this (deref l_threadPool))
    return 0:i64
# jsig PooledThread__new_1 i64 -> i64
fn PooledThread__new_1 (p_threadPool)
    returning i64
    let p_threadPool = (jI p_threadPool)
    (PooledThread__clinit)
    local this : i64 = (jnew (deref jcid_PooledThread) (deref jsize_PooledThread))
    (PooledThread__init_1 (deref this) p_threadPool)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PooledThread__m_run_0 i64 -> i64
fn PooledThread__m_run_0 (this)
    returning i64
    let this = (jI this)
    (jm_threadStarted_0 (PooledThread__uget_threadPool this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt 1:i64)
            local l_task2 : i64 = (jgetf_NULL_PRIORITY_RUNNABLE (PooledThread__uget_threadObjectUtil this))
            loop ()
                l_task2 = (jm_getTask_0 (PooledThread__uget_threadPool this))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_task2) == (jgetf_NULL_RUNNABLE (PooledThread__uget_threadPool this)))))
                    return 0:i64
                (jsetf_runningTask (PooledThread__uget_threadPool this) 1:i64)
                (jm_startTask_1__hO__xRunnable (PooledThread__uget_threadPool this) (deref l_task2))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_InterruptedException)))
                local l_ex : i64 = (deref jexc)
                jexc = 0:i64
                local l_logUtil : i64 = (LogUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (deref l_logUtil) (PooledThread__uget_INTERRUPT_EXCEPTION this) this (jgetf_RUN (PooledThread__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_task2) == (jgetf_NULL_PRIORITY_RUNNABLE (PooledThread__uget_threadObjectUtil this)))))
                break;
            loop ()
                (jm_run_0 (deref l_task2))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_completedTask_1__hO__xRunnable (PooledThread__uget_threadPool this) (deref l_task2))
                if ((deref jexc) != 0:i64)
                    break;
                (jsetf_runningTask (PooledThread__uget_threadPool this) 0:i64)
                break;
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                local l_logUtil : i64 = (LogUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_4__hSOSU (deref l_logUtil) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_EXCEPTION_LABEL (PooledThread__uget_commonStrings this))) (jm_toString_1__hO__xRunnable (StringUtil__s_getInstance_0) (deref l_task2)))) this (jgetf_RUN (PooledThread__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_threadStopped_0 (PooledThread__uget_threadPool this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

