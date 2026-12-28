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
# jclass ABRunnable extends Object implements RunnableInterface
# jfield ABRunnable lockObject running
global ABRunnable__sinit = 0:i64
# jsig ABRunnable__clinit -> i64
fn ABRunnable__clinit ()
    returning i64
    if ((deref ABRunnable__sinit) != 0:i64)
        return 0:i64
    ABRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ABRunnable__initFields i64 -> i64
fn ABRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (ABRunnable__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABRunnable__uset_running this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ABRunnable__init_0 i64 -> i64
fn ABRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABRunnable__initFields this)
# jsig ABRunnable__new_0 -> i64
fn ABRunnable__new_0 ()
    returning i64
    (ABRunnable__clinit)
    local this : i64 = (jnew (deref jcid_ABRunnable) (deref jsize_ABRunnable))
    (ABRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABRunnable__m_setThread_1__pO__xThread i64 i64 -> i64
fn ABRunnable__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig ABRunnable__m_isRunning_0 i64 -> i64
fn ABRunnable__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (ABRunnable__uget_running this)
# jsig ABRunnable__m_setRunning_1__pZ i64 i64 -> i64
fn ABRunnable__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (ABRunnable__uset_running this (deref l_running))
    return 0:i64
# jsig ABRunnable__m_run_0 i64 -> i64
fn ABRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABRunnable__m_getType_0 i64 -> i64
fn ABRunnable__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64

