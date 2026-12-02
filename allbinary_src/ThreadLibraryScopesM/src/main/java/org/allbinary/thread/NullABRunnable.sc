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
# jclass NullABRunnable extends ABRunnable
global NullABRunnable__sinit = 0:i64
global NullABRunnable__sv_instance = 0:i64
# jsig NullABRunnable__sget_instance -> i64
fn NullABRunnable__sget_instance ()
    returning i64
    (NullABRunnable__clinit)
    return (deref NullABRunnable__sv_instance)
# jsig NullABRunnable__sset_instance i64 -> i64
fn NullABRunnable__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullABRunnable__clinit)
    NullABRunnable__sv_instance = v
    return v
# jsig NullABRunnable__clinit -> i64
fn NullABRunnable__clinit ()
    returning i64
    if ((deref NullABRunnable__sinit) != 0:i64)
        return 0:i64
    NullABRunnable__sinit = 1:i64
    (ABRunnable__clinit)
    NullABRunnable__sv_instance = (NullABRunnable__new_0)
    return 0:i64
# jsig NullABRunnable__initFields i64 -> i64
fn NullABRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullABRunnable__init_0 i64 -> i64
fn NullABRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (ABRunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullABRunnable__initFields this)
# jsig NullABRunnable__new_0 -> i64
fn NullABRunnable__new_0 ()
    returning i64
    (NullABRunnable__clinit)
    local this : i64 = (jnew (deref jcid_NullABRunnable) (deref jsize_NullABRunnable))
    (NullABRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullABRunnable__s_getInstance_0 -> i64
fn NullABRunnable__s_getInstance_0 ()
    returning i64
    (NullABRunnable__clinit)
    return (NullABRunnable__sget_instance)
# jsig NullABRunnable__m_isRunning_0 i64 -> i64
fn NullABRunnable__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

