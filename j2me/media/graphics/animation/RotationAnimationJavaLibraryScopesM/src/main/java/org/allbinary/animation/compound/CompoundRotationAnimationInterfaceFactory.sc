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
# jclass CompoundRotationAnimationInterfaceFactory extends CompoundAnimationInterfaceFactory
global CompoundRotationAnimationInterfaceFactory__sinit = 0:i64
# jsig CompoundRotationAnimationInterfaceFactory__clinit -> i64
fn CompoundRotationAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref CompoundRotationAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    CompoundRotationAnimationInterfaceFactory__sinit = 1:i64
    (CompoundAnimationInterfaceFactory__clinit)
    return 0:i64
# jsig CompoundRotationAnimationInterfaceFactory__initFields i64 -> i64
fn CompoundRotationAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CompoundRotationAnimationInterfaceFactory__init_2 i64 i64 i64 -> i64
fn CompoundRotationAnimationInterfaceFactory__init_2 (this p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (CompoundAnimationInterfaceFactory__init_2 this (deref l_basicAnimationInterfaceFactoryInterfaceArray) (deref l_animationBehaviorFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundRotationAnimationInterfaceFactory__initFields this)
    if (jt (jb ((deref l_animationBehaviorFactory) == (AnimationBehaviorFactory__s_getInstance_0))))
        (ForcedLogUtil__s_log_2__hSO (jr_str "Using default AnimationBehaviorFactory with IndexedAnimationFactory") this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CompoundRotationAnimationInterfaceFactory__new_2 i64 i64 -> i64
fn CompoundRotationAnimationInterfaceFactory__new_2 (p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (CompoundRotationAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_CompoundRotationAnimationInterfaceFactory) (deref jsize_CompoundRotationAnimationInterfaceFactory))
    (CompoundRotationAnimationInterfaceFactory__init_2 (deref this) p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompoundRotationAnimationInterfaceFactory__m_createArray_1__pI i64 i64 -> i64
fn CompoundRotationAnimationInterfaceFactory__m_createArray_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    return (jr_newArray (deref l_size))
# jsig CompoundRotationAnimationInterfaceFactory__m_createAnimation_1__pA__xAnimationA i64 i64 -> i64
fn CompoundRotationAnimationInterfaceFactory__m_createAnimation_1__pA__xAnimationA (this p_animationInterfaceArray)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    return (CompoundRotationAnimation__new_2 (deref l_animationInterfaceArray) (jm_getOrCreateInstance_0 (CompoundRotationAnimationInterfaceFactory__uget_animationBehaviorFactory this)))

