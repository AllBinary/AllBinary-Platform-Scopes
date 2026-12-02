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
# jclass LockableFeatureFactory extends Object
# jfield LockableFeatureFactory list
global LockableFeatureFactory__sinit = 0:i64
global LockableFeatureFactory__sv_instance = 0:i64
# jsig LockableFeatureFactory__sget_instance -> i64
fn LockableFeatureFactory__sget_instance ()
    returning i64
    (LockableFeatureFactory__clinit)
    return (deref LockableFeatureFactory__sv_instance)
# jsig LockableFeatureFactory__sset_instance i64 -> i64
fn LockableFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LockableFeatureFactory__clinit)
    LockableFeatureFactory__sv_instance = v
    return v
# jsig LockableFeatureFactory__clinit -> i64
fn LockableFeatureFactory__clinit ()
    returning i64
    if ((deref LockableFeatureFactory__sinit) != 0:i64)
        return 0:i64
    LockableFeatureFactory__sinit = 1:i64
    (Object__clinit)
    LockableFeatureFactory__sv_instance = (LockableFeatureFactory__new_0)
    return 0:i64
# jsig LockableFeatureFactory__initFields i64 -> i64
fn LockableFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LockableFeatureFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LockableFeatureFactory__init_0 i64 -> i64
fn LockableFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LockableFeatureFactory__initFields this)
# jsig LockableFeatureFactory__new_0 -> i64
fn LockableFeatureFactory__new_0 ()
    returning i64
    (LockableFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_LockableFeatureFactory) (deref jsize_LockableFeatureFactory))
    (LockableFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LockableFeatureFactory__s_getInstance_0 -> i64
fn LockableFeatureFactory__s_getInstance_0 ()
    returning i64
    (LockableFeatureFactory__clinit)
    return (LockableFeatureFactory__sget_instance)
# jsig LockableFeatureFactory__m_getList_0 i64 -> i64
fn LockableFeatureFactory__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (LockableFeatureFactory__uget_list this)

