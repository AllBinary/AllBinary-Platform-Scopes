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
# jclass ImageAnimation extends IndexedAnimation
# jfield ImageAnimation image anchor
global ImageAnimation__sinit = 0:i64
# jsig ImageAnimation__clinit -> i64
fn ImageAnimation__clinit ()
    returning i64
    if ((deref ImageAnimation__sinit) != 0:i64)
        return 0:i64
    ImageAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig ImageAnimation__initFields i64 -> i64
fn ImageAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (ImageAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnimation__init_2 i64 i64 i64 -> i64
fn ImageAnimation__init_2 (this p_image p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageAnimation__initFields this)
    (ImageAnimation__uset_image this (deref l_image))
    return 0:i64
# jsig ImageAnimation__new_2 i64 i64 -> i64
fn ImageAnimation__new_2 (p_image p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageAnimation) (deref jsize_ImageAnimation))
    (ImageAnimation__init_2 (deref this) p_image p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageAnimation__m_getAnimationSize_0 i64 -> i64
fn ImageAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig ImageAnimation__m_nextFrame_0 i64 -> i64
fn ImageAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnimation__m_previousFrame_0 i64 -> i64
fn ImageAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnimation__m_setFrame_1__pI i64 i64 -> i64
fn ImageAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return 0:i64
# jsig ImageAnimation__m_getFrame_0 i64 -> i64
fn ImageAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageAnimation__m_getSize_0 i64 -> i64
fn ImageAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig ImageAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn ImageAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig ImageAnimation__m_getSequence_0 i64 -> i64
fn ImageAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig ImageAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ImageAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawImage_4__hOIII (deref l_graphics) (ImageAnimation__uget_image this) (deref l_x) (deref l_y) (ImageAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnimation__m_getImage_0 i64 -> i64
fn ImageAnimation__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (ImageAnimation__uget_image this)
# jsig ImageAnimation__m_close_0 i64 -> i64
fn ImageAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (ImageAnimation__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageAnimation__m_finalize_0 i64 -> i64
fn ImageAnimation__m_finalize_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (ImageAnimation__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

