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
# jclass PlatformBitmapBase extends Object
global PlatformBitmapBase__sinit = 0:i64
# jsig PlatformBitmapBase__clinit -> i64
fn PlatformBitmapBase__clinit ()
    returning i64
    if ((deref PlatformBitmapBase__sinit) != 0:i64)
        return 0:i64
    PlatformBitmapBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PlatformBitmapBase__initFields i64 -> i64
fn PlatformBitmapBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlatformBitmapBase__init_0 i64 -> i64
fn PlatformBitmapBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformBitmapBase__initFields this)
# jsig PlatformBitmapBase__new_0 -> i64
fn PlatformBitmapBase__new_0 ()
    returning i64
    (PlatformBitmapBase__clinit)
    local this : i64 = (jnew (deref jcid_PlatformBitmapBase) (deref jsize_PlatformBitmapBase))
    (PlatformBitmapBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformBitmapBase__m_getImage_0 i64 -> i64
fn PlatformBitmapBase__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (NullImage__sget_NULL_IMAGE)

