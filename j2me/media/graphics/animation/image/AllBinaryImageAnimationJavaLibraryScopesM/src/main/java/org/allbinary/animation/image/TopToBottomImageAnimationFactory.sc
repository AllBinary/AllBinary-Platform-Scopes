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
# jclass TopToBottomImageAnimationFactory extends BaseImageAnimationFactory
global TopToBottomImageAnimationFactory__sinit = 0:i64
# jsig TopToBottomImageAnimationFactory__clinit -> i64
fn TopToBottomImageAnimationFactory__clinit ()
    returning i64
    if ((deref TopToBottomImageAnimationFactory__sinit) != 0:i64)
        return 0:i64
    TopToBottomImageAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig TopToBottomImageAnimationFactory__initFields i64 -> i64
fn TopToBottomImageAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TopToBottomImageAnimationFactory__init_3 i64 i64 i64 i64 -> i64
fn TopToBottomImageAnimationFactory__init_3 (this p_image p_sequenceArray p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (deref l_sequenceArray) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TopToBottomImageAnimationFactory__initFields this)
    return 0:i64
# jsig TopToBottomImageAnimationFactory__new_3 i64 i64 i64 -> i64
fn TopToBottomImageAnimationFactory__new_3 (p_image p_sequenceArray p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (TopToBottomImageAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_TopToBottomImageAnimationFactory) (deref jsize_TopToBottomImageAnimationFactory))
    (TopToBottomImageAnimationFactory__init_3 (deref this) p_image p_sequenceArray p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TopToBottomImageAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn TopToBottomImageAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hUIIII (TopToBottomImageAnimationFactory__uget_animationFactoryImageScaleUtil this) (jm_getImage_0 this) (jgetf_width (TopToBottomImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (TopToBottomImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (TopToBottomImageAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (TopToBottomImageAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TopToBottomImageAnimation__new_3 (deref l_scaledImage) (jm_getSequenceArray_0 this) (jm_getOrCreateInstance_0 (TopToBottomImageAnimationFactory__uget_animationBehaviorFactory this)))

