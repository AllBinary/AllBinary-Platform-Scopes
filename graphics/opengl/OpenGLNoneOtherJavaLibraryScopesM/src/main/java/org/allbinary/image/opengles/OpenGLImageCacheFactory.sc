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
# jpackage org.allbinary.image.opengles
# jclass OpenGLImageCacheFactory extends Object
global OpenGLImageCacheFactory__sinit = 0:i64
global OpenGLImageCacheFactory__sv_IMAGE_CACHE = 0:i64
# jsig OpenGLImageCacheFactory__sget_IMAGE_CACHE -> i64
fn OpenGLImageCacheFactory__sget_IMAGE_CACHE ()
    returning i64
    (OpenGLImageCacheFactory__clinit)
    return (deref OpenGLImageCacheFactory__sv_IMAGE_CACHE)
# jsig OpenGLImageCacheFactory__sset_IMAGE_CACHE i64 -> i64
fn OpenGLImageCacheFactory__sset_IMAGE_CACHE (v)
    returning i64
    let v = (jI v)
    (OpenGLImageCacheFactory__clinit)
    OpenGLImageCacheFactory__sv_IMAGE_CACHE = v
    return v
# jsig OpenGLImageCacheFactory__clinit -> i64
fn OpenGLImageCacheFactory__clinit ()
    returning i64
    if ((deref OpenGLImageCacheFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLImageCacheFactory__sinit = 1:i64
    (Object__clinit)
    OpenGLImageCacheFactory__sv_IMAGE_CACHE = (ImageCache__sget_NULL_IMAGE_CACHE)
    return 0:i64
# jsig OpenGLImageCacheFactory__initFields i64 -> i64
fn OpenGLImageCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLImageCacheFactory__init_0 i64 -> i64
fn OpenGLImageCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLImageCacheFactory__initFields this)
# jsig OpenGLImageCacheFactory__new_0 -> i64
fn OpenGLImageCacheFactory__new_0 ()
    returning i64
    (OpenGLImageCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLImageCacheFactory) (deref jsize_OpenGLImageCacheFactory))
    (OpenGLImageCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLImageCacheFactory__s_getInstance_0 -> i64
fn OpenGLImageCacheFactory__s_getInstance_0 ()
    returning i64
    (OpenGLImageCacheFactory__clinit)
    return (OpenGLImageCacheFactory__sget_IMAGE_CACHE)
# jsig OpenGLImageCacheFactory__s_init_0 -> i64
fn OpenGLImageCacheFactory__s_init_0 ()
    returning i64
    (OpenGLImageCacheFactory__clinit)
    if (jt (jb ((OpenGLImageCacheFactory__sget_IMAGE_CACHE) == 0:i64)))
        _;
    return 0:i64

