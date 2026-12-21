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
# jclass AllBinaryFlickerAndroidImageRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield AllBinaryFlickerAndroidImageRotationAnimationFactory image angleIncrement animationBehaviorFactory
global AllBinaryFlickerAndroidImageRotationAnimationFactory__sinit = 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__clinit -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinaryFlickerAndroidImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryFlickerAndroidImageRotationAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__initFields i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_image this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__init_5 (this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__initFields this)
    (jm_setImage_1__hO__xImage this (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_angleIncrement this (deref l_angleIncrement))
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__new_5 (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryFlickerAndroidImageRotationAnimationFactory) (deref jsize_AllBinaryFlickerAndroidImageRotationAnimationFactory))
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__init_5 (deref this) p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_image : i64 = (jm_createImage_1__hO (ImageCopyUtil__s_getInstance_0) (jm_getImage_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryFlickerAndroidImageRotationAnimation__new_5 (jm_getImage_0 this) (deref l_image) (AngleInfo__s_getInstance_1__hI (AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_angleIncrement this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getAngleIncrement_0 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getAngleIncrement_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_angleIncrement this)
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__m_setImage_1__pO__xImage i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__m_setImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    (AllBinaryFlickerAndroidImageRotationAnimationFactory__uset_image this (deref l_image))
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getImage_0 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryFlickerAndroidImageRotationAnimationFactory__uget_image this)
# jsig AllBinaryFlickerAndroidImageRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

