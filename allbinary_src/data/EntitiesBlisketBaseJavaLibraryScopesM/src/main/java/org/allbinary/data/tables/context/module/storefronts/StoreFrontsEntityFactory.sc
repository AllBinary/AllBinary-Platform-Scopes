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
# jpackage org.allbinary.data.tables.context.module.storefronts
# jclass StoreFrontsEntityFactory extends Object
# jfield StoreFrontsEntityFactory logUtil
global StoreFrontsEntityFactory__sinit = 0:i64
global StoreFrontsEntityFactory__sv_instance = 0:i64
# jsig StoreFrontsEntityFactory__sget_instance -> i64
fn StoreFrontsEntityFactory__sget_instance ()
    returning i64
    (StoreFrontsEntityFactory__clinit)
    return (deref StoreFrontsEntityFactory__sv_instance)
# jsig StoreFrontsEntityFactory__sset_instance i64 -> i64
fn StoreFrontsEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontsEntityFactory__clinit)
    StoreFrontsEntityFactory__sv_instance = v
    return v
# jsig StoreFrontsEntityFactory__clinit -> i64
fn StoreFrontsEntityFactory__clinit ()
    returning i64
    if ((deref StoreFrontsEntityFactory__sinit) != 0:i64)
        return 0:i64
    StoreFrontsEntityFactory__sinit = 1:i64
    (Object__clinit)
    StoreFrontsEntityFactory__sv_instance = (StoreFrontsEntityFactory__new_0)
    return 0:i64
# jsig StoreFrontsEntityFactory__initFields i64 -> i64
fn StoreFrontsEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontsEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontsEntityFactory__s_getInstance_0 -> i64
fn StoreFrontsEntityFactory__s_getInstance_0 ()
    returning i64
    (StoreFrontsEntityFactory__clinit)
    return (StoreFrontsEntityFactory__sget_instance)
# jsig StoreFrontsEntityFactory__init_0 i64 -> i64
fn StoreFrontsEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontsEntityFactory__initFields this)
    return 0:i64
# jsig StoreFrontsEntityFactory__new_0 -> i64
fn StoreFrontsEntityFactory__new_0 ()
    returning i64
    (StoreFrontsEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontsEntityFactory) (deref jsize_StoreFrontsEntityFactory))
    (StoreFrontsEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontsEntityFactory__m_getStoreFrontsEntityInstance_0 i64 -> i64
fn StoreFrontsEntityFactory__m_getStoreFrontsEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (StoreFrontsEntity__new_0)

