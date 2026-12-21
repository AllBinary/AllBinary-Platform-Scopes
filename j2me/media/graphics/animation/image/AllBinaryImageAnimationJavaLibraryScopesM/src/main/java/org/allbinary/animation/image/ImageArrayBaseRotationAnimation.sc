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
# jclass ImageArrayBaseRotationAnimation extends RotationAnimation
# jfield ImageArrayBaseRotationAnimation imageModifierUtil originalImageArray imageArray currentImage totalFrames anchor
global ImageArrayBaseRotationAnimation__sinit = 0:i64
# jsig ImageArrayBaseRotationAnimation__clinit -> i64
fn ImageArrayBaseRotationAnimation__clinit ()
    returning i64
    if ((deref ImageArrayBaseRotationAnimation__sinit) != 0:i64)
        return 0:i64
    ImageArrayBaseRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__initFields i64 -> i64
fn ImageArrayBaseRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (ImageArrayBaseRotationAnimation__uset_imageModifierUtil this (ImageModifierUtil__s_getInstanceOrCreate_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__uset_imageArray this (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__init_3 i64 i64 i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__init_3 (this p_originalImageArray p_angleInfo p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_originalImageArray = (jI p_originalImageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_originalImageArray : i64 = p_originalImageArray
    local l_angleInfo : i64 = p_angleInfo
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (deref l_angleInfo) (CircularIndexUtil__s_createInstance_1__hI (jidiv 360:i64 (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (deref l_angleInfo))))) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__initFields this)
    (ImageArrayBaseRotationAnimation__uset_originalImageArray this (deref l_originalImageArray))
    (jm_setImageArray_1__hU this (jm_getImageArray_1__hA__xImageA (ImageArrayBaseRotationAnimation__uget_imageModifierUtil this) (deref l_originalImageArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__uset_currentImage this (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (jm_getIndex_0 (ImageArrayBaseRotationAnimation__uget_circularIndexUtil this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__new_3 i64 i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__new_3 (p_originalImageArray p_angleInfo p_animationBehavior)
    returning i64
    let p_originalImageArray = (jI p_originalImageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageArrayBaseRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayBaseRotationAnimation) (deref jsize_ImageArrayBaseRotationAnimation))
    (ImageArrayBaseRotationAnimation__init_3 (deref this) p_originalImageArray p_angleInfo p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayBaseRotationAnimation__m_getAnimationSize_0 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig ImageArrayBaseRotationAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    if (jt (jb ((ImageArrayBaseRotationAnimation__uget_alphaP this) != (deref l_alpha))))
        (RotationAnimation__m_setAlpha_1__hI this (deref l_alpha))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_reset_0 (ImageArrayBaseRotationAnimation__uget_imageModifierUtil this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (jm_getIndex_0 (ImageArrayBaseRotationAnimation__uget_circularIndexUtil this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setAlpha_4__hOOIU (ImageArrayBaseRotationAnimation__uget_imageModifierUtil this) (jr_aget (ImageArrayBaseRotationAnimation__uget_originalImageArray this) (deref l_index)) (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)) (deref l_index) (ImageArrayBaseRotationAnimation__uget_alphaP this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_nextRotation_0 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (RotationAnimation__m_nextRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_getIndex_0 (ImageArrayBaseRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_4__hOOIU (ImageArrayBaseRotationAnimation__uget_imageModifierUtil this) (jr_aget (ImageArrayBaseRotationAnimation__uget_originalImageArray this) (deref l_index)) (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)) (deref l_index) (ImageArrayBaseRotationAnimation__uget_alphaP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__uset_currentImage this (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_previousRotation_0 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (RotationAnimation__m_previousRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_getIndex_0 (ImageArrayBaseRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_4__hOOIU (ImageArrayBaseRotationAnimation__uget_imageModifierUtil this) (jr_aget (ImageArrayBaseRotationAnimation__uget_originalImageArray this) (deref l_index)) (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)) (deref l_index) (ImageArrayBaseRotationAnimation__uget_alphaP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__uset_currentImage this (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_setFrame_1__pI (this p_index2)
    returning i64
    let this = (jI this)
    let p_index2 = (jI p_index2)
    local l_index2 : i64 = p_index2
    (RotationAnimation__m_setFrame_1__hI this (deref l_index2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_getIndex_0 (ImageArrayBaseRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_4__hOOIU (ImageArrayBaseRotationAnimation__uget_imageModifierUtil this) (jr_aget (ImageArrayBaseRotationAnimation__uget_originalImageArray this) (deref l_index)) (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)) (deref l_index) (ImageArrayBaseRotationAnimation__uget_alphaP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayBaseRotationAnimation__uset_currentImage this (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_getSequence_0 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig ImageArrayBaseRotationAnimation__m_setImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_setImageArray_1__pA__xImageA (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (ImageArrayBaseRotationAnimation__uset_imageArray this (deref l_imageArray))
    (ImageArrayBaseRotationAnimation__uset_totalFrames this (jr_alen (deref l_imageArray)))
    (ImageArrayBaseRotationAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (ImageArrayBaseRotationAnimation__uget_totalFrames this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawImage_4__hOIII (deref l_graphics) (ImageArrayBaseRotationAnimation__uget_currentImage this) (deref l_x) (deref l_y) (ImageArrayBaseRotationAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_close_0 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    local l_disposalUtil : i64 = (DisposalUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (ImageArrayBaseRotationAnimation__uget_imageArray this))
    local l_index : i64 = 0:i64
    local jfirst_N75182 : bool = true
    loop ()
        if (not (deref jfirst_N75182))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75182 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (ImageArrayBaseRotationAnimation__uget_originalImageArray this))
    local l_index : i64 = 0:i64
    local jfirst_N75351 : bool = true
    loop ()
        if (not (deref jfirst_N75351))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75351 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (ImageArrayBaseRotationAnimation__uget_originalImageArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_disposeImage_1__hO (deref l_disposalUtil) (ImageArrayBaseRotationAnimation__uget_currentImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayBaseRotationAnimation__m_finalize_0 i64 -> i64
fn ImageArrayBaseRotationAnimation__m_finalize_0 (this)
    returning i64
    let this = (jI this)
    local l_disposalUtil : i64 = (DisposalUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (ImageArrayBaseRotationAnimation__uget_imageArray this))
    local l_index : i64 = 0:i64
    local jfirst_N75640 : bool = true
    loop ()
        if (not (deref jfirst_N75640))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75640 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (ImageArrayBaseRotationAnimation__uget_imageArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (ImageArrayBaseRotationAnimation__uget_originalImageArray this))
    local l_index : i64 = 0:i64
    local jfirst_N75809 : bool = true
    loop ()
        if (not (deref jfirst_N75809))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75809 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (ImageArrayBaseRotationAnimation__uget_originalImageArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_disposeImage_1__hO (deref l_disposalUtil) (ImageArrayBaseRotationAnimation__uget_currentImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

