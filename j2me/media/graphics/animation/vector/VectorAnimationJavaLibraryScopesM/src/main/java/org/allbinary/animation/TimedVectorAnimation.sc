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
# jclass TimedVectorAnimation extends VectorAnimation
# jfield TimedVectorAnimation timeElapsedHelper
global TimedVectorAnimation__sinit = 0:i64
# jsig TimedVectorAnimation__clinit -> i64
fn TimedVectorAnimation__clinit ()
    returning i64
    if ((deref TimedVectorAnimation__sinit) != 0:i64)
        return 0:i64
    TimedVectorAnimation__sinit = 1:i64
    (VectorAnimation__clinit)
    return 0:i64
# jsig TimedVectorAnimation__initFields i64 -> i64
fn TimedVectorAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (TimedVectorAnimation__uset_timeElapsedHelper this (TimeDelayHelper__new_1 200:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimedVectorAnimation__init_3 i64 i64 i64 i64 -> i64
fn TimedVectorAnimation__init_3 (this p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_currentPoints : i64 = p_currentPoints
    local l_basicColor : i64 = p_basicColor
    local l_animationBehavior : i64 = p_animationBehavior
    (VectorAnimation__init_3 this (deref l_currentPoints) (deref l_basicColor) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimedVectorAnimation__initFields this)
    return 0:i64
# jsig TimedVectorAnimation__new_3 i64 i64 i64 -> i64
fn TimedVectorAnimation__new_3 (p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    (TimedVectorAnimation__clinit)
    local this : i64 = (jnew (deref jcid_TimedVectorAnimation) (deref jsize_TimedVectorAnimation))
    (TimedVectorAnimation__init_3 (deref this) p_currentPoints p_basicColor p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimedVectorAnimation__m_nextFrame_0 i64 -> i64
fn TimedVectorAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (TimedVectorAnimation__uget_timeElapsedHelper this) (jgetf_startTime (GameTickTimeDelayHelperFactory__s_getInstance_0))))
        (VectorAnimation__m_nextFrame_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

