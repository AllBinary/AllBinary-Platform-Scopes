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
# jclass BasicArrayListResetablePool extends AbstractArrayListPool
global BasicArrayListResetablePool__sinit = 0:i64
# jsig BasicArrayListResetablePool__clinit -> i64
fn BasicArrayListResetablePool__clinit ()
    returning i64
    if ((deref BasicArrayListResetablePool__sinit) != 0:i64)
        return 0:i64
    BasicArrayListResetablePool__sinit = 1:i64
    (AbstractArrayListPool__clinit)
    return 0:i64
# jsig BasicArrayListResetablePool__initFields i64 -> i64
fn BasicArrayListResetablePool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicArrayListResetablePool__init_1 i64 i64 -> i64
fn BasicArrayListResetablePool__init_1 (this p_cacheableInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    local l_cacheableInterfaceFactoryInterface : i64 = p_cacheableInterfaceFactoryInterface
    (AbstractArrayListPool__init_1 this (deref l_cacheableInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicArrayListResetablePool__initFields this)
    return 0:i64
# jsig BasicArrayListResetablePool__new_1 i64 -> i64
fn BasicArrayListResetablePool__new_1 (p_cacheableInterfaceFactoryInterface)
    returning i64
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    (BasicArrayListResetablePool__clinit)
    local this : i64 = (jnew (deref jcid_BasicArrayListResetablePool) (deref jsize_BasicArrayListResetablePool))
    (BasicArrayListResetablePool__init_1 (deref this) p_cacheableInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicArrayListResetablePool__m_clear_0 i64 -> i64
fn BasicArrayListResetablePool__m_clear_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicArrayListResetablePool__m_remove_1__pO__xAny i64 i64 -> i64
fn BasicArrayListResetablePool__m_remove_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_size : i64 = (jm_size_0 (BasicArrayListResetablePool__uget_buffers this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        return (jm_removeAt_1__hI (BasicArrayListResetablePool__uget_buffers this) (ji ((deref l_size) - 1:i64)))
    else
        return (jm_getInstance_1__hO__xAny (BasicArrayListResetablePool__uget_cacheableInterfaceFactoryInterface this) (deref l_key))

