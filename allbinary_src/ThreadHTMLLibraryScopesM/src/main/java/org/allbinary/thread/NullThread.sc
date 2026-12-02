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
# jclass NullThread extends Object
global NullThread__sinit = 0:i64
global NullThread__sv_NULL_THREAD = 0:i64
# jsig NullThread__sget_NULL_THREAD -> i64
fn NullThread__sget_NULL_THREAD ()
    returning i64
    (NullThread__clinit)
    return (deref NullThread__sv_NULL_THREAD)
# jsig NullThread__sset_NULL_THREAD i64 -> i64
fn NullThread__sset_NULL_THREAD (v)
    returning i64
    let v = (jI v)
    (NullThread__clinit)
    NullThread__sv_NULL_THREAD = v
    return v
# jsig NullThread__clinit -> i64
fn NullThread__clinit ()
    returning i64
    if ((deref NullThread__sinit) != 0:i64)
        return 0:i64
    NullThread__sinit = 1:i64
    (Object__clinit)
    NullThread__sv_NULL_THREAD = (Thread__new_2 (NullRunnable__s_getInstance_0) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    return 0:i64
# jsig NullThread__initFields i64 -> i64
fn NullThread__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullThread__init_0 i64 -> i64
fn NullThread__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullThread__initFields this)
# jsig NullThread__new_0 -> i64
fn NullThread__new_0 ()
    returning i64
    (NullThread__clinit)
    local this : i64 = (jnew (deref jcid_NullThread) (deref jsize_NullThread))
    (NullThread__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

