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
# jpackage org.allbinary.animation
# jclass IndexedAnimation extends Animation implements IndexedAnimationInterface
# jfield IndexedAnimation logUtil commonStrings animationBehaviorP
global IndexedAnimation__sinit = 0:i64
# jsig IndexedAnimation__clinit -> i64
fn IndexedAnimation__clinit ()
    returning i64
    if ((deref IndexedAnimation__sinit) != 0:i64)
        return 0:i64
    IndexedAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig IndexedAnimation__initFields i64 -> i64
fn IndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (IndexedAnimation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedAnimation__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedAnimation__init_1 i64 i64 -> i64
fn IndexedAnimation__init_1 (this p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationBehavior : i64 = p_animationBehavior
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedAnimation__initFields this)
    (IndexedAnimation__uset_animationBehaviorP this (deref l_animationBehavior))
    return 0:i64
# jsig IndexedAnimation__new_1 i64 -> i64
fn IndexedAnimation__new_1 (p_animationBehavior)
    returning i64
    let p_animationBehavior = (jI p_animationBehavior)
    (IndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_IndexedAnimation) (deref jsize_IndexedAnimation))
    (IndexedAnimation__init_1 (deref this) p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IndexedAnimation__m_getAnimationBehavior_0 i64 -> i64
fn IndexedAnimation__m_getAnimationBehavior_0 (this)
    returning i64
    let this = (jI this)
    return (IndexedAnimation__uget_animationBehaviorP this)
# jsig IndexedAnimation__m_reset_0 i64 -> i64
fn IndexedAnimation__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (jm_reset_0 (IndexedAnimation__uget_animationBehaviorP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedAnimation__m_setFrame_1__pI i64 i64 -> i64
fn IndexedAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return 0:i64
# jsig IndexedAnimation__m_getFrame_0 i64 -> i64
fn IndexedAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimation__m_getAnimationSize_0 i64 -> i64
fn IndexedAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (IndexedAnimation__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedAnimation__m_getSize_0 i64 -> i64
fn IndexedAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimation__m_previousFrame_0 i64 -> i64
fn IndexedAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimation__m_isLastFrame_0 i64 -> i64
fn IndexedAnimation__m_isLastFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jm_getFrame_0 this) == (ji ((jm_getSize_0 this) - 1:i64)))))
        return 1:i64
    else
        return 0:i64
# jsig IndexedAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn IndexedAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig IndexedAnimation__m_getSequence_0 i64 -> i64
fn IndexedAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig IndexedAnimation__m_setState_1__pO__xIndexedAnimation i64 i64 -> i64
fn IndexedAnimation__m_setState_1__pO__xIndexedAnimation (this p_indexedAnimation)
    returning i64
    let this = (jI this)
    let p_indexedAnimation = (jI p_indexedAnimation)
    local l_indexedAnimation : i64 = p_indexedAnimation
    (jm_setFrame_1__hI this (jm_getFrame_0 (deref l_indexedAnimation)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDx_1__hI this (jm_getDx_0 (deref l_indexedAnimation)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDy_1__hI this (jm_getDy_0 (deref l_indexedAnimation)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IndexedAnimation__m_getWidth_0 i64 -> i64
fn IndexedAnimation__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimation__m_getHeight_0 i64 -> i64
fn IndexedAnimation__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

