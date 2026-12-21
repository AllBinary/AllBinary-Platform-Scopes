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
# jclass CaptionAnimationHelper extends CaptionAnimationHelperBase
# jfield CaptionAnimationHelper timeHelper textAnimation captionAnimation animation
global CaptionAnimationHelper__sinit = 0:i64
# jsig CaptionAnimationHelper__clinit -> i64
fn CaptionAnimationHelper__clinit ()
    returning i64
    if ((deref CaptionAnimationHelper__sinit) != 0:i64)
        return 0:i64
    CaptionAnimationHelper__sinit = 1:i64
    (CaptionAnimationHelperBase__clinit)
    return 0:i64
# jsig CaptionAnimationHelper__initFields i64 -> i64
fn CaptionAnimationHelper__initFields (this)
    returning i64
    let this = (jI this)
    (CaptionAnimationHelper__uset_timeHelper this (TimeDelayHelper__new_1 620:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionAnimationHelper__uset_textAnimation this (TextAnimation__new_2 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (AnimationBehavior__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionAnimationHelper__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionAnimationHelper__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn CaptionAnimationHelper__init_5 (this p_captionAnimation p_captionDx p_captionDy p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_captionAnimation = (jI p_captionAnimation)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_captionAnimation : i64 = p_captionAnimation
    local l_captionDx : i64 = p_captionDx
    local l_captionDy : i64 = p_captionDy
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (CaptionAnimationHelperBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionAnimationHelper__initFields this)
    (CaptionAnimationHelper__uset_captionAnimation this (CaptionAnimation__new_6 (deref l_captionAnimation) (CaptionAnimationHelper__uget_textAnimation this) (deref l_captionDx) (deref l_captionDy) (deref l_dx) (deref l_dy)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionAnimationHelper__new_5 i64 i64 i64 i64 i64 -> i64
fn CaptionAnimationHelper__new_5 (p_captionAnimation p_captionDx p_captionDy p_dx p_dy)
    returning i64
    let p_captionAnimation = (jI p_captionAnimation)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    (CaptionAnimationHelper__clinit)
    local this : i64 = (jnew (deref jcid_CaptionAnimationHelper) (deref jsize_CaptionAnimationHelper))
    (CaptionAnimationHelper__init_5 (deref this) p_captionAnimation p_captionDx p_captionDy p_dx p_dy)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CaptionAnimationHelper__m_isShowing_0 i64 -> i64
fn CaptionAnimationHelper__m_isShowing_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((CaptionAnimationHelper__uget_animation this) == (CaptionAnimationHelper__uget_captionAnimation this))))
        return 1:i64
    else
        return 0:i64
# jsig CaptionAnimationHelper__m_tick_0 i64 -> i64
fn CaptionAnimationHelper__m_tick_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (CaptionAnimationHelper__uget_timeHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        (CaptionAnimationHelper__uset_animation this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CaptionAnimationHelper__m_update_2__pSO__xString_BasicColor i64 i64 i64 -> i64
fn CaptionAnimationHelper__m_update_2__pSO__xString_BasicColor (this p_message p_basicColor)
    returning i64
    let this = (jI this)
    let p_message = (jI p_message)
    let p_basicColor = (jI p_basicColor)
    local l_message : i64 = p_message
    local l_basicColor : i64 = p_basicColor
    (jm_setBasicColorP_1__hO__xBasicColor (CaptionAnimationHelper__uget_textAnimation this) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (CaptionAnimationHelper__uget_textAnimation this) (deref l_message))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionAnimationHelper__uset_animation this (CaptionAnimationHelper__uget_captionAnimation this))
    (jm_setStartTimeTNT_0 (CaptionAnimationHelper__uget_timeHelper this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionAnimationHelper__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CaptionAnimationHelper__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (CaptionAnimationHelper__uget_animation this) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

