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
# jpackage org.allbinary.platform.graphics
# jclass PlatformBitmapBaseFactory extends Object
global PlatformBitmapBaseFactory__sinit = 0:i64
global PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY = 0:i64
# jsig PlatformBitmapBaseFactory__sget_NULL_PLATFORM_BITMAP_BASE_FACTORY -> i64
fn PlatformBitmapBaseFactory__sget_NULL_PLATFORM_BITMAP_BASE_FACTORY ()
    returning i64
    (PlatformBitmapBaseFactory__clinit)
    return (deref PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY)
# jsig PlatformBitmapBaseFactory__sset_NULL_PLATFORM_BITMAP_BASE_FACTORY i64 -> i64
fn PlatformBitmapBaseFactory__sset_NULL_PLATFORM_BITMAP_BASE_FACTORY (v)
    returning i64
    let v = (jI v)
    (PlatformBitmapBaseFactory__clinit)
    PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY = v
    return v
# jsig PlatformBitmapBaseFactory__clinit -> i64
fn PlatformBitmapBaseFactory__clinit ()
    returning i64
    if ((deref PlatformBitmapBaseFactory__sinit) != 0:i64)
        return 0:i64
    PlatformBitmapBaseFactory__sinit = 1:i64
    (Object__clinit)
    PlatformBitmapBaseFactory__sv_NULL_PLATFORM_BITMAP_BASE_FACTORY = (PlatformBitmapBaseFactory__new_0)
    return 0:i64
# jsig PlatformBitmapBaseFactory__initFields i64 -> i64
fn PlatformBitmapBaseFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlatformBitmapBaseFactory__init_0 i64 -> i64
fn PlatformBitmapBaseFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformBitmapBaseFactory__initFields this)
# jsig PlatformBitmapBaseFactory__new_0 -> i64
fn PlatformBitmapBaseFactory__new_0 ()
    returning i64
    (PlatformBitmapBaseFactory__clinit)
    local this : i64 = (jnew (deref jcid_PlatformBitmapBaseFactory) (deref jsize_PlatformBitmapBaseFactory))
    (PlatformBitmapBaseFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformBitmapBaseFactory__m_createBitmap_1__pO__xImage i64 i64 -> i64
fn PlatformBitmapBaseFactory__m_createBitmap_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

