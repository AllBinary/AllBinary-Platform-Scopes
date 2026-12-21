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
# jclass ImageCaptionIndexedAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield ImageCaptionIndexedAnimationFactory animationFactoryImageScaleUtil animationFactorySpriteScaleUtil captionImage spriteMovieImage frameWidth frameHeight captionDx captionDy dx dy time soundInterface scaleProperties animationBehaviorFactory
global ImageCaptionIndexedAnimationFactory__sinit = 0:i64
# jsig ImageCaptionIndexedAnimationFactory__clinit -> i64
fn ImageCaptionIndexedAnimationFactory__clinit ()
    returning i64
    if ((deref ImageCaptionIndexedAnimationFactory__sinit) != 0:i64)
        return 0:i64
    ImageCaptionIndexedAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageCaptionIndexedAnimationFactory__initFields i64 -> i64
fn ImageCaptionIndexedAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCaptionIndexedAnimationFactory__uset_animationFactoryImageScaleUtil this (AnimationFactoryImageScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCaptionIndexedAnimationFactory__uset_animationFactorySpriteScaleUtil this (AnimationFactorySpriteScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCaptionIndexedAnimationFactory__uset_scaleProperties this (ScaleProperties__sget_instance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCaptionIndexedAnimationFactory__init_11 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageCaptionIndexedAnimationFactory__init_11 (this p_captionImage p_spriteMovieImage p_soundInterface p_frameWidth p_frameHeight p_captionDx p_captionDy p_dx p_dy p_time p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_captionImage = (jI p_captionImage)
    let p_spriteMovieImage = (jI p_spriteMovieImage)
    let p_soundInterface = (jI p_soundInterface)
    let p_frameWidth = (jI p_frameWidth)
    let p_frameHeight = (jI p_frameHeight)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_time = (jI p_time)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_captionImage : i64 = p_captionImage
    local l_spriteMovieImage : i64 = p_spriteMovieImage
    local l_soundInterface : i64 = p_soundInterface
    local l_frameWidth : i64 = p_frameWidth
    local l_frameHeight : i64 = p_frameHeight
    local l_captionDx : i64 = p_captionDx
    local l_captionDy : i64 = p_captionDy
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_time : i64 = p_time
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCaptionIndexedAnimationFactory__initFields this)
    if (jt (jb ((deref l_animationBehaviorFactory) == (AnimationBehaviorFactory__s_getInstance_0))))
        (ForcedLogUtil__s_log_2__hSO (jr_str "Using default AnimationBehaviorFactory with IndexedAnimationFactory") this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (ImageCaptionIndexedAnimationFactory__uset_captionImage this (deref l_captionImage))
    (ImageCaptionIndexedAnimationFactory__uset_spriteMovieImage this (deref l_spriteMovieImage))
    (ImageCaptionIndexedAnimationFactory__uset_frameWidth this (deref l_frameWidth))
    (ImageCaptionIndexedAnimationFactory__uset_frameHeight this (deref l_frameHeight))
    (ImageCaptionIndexedAnimationFactory__uset_captionDx this (deref l_captionDx))
    (ImageCaptionIndexedAnimationFactory__uset_captionDy this (deref l_captionDy))
    (ImageCaptionIndexedAnimationFactory__uset_dx this (deref l_dx))
    (ImageCaptionIndexedAnimationFactory__uset_dy this (deref l_dy))
    (ImageCaptionIndexedAnimationFactory__uset_time this (deref l_time))
    (ImageCaptionIndexedAnimationFactory__uset_soundInterface this (deref l_soundInterface))
    (ImageCaptionIndexedAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    return 0:i64
# jsig ImageCaptionIndexedAnimationFactory__new_11 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageCaptionIndexedAnimationFactory__new_11 (p_captionImage p_spriteMovieImage p_soundInterface p_frameWidth p_frameHeight p_captionDx p_captionDy p_dx p_dy p_time p_animationBehaviorFactory)
    returning i64
    let p_captionImage = (jI p_captionImage)
    let p_spriteMovieImage = (jI p_spriteMovieImage)
    let p_soundInterface = (jI p_soundInterface)
    let p_frameWidth = (jI p_frameWidth)
    let p_frameHeight = (jI p_frameHeight)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_time = (jI p_time)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (ImageCaptionIndexedAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_ImageCaptionIndexedAnimationFactory) (deref jsize_ImageCaptionIndexedAnimationFactory))
    (ImageCaptionIndexedAnimationFactory__init_11 (deref this) p_captionImage p_spriteMovieImage p_soundInterface p_frameWidth p_frameHeight p_captionDx p_captionDy p_dx p_dy p_time p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCaptionIndexedAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn ImageCaptionIndexedAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_scaledImage : i64 = (jm_createImage_5__hOIIII (ImageCaptionIndexedAnimationFactory__uget_animationFactoryImageScaleUtil this) (ImageCaptionIndexedAnimationFactory__uget_captionImage this) (jm_getWidth_0 (ImageCaptionIndexedAnimationFactory__uget_captionImage this)) (jm_getHeight_0 (ImageCaptionIndexedAnimationFactory__uget_captionImage this)) (jgetf_scaleWidth (ImageCaptionIndexedAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (ImageCaptionIndexedAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_animationInterface : i64 = (ImageAnimation__new_2 (deref l_scaledImage) (jm_getOrCreateInstance_0 (ImageCaptionIndexedAnimationFactory__uget_animationBehaviorFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sprite : i64 = (jm_createImage_5__hOIIII (ImageCaptionIndexedAnimationFactory__uget_animationFactorySpriteScaleUtil this) (ImageCaptionIndexedAnimationFactory__uget_spriteMovieImage this) (ImageCaptionIndexedAnimationFactory__uget_frameWidth this) (ImageCaptionIndexedAnimationFactory__uget_frameHeight this) (jgetf_scaleWidth (ImageCaptionIndexedAnimationFactory__uget_scaleProperties this)) (jgetf_scaleHeight (ImageCaptionIndexedAnimationFactory__uget_scaleProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_movieIndexedAnimationInterface : i64 = (SpriteIndexedAnimation__new_4 (deref l_sprite) (ImageCaptionIndexedAnimationFactory__uget_spriteMovieImage this) (jgetf_ZERO_ARRAY (BasicColorUtil__s_getInstance_0)) (jm_getOrCreateInstance_0 (ImageCaptionIndexedAnimationFactory__uget_animationBehaviorFactory this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_player : i64 = (jm_getPlayerP_0 (ImageCaptionIndexedAnimationFactory__uget_soundInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_player) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Sound Was not Initialized")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (CaptionIndexedAnimation__new_9 (deref l_animationInterface) (deref l_movieIndexedAnimationInterface) (deref l_player) (ImageCaptionIndexedAnimationFactory__uget_captionDx this) (ImageCaptionIndexedAnimationFactory__uget_captionDy this) (ImageCaptionIndexedAnimationFactory__uget_dx this) (ImageCaptionIndexedAnimationFactory__uget_dy this) (ImageCaptionIndexedAnimationFactory__uget_time this) (jm_getOrCreateInstance_0 (ImageCaptionIndexedAnimationFactory__uget_animationBehaviorFactory this)))
# jsig ImageCaptionIndexedAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn ImageCaptionIndexedAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    (ImageCaptionIndexedAnimationFactory__uset_scaleProperties this (deref l_scaleProperties))
    return 0:i64

