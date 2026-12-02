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
# jclass ImageArrayRotationAnimationCacheable extends AdjustedImageArrayRotationAnimation implements CacheableInterface
global ImageArrayRotationAnimationCacheable__sinit = 0:i64
# jsig ImageArrayRotationAnimationCacheable__clinit -> i64
fn ImageArrayRotationAnimationCacheable__clinit ()
    returning i64
    if ((deref ImageArrayRotationAnimationCacheable__sinit) != 0:i64)
        return 0:i64
    ImageArrayRotationAnimationCacheable__sinit = 1:i64
    (AdjustedImageArrayRotationAnimation__clinit)
    return 0:i64
# jsig ImageArrayRotationAnimationCacheable__initFields i64 -> i64
fn ImageArrayRotationAnimationCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageArrayRotationAnimationCacheable__init_2 i64 i64 i64 -> i64
fn ImageArrayRotationAnimationCacheable__init_2 (this p_anyType p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_anyType : i64 = p_anyType
    local l_animationBehavior : i64 = p_animationBehavior
    (AdjustedImageArrayRotationAnimation__init_6 this (jm_getImageArray_0 (deref l_anyType)) (jm_getAngleInfoP_0 (deref l_anyType)) (jm_getTotalAngle_0 (deref l_anyType)) (jm_getDx_0 (deref l_anyType)) (jm_getDy_0 (deref l_anyType)) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayRotationAnimationCacheable__initFields this)
    return 0:i64
# jsig ImageArrayRotationAnimationCacheable__new_2 i64 i64 -> i64
fn ImageArrayRotationAnimationCacheable__new_2 (p_anyType p_animationBehavior)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageArrayRotationAnimationCacheable__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayRotationAnimationCacheable) (deref jsize_ImageArrayRotationAnimationCacheable))
    (ImageArrayRotationAnimationCacheable__init_2 (deref this) p_anyType p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayRotationAnimationCacheable__m_getKey_0 i64 -> i64
fn ImageArrayRotationAnimationCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
# jsig ImageArrayRotationAnimationCacheable__m_toString_0 i64 -> i64
fn ImageArrayRotationAnimationCacheable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

