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
# jclass SimultaneousCompoundIndexAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield SimultaneousCompoundIndexAnimationInterfaceFactory basicAnimationInterfaceFactoryInterfaceArray animationBehaviorFactory
global SimultaneousCompoundIndexAnimationInterfaceFactory__sinit = 0:i64
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__clinit -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref SimultaneousCompoundIndexAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    SimultaneousCompoundIndexAnimationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__initFields i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__init_2 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__init_2 (this p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimultaneousCompoundIndexAnimationInterfaceFactory__initFields this)
    (SimultaneousCompoundIndexAnimationInterfaceFactory__uset_basicAnimationInterfaceFactoryInterfaceArray this (deref l_basicAnimationInterfaceFactoryInterfaceArray))
    (SimultaneousCompoundIndexAnimationInterfaceFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    return 0:i64
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__new_2 i64 i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__new_2 (p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (SimultaneousCompoundIndexAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_SimultaneousCompoundIndexAnimationInterfaceFactory) (deref jsize_SimultaneousCompoundIndexAnimationInterfaceFactory))
    (SimultaneousCompoundIndexAnimationInterfaceFactory__init_2 (deref this) p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__m_getInstance_1__pI i64 i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_size : i64 = (jr_alen (SimultaneousCompoundIndexAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArray this))
    local l_animationInterfaceArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67747 : bool = true
    loop ()
        if (not (deref jfirst_N67747))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67747 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_animationInterfaceArray) (deref l_index) (jm_getInstance_1__hI (jr_aget (SimultaneousCompoundIndexAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArray this) (deref l_index)) (deref l_instanceId)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getOrCreate_1__hA__xIndexedAnimationA this (deref l_animationInterfaceArray))
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__m_getOrCreate_1__pA__xIndexedAnimationA i64 i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__m_getOrCreate_1__pA__xIndexedAnimationA (this p_animationInterfaceArray)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    return (SimultaneousCompoundIndexAnimation__new_2 (deref l_animationInterfaceArray) (jm_getOrCreateInstance_0 (SimultaneousCompoundIndexAnimationInterfaceFactory__uget_animationBehaviorFactory this)))
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__m_getBasicAnimationInterfaceFactoryInterfaceArray_0 i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__m_getBasicAnimationInterfaceFactoryInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (SimultaneousCompoundIndexAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArray this)
# jsig SimultaneousCompoundIndexAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn SimultaneousCompoundIndexAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

