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
# jclass ImageRotationAnimationFactory extends BaseImageAnimationFactory
# jfield ImageRotationAnimationFactory angleIncrement
global ImageRotationAnimationFactory__sinit = 0:i64
# jsig ImageRotationAnimationFactory__clinit -> i64
fn ImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref ImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    ImageRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig ImageRotationAnimationFactory__initFields i64 -> i64
fn ImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageRotationAnimationFactory__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageRotationAnimationFactory__init_7 (this p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageRotationAnimationFactory__initFields this)
    (ImageRotationAnimationFactory__uset_angleIncrement this (deref l_angleIncrement))
    (jsetf_dx (ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig ImageRotationAnimationFactory__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageRotationAnimationFactory__new_7 (p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (ImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageRotationAnimationFactory) (deref jsize_ImageRotationAnimationFactory))
    (ImageRotationAnimationFactory__init_7 (deref this) p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn ImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    if (jt (jb ((jt (jb ((jgetf_dx (ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (ImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AdjustedImageBaseRotationAnimation__new_6 (jm_getImage_0 this) (AngleInfo__s_getInstance_1__hI (ImageRotationAnimationFactory__uget_angleIncrement this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jgetf_dx (ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (ImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (ImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (ImageBaseRotationAnimation__new_4 (jm_getImage_0 this) (AngleInfo__s_getInstance_1__hI (ImageRotationAnimationFactory__uget_angleIncrement this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (ImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig ImageRotationAnimationFactory__m_getAngleIncrementP_0 i64 -> i64
fn ImageRotationAnimationFactory__m_getAngleIncrementP_0 (this)
    returning i64
    let this = (jI this)
    return (ImageRotationAnimationFactory__uget_angleIncrement this)

