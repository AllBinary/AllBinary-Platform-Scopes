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
# jclass LeftToRightImageAnimationFactory extends BaseImageAnimationFactory
global LeftToRightImageAnimationFactory__sinit = 0:i64
# jsig LeftToRightImageAnimationFactory__clinit -> i64
fn LeftToRightImageAnimationFactory__clinit ()
    returning i64
    if ((deref LeftToRightImageAnimationFactory__sinit) != 0:i64)
        return 0:i64
    LeftToRightImageAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig LeftToRightImageAnimationFactory__initFields i64 -> i64
fn LeftToRightImageAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LeftToRightImageAnimationFactory__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn LeftToRightImageAnimationFactory__init_5 (this p_image p_sequenceArray p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (deref l_sequenceArray) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (deref l_dx) (deref l_dy) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LeftToRightImageAnimationFactory__initFields this)
    return 0:i64
# jsig LeftToRightImageAnimationFactory__new_5 i64 i64 i64 i64 i64 -> i64
fn LeftToRightImageAnimationFactory__new_5 (p_image p_sequenceArray p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (LeftToRightImageAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_LeftToRightImageAnimationFactory) (deref jsize_LeftToRightImageAnimationFactory))
    (LeftToRightImageAnimationFactory__init_5 (deref this) p_image p_sequenceArray p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LeftToRightImageAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn LeftToRightImageAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hUIIII (LeftToRightImageAnimationFactory__uget_animationFactoryImageScaleUtil this) (jm_getImage_0 this) (jgetf_width (LeftToRightImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (LeftToRightImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (LeftToRightImageAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (LeftToRightImageAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (LeftToRightImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (LeftToRightImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (LeftToRightImageAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AdjustedLeftToRightImageAnimation__new_5 (deref l_scaledImage) (jm_getSequenceArray_0 this) (jgetf_dx (LeftToRightImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (LeftToRightImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (LeftToRightImageAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (LeftToRightImageAnimation__new_3 (deref l_scaledImage) (jm_getSequenceArray_0 this) (jm_getOrCreateInstance_0 (LeftToRightImageAnimationFactory__uget_animationBehaviorFactory this)))

