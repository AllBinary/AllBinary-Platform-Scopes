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
# jclass ImageArrayRotationAnimationCacheableInterfaceFactory extends Object implements CacheableInterfaceFactoryInterface
global ImageArrayRotationAnimationCacheableInterfaceFactory__sinit = 0:i64
# jsig ImageArrayRotationAnimationCacheableInterfaceFactory__clinit -> i64
fn ImageArrayRotationAnimationCacheableInterfaceFactory__clinit ()
    returning i64
    if ((deref ImageArrayRotationAnimationCacheableInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    ImageArrayRotationAnimationCacheableInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageArrayRotationAnimationCacheableInterfaceFactory__initFields i64 -> i64
fn ImageArrayRotationAnimationCacheableInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageArrayRotationAnimationCacheableInterfaceFactory__init_0 i64 -> i64
fn ImageArrayRotationAnimationCacheableInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageArrayRotationAnimationCacheableInterfaceFactory__initFields this)
# jsig ImageArrayRotationAnimationCacheableInterfaceFactory__new_0 -> i64
fn ImageArrayRotationAnimationCacheableInterfaceFactory__new_0 ()
    returning i64
    (ImageArrayRotationAnimationCacheableInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayRotationAnimationCacheableInterfaceFactory) (deref jsize_ImageArrayRotationAnimationCacheableInterfaceFactory))
    (ImageArrayRotationAnimationCacheableInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayRotationAnimationCacheableInterfaceFactory__m_getInstance_1__pO__xAny i64 i64 -> i64
fn ImageArrayRotationAnimationCacheableInterfaceFactory__m_getInstance_1__pO__xAny (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (ImageArrayRotationAnimationCacheable__new_2 (deref l_key) (AnimationBehavior__s_getInstance_0))

