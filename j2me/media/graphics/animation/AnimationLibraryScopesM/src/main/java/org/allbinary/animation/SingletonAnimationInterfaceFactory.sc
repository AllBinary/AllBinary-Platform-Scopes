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
# jclass SingletonAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
# jfield SingletonAnimationInterfaceFactory animationInterface
global SingletonAnimationInterfaceFactory__sinit = 0:i64
# jsig SingletonAnimationInterfaceFactory__clinit -> i64
fn SingletonAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref SingletonAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    SingletonAnimationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SingletonAnimationInterfaceFactory__initFields i64 -> i64
fn SingletonAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SingletonAnimationInterfaceFactory__init_1 i64 i64 -> i64
fn SingletonAnimationInterfaceFactory__init_1 (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SingletonAnimationInterfaceFactory__initFields this)
    (SingletonAnimationInterfaceFactory__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig SingletonAnimationInterfaceFactory__new_1 i64 -> i64
fn SingletonAnimationInterfaceFactory__new_1 (p_animationInterface)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    (SingletonAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_SingletonAnimationInterfaceFactory) (deref jsize_SingletonAnimationInterfaceFactory))
    (SingletonAnimationInterfaceFactory__init_1 (deref this) p_animationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SingletonAnimationInterfaceFactory__m_getInstance_1__pI i64 i64 -> i64
fn SingletonAnimationInterfaceFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (SingletonAnimationInterfaceFactory__uget_animationInterface this)
# jsig SingletonAnimationInterfaceFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn SingletonAnimationInterfaceFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (SingletonAnimationInterfaceFactory__uget_animationInterface this)
# jsig SingletonAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn SingletonAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

