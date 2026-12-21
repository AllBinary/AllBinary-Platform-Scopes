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
# jclass ThreadUtil extends Object
# jfield ThreadUtil logUtil JOIN
global ThreadUtil__sinit = 0:i64
global ThreadUtil__sv_instance = 0:i64
# jsig ThreadUtil__sget_instance -> i64
fn ThreadUtil__sget_instance ()
    returning i64
    (ThreadUtil__clinit)
    return (deref ThreadUtil__sv_instance)
# jsig ThreadUtil__sset_instance i64 -> i64
fn ThreadUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThreadUtil__clinit)
    ThreadUtil__sv_instance = v
    return v
# jsig ThreadUtil__clinit -> i64
fn ThreadUtil__clinit ()
    returning i64
    if ((deref ThreadUtil__sinit) != 0:i64)
        return 0:i64
    ThreadUtil__sinit = 1:i64
    (Object__clinit)
    ThreadUtil__sv_instance = (ThreadUtil__new_0)
    return 0:i64
# jsig ThreadUtil__initFields i64 -> i64
fn ThreadUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ThreadUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThreadUtil__uset_JOIN this (jr_str "join"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreadUtil__init_0 i64 -> i64
fn ThreadUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThreadUtil__initFields this)
# jsig ThreadUtil__new_0 -> i64
fn ThreadUtil__new_0 ()
    returning i64
    (ThreadUtil__clinit)
    local this : i64 = (jnew (deref jcid_ThreadUtil) (deref jsize_ThreadUtil))
    (ThreadUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreadUtil__s_getInstance_0 -> i64
fn ThreadUtil__s_getInstance_0 ()
    returning i64
    (ThreadUtil__clinit)
    return (ThreadUtil__sget_instance)
# jsig ThreadUtil__m_isRunning_1__pO__xThread i64 i64 -> i64
fn ThreadUtil__m_isRunning_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    if (jt (jb ((jt (jb ((deref l_thread) != 0:i64))) and (jt (jm_isAlive_0 (deref l_thread))))))
        return 1:i64
    else
        return 0:i64
# jsig ThreadUtil__m_join_1__pO__xThread i64 i64 -> i64
fn ThreadUtil__m_join_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    if (jt (jm_isRunning_1__hO__xThread (ThreadUtil__s_getInstance_0) (deref l_thread)))
        (jm_putF_3__hSOS (ThreadUtil__uget_logUtil this) (jr_str "Waiting for Thread To Join/End") this (ThreadUtil__uget_JOIN this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_join_0 (deref l_thread))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

