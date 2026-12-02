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
# jpackage org.allbinary.image
# jclass ImageCacheFactory extends Object
global ImageCacheFactory__sinit = 0:i64
global ImageCacheFactory__sv_IMAGE_CACHE = 0:i64
# jsig ImageCacheFactory__sget_IMAGE_CACHE -> i64
fn ImageCacheFactory__sget_IMAGE_CACHE ()
    returning i64
    (ImageCacheFactory__clinit)
    return (deref ImageCacheFactory__sv_IMAGE_CACHE)
# jsig ImageCacheFactory__sset_IMAGE_CACHE i64 -> i64
fn ImageCacheFactory__sset_IMAGE_CACHE (v)
    returning i64
    let v = (jI v)
    (ImageCacheFactory__clinit)
    ImageCacheFactory__sv_IMAGE_CACHE = v
    return v
# jsig ImageCacheFactory__clinit -> i64
fn ImageCacheFactory__clinit ()
    returning i64
    if ((deref ImageCacheFactory__sinit) != 0:i64)
        return 0:i64
    ImageCacheFactory__sinit = 1:i64
    (Object__clinit)
    ImageCacheFactory__sv_IMAGE_CACHE = (ImageCache__new_0)
    return 0:i64
# jsig ImageCacheFactory__initFields i64 -> i64
fn ImageCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCacheFactory__init_0 i64 -> i64
fn ImageCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageCacheFactory__initFields this)
# jsig ImageCacheFactory__new_0 -> i64
fn ImageCacheFactory__new_0 ()
    returning i64
    (ImageCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageCacheFactory) (deref jsize_ImageCacheFactory))
    (ImageCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCacheFactory__s_getInstance_0 -> i64
fn ImageCacheFactory__s_getInstance_0 ()
    returning i64
    (ImageCacheFactory__clinit)
    return (ImageCacheFactory__sget_IMAGE_CACHE)
# jsig ImageCacheFactory__s_init_0 -> i64
fn ImageCacheFactory__s_init_0 ()
    returning i64
    (ImageCacheFactory__clinit)
    return 0:i64

