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
# jpackage org.allbinary.logic.util.cache
# jclass CachePolicyFactory extends Object
# jfield CachePolicyFactory NAME MAX_TIME_THOUSAND_MAX THIRTY_MINUTES_TEN_THOUSAND_MAX THIRTY_MINUTES_FIFTY_THOUSAND_MAX ONE_MINUTE_FIVE_MAX ONE_MINUTE_TEN_MAX ONE_MINUTE_ONE_HUNDRED_MAX
global CachePolicyFactory__sinit = 0:i64
global CachePolicyFactory__sv_instance = 0:i64
# jsig CachePolicyFactory__sget_instance -> i64
fn CachePolicyFactory__sget_instance ()
    returning i64
    (CachePolicyFactory__clinit)
    return (deref CachePolicyFactory__sv_instance)
# jsig CachePolicyFactory__sset_instance i64 -> i64
fn CachePolicyFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CachePolicyFactory__clinit)
    CachePolicyFactory__sv_instance = v
    return v
# jsig CachePolicyFactory__clinit -> i64
fn CachePolicyFactory__clinit ()
    returning i64
    if ((deref CachePolicyFactory__sinit) != 0:i64)
        return 0:i64
    CachePolicyFactory__sinit = 1:i64
    (Object__clinit)
    CachePolicyFactory__sv_instance = (CachePolicyFactory__new_0)
    return 0:i64
# jsig CachePolicyFactory__initFields i64 -> i64
fn CachePolicyFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CachePolicyFactory__uset_NAME this (jr_str "lru"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicyFactory__uset_MAX_TIME_THOUSAND_MAX this (CachePolicy__new_3 (CachePolicyFactory__uget_NAME this) (Long__sget_MAX_VALUE) 1000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicyFactory__uset_THIRTY_MINUTES_TEN_THOUSAND_MAX this (CachePolicy__new_3 (CachePolicyFactory__uget_NAME this) (ji ((ji (1000:i64 * 60:i64)) * 30:i64)) 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicyFactory__uset_THIRTY_MINUTES_FIFTY_THOUSAND_MAX this (CachePolicy__new_3 (CachePolicyFactory__uget_NAME this) (ji ((ji (1000:i64 * 60:i64)) * 30:i64)) 100000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicyFactory__uset_ONE_MINUTE_FIVE_MAX this (CachePolicy__new_3 (CachePolicyFactory__uget_NAME this) (ji ((ji (1000:i64 * 60:i64)) * 1:i64)) 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicyFactory__uset_ONE_MINUTE_TEN_MAX this (CachePolicy__new_3 (CachePolicyFactory__uget_NAME this) (ji ((ji (1000:i64 * 60:i64)) * 1:i64)) 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicyFactory__uset_ONE_MINUTE_ONE_HUNDRED_MAX this (CachePolicy__new_3 (CachePolicyFactory__uget_NAME this) (ji ((ji (1000:i64 * 60:i64)) * 1:i64)) 100:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CachePolicyFactory__init_0 i64 -> i64
fn CachePolicyFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CachePolicyFactory__initFields this)
# jsig CachePolicyFactory__new_0 -> i64
fn CachePolicyFactory__new_0 ()
    returning i64
    (CachePolicyFactory__clinit)
    local this : i64 = (jnew (deref jcid_CachePolicyFactory) (deref jsize_CachePolicyFactory))
    (CachePolicyFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CachePolicyFactory__s_getInstance_0 -> i64
fn CachePolicyFactory__s_getInstance_0 ()
    returning i64
    (CachePolicyFactory__clinit)
    return (CachePolicyFactory__sget_instance)

