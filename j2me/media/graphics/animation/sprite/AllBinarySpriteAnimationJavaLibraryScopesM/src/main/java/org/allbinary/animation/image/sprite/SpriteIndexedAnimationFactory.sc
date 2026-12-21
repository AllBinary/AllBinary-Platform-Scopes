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
# jclass SpriteIndexedAnimationFactory extends BaseImageAnimationFactory implements ProceduralAnimationInterfaceFactoryInterface
# jfield SpriteIndexedAnimationFactory animationFactorySpriteScaleUtil basicColorArray
global SpriteIndexedAnimationFactory__sinit = 0:i64
# jsig SpriteIndexedAnimationFactory__clinit -> i64
fn SpriteIndexedAnimationFactory__clinit ()
    returning i64
    if ((deref SpriteIndexedAnimationFactory__sinit) != 0:i64)
        return 0:i64
    SpriteIndexedAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig SpriteIndexedAnimationFactory__initFields i64 -> i64
fn SpriteIndexedAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SpriteIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil this (AnimationFactorySpriteScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteIndexedAnimationFactory__uset_basicColorArray this (jgetf_ZERO_ARRAY (BasicColorUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteIndexedAnimationFactory__s_createCWHDXY_7__pOAIIIIO i64 i64 i64 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimationFactory__s_createCWHDXY_7__pOAIIIIO (p_image p_basicColorArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (SpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_basicColorArray : i64 = p_basicColorArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (SpriteIndexedAnimationFactory__new_8 (deref l_image) (deref l_basicColorArray) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) (deref l_dx) (deref l_dy) (deref l_animationBehaviorFactory))
# jsig SpriteIndexedAnimationFactory__s_createCWH_5__pOAIIO i64 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimationFactory__s_createCWH_5__pOAIIO (p_image p_basicColorArray p_width p_height p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (SpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_basicColorArray : i64 = p_basicColorArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_spriteIndexedAnimationFactory : i64 = (SpriteIndexedAnimationFactory__new_8 (deref l_image) (deref l_basicColorArray) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initHWH_0 (deref l_spriteIndexedAnimationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_spriteIndexedAnimationFactory)
# jsig SpriteIndexedAnimationFactory__s_createWH_4__pOIIO i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimationFactory__s_createWH_4__pOIIO (p_image p_width p_height p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (SpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (SpriteIndexedAnimationFactory__new_8 (deref l_image) (jgetf_ZERO_ARRAY (BasicColorUtil__s_getInstance_0)) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig SpriteIndexedAnimationFactory__init_8 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimationFactory__init_8 (this p_image p_basicColorArray p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_basicColorArray : i64 = p_basicColorArray
    local l_sequenceArray : i64 = p_sequenceArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (deref l_sequenceArray) (deref l_width) (deref l_height) (deref l_dx) (deref l_dy) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteIndexedAnimationFactory__initFields this)
    (SpriteIndexedAnimationFactory__uset_basicColorArray this (deref l_basicColorArray))
    return 0:i64
# jsig SpriteIndexedAnimationFactory__new_8 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SpriteIndexedAnimationFactory__new_8 (p_image p_basicColorArray p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (SpriteIndexedAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_SpriteIndexedAnimationFactory) (deref jsize_SpriteIndexedAnimationFactory))
    (SpriteIndexedAnimationFactory__init_8 (deref this) p_image p_basicColorArray p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteIndexedAnimationFactory__m_initHWH_0 i64 -> i64
fn SpriteIndexedAnimationFactory__m_initHWH_0 (this)
    returning i64
    let this = (jI this)
    (jsetf_dx (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this) (ji (0:i64 - (jishr (jgetf_width (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) 2:i64))))
    (jsetf_dy (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this) (ji (0:i64 - (jishr (jgetf_height (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) 2:i64))))
    if (jt (AndroidUtil__s_isAndroid_0))
        (jsetf_dx (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this) (ji ((jgetf_dx (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) + 3:i64)))
        _;
    return 0:i64
# jsig SpriteIndexedAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn SpriteIndexedAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_sprite : i64 = (jm_createImage_5__hUIIII (SpriteIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil this) (jm_getImage_0 this) (jgetf_width (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (SpriteIndexedAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (SpriteIndexedAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        return (AdjustedSpriteIndexedAnimation__new_6 (deref l_sprite) (jm_getImage_0 this) (SpriteIndexedAnimationFactory__uget_basicColorArray this) (jgetf_dx (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (SpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (SpriteIndexedAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (SpriteIndexedAnimation__new_4 (deref l_sprite) (jm_getImage_0 this) (SpriteIndexedAnimationFactory__uget_basicColorArray this) (jm_getOrCreateInstance_0 (SpriteIndexedAnimationFactory__uget_animationBehaviorFactory this)))
# jsig SpriteIndexedAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn SpriteIndexedAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (jm_getInstance_1__hI this 0:i64)

