#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.logic.system
# jclass PlatformAssetManager extends Object
global PlatformAssetManager__sinit = 0:i64
global PlatformAssetManager__sv_instance = 0:i64
# jsig PlatformAssetManager__sget_instance -> i64
fn PlatformAssetManager__sget_instance ()
    returning i64
    (PlatformAssetManager__clinit)
    return (deref PlatformAssetManager__sv_instance)
# jsig PlatformAssetManager__sset_instance i64 -> i64
fn PlatformAssetManager__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlatformAssetManager__clinit)
    PlatformAssetManager__sv_instance = v
    return v
# jsig PlatformAssetManager__clinit -> i64
fn PlatformAssetManager__clinit ()
    returning i64
    if ((deref PlatformAssetManager__sinit) != 0:i64)
        return 0:i64
    PlatformAssetManager__sinit = 1:i64
    (Object__clinit)
    PlatformAssetManager__sv_instance = (PlatformAssetManager__new_0)
    return 0:i64
# jsig PlatformAssetManager__initFields i64 -> i64
fn PlatformAssetManager__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlatformAssetManager__init_0 i64 -> i64
fn PlatformAssetManager__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformAssetManager__initFields this)
# jsig PlatformAssetManager__new_0 -> i64
fn PlatformAssetManager__new_0 ()
    returning i64
    (PlatformAssetManager__clinit)
    local this : i64 = (jnew (deref jcid_PlatformAssetManager) (deref jsize_PlatformAssetManager))
    (PlatformAssetManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformAssetManager__s_getInstance_0 -> i64
fn PlatformAssetManager__s_getInstance_0 ()
    returning i64
    (PlatformAssetManager__clinit)
    return (PlatformAssetManager__sget_instance)
# jsig PlatformAssetManager__m_getResourceAsStream_1__pS i64 i64 -> i64
fn PlatformAssetManager__m_getResourceAsStream_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_resourceUtil : i64 = (ResourceUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inputStream : i64 = (jm_getResourceAsStream_1__hS (deref l_resourceUtil) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_inputStream)

