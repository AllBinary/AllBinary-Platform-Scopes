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
# jpackage org.allbinary.animation.image.sprite
# jclass ColorCompositeSpriteIndexedAnimationFactory extends BaseImageAnimationFactory implements ProceduralAnimationInterfaceFactoryInterface
# jfield ColorCompositeSpriteIndexedAnimationFactory animationFactorySpriteScaleUtil basicColorArray
global ColorCompositeSpriteIndexedAnimationFactory__sinit = 0:i64
# jsig ColorCompositeSpriteIndexedAnimationFactory__clinit -> i64
fn ColorCompositeSpriteIndexedAnimationFactory__clinit ()
    returning i64
    if ((deref ColorCompositeSpriteIndexedAnimationFactory__sinit) != 0:i64)
        return 0:i64
    ColorCompositeSpriteIndexedAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig ColorCompositeSpriteIndexedAnimationFactory__initFields i64 -> i64
fn ColorCompositeSpriteIndexedAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ColorCompositeSpriteIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil this (AnimationFactorySpriteScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorCompositeSpriteIndexedAnimationFactory__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn ColorCompositeSpriteIndexedAnimationFactory__init_5 (this p_image p_basicColorArray p_width p_height p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_basicColorArray : i64 = p_basicColorArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorCompositeSpriteIndexedAnimationFactory__initFields this)
    (ColorCompositeSpriteIndexedAnimationFactory__uset_basicColorArray this (deref l_basicColorArray))
    return 0:i64
# jsig ColorCompositeSpriteIndexedAnimationFactory__new_5 i64 i64 i64 i64 i64 -> i64
fn ColorCompositeSpriteIndexedAnimationFactory__new_5 (p_image p_basicColorArray p_width p_height p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (ColorCompositeSpriteIndexedAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_ColorCompositeSpriteIndexedAnimationFactory) (deref jsize_ColorCompositeSpriteIndexedAnimationFactory))
    (ColorCompositeSpriteIndexedAnimationFactory__init_5 (deref this) p_image p_basicColorArray p_width p_height p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorCompositeSpriteIndexedAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn ColorCompositeSpriteIndexedAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_sprite : i64 = (jm_createImage_5__hUIIII (ColorCompositeSpriteIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil this) (jm_getImage_0 this) (jgetf_width (ColorCompositeSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (ColorCompositeSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (ColorCompositeSpriteIndexedAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (ColorCompositeSpriteIndexedAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpriteIndexedAnimation__new_4 (deref l_sprite) (jm_getImage_0 this) (ColorCompositeSpriteIndexedAnimationFactory__uget_basicColorArray this) (jm_getOrCreateInstance_0 (ColorCompositeSpriteIndexedAnimationFactory__uget_animationBehaviorFactory this)))
# jsig ColorCompositeSpriteIndexedAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn ColorCompositeSpriteIndexedAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (jm_getInstance_1__hI this 0:i64)

