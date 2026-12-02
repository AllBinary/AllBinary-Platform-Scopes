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
# jclass NullPriorityRunnable extends Object implements PriorityRunnable
global NullPriorityRunnable__sinit = 0:i64
# jsig NullPriorityRunnable__clinit -> i64
fn NullPriorityRunnable__clinit ()
    returning i64
    if ((deref NullPriorityRunnable__sinit) != 0:i64)
        return 0:i64
    NullPriorityRunnable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NullPriorityRunnable__initFields i64 -> i64
fn NullPriorityRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPriorityRunnable__init_0 i64 -> i64
fn NullPriorityRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullPriorityRunnable__initFields this)
# jsig NullPriorityRunnable__new_0 -> i64
fn NullPriorityRunnable__new_0 ()
    returning i64
    (NullPriorityRunnable__clinit)
    local this : i64 = (jnew (deref jcid_NullPriorityRunnable) (deref jsize_NullPriorityRunnable))
    (NullPriorityRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullPriorityRunnable__m_getPriority_0 i64 -> i64
fn NullPriorityRunnable__m_getPriority_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPriorityRunnable__m_isDone_0 i64 -> i64
fn NullPriorityRunnable__m_isDone_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig NullPriorityRunnable__m_reset_0 i64 -> i64
fn NullPriorityRunnable__m_reset_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullPriorityRunnable__m_run_0 i64 -> i64
fn NullPriorityRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

