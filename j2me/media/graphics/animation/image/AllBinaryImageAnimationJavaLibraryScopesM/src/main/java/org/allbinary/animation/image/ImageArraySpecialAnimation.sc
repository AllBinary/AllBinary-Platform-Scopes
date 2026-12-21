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
# jclass ImageArraySpecialAnimation extends ImageArrayAnimation implements SpecialAnimationInterface
# jfield ImageArraySpecialAnimation timeDelayHelper loopCount loopCountTotal
global ImageArraySpecialAnimation__sinit = 0:i64
# jsig ImageArraySpecialAnimation__clinit -> i64
fn ImageArraySpecialAnimation__clinit ()
    returning i64
    if ((deref ImageArraySpecialAnimation__sinit) != 0:i64)
        return 0:i64
    ImageArraySpecialAnimation__sinit = 1:i64
    (ImageArrayAnimation__clinit)
    return 0:i64
# jsig ImageArraySpecialAnimation__initFields i64 -> i64
fn ImageArraySpecialAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (ImageArraySpecialAnimation__uset_timeDelayHelper this (TimeDelayHelper__new_1 270:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArraySpecialAnimation__uset_loopCount this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArraySpecialAnimation__uset_loopCountTotal this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArraySpecialAnimation__init_2 i64 i64 i64 -> i64
fn ImageArraySpecialAnimation__init_2 (this p_imageArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_imageArray : i64 = p_imageArray
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageArrayAnimation__init_2 this (deref l_imageArray) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArraySpecialAnimation__initFields this)
    (jm_reset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArraySpecialAnimation__new_2 i64 i64 -> i64
fn ImageArraySpecialAnimation__new_2 (p_imageArray p_animationBehavior)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageArraySpecialAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageArraySpecialAnimation) (deref jsize_ImageArraySpecialAnimation))
    (ImageArraySpecialAnimation__init_2 (deref this) p_imageArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArraySpecialAnimation__m_getLoopCount_0 i64 -> i64
fn ImageArraySpecialAnimation__m_getLoopCount_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArraySpecialAnimation__uget_loopCount this)
# jsig ImageArraySpecialAnimation__m_setLastFrame_0 i64 -> i64
fn ImageArraySpecialAnimation__m_setLastFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_setIndex_1__hI (ImageArraySpecialAnimation__uget_circularIndexUtil this) (ji ((jm_getSize_0 (ImageArraySpecialAnimation__uget_circularIndexUtil this)) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArraySpecialAnimation__m_reset_0 i64 -> i64
fn ImageArraySpecialAnimation__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_setFrame_1__hI this (ji ((jm_getSize_0 this) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArraySpecialAnimation__uset_loopCount this 0:i64)
    return 0:i64
# jsig ImageArraySpecialAnimation__m_nextFrame_0 i64 -> i64
fn ImageArraySpecialAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getFrame_0 this) > 0:i64)))
        if (jt (jm_isTime_1__hL (ImageArraySpecialAnimation__uget_timeDelayHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
            (jm_previousFrame_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jm_getFrame_0 this) == 0:i64)))
                (ImageArraySpecialAnimation__uset_loopCount this (ji ((ImageArraySpecialAnimation__uget_loopCount this) + 1:i64)))
                _;
            _;
        _;
    return 0:i64
# jsig ImageArraySpecialAnimation__m_isComplete_0 i64 -> i64
fn ImageArraySpecialAnimation__m_isComplete_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((ImageArraySpecialAnimation__uget_loopCount this) < (ImageArraySpecialAnimation__uget_loopCountTotal this)))) or (jt (jb ((jm_getFrame_0 this) != 0:i64))))))
        return 0:i64
    else
        return 1:i64
# jsig ImageArraySpecialAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ImageArraySpecialAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    l_x = (ji ((jm_getLastHalfWidth_0 (DisplayInfoSingleton__s_getInstance_0)) - (jishr (jm_getWidth_0 (jm_getImage_1__hI this (jm_getIndex_0 (ImageArraySpecialAnimation__uget_circularIndexUtil this)))) 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_y = 5:i64
    (ImageArrayAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

