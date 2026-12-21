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
# jclass AllBinaryHTMLImageRotationAnimationFactory extends BaseImageAnimationFactory
# jfield AllBinaryHTMLImageRotationAnimationFactory angleIncrement
global AllBinaryHTMLImageRotationAnimationFactory__sinit = 0:i64
# jsig AllBinaryHTMLImageRotationAnimationFactory__clinit -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinaryHTMLImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryHTMLImageRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig AllBinaryHTMLImageRotationAnimationFactory__initFields i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryHTMLImageRotationAnimationFactory__s_createFactoryADXY_7__pOIIIIIO i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__s_createFactoryADXY_7__pOIIIIIO (p_image p_width p_height p_dx p_dy p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryHTMLImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_htmlImageRotationAnimationFactory : i64 = (AllBinaryHTMLImageRotationAnimationFactory__new_5 (deref l_image) (deref l_width) (deref l_height) (deref l_angleIncrement) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_htmlImageRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_htmlImageRotationAnimationFactory)
# jsig AllBinaryHTMLImageRotationAnimationFactory__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__init_5 (this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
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
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryHTMLImageRotationAnimationFactory__initFields this)
    (AllBinaryHTMLImageRotationAnimationFactory__uset_angleIncrement this (deref l_angleIncrement))
    return 0:i64
# jsig AllBinaryHTMLImageRotationAnimationFactory__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__new_5 (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryHTMLImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryHTMLImageRotationAnimationFactory) (deref jsize_AllBinaryHTMLImageRotationAnimationFactory))
    (AllBinaryHTMLImageRotationAnimationFactory__init_5 (deref this) p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryHTMLImageRotationAnimationFactory__m_init_2__pII i64 i64 i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jsetf_dx (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    (jsetf_originalDx (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_originalDy (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig AllBinaryHTMLImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hUIIII (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) (jm_getImage_0 this) (jgetf_width (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (AllBinaryHTMLImageRotationAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (AllBinaryHTMLImageRotationAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_copyOfScaledImage : i64 = (jm_createImage_1__hO__xImage (ImageCopyUtil__s_getInstance_0) (deref l_scaledImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AllBinaryAdjustedHTMLImageRotationAnimation__new_7 (deref l_scaledImage) (deref l_copyOfScaledImage) (AngleInfo__s_getInstance_1__hI (jm_getAngleIncrement_0 this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jgetf_dx (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (AllBinaryHTMLImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (AllBinaryHTMLImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (AllBinaryHTMLImageRotationAnimation__new_5 (deref l_scaledImage) (deref l_copyOfScaledImage) (AngleInfo__s_getInstance_1__hI (AllBinaryHTMLImageRotationAnimationFactory__uget_angleIncrement this)) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (AllBinaryHTMLImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig AllBinaryHTMLImageRotationAnimationFactory__m_getAngleIncrement_0 i64 -> i64
fn AllBinaryHTMLImageRotationAnimationFactory__m_getAngleIncrement_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryHTMLImageRotationAnimationFactory__uget_angleIncrement this)

