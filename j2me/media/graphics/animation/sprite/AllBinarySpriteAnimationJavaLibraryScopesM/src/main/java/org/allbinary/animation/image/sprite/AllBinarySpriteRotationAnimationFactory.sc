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
# jclass AllBinarySpriteRotationAnimationFactory extends BaseImageAnimationFactory implements ProceduralAnimationInterfaceFactoryInterface
# jfield AllBinarySpriteRotationAnimationFactory animationFactorySpriteScaleUtil
global AllBinarySpriteRotationAnimationFactory__sinit = 0:i64
# jsig AllBinarySpriteRotationAnimationFactory__clinit -> i64
fn AllBinarySpriteRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinarySpriteRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinarySpriteRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig AllBinarySpriteRotationAnimationFactory__initFields i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinarySpriteRotationAnimationFactory__uset_animationFactorySpriteScaleUtil this (AnimationFactorySpriteScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimationFactory__s_createWHDY_4__pOIIO i64 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__s_createWHDY_4__pOIIO (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_spriteRotationAnimationFactory : i64 = (AllBinarySpriteRotationAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jishr (jm_getHeight_0 (deref l_image)) 2:i64) (jishr (jm_getHeight_0 (deref l_image)) 2:i64) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initWH_2__hII (deref l_spriteRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_spriteRotationAnimationFactory)
# jsig AllBinarySpriteRotationAnimationFactory__s_createWH_2__pOO i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__s_createWH_2__pOO (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (AllBinarySpriteRotationAnimationFactory__s_createWHDY_4__hOIIO__xImage_int_int_AnimationBehaviorFactory (deref l_image) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig AllBinarySpriteRotationAnimationFactory__s_createDXY_4__pOIIO i64 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__s_createDXY_4__pOIIO (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_spriteRotationAnimationFactory : i64 = (AllBinarySpriteRotationAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getHeight_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_spriteRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_spriteRotationAnimationFactory)
# jsig AllBinarySpriteRotationAnimationFactory__s_createDXYQ_4__pOIIO i64 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__s_createDXYQ_4__pOIIO (p_image p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    local l_spriteRotationAnimationFactory : i64 = (AllBinarySpriteRotationAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jishr (jm_getHeight_0 (deref l_image)) 2:i64) (jishr (jm_getHeight_0 (deref l_image)) 2:i64) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_2__hII (deref l_spriteRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_spriteRotationAnimationFactory)
# jsig AllBinarySpriteRotationAnimationFactory__s_createQ_2__pOO i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__s_createQ_2__pOO (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (AllBinarySpriteRotationAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jishr (jm_getHeight_0 (deref l_image)) 2:i64) (jishr (jm_getHeight_0 (deref l_image)) 2:i64) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig AllBinarySpriteRotationAnimationFactory__s_createWHF_2__pOO i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__s_createWHF_2__pOO (p_image p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    return (AllBinarySpriteRotationAnimationFactory__new_7 (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (jm_getHeight_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) 0:i64 0:i64 (deref l_animationBehaviorFactory))
# jsig AllBinarySpriteRotationAnimationFactory__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__init_7 (this p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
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
    (AllBinarySpriteRotationAnimationFactory__initFields this)
    if (jt (jb ((deref l_animationBehaviorFactory) == (AnimationBehaviorFactory__s_getInstance_0))))
        (ForcedLogUtil__s_log_2__hSO (jr_str "Using default AnimationBehaviorFactory with IndexedAnimationFactory") this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinarySpriteRotationAnimationFactory__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__new_7 (p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinarySpriteRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinarySpriteRotationAnimationFactory) (deref jsize_AllBinarySpriteRotationAnimationFactory))
    (AllBinarySpriteRotationAnimationFactory__init_7 (deref this) p_image p_sequenceArray p_width p_height p_dx p_dy p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinarySpriteRotationAnimationFactory__m_init_2__pII i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jsetf_dx (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig AllBinarySpriteRotationAnimationFactory__m_initWH_2__pII i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__m_initWH_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_dx (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (ji ((jgetf_dx (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) + (jidiv (ji (0:i64 - (jgetf_width (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)))) 5:i64))))
    (jsetf_dy (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (ji ((jgetf_dy (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) + (jidiv (ji (0:i64 - (jgetf_height (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)))) 5:i64))))
    return 0:i64
# jsig AllBinarySpriteRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_sprite : i64 = (jm_createImage_5__hUIIII (AllBinarySpriteRotationAnimationFactory__uget_animationFactorySpriteScaleUtil this) (jm_getImage_0 this) (jgetf_width (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_height (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_scaleWidth (AllBinarySpriteRotationAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (AllBinarySpriteRotationAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        return (AllBinaryAdjustedSpriteRotationAnimation__new_5 (deref l_sprite) (jm_getImage_0 this) (jgetf_dx (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (AllBinarySpriteRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (AllBinarySpriteRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (AllBinarySpriteRotationAnimation__new_3 (deref l_sprite) (jm_getImage_0 this) (jm_getOrCreateInstance_0 (AllBinarySpriteRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig AllBinarySpriteRotationAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn AllBinarySpriteRotationAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (jm_getInstance_1__hI this 0:i64)

