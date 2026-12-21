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
# jclass VectorRotationAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield VectorRotationAnimationInterfaceFactory currentPoints basicColor animationBehaviorFactory
global VectorRotationAnimationInterfaceFactory__sinit = 0:i64
# jsig VectorRotationAnimationInterfaceFactory__clinit -> i64
fn VectorRotationAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref VectorRotationAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    VectorRotationAnimationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VectorRotationAnimationInterfaceFactory__initFields i64 -> i64
fn VectorRotationAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (VectorRotationAnimationInterfaceFactory__uset_currentPoints this (jgetf_NULL_INT_ARRAY_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationAnimationInterfaceFactory__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationAnimationInterfaceFactory__init_3 i64 i64 i64 i64 -> i64
fn VectorRotationAnimationInterfaceFactory__init_3 (this p_currentPoints p_basicColor p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_currentPoints : i64 = p_currentPoints
    local l_basicColor : i64 = p_basicColor
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationAnimationInterfaceFactory__initFields this)
    (VectorRotationAnimationInterfaceFactory__uset_currentPoints this (deref l_currentPoints))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationAnimationInterfaceFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    return 0:i64
# jsig VectorRotationAnimationInterfaceFactory__new_3 i64 i64 i64 -> i64
fn VectorRotationAnimationInterfaceFactory__new_3 (p_currentPoints p_basicColor p_animationBehaviorFactory)
    returning i64
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (VectorRotationAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_VectorRotationAnimationInterfaceFactory) (deref jsize_VectorRotationAnimationInterfaceFactory))
    (VectorRotationAnimationInterfaceFactory__init_3 (deref this) p_currentPoints p_basicColor p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorRotationAnimationInterfaceFactory__m_getInstance_1__pI i64 i64 -> i64
fn VectorRotationAnimationInterfaceFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (VectorRotationAnimation__new_3 (VectorRotationAnimationInterfaceFactory__uget_currentPoints this) (jm_getBasicColorP_0 this) (jm_getOrCreateInstance_0 (VectorRotationAnimationInterfaceFactory__uget_animationBehaviorFactory this)))
# jsig VectorRotationAnimationInterfaceFactory__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn VectorRotationAnimationInterfaceFactory__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (VectorRotationAnimationInterfaceFactory__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig VectorRotationAnimationInterfaceFactory__m_getBasicColorP_0 i64 -> i64
fn VectorRotationAnimationInterfaceFactory__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (VectorRotationAnimationInterfaceFactory__uget_basicColor this)
# jsig VectorRotationAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn VectorRotationAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

