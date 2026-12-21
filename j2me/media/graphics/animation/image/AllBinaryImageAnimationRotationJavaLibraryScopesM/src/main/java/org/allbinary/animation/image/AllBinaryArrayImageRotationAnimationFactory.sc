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
# jclass AllBinaryArrayImageRotationAnimationFactory extends BaseImageAnimationFactory
# jfield AllBinaryArrayImageRotationAnimationFactory imageArray angleIncrement
global AllBinaryArrayImageRotationAnimationFactory__sinit = 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__clinit -> i64
fn AllBinaryArrayImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref AllBinaryArrayImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    AllBinaryArrayImageRotationAnimationFactory__sinit = 1:i64
    (BaseImageAnimationFactory__clinit)
    return 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__initFields i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryArrayImageRotationAnimationFactory__uset_imageArray this (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__s_createFactory_3__pOII i64 i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__s_createFactory_3__pOII (p_image p_dx p_dy)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    (AllBinaryArrayImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_arrayImageRotationAnimationFactory : i64 = (AllBinaryArrayImageRotationAnimationFactory__new_5 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (jidiv (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0))) (AnimationBehaviorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDXY_2__hII (deref l_arrayImageRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_arrayImageRotationAnimationFactory)
# jsig AllBinaryArrayImageRotationAnimationFactory__s_createFactoryA_4__pOIII i64 i64 i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__s_createFactoryA_4__pOIII (p_image p_dx p_dy p_angleIncrement)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_angleIncrement = (jI p_angleIncrement)
    (AllBinaryArrayImageRotationAnimationFactory__clinit)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_angleIncrement : i64 = p_angleIncrement
    local l_arrayImageRotationAnimationFactory : i64 = (AllBinaryArrayImageRotationAnimationFactory__new_5 (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (deref l_angleIncrement) (AnimationBehaviorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initDXY_2__hII (deref l_arrayImageRotationAnimationFactory) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_arrayImageRotationAnimationFactory)
# jsig AllBinaryArrayImageRotationAnimationFactory__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__init_5 (this p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_angleIncrement : i64 = p_angleIncrement
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (BaseImageAnimationFactory__init_7 this (deref l_image) (PrimitiveIntUtil__s_getArrayInstance_0) (deref l_width) (deref l_height) 0:i64 0:i64 (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryArrayImageRotationAnimationFactory__initFields this)
    (AllBinaryArrayImageRotationAnimationFactory__uset_angleIncrement this (deref l_angleIncrement))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__new_5 (p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    returning i64
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (AllBinaryArrayImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryArrayImageRotationAnimationFactory) (deref jsize_AllBinaryArrayImageRotationAnimationFactory))
    (AllBinaryArrayImageRotationAnimationFactory__init_5 (deref this) p_image p_width p_height p_angleIncrement p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryArrayImageRotationAnimationFactory__m_init_0 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setImageArray_1__hU this (jm_generate_3__hUII (ImageToRotationImageArrayUtil__s_getInstance_0) (jm_getImage_0 this) (jm_getAngleIncrement_0 this) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__m_initDXY_2__pII i64 i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__m_initDXY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jsetf_dx (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_dy (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    (jsetf_originalDx (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dx))
    (jsetf_originalDy (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this) (deref l_dy))
    return 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImageArray : i64 = (jr_newArray (jr_alen (AllBinaryArrayImageRotationAnimationFactory__uget_imageArray this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_scaledImageArray))
    local l_image : i64 = (jm_getImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74418 : bool = true
    loop ()
        if (not (deref jfirst_N74418))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74418 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_scaledImageArray) (deref l_index) (jm_createImage_5__hOIIII__xImage_int_int_int_int (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) (deref l_image) (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)) (jgetf_scaleWidth (AllBinaryArrayImageRotationAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (AllBinaryArrayImageRotationAnimationFactory__uget_scaleProperties this))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jgetf_dx (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))) or (jt (jb ((jgetf_dy (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) != 0:i64))))))
        (jm_processAdjust_1__hO (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryImageScaleUtil this) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (AdjustedImageArrayRotationAnimation__new_6 (deref l_scaledImageArray) (AngleInfo__s_getInstance_1__hI (jr_i16 (jm_getAngleIncrement_0 this))) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jgetf_dx (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jgetf_dy (AllBinaryArrayImageRotationAnimationFactory__uget_animationFactoryInitializationVisitor this)) (jm_getOrCreateInstance_0 (AllBinaryArrayImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
    else
        return (ImageArrayRotationAnimation__new_4 (deref l_scaledImageArray) (AngleInfo__s_getInstance_1__hI (jr_i16 (jm_getAngleIncrement_0 this))) (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getOrCreateInstance_0 (AllBinaryArrayImageRotationAnimationFactory__uget_animationBehaviorFactory this)))
# jsig AllBinaryArrayImageRotationAnimationFactory__m_setImageArray_1__pA__xImageA i64 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__m_setImageArray_1__pA__xImageA (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (AllBinaryArrayImageRotationAnimationFactory__uset_imageArray this (deref l_imageArray))
    return 0:i64
# jsig AllBinaryArrayImageRotationAnimationFactory__m_getAngleIncrement_0 i64 -> i64
fn AllBinaryArrayImageRotationAnimationFactory__m_getAngleIncrement_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryArrayImageRotationAnimationFactory__uget_angleIncrement this)

