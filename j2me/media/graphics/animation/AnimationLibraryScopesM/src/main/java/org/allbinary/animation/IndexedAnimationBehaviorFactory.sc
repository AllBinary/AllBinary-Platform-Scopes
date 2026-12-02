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
# jclass IndexedAnimationBehaviorFactory extends AnimationBehaviorFactory
# jfield IndexedAnimationBehaviorFactory frameDelayTime loopTotal
global IndexedAnimationBehaviorFactory__sinit = 0:i64
# jsig IndexedAnimationBehaviorFactory__clinit -> i64
fn IndexedAnimationBehaviorFactory__clinit ()
    returning i64
    if ((deref IndexedAnimationBehaviorFactory__sinit) != 0:i64)
        return 0:i64
    IndexedAnimationBehaviorFactory__sinit = 1:i64
    (AnimationBehaviorFactory__clinit)
    return 0:i64
# jsig IndexedAnimationBehaviorFactory__initFields i64 -> i64
fn IndexedAnimationBehaviorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IndexedAnimationBehaviorFactory__init_2 i64 i64 i64 -> i64
fn IndexedAnimationBehaviorFactory__init_2 (this p_loopTotal p_frameDelayTime)
    returning i64
    let this = (jI this)
    let p_loopTotal = (jI p_loopTotal)
    let p_frameDelayTime = (jI p_frameDelayTime)
    local l_loopTotal : i64 = p_loopTotal
    local l_frameDelayTime : i64 = p_frameDelayTime
    (AnimationBehaviorFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IndexedAnimationBehaviorFactory__initFields this)
    (IndexedAnimationBehaviorFactory__uset_loopTotal this (deref l_loopTotal))
    (IndexedAnimationBehaviorFactory__uset_frameDelayTime this (deref l_frameDelayTime))
    return 0:i64
# jsig IndexedAnimationBehaviorFactory__new_2 i64 i64 -> i64
fn IndexedAnimationBehaviorFactory__new_2 (p_loopTotal p_frameDelayTime)
    returning i64
    let p_loopTotal = (jI p_loopTotal)
    let p_frameDelayTime = (jI p_frameDelayTime)
    (IndexedAnimationBehaviorFactory__clinit)
    local this : i64 = (jnew (deref jcid_IndexedAnimationBehaviorFactory) (deref jsize_IndexedAnimationBehaviorFactory))
    (IndexedAnimationBehaviorFactory__init_2 (deref this) p_loopTotal p_frameDelayTime)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IndexedAnimationBehaviorFactory__m_getOrCreateInstance_0 i64 -> i64
fn IndexedAnimationBehaviorFactory__m_getOrCreateInstance_0 (this)
    returning i64
    let this = (jI this)
    return (IndexedAnimationBehavior__new_2 (IndexedAnimationBehaviorFactory__uget_loopTotal this) (IndexedAnimationBehaviorFactory__uget_frameDelayTime this))

