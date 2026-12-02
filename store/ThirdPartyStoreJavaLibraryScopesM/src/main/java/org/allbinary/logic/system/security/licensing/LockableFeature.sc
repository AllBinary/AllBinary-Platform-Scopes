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
# jpackage org.allbinary.logic.system.security.licensing
# jclass LockableFeature extends Object
# jfield LockableFeature name
global LockableFeature__sinit = 0:i64
# jsig LockableFeature__clinit -> i64
fn LockableFeature__clinit ()
    returning i64
    if ((deref LockableFeature__sinit) != 0:i64)
        return 0:i64
    LockableFeature__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LockableFeature__initFields i64 -> i64
fn LockableFeature__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LockableFeature__init_1 i64 i64 -> i64
fn LockableFeature__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LockableFeature__initFields this)
    (LockableFeature__uset_name this (deref l_name))
    return 0:i64
# jsig LockableFeature__new_1 i64 -> i64
fn LockableFeature__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (LockableFeature__clinit)
    local this : i64 = (jnew (deref jcid_LockableFeature) (deref jsize_LockableFeature))
    (LockableFeature__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LockableFeature__m_getName_0 i64 -> i64
fn LockableFeature__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (LockableFeature__uget_name this)

