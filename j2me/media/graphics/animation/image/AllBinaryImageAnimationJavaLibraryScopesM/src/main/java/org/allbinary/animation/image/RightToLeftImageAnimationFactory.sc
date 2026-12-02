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
# jclass RightToLeftImageAnimationFactory extends BaseImageAnimationFactory
global RightToLeftImageAnimationFactory__sinit = 0:i64
# jsig RightToLeftImageAnimationFactory__clinit -> i64
fn RightToLeftImageAnimationFactory__clinit ()
    returning i64
    if ((deref RightToLeftImageAnimationFactory__sinit) != 0:i64)
        return 0:i64
    RightToLeftImageAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig RightToLeftImageAnimationFactory__initFields i64 -> i64
fn RightToLeftImageAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RightToLeftImageAnimationFactory__init_4 i64 i64 i64 i64 i64 -> i64
fn RightToLeftImageAnimationFactory__init_4 (this p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (deref l_dx) (deref l_dy) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RightToLeftImageAnimationFactory__initFields this)
    return 0:i64
# jsig RightToLeftImageAnimationFactory__new_4 i64 i64 i64 i64 -> i64
fn RightToLeftImageAnimationFactory__new_4 (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (RightToLeftImageAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_RightToLeftImageAnimationFactory) (deref jsize_RightToLeftImageAnimationFactory))
    (RightToLeftImageAnimationFactory__init_4 (deref this) p_image p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RightToLeftImageAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn RightToLeftImageAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hUIIII (RightToLeftImageAnimationFactory__uget_animationFactoryImageScaleUtil this) (jm_getImage_0 this) (jgetf_width (RightToLeftImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (RightToLeftImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (RightToLeftImageAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (RightToLeftImageAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (RightToLeftImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (RightToLeftImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (RightToLeftImageAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AdjustedRightToLeftImageAnimation__new_4 (deref l_scaledImage) (jgetf_dx (RightToLeftImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (RightToLeftImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (RightToLeftImageAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (RightToLeftImageAnimation__new_2 (deref l_scaledImage) (jm_getOrCreateInstance_0 (RightToLeftImageAnimationFactory__uget_animationBehaviorFactory this)))

