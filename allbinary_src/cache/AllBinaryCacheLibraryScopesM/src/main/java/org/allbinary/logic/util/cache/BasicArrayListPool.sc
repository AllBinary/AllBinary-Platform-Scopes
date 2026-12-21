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
# jclass BasicArrayListPool extends AbstractArrayListPool
global BasicArrayListPool__sinit = 0:i64
# jsig BasicArrayListPool__clinit -> i64
fn BasicArrayListPool__clinit ()
    returning i64
    if ((deref BasicArrayListPool__sinit) != 0:i64)
        return 0:i64
    BasicArrayListPool__sinit = 1:i64
    (AbstractArrayListPool__clinit)
    return 0:i64
# jsig BasicArrayListPool__initFields i64 -> i64
fn BasicArrayListPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicArrayListPool__init_1 i64 i64 -> i64
fn BasicArrayListPool__init_1 (this p_cacheableInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    local l_cacheableInterfaceFactoryInterface : i64 = p_cacheableInterfaceFactoryInterface
    (AbstractArrayListPool__init_1 this (deref l_cacheableInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayListPool__initFields this)
    return 0:i64
# jsig BasicArrayListPool__new_1 i64 -> i64
fn BasicArrayListPool__new_1 (p_cacheableInterfaceFactoryInterface)
    returning i64
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    (BasicArrayListPool__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayListPool) (deref jsize_BasicArrayListPool))
    (BasicArrayListPool__init_1 (deref this) p_cacheableInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicArrayListPool__m_clear_0 i64 -> i64
fn BasicArrayListPool__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (BasicArrayListPool__uget_buffers this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicArrayListPool__m_remove_1__pO__xAny i64 i64 -> i64
fn BasicArrayListPool__m_remove_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_size : i64 = (jm_size_0 (BasicArrayListPool__uget_buffers this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        return (jm_removeAt_1__hI (BasicArrayListPool__uget_buffers this) (ji ((deref l_size) - 1:i64)))
    else
        return (jm_getInstance_1__hO__xAny (BasicArrayListPool__uget_cacheableInterfaceFactoryInterface this) (deref l_key))
# jsig BasicArrayListPool__m_addAll_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayListPool__m_addAll_1__pO__xBasicArrayList (this p_usedList)
    returning i64
    let this = (jI this)
    let p_usedList = (jI p_usedList)
    local l_usedList : i64 = p_usedList
    local l_index : i64 = (jm_size_0 (deref l_usedList))
    local jfirst_N67181 : bool = true
    loop ()
        jfirst_N67181 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_anyType : i64 = (jr_aget (jgetf_objectArray (deref l_usedList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xCacheableInterface this (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_usedList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicArrayListPool__m_releaseUsedBackToPool_1__pO__xBasicArrayList i64 i64 -> i64
fn BasicArrayListPool__m_releaseUsedBackToPool_1__pO__xBasicArrayList (this p_usedList)
    returning i64
    let this = (jI this)
    let p_usedList = (jI p_usedList)
    local l_usedList : i64 = p_usedList
    local l_index : i64 = (jm_size_0 (deref l_usedList))
    local jfirst_N67421 : bool = true
    loop ()
        jfirst_N67421 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        local l_list : i64 = (jr_aget (jgetf_objectArray (deref l_usedList)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_list)) == 0:i64)))
            (jm_removeAt_1__hI (deref l_usedList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hO__xBasicArrayListCacheable this (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

