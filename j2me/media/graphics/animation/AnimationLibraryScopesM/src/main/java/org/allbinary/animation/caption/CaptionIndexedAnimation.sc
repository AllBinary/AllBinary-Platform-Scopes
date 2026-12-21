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
# jclass CaptionIndexedAnimation extends IndexedAnimation
# jfield CaptionIndexedAnimation animationInterface movieIndexedAnimationInterface captionDx captionDy dx dy time END_EVENT timeDelayHelper player
global CaptionIndexedAnimation__sinit = 0:i64
# jsig CaptionIndexedAnimation__clinit -> i64
fn CaptionIndexedAnimation__clinit ()
    returning i64
    if ((deref CaptionIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    CaptionIndexedAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig CaptionIndexedAnimation__initFields i64 -> i64
fn CaptionIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionIndexedAnimation__init_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CaptionIndexedAnimation__init_9 (this p_animationInterface p_movieIndexedAnimationInterface p_player p_captionDx p_captionDy p_dx p_dy p_time p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    let p_movieIndexedAnimationInterface = (jI p_movieIndexedAnimationInterface)
    let p_player = (jI p_player)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_time = (jI p_time)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationInterface : i64 = p_animationInterface
    local l_movieIndexedAnimationInterface : i64 = p_movieIndexedAnimationInterface
    local l_player : i64 = p_player
    local l_captionDx : i64 = p_captionDx
    local l_captionDy : i64 = p_captionDy
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_time : i64 = p_time
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionIndexedAnimation__initFields this)
    (CaptionIndexedAnimation__uset_animationInterface this (deref l_animationInterface))
    (CaptionIndexedAnimation__uset_movieIndexedAnimationInterface this (deref l_movieIndexedAnimationInterface))
    (CaptionIndexedAnimation__uset_captionDx this (deref l_captionDx))
    (CaptionIndexedAnimation__uset_captionDy this (deref l_captionDy))
    (CaptionIndexedAnimation__uset_dx this (deref l_dx))
    (CaptionIndexedAnimation__uset_dy this (deref l_dy))
    (CaptionIndexedAnimation__uset_time this (deref l_time))
    (CaptionIndexedAnimation__uset_END_EVENT this (AllBinaryEventObject__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_timePerFrame : i64 = (jidiv (CaptionIndexedAnimation__uget_time this) (jm_getSize_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionIndexedAnimation__uset_timeDelayHelper this (TimeDelayHelper__new_1 (deref l_timePerFrame)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CaptionIndexedAnimation__uset_player this (deref l_player))
    (jm_start_0 (CaptionIndexedAnimation__uget_player this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionIndexedAnimation__new_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn CaptionIndexedAnimation__new_9 (p_animationInterface p_movieIndexedAnimationInterface p_player p_captionDx p_captionDy p_dx p_dy p_time p_animationBehavior)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    let p_movieIndexedAnimationInterface = (jI p_movieIndexedAnimationInterface)
    let p_player = (jI p_player)
    let p_captionDx = (jI p_captionDx)
    let p_captionDy = (jI p_captionDy)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_time = (jI p_time)
    let p_animationBehavior = (jI p_animationBehavior)
    (CaptionIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_CaptionIndexedAnimation) (deref jsize_CaptionIndexedAnimation))
    (CaptionIndexedAnimation__init_9 (deref this) p_animationInterface p_movieIndexedAnimationInterface p_player p_captionDx p_captionDy p_dx p_dy p_time p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CaptionIndexedAnimation__m_nextFrame_0 i64 -> i64
fn CaptionIndexedAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (CaptionIndexedAnimation__uget_timeDelayHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        (jm_nextFrame_0 (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isLastFrame_0 this))
        (jm_fireEvent_1__hO (AnimationEventHandler__s_getInstance_0) (CaptionIndexedAnimation__uget_END_EVENT this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CaptionIndexedAnimation__m_isLastFrame_0 i64 -> i64
fn CaptionIndexedAnimation__m_isLastFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getFrame_0 (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this)) == (ji ((jm_getSize_0 this) - 1:i64)))))
        return 1:i64
    else
        return 0:i64
# jsig CaptionIndexedAnimation__m_previousFrame_0 i64 -> i64
fn CaptionIndexedAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previousFrame_0 (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionIndexedAnimation__m_setFrame_1__pI i64 i64 -> i64
fn CaptionIndexedAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setFrame_1__hI (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionIndexedAnimation__m_getFrame_0 i64 -> i64
fn CaptionIndexedAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this))
# jsig CaptionIndexedAnimation__m_getSize_0 i64 -> i64
fn CaptionIndexedAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this))
# jsig CaptionIndexedAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn CaptionIndexedAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig CaptionIndexedAnimation__m_getSequence_0 i64 -> i64
fn CaptionIndexedAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig CaptionIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CaptionIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (CaptionIndexedAnimation__uget_animationInterface this) (deref l_graphics) (ji ((deref l_x) + (CaptionIndexedAnimation__uget_captionDx this))) (ji ((deref l_y) + (CaptionIndexedAnimation__uget_captionDy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this) (deref l_graphics) (ji ((ji ((deref l_x) + (CaptionIndexedAnimation__uget_captionDx this))) + (CaptionIndexedAnimation__uget_dx this))) (ji ((ji ((deref l_y) + (CaptionIndexedAnimation__uget_captionDy this))) + (CaptionIndexedAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CaptionIndexedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn CaptionIndexedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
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
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (CaptionIndexedAnimation__uget_animationInterface this) (deref l_graphics) (ji ((deref l_x) + (CaptionIndexedAnimation__uget_captionDx this))) (ji ((deref l_y) + (CaptionIndexedAnimation__uget_captionDy this))) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (CaptionIndexedAnimation__uget_movieIndexedAnimationInterface this) (deref l_graphics) (ji ((ji ((deref l_x) + (CaptionIndexedAnimation__uget_captionDx this))) + (CaptionIndexedAnimation__uget_dx this))) (ji ((ji ((deref l_y) + (CaptionIndexedAnimation__uget_captionDy this))) + (CaptionIndexedAnimation__uget_dy this))) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

