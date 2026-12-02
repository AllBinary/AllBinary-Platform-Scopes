#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass AllBinaryPlatformImageRotationAnimationFactory extends AllBinaryAndroidImageRotationAnimationFactory
global AllBinaryPlatformImageRotationAnimationFactory__sinit = 0:i64
# jsig AllBinaryPlatformImageRotationAnimationFactory__clinit -> i64
fn AllBinaryPlatformImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinaryPlatformImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryPlatformImageRotationAnimationFactory__sinit = 1:i64
    (AllBinaryAndroidImageRotationAnimationFactory__clinit)
    return 0:i64
# jsig AllBinaryPlatformImageRotationAnimationFactory__initFields i64 -> i64
fn AllBinaryPlatformImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryPlatformImageRotationAnimationFactory__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryPlatformImageRotationAnimationFactory__init_6 (this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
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
    (AllBinaryAndroidImageRotationAnimationFactory__init_6 this (deref l_image) (deref l_width) (deref l_height) (deref l_angleIncrement) (deref l_animationBehaviorFactory) (deref l_resizeCanvasForRotation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryPlatformImageRotationAnimationFactory__initFields this)
    return 0:i64
# jsig AllBinaryPlatformImageRotationAnimationFactory__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryPlatformImageRotationAnimationFactory__new_6 (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    let p_resizeCanvasForRotation = (jI p_resizeCanvasForRotation)
    (AllBinaryPlatformImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryPlatformImageRotationAnimationFactory) (deref jsize_AllBinaryPlatformImageRotationAnimationFactory))
    (AllBinaryPlatformImageRotationAnimationFactory__init_6 (deref this) p_image p_width p_height p_angleIncrement p_animationBehaviorFactory p_resizeCanvasForRotation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

