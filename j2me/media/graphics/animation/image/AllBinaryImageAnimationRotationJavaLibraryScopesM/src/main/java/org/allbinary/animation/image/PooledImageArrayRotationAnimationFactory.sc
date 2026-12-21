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
# jclass PooledImageArrayRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield PooledImageArrayRotationAnimationFactory allBinaryImageRotationAnimationInfo animationBehaviorFactory
global PooledImageArrayRotationAnimationFactory__sinit = 0:i64
# jsig PooledImageArrayRotationAnimationFactory__clinit -> i64
fn PooledImageArrayRotationAnimationFactory__clinit ()
    returning i64
    if ((deref PooledImageArrayRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    PooledImageArrayRotationAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PooledImageArrayRotationAnimationFactory__initFields i64 -> i64
fn PooledImageArrayRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PooledImageArrayRotationAnimationFactory__uset_allBinaryImageRotationAnimationInfo this (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PooledImageArrayRotationAnimationFactory__s_createFactory_2__pOO i64 i64 -> i64
fn PooledImageArrayRotationAnimationFactory__s_createFactory_2__pOO (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (PooledImageArrayRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_totalAngle : i64 = (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleIncrement : i64 = (jidiv (deref l_totalAngle) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PooledImageArrayRotationAnimationFactory__new_7 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (ji (0:i64 - (jishr (jm_getWidth_0 (deref l_image)) 2:i64))) (ji (0:i64 - (jishr (jm_getHeight_0 (deref l_image)) 2:i64))) (deref l_angleIncrement) (deref l_animationBehaviorFactory))
# jsig PooledImageArrayRotationAnimationFactory__s_createDXY_4__pOIIO i64 i64 i64 i64 -> i64
fn PooledImageArrayRotationAnimationFactory__s_createDXY_4__pOIIO (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (PooledImageArrayRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_totalAngle : i64 = (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angleIncrement : i64 = (jidiv (deref l_totalAngle) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PooledImageArrayRotationAnimationFactory__new_7 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (deref l_dx) (deref l_dy) (deref l_angleIncrement) (deref l_animationBehaviorFactory))
# jsig PooledImageArrayRotationAnimationFactory__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PooledImageArrayRotationAnimationFactory__init_7 (this p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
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
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledImageArrayRotationAnimationFactory__initFields this)
    (PooledImageArrayRotationAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    local l_totalAngle : i64 = (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageArray : i64 = (jm_generate_3__hOII__xImage_int_int (ImageToRotationImageArrayUtil__s_getInstance_0) (deref l_image) (deref l_angleIncrement) (deref l_totalAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PooledImageArrayRotationAnimationFactory__uset_allBinaryImageRotationAnimationInfo this (ImageArrayRotationAnimationInfo__new_5 (deref l_imageArray) (deref l_angleIncrement) (deref l_totalAngle) (deref l_dx) (deref l_dy)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PooledImageArrayRotationAnimationFactory__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PooledImageArrayRotationAnimationFactory__new_7 (p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (PooledImageArrayRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_PooledImageArrayRotationAnimationFactory) (deref jsize_PooledImageArrayRotationAnimationFactory))
    (PooledImageArrayRotationAnimationFactory__init_7 (deref this) p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PooledImageArrayRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn PooledImageArrayRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (AdjustedImageArrayRotationAnimation__s_createAdjustedImageArrayRotationAnimationInfo_2__hOU (PooledImageArrayRotationAnimationFactory__uget_allBinaryImageRotationAnimationInfo this) (jm_getOrCreateInstance_0 (PooledImageArrayRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig PooledImageArrayRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn PooledImageArrayRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

