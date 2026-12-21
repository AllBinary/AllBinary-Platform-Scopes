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
# jclass AbstractArrayListPool extends Object implements PoolInterface
# jfield AbstractArrayListPool commonStrings buffers cacheableInterfaceFactoryInterface
global AbstractArrayListPool__sinit = 0:i64
# jsig AbstractArrayListPool__clinit -> i64
fn AbstractArrayListPool__clinit ()
    returning i64
    if ((deref AbstractArrayListPool__sinit) != 0:i64)
        return 0:i64
    AbstractArrayListPool__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbstractArrayListPool__initFields i64 -> i64
fn AbstractArrayListPool__initFields (this)
    returning i64
    let this = (jI this)
    (AbstractArrayListPool__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractArrayListPool__uset_buffers this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractArrayListPool__init_1 i64 i64 -> i64
fn AbstractArrayListPool__init_1 (this p_cacheableInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    local l_cacheableInterfaceFactoryInterface : i64 = p_cacheableInterfaceFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractArrayListPool__initFields this)
    (AbstractArrayListPool__uset_cacheableInterfaceFactoryInterface this (deref l_cacheableInterfaceFactoryInterface))
    return 0:i64
# jsig AbstractArrayListPool__new_1 i64 -> i64
fn AbstractArrayListPool__new_1 (p_cacheableInterfaceFactoryInterface)
    returning i64
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    (AbstractArrayListPool__clinit)
    local this : i64 = (jnew (deref jcid_AbstractArrayListPool) (deref jsize_AbstractArrayListPool))
    (AbstractArrayListPool__init_1 (deref this) p_cacheableInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbstractArrayListPool__m_clear_0 i64 -> i64
fn AbstractArrayListPool__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AbstractArrayListPool__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractArrayListPool__m_remove_1__pO__xAny i64 i64 -> i64
fn AbstractArrayListPool__m_remove_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AbstractArrayListPool__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractArrayListPool__m_add_1__pO__xCacheableInterface i64 i64 -> i64
fn AbstractArrayListPool__m_add_1__pO__xCacheableInterface (this p_cacheableInterface)
    returning i64
    let this = (jI this)
    let p_cacheableInterface = (jI p_cacheableInterface)
    local l_cacheableInterface : i64 = p_cacheableInterface
    (jm_add_1__hO__xCacheableInterface (AbstractArrayListPool__uget_buffers this) (deref l_cacheableInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractArrayListPool__m_addArray_1__pA__xCacheableInterfaceA i64 i64 -> i64
fn AbstractArrayListPool__m_addArray_1__pA__xCacheableInterfaceA (this p_cacheableInterfaces)
    returning i64
    let this = (jI this)
    let p_cacheableInterfaces = (jI p_cacheableInterfaces)
    local l_cacheableInterfaces : i64 = p_cacheableInterfaces
    local l_index : i64 = 0:i64
    local jfirst_N67341 : bool = true
    loop ()
        if (not (deref jfirst_N67341))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67341 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_cacheableInterfaces))))))
            break;
        (jm_add_1__hO (AbstractArrayListPool__uget_buffers this) (jr_aget (deref l_cacheableInterfaces) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

