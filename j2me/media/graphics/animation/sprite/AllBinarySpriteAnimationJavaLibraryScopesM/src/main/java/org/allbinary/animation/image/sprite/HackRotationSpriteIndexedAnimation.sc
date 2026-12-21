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
# jclass HackRotationSpriteIndexedAnimation extends RotationAnimation
# jfield HackRotationSpriteIndexedAnimation sprite image
global HackRotationSpriteIndexedAnimation__sinit = 0:i64
# jsig HackRotationSpriteIndexedAnimation__clinit -> i64
fn HackRotationSpriteIndexedAnimation__clinit ()
    returning i64
    if ((deref HackRotationSpriteIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    HackRotationSpriteIndexedAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__initFields i64 -> i64
fn HackRotationSpriteIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__init_4 (this p_sprite p_image p_angleInfo p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_sprite : i64 = p_sprite
    local l_image : i64 = p_image
    local l_angleInfo : i64 = p_angleInfo
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (deref l_angleInfo) (CircularIndexUtil__s_createInstance_1__hI (jidiv 360:i64 (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (deref l_angleInfo))))) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HackRotationSpriteIndexedAnimation__initFields this)
    (HackRotationSpriteIndexedAnimation__uset_sprite this (deref l_sprite))
    (HackRotationSpriteIndexedAnimation__uset_image this (deref l_image))
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__new_4 i64 i64 i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__new_4 (p_sprite p_image p_angleInfo p_animationBehavior)
    returning i64
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_animationBehavior = (jI p_animationBehavior)
    (HackRotationSpriteIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_HackRotationSpriteIndexedAnimation) (deref jsize_HackRotationSpriteIndexedAnimation))
    (HackRotationSpriteIndexedAnimation__init_4 (deref this) p_sprite p_image p_angleInfo p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HackRotationSpriteIndexedAnimation__m_getAnimationSize_0 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig HackRotationSpriteIndexedAnimation__m_paintFrame_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_paintFrame_4__pOIII__xGraphics_int_int_int (this p_g p_frame p_x p_y)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    let p_frame = (jI p_frame)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_g : i64 = p_g
    local l_frame : i64 = p_frame
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setFrame_1__hI this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int this (deref l_g) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_g p_x p_y)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_g : i64 = p_g
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setPosition_2__hII (HackRotationSpriteIndexedAnimation__uget_sprite this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics this (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_paint_1__pO__xGraphics (this p_g)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    local l_g : i64 = p_g
    (jm_paint_1__hO__xGraphics (HackRotationSpriteIndexedAnimation__uget_sprite this) (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_nextRotation_0 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_nextFrame_0 (HackRotationSpriteIndexedAnimation__uget_sprite this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_previousRotation_0 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_prevFrame_0 (HackRotationSpriteIndexedAnimation__uget_sprite this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_getSize_0 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRawFrameCount_0 (HackRotationSpriteIndexedAnimation__uget_sprite this))
# jsig HackRotationSpriteIndexedAnimation__m_setFrame_1__pI i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_setFrame_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (jm_setFrame_1__hI (HackRotationSpriteIndexedAnimation__uget_sprite this) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_getFrame_0 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (HackRotationSpriteIndexedAnimation__uget_sprite this))
# jsig HackRotationSpriteIndexedAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig HackRotationSpriteIndexedAnimation__m_getSequence_0 i64 -> i64
fn HackRotationSpriteIndexedAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)

