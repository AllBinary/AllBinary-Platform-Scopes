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
# jpackage org.platform
# jclass ThreedObjResources extends Object
# jfield ThreedObjResources hashtable
global ThreedObjResources__sinit = 0:i64
global ThreedObjResources__sv_instance = 0:i64
# jsig ThreedObjResources__sget_instance -> i64
fn ThreedObjResources__sget_instance ()
    returning i64
    (ThreedObjResources__clinit)
    return (deref ThreedObjResources__sv_instance)
# jsig ThreedObjResources__sset_instance i64 -> i64
fn ThreedObjResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (ThreedObjResources__clinit)
    ThreedObjResources__sv_instance = v
    return v
# jsig ThreedObjResources__clinit -> i64
fn ThreedObjResources__clinit ()
    returning i64
    if ((deref ThreedObjResources__sinit) != 0:i64)
        return 0:i64
    ThreedObjResources__sinit = 1:i64
    (Object__clinit)
    ThreedObjResources__sv_instance = (ThreedObjResources__new_0)
    return 0:i64
# jsig ThreedObjResources__initFields i64 -> i64
fn ThreedObjResources__initFields (this)
    returning i64
    let this = (jI this)
    (ThreedObjResources__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThreedObjResources__init_0 i64 -> i64
fn ThreedObjResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThreedObjResources__initFields this)
# jsig ThreedObjResources__new_0 -> i64
fn ThreedObjResources__new_0 ()
    returning i64
    (ThreedObjResources__clinit)
    local this : i64 = (jnew (deref jcid_ThreedObjResources) (deref jsize_ThreedObjResources))
    (ThreedObjResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreedObjResources__s_getInstance_0 -> i64
fn ThreedObjResources__s_getInstance_0 ()
    returning i64
    (ThreedObjResources__clinit)
    return (ThreedObjResources__sget_instance)
# jsig ThreedObjResources__m_get_1__pS i64 i64 -> i64
fn ThreedObjResources__m_get_1__pS (this p_resourceName)
    returning i64
    let this = (jI this)
    let p_resourceName = (jI p_resourceName)
    local l_resourceName : i64 = p_resourceName
    local l_resourceName2 : i64 = (jm_get_1__hS (ThreedObjResources__uget_hashtable this) (deref l_resourceName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_resourceName2) != 0:i64)))
        return (deref l_resourceName2)
    return (deref l_resourceName)

