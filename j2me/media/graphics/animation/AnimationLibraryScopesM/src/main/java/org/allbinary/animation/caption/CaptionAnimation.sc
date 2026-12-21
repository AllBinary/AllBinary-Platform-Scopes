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
# jpackage org.allbinary.animation.caption
# jclass CaptionAnimation extends Animation
# jfield CaptionAnimation animationInterface overlayAnimationInterface captionDx captionDy dx dy
global CaptionAnimation__sinit = 0:i64
# jsig CaptionAnimation__clinit -> i64
fn CaptionAnimation__clinit ()
    returning i64
    if ((deref CaptionAnimation__sinit) != 0:i64)
        return 0:i64
    CaptionAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig CaptionAnimation__initFields i64 -> i64
fn CaptionAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionAnimation__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CaptionAnimation__init_6 (this p_animationInterface p_overlayAnimationInterface p_captionDx p_captionDy p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_overlayAnimationInterface = (jI p_overlayAnimationInterface)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_animationInterface : i64 = p_animationInterface
    local l_overlayAnimationInterface : i64 = p_overlayAnimationInterface
    local l_captionDx : i64 = p_captionDx
    local l_captionDy : i64 = p_captionDy
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionAnimation__initFields this)
    (CaptionAnimation__uset_animationInterface this (deref l_animationInterface))
    (CaptionAnimation__uset_overlayAnimationInterface this (deref l_overlayAnimationInterface))
    (CaptionAnimation__uset_captionDx this (deref l_captionDx))
    (CaptionAnimation__uset_captionDy this (deref l_captionDy))
    (CaptionAnimation__uset_dx this (deref l_dx))
    (CaptionAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig CaptionAnimation__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn CaptionAnimation__new_6 (p_animationInterface p_overlayAnimationInterface p_captionDx p_captionDy p_dx p_dy)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_overlayAnimationInterface = (jI p_overlayAnimationInterface)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    (CaptionAnimation__clinit)
    local this : i64 = (jnew (deref jcid_CaptionAnimation) (deref jsize_CaptionAnimation))
    (CaptionAnimation__init_6 (deref this) p_animationInterface p_overlayAnimationInterface p_captionDx p_captionDy p_dx p_dy)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CaptionAnimation__m_nextFrame_0 i64 -> i64
fn CaptionAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CaptionAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (CaptionAnimation__uget_animationInterface this) (deref l_graphics) (ji ((deref l_x) + (CaptionAnimation__uget_captionDx this))) (ji ((deref l_y) + (CaptionAnimation__uget_captionDy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (CaptionAnimation__uget_overlayAnimationInterface this) (deref l_graphics) (ji ((ji ((deref l_x) + (CaptionAnimation__uget_captionDx this))) + (CaptionAnimation__uget_dx this))) (ji ((ji ((deref l_y) + (CaptionAnimation__uget_captionDy this))) + (CaptionAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn CaptionAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (CaptionAnimation__uget_animationInterface this) (deref l_graphics) (ji ((deref l_x) + (CaptionAnimation__uget_captionDx this))) (ji ((deref l_y) + (CaptionAnimation__uget_captionDy this))) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (CaptionAnimation__uget_overlayAnimationInterface this) (deref l_graphics) (ji ((ji ((deref l_x) + (CaptionAnimation__uget_captionDx this))) + (CaptionAnimation__uget_dx this))) (ji ((ji ((deref l_y) + (CaptionAnimation__uget_captionDy this))) + (CaptionAnimation__uget_dy this))) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

