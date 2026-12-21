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
# jclass TweenedImageAnimation extends IndexedAnimation
# jfield TweenedImageAnimation image dx dy totalFrames circularIndexUtil anchor
global TweenedImageAnimation__sinit = 0:i64
# jsig TweenedImageAnimation__clinit -> i64
fn TweenedImageAnimation__clinit ()
    returning i64
    if ((deref TweenedImageAnimation__sinit) != 0:i64)
        return 0:i64
    TweenedImageAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig TweenedImageAnimation__initFields i64 -> i64
fn TweenedImageAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (TweenedImageAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn TweenedImageAnimation__init_5 (this p_image p_dx p_dy p_totalFrames p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_totalFrames = (jI p_totalFrames)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_totalFrames : i64 = p_totalFrames
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TweenedImageAnimation__initFields this)
    (TweenedImageAnimation__uset_image this (deref l_image))
    (TweenedImageAnimation__uset_dx this (deref l_dx))
    (TweenedImageAnimation__uset_dy this (deref l_dy))
    (TweenedImageAnimation__uset_totalFrames this (deref l_totalFrames))
    (TweenedImageAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (TweenedImageAnimation__uget_totalFrames this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn TweenedImageAnimation__new_5 (p_image p_dx p_dy p_totalFrames p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_totalFrames = (jI p_totalFrames)
    let p_animationBehavior = (jI p_animationBehavior)
    (TweenedImageAnimation__clinit)
    local this : i64 = (jnew (deref jcid_TweenedImageAnimation) (deref jsize_TweenedImageAnimation))
    (TweenedImageAnimation__init_5 (deref this) p_image p_dx p_dy p_totalFrames p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TweenedImageAnimation__m_getAnimationSize_0 i64 -> i64
fn TweenedImageAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig TweenedImageAnimation__m_nextFrame_0 i64 -> i64
fn TweenedImageAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (TweenedImageAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__m_previousFrame_0 i64 -> i64
fn TweenedImageAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previous_0 (TweenedImageAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__m_setFrame_1__pI i64 i64 -> i64
fn TweenedImageAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setIndex_1__hI (TweenedImageAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__m_getFrame_0 i64 -> i64
fn TweenedImageAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getIndex_0 (TweenedImageAnimation__uget_circularIndexUtil this))
# jsig TweenedImageAnimation__m_getSize_0 i64 -> i64
fn TweenedImageAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (TweenedImageAnimation__uget_totalFrames this)
# jsig TweenedImageAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn TweenedImageAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig TweenedImageAnimation__m_getSequence_0 i64 -> i64
fn TweenedImageAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig TweenedImageAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TweenedImageAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_frame : i64 = (jm_getFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_currentX : i64 = (ji ((TweenedImageAnimation__uget_dx this) * (deref l_frame)))
    local l_currentY : i64 = (ji ((TweenedImageAnimation__uget_dy this) * (deref l_frame)))
    (jm_drawImage_4__hOIII (deref l_graphics) (TweenedImageAnimation__uget_image this) (ji ((deref l_x) + (deref l_currentX))) (ji ((deref l_y) + (deref l_currentY))) (TweenedImageAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__m_close_0 i64 -> i64
fn TweenedImageAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (TweenedImageAnimation__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TweenedImageAnimation__m_finalize_0 i64 -> i64
fn TweenedImageAnimation__m_finalize_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (TweenedImageAnimation__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

