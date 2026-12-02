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
# jpackage org.allbinary.logic.io.path
# jclass AbPathUtil extends Object
# jfield AbPathUtil NO_ABPATH
global AbPathUtil__sinit = 0:i64
global AbPathUtil__sv_instance = 0:i64
# jsig AbPathUtil__sget_instance -> i64
fn AbPathUtil__sget_instance ()
    returning i64
    (AbPathUtil__clinit)
    return (deref AbPathUtil__sv_instance)
# jsig AbPathUtil__sset_instance i64 -> i64
fn AbPathUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbPathUtil__clinit)
    AbPathUtil__sv_instance = v
    return v
# jsig AbPathUtil__clinit -> i64
fn AbPathUtil__clinit ()
    returning i64
    if ((deref AbPathUtil__sinit) != 0:i64)
        return 0:i64
    AbPathUtil__sinit = 1:i64
    (Object__clinit)
    AbPathUtil__sv_instance = (AbPathUtil__new_0)
    return 0:i64
# jsig AbPathUtil__initFields i64 -> i64
fn AbPathUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AbPathUtil__uset_NO_ABPATH this (AbPath__s_createAbPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbPathUtil__init_0 i64 -> i64
fn AbPathUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AbPathUtil__initFields this)
# jsig AbPathUtil__new_0 -> i64
fn AbPathUtil__new_0 ()
    returning i64
    (AbPathUtil__clinit)
    local this : i64 = (jnew (deref jcid_AbPathUtil) (deref jsize_AbPathUtil))
    (AbPathUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbPathUtil__s_getInstance_0 -> i64
fn AbPathUtil__s_getInstance_0 ()
    returning i64
    (AbPathUtil__clinit)
    return (AbPathUtil__sget_instance)

