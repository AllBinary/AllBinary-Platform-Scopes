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
# jclass BottomToTopImageAnimationFactory extends BaseImageAnimationFactory
global BottomToTopImageAnimationFactory__sinit = 0:i64
# jsig BottomToTopImageAnimationFactory__clinit -> i64
fn BottomToTopImageAnimationFactory__clinit ()
    returning i64
    if ((deref BottomToTopImageAnimationFactory__sinit) != 0:i64)
        return 0:i64
    BottomToTopImageAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig BottomToTopImageAnimationFactory__initFields i64 -> i64
fn BottomToTopImageAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BottomToTopImageAnimationFactory__init_2 i64 i64 i64 -> i64
fn BottomToTopImageAnimationFactory__init_2 (this p_image p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BottomToTopImageAnimationFactory__initFields this)
    return 0:i64
# jsig BottomToTopImageAnimationFactory__new_2 i64 i64 -> i64
fn BottomToTopImageAnimationFactory__new_2 (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (BottomToTopImageAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_BottomToTopImageAnimationFactory) (deref jsize_BottomToTopImageAnimationFactory))
    (BottomToTopImageAnimationFactory__init_2 (deref this) p_image p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BottomToTopImageAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn BottomToTopImageAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hUIIII (BottomToTopImageAnimationFactory__uget_animationFactoryImageScaleUtil this) (jm_getImage_0 this) (jgetf_width (BottomToTopImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (BottomToTopImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (BottomToTopImageAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (BottomToTopImageAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BottomToTopImageAnimation__new_2 (deref l_scaledImage) (jm_getOrCreateInstance_0 (BottomToTopImageAnimationFactory__uget_animationBehaviorFactory this)))

