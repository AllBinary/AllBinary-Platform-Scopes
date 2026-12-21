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
# jpackage org.allbinary.animation.image
# jclass ImageArrayRotationAnimationPool extends BasicArrayListResetablePool
global ImageArrayRotationAnimationPool__sinit = 0:i64
global ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL = 0:i64
# jsig ImageArrayRotationAnimationPool__sget_IMAGE_ROTATION_ANIMATION_POOL -> i64
fn ImageArrayRotationAnimationPool__sget_IMAGE_ROTATION_ANIMATION_POOL ()
    returning i64
    (ImageArrayRotationAnimationPool__clinit)
    return (deref ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL)
# jsig ImageArrayRotationAnimationPool__sset_IMAGE_ROTATION_ANIMATION_POOL i64 -> i64
fn ImageArrayRotationAnimationPool__sset_IMAGE_ROTATION_ANIMATION_POOL (v)
    returning i64
    let v = (jI v)
    (ImageArrayRotationAnimationPool__clinit)
    ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL = v
    return v
# jsig ImageArrayRotationAnimationPool__clinit -> i64
fn ImageArrayRotationAnimationPool__clinit ()
    returning i64
    if ((deref ImageArrayRotationAnimationPool__sinit) != 0:i64)
        return 0:i64
    ImageArrayRotationAnimationPool__sinit = 1:i64
    (BasicArrayListResetablePool__clinit)
    ImageArrayRotationAnimationPool__sv_IMAGE_ROTATION_ANIMATION_POOL = (ImageArrayRotationAnimationPool__new_1 (ImageArrayRotationAnimationCacheableInterfaceFactory__new_0))
    return 0:i64
# jsig ImageArrayRotationAnimationPool__initFields i64 -> i64
fn ImageArrayRotationAnimationPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageArrayRotationAnimationPool__init_1 i64 i64 -> i64
fn ImageArrayRotationAnimationPool__init_1 (this p_cacheableInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    local l_cacheableInterfaceFactoryInterface : i64 = p_cacheableInterfaceFactoryInterface
    (BasicArrayListResetablePool__init_1 this (deref l_cacheableInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayRotationAnimationPool__initFields this)
    return 0:i64
# jsig ImageArrayRotationAnimationPool__new_1 i64 -> i64
fn ImageArrayRotationAnimationPool__new_1 (p_cacheableInterfaceFactoryInterface)
    returning i64
    let p_cacheableInterfaceFactoryInterface = (jI p_cacheableInterfaceFactoryInterface)
    (ImageArrayRotationAnimationPool__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayRotationAnimationPool) (deref jsize_ImageArrayRotationAnimationPool))
    (ImageArrayRotationAnimationPool__init_1 (deref this) p_cacheableInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayRotationAnimationPool__s_getInstance_0 -> i64
fn ImageArrayRotationAnimationPool__s_getInstance_0 ()
    returning i64
    (ImageArrayRotationAnimationPool__clinit)
    return (ImageArrayRotationAnimationPool__sget_IMAGE_ROTATION_ANIMATION_POOL)
# jsig ImageArrayRotationAnimationPool__m_remove_1__pO__xAny i64 i64 -> i64
fn ImageArrayRotationAnimationPool__m_remove_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    local l_cacheableInterface : i64 = (BasicArrayListResetablePool__m_remove_1__hO__xAny this (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryImageRotationAnimationInfo : i64 = (deref l_key)
    local l_imageArrayRotationAnimationCacheable : i64 = (deref l_cacheableInterface)
    (jm_setImageArray_1__hU (deref l_imageArrayRotationAnimationCacheable) (jm_getImageArray_0 (deref l_allBinaryImageRotationAnimationInfo)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_cacheableInterface)

