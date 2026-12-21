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
# jclass IndexedBasicArrayListCache extends BaseBasicArrayListCache implements CacheInterface
# jfield IndexedBasicArrayListCache commonStrings size index
global IndexedBasicArrayListCache__sinit = 0:i64
# jsig IndexedBasicArrayListCache__clinit -> i64
fn IndexedBasicArrayListCache__clinit ()
    returning i64
    if ((deref IndexedBasicArrayListCache__sinit) != 0:i64)
        return 0:i64
    IndexedBasicArrayListCache__sinit = 1:i64
    (BaseBasicArrayListCache__clinit)
    return 0:i64
# jsig IndexedBasicArrayListCache__initFields i64 -> i64
fn IndexedBasicArrayListCache__initFields (this)
    returning i64
    let this = (jI this)
    (IndexedBasicArrayListCache__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedBasicArrayListCache__uset_size this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedBasicArrayListCache__uset_index this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedBasicArrayListCache__s_createCache_1__pI i64 -> i64
fn IndexedBasicArrayListCache__s_createCache_1__pI (p_size)
    returning i64
    let p_size = (jI p_size)
    (IndexedBasicArrayListCache__clinit)
    local l_size : i64 = p_size
    local l_indexedBasicArrayListCache : i64 = (IndexedBasicArrayListCache__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hI (deref l_indexedBasicArrayListCache) (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_indexedBasicArrayListCache)
# jsig IndexedBasicArrayListCache__init_0 i64 -> i64
fn IndexedBasicArrayListCache__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseBasicArrayListCache__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedBasicArrayListCache__initFields this)
    return 0:i64
# jsig IndexedBasicArrayListCache__new_0 -> i64
fn IndexedBasicArrayListCache__new_0 ()
    returning i64
    (IndexedBasicArrayListCache__clinit)
    local this : i64 = (jnew (deref jcid_IndexedBasicArrayListCache) (deref jsize_IndexedBasicArrayListCache))
    (IndexedBasicArrayListCache__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IndexedBasicArrayListCache__m_init_1__pI i64 i64 -> i64
fn IndexedBasicArrayListCache__m_init_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    if (jt (jb ((IndexedBasicArrayListCache__uget_size this) < (deref l_size))))
        (jm_ensureCapacity_1__hI (IndexedBasicArrayListCache__uget_list this) (deref l_size))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (ji ((deref l_size) - 1:i64))
        local jfirst_N67157 : bool = true
        loop ()
            if (not (deref jfirst_N67157))
                l_index = (ji ((deref l_index) - 1:i64))
                _;
            jfirst_N67157 = false
            if (not (jt (jb ((deref l_index) >= (IndexedBasicArrayListCache__uget_size this)))))
                break;
            (jm_addDefault_0 this)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (IndexedBasicArrayListCache__uset_size this (deref l_size))
        _;
    return 0:i64
# jsig IndexedBasicArrayListCache__m_getAt_1__pI i64 i64 -> i64
fn IndexedBasicArrayListCache__m_getAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (jgetf_objectArray (IndexedBasicArrayListCache__uget_list this)) (deref l_index))
# jsig IndexedBasicArrayListCache__m_addDefault_0 i64 -> i64
fn IndexedBasicArrayListCache__m_addDefault_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedBasicArrayListCache__m_addObject_1__pO__xAny i64 i64 -> i64
fn IndexedBasicArrayListCache__m_addObject_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_add_1__hO__xAny (IndexedBasicArrayListCache__uget_list this) (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedBasicArrayListCache__m_add_1__pO__xCacheableInterface i64 i64 -> i64
fn IndexedBasicArrayListCache__m_add_1__pO__xCacheableInterface (this p_cacheableInterface)
    returning i64
    let this = (jI this)
    let p_cacheableInterface = (jI p_cacheableInterface)
    local l_cacheableInterface : i64 = p_cacheableInterface
    (jm_add_1__hO__xCacheableInterface (IndexedBasicArrayListCache__uget_list this) (deref l_cacheableInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedBasicArrayListCache__m_addArray_1__pA__xCacheableInterfaceA i64 i64 -> i64
fn IndexedBasicArrayListCache__m_addArray_1__pA__xCacheableInterfaceA (this p_cacheableInterfaces)
    returning i64
    let this = (jI this)
    let p_cacheableInterfaces = (jI p_cacheableInterfaces)
    local l_cacheableInterfaces : i64 = p_cacheableInterfaces
    (jthrow (Exception__new_1 (jr_str "No Imple")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedBasicArrayListCache__m_clear_0 i64 -> i64
fn IndexedBasicArrayListCache__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (IndexedBasicArrayListCache__uset_index this 0:i64)
    return 0:i64

