#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2007 AllBinary 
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
# jpackage org.allbinary.logic.util.cache
# jclass PoolType extends Object
# jfield PoolType cacheType
global PoolType__sinit = 0:i64
# jsig PoolType__clinit -> i64
fn PoolType__clinit ()
    returning i64
    if ((deref PoolType__sinit) != 0:i64)
        return 0:i64
    PoolType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PoolType__initFields i64 -> i64
fn PoolType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PoolType__init_1 i64 i64 -> i64
fn PoolType__init_1 (this p_cacheType)
    returning i64
    let this = (jI this)
    let p_cacheType = (jI p_cacheType)
    local l_cacheType : i64 = p_cacheType
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PoolType__initFields this)
    (PoolType__uset_cacheType this (deref l_cacheType))
    return 0:i64
# jsig PoolType__new_1 i64 -> i64
fn PoolType__new_1 (p_cacheType)
    returning i64
    let p_cacheType = (jI p_cacheType)
    (PoolType__clinit)
    local this : i64 = (jnew (deref jcid_PoolType) (deref jsize_PoolType))
    (PoolType__init_1 (deref this) p_cacheType)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PoolType__m_getCacheType_0 i64 -> i64
fn PoolType__m_getCacheType_0 (this)
    returning i64
    let this = (jI this)
    return (PoolType__uget_cacheType this)
# jsig PoolType__m_toString_0 i64 -> i64
fn PoolType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_POOL_TYPE : i64 = (jr_str "PoolType: ")
    return (jr_concat (deref l_POOL_TYPE) (jm_toString_0 (jm_getCacheType_0 this)))

