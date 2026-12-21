#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass ImageAnimationFactory extends BaseImageAnimationFactory
global ImageAnimationFactory__sinit = 0:i64
# jsig ImageAnimationFactory__clinit -> i64
fn ImageAnimationFactory__clinit ()
    returning i64
    if ((deref ImageAnimationFactory__sinit) != 0:i64)
        return 0:i64
    ImageAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig ImageAnimationFactory__initFields i64 -> i64
fn ImageAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnimationFactory__s_createFactory_1__pO i64 -> i64
fn ImageAnimationFactory__s_createFactory_1__pO (p_image)
    returning i64
    let p_image = (jI p_image)
    (ImageAnimationFactory__clinit)
    local l_image : i64 = p_image
    return (ImageAnimationFactory__new_6 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (AnimationBehaviorFactory__s_getInstance_0))
# jsig ImageAnimationFactory__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageAnimationFactory__init_6 (this p_image p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) (deref l_dx) (deref l_dy) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnimationFactory__initFields this)
    return 0:i64
# jsig ImageAnimationFactory__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn ImageAnimationFactory__new_6 (p_image p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (ImageAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageAnimationFactory) (deref jsize_ImageAnimationFactory))
    (ImageAnimationFactory__init_6 (deref this) p_image p_width p_height p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn ImageAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hUIIII (ImageAnimationFactory__uget_animationFactoryImageScaleUtil this) (jm_getImage_0 this) (jgetf_width (ImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (ImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (ImageAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (ImageAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLUtil : i64 = (OpenGLUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_scaledImage = (jm_addImage_1__hO__xImage (deref l_openGLUtil) (deref l_scaledImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (ImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (ImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (ImageAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AdjustedImageAnimation__new_4 (deref l_scaledImage) (jgetf_dx (ImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (ImageAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (ImageAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (ImageAnimation__new_2 (deref l_scaledImage) (jm_getOrCreateInstance_0 (ImageAnimationFactory__uget_animationBehaviorFactory this)))

