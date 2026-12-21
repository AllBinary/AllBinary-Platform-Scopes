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
# jclass ImageBaseRotationAnimation extends RotationAnimation
# jfield ImageBaseRotationAnimation image anchor
global ImageBaseRotationAnimation__sinit = 0:i64
# jsig ImageBaseRotationAnimation__clinit -> i64
fn ImageBaseRotationAnimation__clinit ()
    returning i64
    if ((deref ImageBaseRotationAnimation__sinit) != 0:i64)
        return 0:i64
    ImageBaseRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig ImageBaseRotationAnimation__initFields i64 -> i64
fn ImageBaseRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageBaseRotationAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn ImageBaseRotationAnimation__init_4 (this p_image p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (deref l_angleInfo) (CircularIndexUtil__s_createInstance_1__hI (jidiv (deref l_totalAngle) (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (deref l_angleInfo))))) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageBaseRotationAnimation__initFields this)
    (ImageBaseRotationAnimation__uset_image this (deref l_image))
    return 0:i64
# jsig ImageBaseRotationAnimation__new_4 i64 i64 i64 i64 -> i64
fn ImageBaseRotationAnimation__new_4 (p_image p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageBaseRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageBaseRotationAnimation) (deref jsize_ImageBaseRotationAnimation))
    (ImageBaseRotationAnimation__init_4 (deref this) p_image p_angleInfo p_totalAngle p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageBaseRotationAnimation__m_getAnimationSize_0 i64 -> i64
fn ImageBaseRotationAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 this)
# jsig ImageBaseRotationAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn ImageBaseRotationAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig ImageBaseRotationAnimation__m_getSequence_0 i64 -> i64
fn ImageBaseRotationAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig ImageBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ImageBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawImage_4__hOIII (deref l_graphics) (ImageBaseRotationAnimation__uget_image this) (deref l_x) (deref l_y) (ImageBaseRotationAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageBaseRotationAnimation__m_getImage_0 i64 -> i64
fn ImageBaseRotationAnimation__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (ImageBaseRotationAnimation__uget_image this)
# jsig ImageBaseRotationAnimation__m_getWidth_0 i64 -> i64
fn ImageBaseRotationAnimation__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWidth_0 (ImageBaseRotationAnimation__uget_image this))
# jsig ImageBaseRotationAnimation__m_getHeight_0 i64 -> i64
fn ImageBaseRotationAnimation__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (ImageBaseRotationAnimation__uget_image this))
# jsig ImageBaseRotationAnimation__m_close_0 i64 -> i64
fn ImageBaseRotationAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (ImageBaseRotationAnimation__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageBaseRotationAnimation__m_finalize_0 i64 -> i64
fn ImageBaseRotationAnimation__m_finalize_0 (this)
    returning i64
    let this = (jI this)
    (jm_disposeImage_1__hO (DisposalUtil__s_getInstance_0) (ImageBaseRotationAnimation__uget_image this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

