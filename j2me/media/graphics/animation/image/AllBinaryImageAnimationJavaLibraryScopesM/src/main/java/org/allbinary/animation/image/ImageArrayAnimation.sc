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
# jclass ImageArrayAnimation extends IndexedAnimation
# jfield ImageArrayAnimation imageArray totalFrames circularIndexUtil anchor
global ImageArrayAnimation__sinit = 0:i64
# jsig ImageArrayAnimation__clinit -> i64
fn ImageArrayAnimation__clinit ()
    returning i64
    if ((deref ImageArrayAnimation__sinit) != 0:i64)
        return 0:i64
    ImageArrayAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig ImageArrayAnimation__initFields i64 -> i64
fn ImageArrayAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (ImageArrayAnimation__uset_imageArray this (NullImage__sget_NULL_IMAGE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayAnimation__uset_circularIndexUtil this (CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimation__init_2 i64 i64 i64 -> i64
fn ImageArrayAnimation__init_2 (this p_imageArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_imageArray : i64 = p_imageArray
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayAnimation__initFields this)
    (jm_setImageArray_1__hA__xImageA this (deref l_imageArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimation__new_2 i64 i64 -> i64
fn ImageArrayAnimation__new_2 (p_imageArray p_animationBehavior)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageArrayAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayAnimation) (deref jsize_ImageArrayAnimation))
    (ImageArrayAnimation__init_2 (deref this) p_imageArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayAnimation__m_getAnimationSize_0 i64 -> i64
fn ImageArrayAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig ImageArrayAnimation__m_nextFrame_0 i64 -> i64
fn ImageArrayAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (ImageArrayAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimation__m_previousFrame_0 i64 -> i64
fn ImageArrayAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previous_0 (ImageArrayAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimation__m_setFrame_1__pI i64 i64 -> i64
fn ImageArrayAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setIndex_1__hI (ImageArrayAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimation__m_getFrame_0 i64 -> i64
fn ImageArrayAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getIndex_0 (ImageArrayAnimation__uget_circularIndexUtil this))
# jsig ImageArrayAnimation__m_getSize_0 i64 -> i64
fn ImageArrayAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArrayAnimation__uget_totalFrames this)
# jsig ImageArrayAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn ImageArrayAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig ImageArrayAnimation__m_getSequence_0 i64 -> i64
fn ImageArrayAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig ImageArrayAnimation__m_getImage_1__pI i64 i64 -> i64
fn ImageArrayAnimation__m_getImage_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (ImageArrayAnimation__uget_imageArray this) (deref l_index))
# jsig ImageArrayAnimation__m_getImageArray_0 i64 -> i64
fn ImageArrayAnimation__m_getImageArray_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArrayAnimation__uget_imageArray this)
# jsig ImageArrayAnimation__m_setImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageArrayAnimation__m_setImageArray_1__pA__xImageA (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (ImageArrayAnimation__uset_imageArray this (deref l_imageArray))
    (ImageArrayAnimation__uset_totalFrames this (jr_alen (deref l_imageArray)))
    (ImageArrayAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (ImageArrayAnimation__uget_totalFrames this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ImageArrayAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawImage_4__hOIII (deref l_graphics) (jr_aget (ImageArrayAnimation__uget_imageArray this) (jm_getIndex_0 (ImageArrayAnimation__uget_circularIndexUtil this))) (deref l_x) (deref l_y) (ImageArrayAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

