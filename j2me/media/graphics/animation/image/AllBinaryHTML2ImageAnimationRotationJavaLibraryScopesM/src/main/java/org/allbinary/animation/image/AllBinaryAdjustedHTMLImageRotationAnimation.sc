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
# jclass AllBinaryAdjustedHTMLImageRotationAnimation extends AllBinaryHTMLImageRotationAnimation
# jfield AllBinaryAdjustedHTMLImageRotationAnimation dx dy
global AllBinaryAdjustedHTMLImageRotationAnimation__sinit = 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__clinit -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__clinit ()
    returning i64
    if ((deref AllBinaryAdjustedHTMLImageRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AllBinaryAdjustedHTMLImageRotationAnimation__sinit = 1:i64
    (AllBinaryHTMLImageRotationAnimation__clinit)
    return 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__initFields i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__init_7 (this p_originalImage p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (AllBinaryHTMLImageRotationAnimation__init_5 this (deref l_originalImage) (deref l_image) (deref l_angleInfo) (deref l_totalAngle) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryAdjustedHTMLImageRotationAnimation__initFields this)
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__new_7 (p_originalImage p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    returning i64
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AllBinaryAdjustedHTMLImageRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryAdjustedHTMLImageRotationAnimation) (deref jsize_AllBinaryAdjustedHTMLImageRotationAnimation))
    (AllBinaryAdjustedHTMLImageRotationAnimation__init_7 (deref this) p_originalImage p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__m_init_2__pII i64 i64 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (AllBinaryAdjustedHTMLImageRotationAnimation__uset_dx this (deref l_dx))
    (AllBinaryAdjustedHTMLImageRotationAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__m_setDx_1__pI i64 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (AllBinaryAdjustedHTMLImageRotationAnimation__uset_dx this (deref l_dx))
    return 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__m_getDx_0 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryAdjustedHTMLImageRotationAnimation__uget_dx this)
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__m_setDy_1__pI i64 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (AllBinaryAdjustedHTMLImageRotationAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__m_getDy_0 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryAdjustedHTMLImageRotationAnimation__uget_dy this)
# jsig AllBinaryAdjustedHTMLImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AllBinaryAdjustedHTMLImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (AllBinaryHTMLImageRotationAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AllBinaryAdjustedHTMLImageRotationAnimation__uget_dx this))) (ji ((deref l_y) + (AllBinaryAdjustedHTMLImageRotationAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

