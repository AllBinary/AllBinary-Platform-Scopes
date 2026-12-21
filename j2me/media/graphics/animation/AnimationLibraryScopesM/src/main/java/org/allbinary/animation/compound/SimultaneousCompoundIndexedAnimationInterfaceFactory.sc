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
# jpackage org.allbinary.animation.compound
# jclass SimultaneousCompoundIndexedAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
global SimultaneousCompoundIndexedAnimationInterfaceFactory__sinit = 0:i64
# jsig SimultaneousCompoundIndexedAnimationInterfaceFactory__clinit -> i64
fn SimultaneousCompoundIndexedAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref SimultaneousCompoundIndexedAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    SimultaneousCompoundIndexedAnimationInterfaceFactory__sinit = 1:i64
    (CompoundAnimationInterfaceFactory__clinit)
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimationInterfaceFactory__initFields i64 -> i64
fn SimultaneousCompoundIndexedAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimationInterfaceFactory__init_2 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimationInterfaceFactory__init_2 (this p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (CompoundAnimationInterfaceFactory__init_2 this (deref l_basicAnimationInterfaceFactoryInterfaceArray) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimultaneousCompoundIndexedAnimationInterfaceFactory__initFields this)
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimationInterfaceFactory__new_2 i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimationInterfaceFactory__new_2 (p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (SimultaneousCompoundIndexedAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_SimultaneousCompoundIndexedAnimationInterfaceFactory) (deref jsize_SimultaneousCompoundIndexedAnimationInterfaceFactory))
    (SimultaneousCompoundIndexedAnimationInterfaceFactory__init_2 (deref this) p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimultaneousCompoundIndexedAnimationInterfaceFactory__m_createArray_1__pI i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimationInterfaceFactory__m_createArray_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    return (jr_newArray (deref l_size))
# jsig SimultaneousCompoundIndexedAnimationInterfaceFactory__m_createAnimation_1__pA__xAnimationA i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimationInterfaceFactory__m_createAnimation_1__pA__xAnimationA (this p_animationArray)
    returning i64
    let this = (jI this)
    let p_animationArray = (jI p_animationArray)
    local l_animationArray : i64 = p_animationArray
    return (SimultaneousCompoundIndexedAnimation__new_2 (deref l_animationArray) (jm_getOrCreateInstance_0 (SimultaneousCompoundIndexedAnimationInterfaceFactory__uget_animationBehaviorFactory this)))

