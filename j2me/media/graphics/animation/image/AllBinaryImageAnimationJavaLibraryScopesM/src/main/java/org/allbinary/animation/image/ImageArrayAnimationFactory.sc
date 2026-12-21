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
# jclass ImageArrayAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield ImageArrayAnimationFactory dx dy imageArray animationBehaviorFactory
global ImageArrayAnimationFactory__sinit = 0:i64
# jsig ImageArrayAnimationFactory__clinit -> i64
fn ImageArrayAnimationFactory__clinit ()
    returning i64
    if ((deref ImageArrayAnimationFactory__sinit) != 0:i64)
        return 0:i64
    ImageArrayAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageArrayAnimationFactory__initFields i64 -> i64
fn ImageArrayAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ImageArrayAnimationFactory__uset_dx this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayAnimationFactory__uset_dy this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimationFactory__init_4 i64 i64 i64 i64 i64 -> i64
fn ImageArrayAnimationFactory__init_4 (this p_imageArray p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_imageArray : i64 = p_imageArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayAnimationFactory__initFields this)
    (ImageArrayAnimationFactory__uset_imageArray this (deref l_imageArray))
    (ImageArrayAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    (ImageArrayAnimationFactory__uset_dx this (deref l_dx))
    (ImageArrayAnimationFactory__uset_dy this (deref l_dy))
    return 0:i64
# jsig ImageArrayAnimationFactory__new_4 i64 i64 i64 i64 -> i64
fn ImageArrayAnimationFactory__new_4 (p_imageArray p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (ImageArrayAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayAnimationFactory) (deref jsize_ImageArrayAnimationFactory))
    (ImageArrayAnimationFactory__init_4 (deref this) p_imageArray p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn ImageArrayAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    if (jt (jb ((jt (jb ((ImageArrayAnimationFactory__uget_dx this) != 0:i64))) or (jt (jb ((ImageArrayAnimationFactory__uget_dy this) != 0:i64))))))
        return (AdjustedImageArrayAnimation__new_4 (ImageArrayAnimationFactory__uget_imageArray this) (ImageArrayAnimationFactory__uget_dx this) (ImageArrayAnimationFactory__uget_dy this) (jm_getOrCreateInstance_0 (ImageArrayAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (ImageArrayAnimation__new_2 (ImageArrayAnimationFactory__uget_imageArray this) (AnimationBehavior__s_getInstance_0))
# jsig ImageArrayAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn ImageArrayAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

