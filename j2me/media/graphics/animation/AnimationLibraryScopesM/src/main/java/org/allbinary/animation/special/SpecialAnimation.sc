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
# jpackage org.allbinary.animation.special
# jclass SpecialAnimation extends IndexedAnimation implements SpecialAnimationInterface
global SpecialAnimation__sinit = 0:i64
global SpecialAnimation__sv_NULL_SPECIAL_ANIMATION = 0:i64
# jsig SpecialAnimation__sget_NULL_SPECIAL_ANIMATION -> i64
fn SpecialAnimation__sget_NULL_SPECIAL_ANIMATION ()
    returning i64
    (SpecialAnimation__clinit)
    return (deref SpecialAnimation__sv_NULL_SPECIAL_ANIMATION)
# jsig SpecialAnimation__sset_NULL_SPECIAL_ANIMATION i64 -> i64
fn SpecialAnimation__sset_NULL_SPECIAL_ANIMATION (v)
    returning i64
    let v = (jI v)
    (SpecialAnimation__clinit)
    SpecialAnimation__sv_NULL_SPECIAL_ANIMATION = v
    return v
# jsig SpecialAnimation__clinit -> i64
fn SpecialAnimation__clinit ()
    returning i64
    if ((deref SpecialAnimation__sinit) != 0:i64)
        return 0:i64
    SpecialAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    SpecialAnimation__sv_NULL_SPECIAL_ANIMATION = (SpecialAnimation__new_1 (IndexedAnimationBehavior__new_2 1:i64 250:i64))
    return 0:i64
# jsig SpecialAnimation__initFields i64 -> i64
fn SpecialAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialAnimation__s_getInstance_0 -> i64
fn SpecialAnimation__s_getInstance_0 ()
    returning i64
    (SpecialAnimation__clinit)
    return (SpecialAnimation__sget_NULL_SPECIAL_ANIMATION)
# jsig SpecialAnimation__init_1 i64 i64 -> i64
fn SpecialAnimation__init_1 (this p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialAnimation__initFields this)
    return 0:i64
# jsig SpecialAnimation__new_1 i64 -> i64
fn SpecialAnimation__new_1 (p_animationBehavior)
    returning i64
    let p_animationBehavior = (jI p_animationBehavior)
    (SpecialAnimation__clinit)
    local this : i64 = (jnew (deref jcid_SpecialAnimation) (deref jsize_SpecialAnimation))
    (SpecialAnimation__init_1 (deref this) p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialAnimation__m_nextFrame_0 i64 -> i64
fn SpecialAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_indexedAnimationBehavior : i64 = (SpecialAnimation__uget_animationBehaviorP this)
    (jsetf_loopIndex (deref l_indexedAnimationBehavior) (ji ((jgetf_loopIndex (deref l_indexedAnimationBehavior)) + 1:i64)))
    return 0:i64
# jsig SpecialAnimation__m_setLastFrame_0 i64 -> i64
fn SpecialAnimation__m_setLastFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialAnimation__m_isComplete_0 i64 -> i64
fn SpecialAnimation__m_isComplete_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialAnimation__m_open_0 i64 -> i64
fn SpecialAnimation__m_open_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialAnimation__m_close_0 i64 -> i64
fn SpecialAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialAnimation__m_process_0 i64 -> i64
fn SpecialAnimation__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

