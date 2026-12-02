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
# jpackage org.allbinary.data.tables.category
# jclass CategoryEntityFactory extends Object
# jfield CategoryEntityFactory logUtil
global CategoryEntityFactory__sinit = 0:i64
global CategoryEntityFactory__sv_instance = 0:i64
# jsig CategoryEntityFactory__sget_instance -> i64
fn CategoryEntityFactory__sget_instance ()
    returning i64
    (CategoryEntityFactory__clinit)
    return (deref CategoryEntityFactory__sv_instance)
# jsig CategoryEntityFactory__sset_instance i64 -> i64
fn CategoryEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CategoryEntityFactory__clinit)
    CategoryEntityFactory__sv_instance = v
    return v
# jsig CategoryEntityFactory__clinit -> i64
fn CategoryEntityFactory__clinit ()
    returning i64
    if ((deref CategoryEntityFactory__sinit) != 0:i64)
        return 0:i64
    CategoryEntityFactory__sinit = 1:i64
    (Object__clinit)
    CategoryEntityFactory__sv_instance = (CategoryEntityFactory__new_0)
    return 0:i64
# jsig CategoryEntityFactory__initFields i64 -> i64
fn CategoryEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CategoryEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CategoryEntityFactory__s_getInstance_0 -> i64
fn CategoryEntityFactory__s_getInstance_0 ()
    returning i64
    (CategoryEntityFactory__clinit)
    return (CategoryEntityFactory__sget_instance)
# jsig CategoryEntityFactory__init_0 i64 -> i64
fn CategoryEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CategoryEntityFactory__initFields this)
    return 0:i64
# jsig CategoryEntityFactory__new_0 -> i64
fn CategoryEntityFactory__new_0 ()
    returning i64
    (CategoryEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_CategoryEntityFactory) (deref jsize_CategoryEntityFactory))
    (CategoryEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CategoryEntityFactory__m_getCategoryEntityInstance_0 i64 -> i64
fn CategoryEntityFactory__m_getCategoryEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (CategoryEntity__new_0)

