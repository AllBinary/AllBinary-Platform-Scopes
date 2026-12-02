#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass IndexedAnimationBehavior extends AnimationBehavior
# jfield IndexedAnimationBehavior frameDelayTime loopTotal elapsedTime loopIndex
global IndexedAnimationBehavior__sinit = 0:i64
# jsig IndexedAnimationBehavior__clinit -> i64
fn IndexedAnimationBehavior__clinit ()
    returning i64
    if ((deref IndexedAnimationBehavior__sinit) != 0:i64)
        return 0:i64
    IndexedAnimationBehavior__sinit = 1:i64
    (AnimationBehavior__clinit)
    return 0:i64
# jsig IndexedAnimationBehavior__initFields i64 -> i64
fn IndexedAnimationBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimationBehavior__init_2 i64 i64 i64 -> i64
fn IndexedAnimationBehavior__init_2 (this p_loopTotal p_frameDelayTime)
    returning i64
    let this = (jI this)
    let p_loopTotal = (jI p_loopTotal)
    let p_frameDelayTime = (jI p_frameDelayTime)
    local l_loopTotal : i64 = p_loopTotal
    local l_frameDelayTime : i64 = p_frameDelayTime
    (AnimationBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedAnimationBehavior__initFields this)
    (IndexedAnimationBehavior__uset_loopTotal this (deref l_loopTotal))
    (IndexedAnimationBehavior__uset_frameDelayTime this (deref l_frameDelayTime))
    return 0:i64
# jsig IndexedAnimationBehavior__new_2 i64 i64 -> i64
fn IndexedAnimationBehavior__new_2 (p_loopTotal p_frameDelayTime)
    returning i64
    let p_loopTotal = (jI p_loopTotal)
    let p_frameDelayTime = (jI p_frameDelayTime)
    (IndexedAnimationBehavior__clinit)
    local this : i64 = (jnew (deref jcid_IndexedAnimationBehavior) (deref jsize_IndexedAnimationBehavior))
    (IndexedAnimationBehavior__init_2 (deref this) p_loopTotal p_frameDelayTime)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IndexedAnimationBehavior__m_reset_0 i64 -> i64
fn IndexedAnimationBehavior__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (IndexedAnimationBehavior__uset_loopIndex this 0:i64)
    return 0:i64

