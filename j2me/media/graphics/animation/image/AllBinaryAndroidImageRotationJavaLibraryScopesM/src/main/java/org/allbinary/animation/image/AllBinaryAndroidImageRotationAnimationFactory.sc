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
# jclass AllBinaryAndroidImageRotationAnimationFactory extends BaseImageAnimationFactory
# jfield AllBinaryAndroidImageRotationAnimationFactory angleIncrement resizeCanvasForRotation
global AllBinaryAndroidImageRotationAnimationFactory__sinit = 0:i64
# jsig AllBinaryAndroidImageRotationAnimationFactory__clinit -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinaryAndroidImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryAndroidImageRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig AllBinaryAndroidImageRotationAnimationFactory__initFields i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryAndroidImageRotationAnimationFactory__s_createFactory_4__pOIIO i64 i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__s_createFactory_4__pOIIO (p_image p_width p_height p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (AllBinaryAndroidImageRotationAnimationFactory__new_6 (deref l_image) (deref l_width) (deref l_height) (jr_i16 (jidiv (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0)))) (deref l_animationBehaviorFactory) 0:i64)
# jsig AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryA_5__pOIIIO i64 i64 i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryA_5__pOIIIO (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (AllBinaryAndroidImageRotationAnimationFactory__new_6 (deref l_image) (deref l_width) (deref l_height) (deref l_angleIncrement) (deref l_animationBehaviorFactory) 0:i64)
# jsig AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryU_2__pOO i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryU_2__pOO (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_androidImageRotationAnimationFactory : i64 = (AllBinaryAndroidImageRotationAnimationFactory__new_6 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (jr_i16 (jidiv (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0)))) (deref l_animationBehaviorFactory) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_androidImageRotationAnimationFactory) (ji (0:i64 - (jishr (jm_getWidth_0 (deref l_image)) 2:i64))) (ji (0:i64 - (jishr (jm_getHeight_0 (deref l_image)) 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_androidImageRotationAnimationFactory)
# jsig AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryDXYU_4__pOIIO i64 i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryDXYU_4__pOIIO (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_androidImageRotationAnimationFactory : i64 = (AllBinaryAndroidImageRotationAnimationFactory__new_6 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (jr_i16 (jidiv (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0)))) (deref l_animationBehaviorFactory) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_androidImageRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_androidImageRotationAnimationFactory)
# jsig AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryADXY_8__pOIIIIIOZ i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__s_createFactoryADXY_8__pOIIIIIOZ (p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    let p_resizeCanvasForRotation = (jI p_resizeCanvasForRotation)
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_resizeCanvasForRotation : i64 = p_resizeCanvasForRotation
    local l_androidImageRotationAnimationFactory : i64 = (AllBinaryAndroidImageRotationAnimationFactory__new_6 (deref l_image) (deref l_width) (deref l_height) (deref l_angleIncrement) (deref l_animationBehaviorFactory) (deref l_resizeCanvasForRotation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_androidImageRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_androidImageRotationAnimationFactory)
# jsig AllBinaryAndroidImageRotationAnimationFactory__m_init_2__pII i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jsetf_dx (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    (jsetf_originalDx (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_originalDy (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig AllBinaryAndroidImageRotationAnimationFactory__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__init_6 (this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    let p_resizeCanvasForRotation = (jI p_resizeCanvasForRotation)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_resizeCanvasForRotation : i64 = p_resizeCanvasForRotation
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryAndroidImageRotationAnimationFactory__initFields this)
    (AllBinaryAndroidImageRotationAnimationFactory__uset_angleIncrement this (deref l_angleIncrement))
    (AllBinaryAndroidImageRotationAnimationFactory__uset_resizeCanvasForRotation this (deref l_resizeCanvasForRotation))
    return 0:i64
# jsig AllBinaryAndroidImageRotationAnimationFactory__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__new_6 (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    let p_resizeCanvasForRotation = (jI p_resizeCanvasForRotation)
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryAndroidImageRotationAnimationFactory) (deref jsize_AllBinaryAndroidImageRotationAnimationFactory))
    (AllBinaryAndroidImageRotationAnimationFactory__init_6 (deref this) p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryAndroidImageRotationAnimationFactory__m_getCanvasImage_0 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__m_getCanvasImage_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (AllBinaryAndroidImageRotationAnimationFactory__uget_resizeCanvasForRotation this)) and (jt (jnot (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))))))
        return (jm_createImageScale_3__hUDZ (ImageCopyUtil__s_getInstance_0) (jm_getImage_0 this) (jd (bitcast 4609164002636060426:i64 f64)) 0:i64)
    else
        return (jm_getImage_0 this)
# jsig AllBinaryAndroidImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinaryAndroidImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_canvasImage : i64 = (jm_getCanvasImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaledImage : i64 = (jm_createImage_5__hOIIII__xImage_int_int_int_int (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) (deref l_canvasImage) (jgetf_width (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (AllBinaryAndroidImageRotationAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (AllBinaryAndroidImageRotationAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_copyOfScaledImage : i64 = (jm_createImage_1__hO__xImage (ImageCopyUtil__s_getInstance_0) (deref l_scaledImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AllBinaryAdjustedAndroidImageRotationAnimation__new_7 (deref l_scaledImage) (deref l_copyOfScaledImage) (AngleInfo__s_getInstance_1__hI (AllBinaryAndroidImageRotationAnimationFactory__uget_angleIncrement this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jgetf_dx (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (AllBinaryAndroidImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (AllBinaryAndroidImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (AllBinaryFlickerAndroidImageRotationAnimation__new_5 (deref l_scaledImage) (deref l_copyOfScaledImage) (AngleInfo__s_getInstance_1__hI (AllBinaryAndroidImageRotationAnimationFactory__uget_angleIncrement this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (AllBinaryAndroidImageRotationAnimationFactory__uget_animationBehaviorFactory this)))

