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
# jclass VectorToImageArrayRotationAnimationFactory extends BaseImageAnimationFactory
# jfield VectorToImageArrayRotationAnimationFactory imageArray angleIncrement
global VectorToImageArrayRotationAnimationFactory__sinit = 0:i64
# jsig VectorToImageArrayRotationAnimationFactory__clinit -> i64
fn VectorToImageArrayRotationAnimationFactory__clinit ()
    returning i64
    if ((deref VectorToImageArrayRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    VectorToImageArrayRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig VectorToImageArrayRotationAnimationFactory__initFields i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (VectorToImageArrayRotationAnimationFactory__uset_imageArray this (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorToImageArrayRotationAnimationFactory__init_3 i64 i64 i64 i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__init_3 (this p_vectorInfo p_basicColor p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_vectorInfo = (jI p_vectorInfo)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_vectorInfo : i64 = p_vectorInfo
    local l_basicColor : i64 = p_basicColor
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (jm_getInstanceTranslate_3__hIIU (AnimationFrameToImageUtil__s_getInstance_0) (jm_getWidth_0 (deref l_vectorInfo)) (jm_getHeight_0 (deref l_vectorInfo)) (VectorAnimation__s_createVectorAnimation_3__hUOU (jm_getPoints_0 (deref l_vectorInfo)) (deref l_basicColor) (jm_getOrCreateInstance_0 (deref l_animationBehaviorFactory)))) (PrimitiveIntUtil__s_getArrayInstance_0) 0:i64 0:i64 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorToImageArrayRotationAnimationFactory__initFields this)
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorToImageArrayRotationAnimationFactory__new_3 i64 i64 i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__new_3 (p_vectorInfo p_basicColor p_animationBehaviorFactory)
    returning i64
    let p_vectorInfo = (jI p_vectorInfo)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (VectorToImageArrayRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_VectorToImageArrayRotationAnimationFactory) (deref jsize_VectorToImageArrayRotationAnimationFactory))
    (VectorToImageArrayRotationAnimationFactory__init_3 (deref this) p_vectorInfo p_basicColor p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorToImageArrayRotationAnimationFactory__m_init_0 i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorToImageArrayRotationAnimationFactory__uset_angleIncrement this (jidiv (jgetf_TOTAL_ANGLE (deref l_angleFactory)) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorToImageArrayRotationAnimationFactory__uset_imageArray this (jm_generate_3__hUII (ImageToRotationImageArrayUtil__s_getInstance_0) (jm_getImage_0 this) (jm_getAngleIncrement_0 this) (jgetf_TOTAL_ANGLE (deref l_angleFactory))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorToImageArrayRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    if (jt (jb ((jt (jb ((jgetf_dx (VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        return (AdjustedImageArrayRotationAnimation__new_6 (VectorToImageArrayRotationAnimationFactory__uget_imageArray this) (AngleInfo__s_getInstance_1__hI (jr_i16 (jm_getAngleIncrement_0 this))) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jgetf_dx (VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (VectorToImageArrayRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (VectorToImageArrayRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (AdjustedImageArrayRotationAnimation__s_createAnimation_4__hAUIU (VectorToImageArrayRotationAnimationFactory__uget_imageArray this) (AngleInfo__s_getInstance_1__hI (jr_i16 (VectorToImageArrayRotationAnimationFactory__uget_angleIncrement this))) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (VectorToImageArrayRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig VectorToImageArrayRotationAnimationFactory__m_getAngleIncrement_0 i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__m_getAngleIncrement_0 (this)
    returning i64
    let this = (jI this)
    return (VectorToImageArrayRotationAnimationFactory__uget_angleIncrement this)
# jsig VectorToImageArrayRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn VectorToImageArrayRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

