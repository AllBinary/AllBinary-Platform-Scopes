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
# jclass OneRowSpriteIndexedAnimationFactory extends BaseImageAnimationFactory
# jfield OneRowSpriteIndexedAnimationFactory animationFactorySpriteScaleUtil
global OneRowSpriteIndexedAnimationFactory__sinit = 0:i64
# jsig OneRowSpriteIndexedAnimationFactory__clinit -> i64
fn OneRowSpriteIndexedAnimationFactory__clinit ()
    returning i64
    if ((deref OneRowSpriteIndexedAnimationFactory__sinit) != 0:i64)
        return 0:i64
    OneRowSpriteIndexedAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig OneRowSpriteIndexedAnimationFactory__initFields i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OneRowSpriteIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil this (AnimationFactorySpriteScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OneRowSpriteIndexedAnimationFactory__s_createFactoryDX_3__pOIO i64 i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__s_createFactoryDX_3__pOIO (p_image p_dx p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (OneRowSpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_oneRowSpriteIndexedAnimationFactory : i64 = (OneRowSpriteIndexedAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getHeight_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initW_1__hI (deref l_oneRowSpriteIndexedAnimationFactory) (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_oneRowSpriteIndexedAnimationFactory)
# jsig OneRowSpriteIndexedAnimationFactory__s_createFactoryDXY_4__pOIIO i64 i64 i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__s_createFactoryDXY_4__pOIIO (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (OneRowSpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_oneRowSpriteIndexedAnimationFactory : i64 = (OneRowSpriteIndexedAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getHeight_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_oneRowSpriteIndexedAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_oneRowSpriteIndexedAnimationFactory)
# jsig OneRowSpriteIndexedAnimationFactory__s_createFactoryWH_4__pOIIO i64 i64 i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__s_createFactoryWH_4__pOIIO (p_image p_width p_height p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (OneRowSpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (OneRowSpriteIndexedAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig OneRowSpriteIndexedAnimationFactory__s_createFactory_2__pOO i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__s_createFactory_2__pOO (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (OneRowSpriteIndexedAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (OneRowSpriteIndexedAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getHeight_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig OneRowSpriteIndexedAnimationFactory__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__init_7 (this p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (deref l_sequenceArray) (deref l_width) (deref l_height) (deref l_dx) (deref l_dy) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OneRowSpriteIndexedAnimationFactory__initFields this)
    return 0:i64
# jsig OneRowSpriteIndexedAnimationFactory__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__new_7 (p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (OneRowSpriteIndexedAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_OneRowSpriteIndexedAnimationFactory) (deref jsize_OneRowSpriteIndexedAnimationFactory))
    (OneRowSpriteIndexedAnimationFactory__init_7 (deref this) p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OneRowSpriteIndexedAnimationFactory__m_init_2__pII i64 i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jsetf_dx (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig OneRowSpriteIndexedAnimationFactory__m_initW_1__pI i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__m_initW_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (jm_init_2__hII this (deref l_dx) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_dx (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this) (ji ((jgetf_dx (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) + (ji (0:i64 - (jishr (jgetf_width (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) 2:i64))))))
    return 0:i64
# jsig OneRowSpriteIndexedAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn OneRowSpriteIndexedAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_sprite : i64 = (jm_createImage_5__hUIIII (OneRowSpriteIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil this) (jm_getImage_0 this) (jgetf_width (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (OneRowSpriteIndexedAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (OneRowSpriteIndexedAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        return (AdjustedSpriteIndexedAnimation__new_6 (deref l_sprite) (jm_getImage_0 this) (jgetf_ZERO_ARRAY (BasicColorUtil__s_getInstance_0)) (jgetf_dx (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (OneRowSpriteIndexedAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (OneRowSpriteIndexedAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (SpriteIndexedAnimation__new_4 (deref l_sprite) (jm_getImage_0 this) (jgetf_ZERO_ARRAY (BasicColorUtil__s_getInstance_0)) (jm_getOrCreateInstance_0 (OneRowSpriteIndexedAnimationFactory__uget_animationBehaviorFactory this)))

