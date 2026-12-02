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
# jclass CachePolicy extends Object
# jfield CachePolicy name maxTime maxSize
global CachePolicy__sinit = 0:i64
# jsig CachePolicy__clinit -> i64
fn CachePolicy__clinit ()
    returning i64
    if ((deref CachePolicy__sinit) != 0:i64)
        return 0:i64
    CachePolicy__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CachePolicy__initFields i64 -> i64
fn CachePolicy__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CachePolicy__init_3 i64 i64 i64 i64 -> i64
fn CachePolicy__init_3 (this p_name p_maxTime p_maxSize)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_maxTime = (jI p_maxTime)
    let p_maxSize = (jI p_maxSize)
    local l_name : i64 = p_name
    local l_maxTime : i64 = p_maxTime
    local l_maxSize : i64 = p_maxSize
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CachePolicy__initFields this)
    (CachePolicy__uset_name this (deref l_name))
    (jm_setMaxTime_1__hL this (deref l_maxTime))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMaxSize_1__hL this (deref l_maxSize))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CachePolicy__new_3 i64 i64 i64 -> i64
fn CachePolicy__new_3 (p_name p_maxTime p_maxSize)
    returning i64
    let p_name = (jI p_name)
    let p_maxTime = (jI p_maxTime)
    let p_maxSize = (jI p_maxSize)
    (CachePolicy__clinit)
    local this : i64 = (jnew (deref jcid_CachePolicy) (deref jsize_CachePolicy))
    (CachePolicy__init_3 (deref this) p_name p_maxTime p_maxSize)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CachePolicy__m_getMaxTime_0 i64 -> i64
fn CachePolicy__m_getMaxTime_0 (this)
    returning i64
    let this = (jI this)
    return (CachePolicy__uget_maxTime this)
# jsig CachePolicy__m_setMaxTime_1__pL i64 i64 -> i64
fn CachePolicy__m_setMaxTime_1__pL (this p_maxTime)
    returning i64
    let this = (jI this)
    let p_maxTime = (jI p_maxTime)
    local l_maxTime : i64 = p_maxTime
    (CachePolicy__uset_maxTime this (deref l_maxTime))
    return 0:i64
# jsig CachePolicy__m_getMaxSize_0 i64 -> i64
fn CachePolicy__m_getMaxSize_0 (this)
    returning i64
    let this = (jI this)
    return (CachePolicy__uget_maxSize this)
# jsig CachePolicy__m_setMaxSize_1__pL i64 i64 -> i64
fn CachePolicy__m_setMaxSize_1__pL (this p_maxSize)
    returning i64
    let this = (jI this)
    let p_maxSize = (jI p_maxSize)
    local l_maxSize : i64 = p_maxSize
    (CachePolicy__uset_maxSize this (deref l_maxSize))
    return 0:i64
# jsig CachePolicy__m_getName_0 i64 -> i64
fn CachePolicy__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (CachePolicy__uget_name this)

