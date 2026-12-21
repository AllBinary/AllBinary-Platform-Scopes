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
# jclass AllBinaryJ2SEImageRotationAnimationFactory extends BaseImageAnimationFactory
# jfield AllBinaryJ2SEImageRotationAnimationFactory angleIncrementP resizeCanvasForRotation
global AllBinaryJ2SEImageRotationAnimationFactory__sinit = 0:i64
# jsig AllBinaryJ2SEImageRotationAnimationFactory__clinit -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinaryJ2SEImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryJ2SEImageRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimationFactory__initFields i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimationFactory__s_createDXY_8__pOIIIIIOZ i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__s_createDXY_8__pOIIIIIOZ (p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    let p_resizeCanvasForRotation = (jI p_resizeCanvasForRotation)
    (AllBinaryJ2SEImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_resizeCanvasForRotation : i64 = p_resizeCanvasForRotation
    local l_imageRotationAnimationFactory : i64 = (AllBinaryJ2SEImageRotationAnimationFactory__new_6 (deref l_image) (deref l_width) (deref l_height) (deref l_angleIncrement) (deref l_animationBehaviorFactory) (deref l_resizeCanvasForRotation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_dx (jgetf_animationFactoryInitializationVisitor (deref l_imageRotationAnimationFactory)) (deref l_dx))
    (jsetf_dy (jgetf_animationFactoryInitializationVisitor (deref l_imageRotationAnimationFactory)) (deref l_dy))
    (jsetf_originalDx (jgetf_animationFactoryInitializationVisitor (deref l_imageRotationAnimationFactory)) (deref l_dx))
    (jsetf_originalDy (jgetf_animationFactoryInitializationVisitor (deref l_imageRotationAnimationFactory)) (deref l_dy))
    return (deref l_imageRotationAnimationFactory)
# jsig AllBinaryJ2SEImageRotationAnimationFactory__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__init_6 (this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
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
    (AllBinaryJ2SEImageRotationAnimationFactory__initFields this)
    (AllBinaryJ2SEImageRotationAnimationFactory__uset_angleIncrementP this (deref l_angleIncrement))
    (AllBinaryJ2SEImageRotationAnimationFactory__uset_resizeCanvasForRotation this (deref l_resizeCanvasForRotation))
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimationFactory__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__new_6 (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    let p_resizeCanvasForRotation = (jI p_resizeCanvasForRotation)
    (AllBinaryJ2SEImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryJ2SEImageRotationAnimationFactory) (deref jsize_AllBinaryJ2SEImageRotationAnimationFactory))
    (AllBinaryJ2SEImageRotationAnimationFactory__init_6 (deref this) p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryJ2SEImageRotationAnimationFactory__m_getCanvasImage_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__m_getCanvasImage_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (AllBinaryJ2SEImageRotationAnimationFactory__uget_resizeCanvasForRotation this)) and (jt (jnot (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))))))
        return (jm_createImageScale_3__hUDZ (ImageCopyUtil__s_getInstance_0) (jm_getImage_0 this) (jd (bitcast 4609164002636060426:i64 f64)) 0:i64)
    else
        return (jm_getImage_0 this)
# jsig AllBinaryJ2SEImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_imageCopyUtil : i64 = (ImageCopyUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvasImage : i64 = (jm_getCanvasImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaledImage : i64 = (jm_createImage_5__hOIIII__xImage_int_int_int_int (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) (deref l_canvasImage) (jgetf_width (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (AllBinaryJ2SEImageRotationAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (AllBinaryJ2SEImageRotationAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLUtil : i64 = (OpenGLUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_scaledImage = (jm_addImage_1__hO__xImage (deref l_openGLUtil) (deref l_scaledImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_copyOfScaledImage : i64 = (jm_createImageForRotation_1__hO__xImage (deref l_imageCopyUtil) (deref l_scaledImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AllBinaryAdjustedJ2SEImageRotationAnimation__new_7 (deref l_scaledImage) (deref l_copyOfScaledImage) (AngleInfo__s_getInstance_1__hI (AllBinaryJ2SEImageRotationAnimationFactory__uget_angleIncrementP this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jgetf_dx (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (AllBinaryJ2SEImageRotationAnimation__new_5 (deref l_scaledImage) (deref l_copyOfScaledImage) (AngleInfo__s_getInstance_1__hI (AllBinaryJ2SEImageRotationAnimationFactory__uget_angleIncrementP this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (AllBinaryJ2SEImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig AllBinaryJ2SEImageRotationAnimationFactory__m_getAngleIncrement_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimationFactory__m_getAngleIncrement_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryJ2SEImageRotationAnimationFactory__uget_angleIncrementP this)

