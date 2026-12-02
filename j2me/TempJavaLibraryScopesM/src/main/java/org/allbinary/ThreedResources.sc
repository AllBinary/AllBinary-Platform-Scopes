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
# jpackage org.allbinary
# jclass ThreedResources extends Object
global ThreedResources__sinit = 0:i64
global ThreedResources__sv_threedResources = 0:i64
# jsig ThreedResources__sget_threedResources -> i64
fn ThreedResources__sget_threedResources ()
    returning i64
    (ThreedResources__clinit)
    return (deref ThreedResources__sv_threedResources)
# jsig ThreedResources__sset_threedResources i64 -> i64
fn ThreedResources__sset_threedResources (v)
    returning i64
    let v = (jI v)
    (ThreedResources__clinit)
    ThreedResources__sv_threedResources = v
    return v
# jsig ThreedResources__clinit -> i64
fn ThreedResources__clinit ()
    returning i64
    if ((deref ThreedResources__sinit) != 0:i64)
        return 0:i64
    ThreedResources__sinit = 1:i64
    (Object__clinit)
    ThreedResources__sv_threedResources = (ThreedResources__new_0)
    return 0:i64
# jsig ThreedResources__initFields i64 -> i64
fn ThreedResources__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThreedResources__init_0 i64 -> i64
fn ThreedResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ThreedResources__initFields this)
# jsig ThreedResources__new_0 -> i64
fn ThreedResources__new_0 ()
    returning i64
    (ThreedResources__clinit)
    local this : i64 = (jnew (deref jcid_ThreedResources) (deref jsize_ThreedResources))
    (ThreedResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThreedResources__s_getThreedResources_0 -> i64
fn ThreedResources__s_getThreedResources_0 ()
    returning i64
    (ThreedResources__clinit)
    return (ThreedResources__sget_threedResources)
# jsig ThreedResources__m_add_0 i64 -> i64
fn ThreedResources__m_add_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

