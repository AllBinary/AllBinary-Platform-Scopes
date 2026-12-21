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
# jclass VectorExplosionAnimationFactory extends Object implements ProceduralAnimationInterfaceFactoryInterface
# jfield VectorExplosionAnimationFactory vectorExplosionGenerator basicColor animationBehaviorFactory
global VectorExplosionAnimationFactory__sinit = 0:i64
# jsig VectorExplosionAnimationFactory__clinit -> i64
fn VectorExplosionAnimationFactory__clinit ()
    returning i64
    if ((deref VectorExplosionAnimationFactory__sinit) != 0:i64)
        return 0:i64
    VectorExplosionAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VectorExplosionAnimationFactory__initFields i64 -> i64
fn VectorExplosionAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (VectorExplosionAnimationFactory__uset_vectorExplosionGenerator this (VectorExplosionGenerator__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorExplosionAnimationFactory__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorExplosionAnimationFactory__init_2 i64 i64 i64 -> i64
fn VectorExplosionAnimationFactory__init_2 (this p_basicColor p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_basicColor : i64 = p_basicColor
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorExplosionAnimationFactory__initFields this)
    (VectorExplosionAnimationFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorExplosionAnimationFactory__new_2 i64 i64 -> i64
fn VectorExplosionAnimationFactory__new_2 (p_basicColor p_animationBehaviorFactory)
    returning i64
    let p_basicColor = (jI p_basicColor)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (VectorExplosionAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_VectorExplosionAnimationFactory) (deref jsize_VectorExplosionAnimationFactory))
    (VectorExplosionAnimationFactory__init_2 (deref this) p_basicColor p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorExplosionAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn VectorExplosionAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    local l_vectorRotationAnimationInterface : i64 = (deref l_animationInterface)
    local l_frame : i64 = (jm_getFrame_0 (deref l_vectorRotationAnimationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_framePoints : i64 = (jm_getPoints_1__hI (deref l_vectorRotationAnimationInterface) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_points : i64 = (jm_getInstance_3__hAIU (VectorExplosionAnimationFactory__uget_vectorExplosionGenerator this) (deref l_framePoints) 6:i64 (jgetf_ROTATION (VectorExplosionAnimationFactory__uget_vectorExplosionGenerator this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VectorRotationAnimation__new_3 (deref l_points) (jm_getBasicColorP_0 this) (jm_getOrCreateInstance_0 (VectorExplosionAnimationFactory__uget_animationBehaviorFactory this)))
# jsig VectorExplosionAnimationFactory__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn VectorExplosionAnimationFactory__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (VectorExplosionAnimationFactory__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig VectorExplosionAnimationFactory__m_getBasicColorP_0 i64 -> i64
fn VectorExplosionAnimationFactory__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (VectorExplosionAnimationFactory__uget_basicColor this)

