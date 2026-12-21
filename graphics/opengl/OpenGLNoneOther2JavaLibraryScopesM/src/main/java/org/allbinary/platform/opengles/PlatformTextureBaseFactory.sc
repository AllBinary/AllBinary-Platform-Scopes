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
# jpackage org.allbinary.platform.opengles
# jclass PlatformTextureBaseFactory extends Object
# jfield PlatformTextureBaseFactory commonStrings
global PlatformTextureBaseFactory__sinit = 0:i64
global PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY = 0:i64
# jsig PlatformTextureBaseFactory__sget_NULL_PLATFORM_TEXTURE_BASE_FACTORY -> i64
fn PlatformTextureBaseFactory__sget_NULL_PLATFORM_TEXTURE_BASE_FACTORY ()
    returning i64
    (PlatformTextureBaseFactory__clinit)
    return (deref PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY)
# jsig PlatformTextureBaseFactory__sset_NULL_PLATFORM_TEXTURE_BASE_FACTORY i64 -> i64
fn PlatformTextureBaseFactory__sset_NULL_PLATFORM_TEXTURE_BASE_FACTORY (v)
    returning i64
    let v = (jI v)
    (PlatformTextureBaseFactory__clinit)
    PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY = v
    return v
# jsig PlatformTextureBaseFactory__clinit -> i64
fn PlatformTextureBaseFactory__clinit ()
    returning i64
    if ((deref PlatformTextureBaseFactory__sinit) != 0:i64)
        return 0:i64
    PlatformTextureBaseFactory__sinit = 1:i64
    (Object__clinit)
    PlatformTextureBaseFactory__sv_NULL_PLATFORM_TEXTURE_BASE_FACTORY = (PlatformTextureBaseFactory__new_0)
    return 0:i64
# jsig PlatformTextureBaseFactory__initFields i64 -> i64
fn PlatformTextureBaseFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PlatformTextureBaseFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlatformTextureBaseFactory__init_0 i64 -> i64
fn PlatformTextureBaseFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformTextureBaseFactory__initFields this)
# jsig PlatformTextureBaseFactory__new_0 -> i64
fn PlatformTextureBaseFactory__new_0 ()
    returning i64
    (PlatformTextureBaseFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlatformTextureBaseFactory) (deref jsize_PlatformTextureBaseFactory))
    (PlatformTextureBaseFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformTextureBaseFactory__m_load_6__pOIIOIZ__xGL10_int_int_Image_int_boolean i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformTextureBaseFactory__m_load_6__pOIIOIZ__xGL10_int_int_Image_int_boolean (this p_gl p_target p_level p_image p_border p_flip)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_target = (jI p_target)
    let p_level = (jI p_level)
    let p_image = (jI p_image)
    let p_border = (jI p_border)
    let p_flip = (jI p_flip)
    local l_gl : i64 = p_gl
    local l_target : i64 = p_target
    local l_level : i64 = p_level
    local l_image : i64 = p_image
    local l_border : i64 = p_border
    local l_flip : i64 = p_flip
    return 0:i64

