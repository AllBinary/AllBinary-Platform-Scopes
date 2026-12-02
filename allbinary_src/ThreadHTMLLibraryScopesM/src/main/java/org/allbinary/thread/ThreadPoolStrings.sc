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
# jclass ThreadPoolStrings extends Object
# jfield ThreadPoolStrings ADD_TASK START_TASK COMPLETE_TASK
global ThreadPoolStrings__sinit = 0:i64
global ThreadPoolStrings__sv_instance = 0:i64
# jsig ThreadPoolStrings__sget_instance -> i64
fn ThreadPoolStrings__sget_instance ()
    returning i64
    (ThreadPoolStrings__clinit)
    return (deref ThreadPoolStrings__sv_instance)
# jsig ThreadPoolStrings__sset_instance i64 -> i64
fn ThreadPoolStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThreadPoolStrings__clinit)
    ThreadPoolStrings__sv_instance = v
    return v
# jsig ThreadPoolStrings__clinit -> i64
fn ThreadPoolStrings__clinit ()
    returning i64
    if ((deref ThreadPoolStrings__sinit) != 0:i64)
        return 0:i64
    ThreadPoolStrings__sinit = 1:i64
    (Object__clinit)
    ThreadPoolStrings__sv_instance = (ThreadPoolStrings__new_0)
    return 0:i64
# jsig ThreadPoolStrings__initFields i64 -> i64
fn ThreadPoolStrings__initFields (this)
    returning i64
    let this = (jI this)
    (ThreadPoolStrings__uset_ADD_TASK this (jr_str "addTask"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPoolStrings__uset_START_TASK this (jr_str "Started Task: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadPoolStrings__uset_COMPLETE_TASK this (jr_str "Completed Task: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadPoolStrings__init_0 i64 -> i64
fn ThreadPoolStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThreadPoolStrings__initFields this)
# jsig ThreadPoolStrings__new_0 -> i64
fn ThreadPoolStrings__new_0 ()
    returning i64
    (ThreadPoolStrings__clinit)
    local this : i64 = (jnew (deref jcid_ThreadPoolStrings) (deref jsize_ThreadPoolStrings))
    (ThreadPoolStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreadPoolStrings__s_getInstance_0 -> i64
fn ThreadPoolStrings__s_getInstance_0 ()
    returning i64
    (ThreadPoolStrings__clinit)
    return (ThreadPoolStrings__sget_instance)

