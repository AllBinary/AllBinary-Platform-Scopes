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
# jclass RotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
# jfield RotationAnimationFactory totalAngle angleIncrement
global RotationAnimationFactory__sinit = 0:i64
# jsig RotationAnimationFactory__clinit -> i64
fn RotationAnimationFactory__clinit ()
    returning i64
    if ((deref RotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    RotationAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RotationAnimationFactory__initFields i64 -> i64
fn RotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationAnimationFactory__s_createFactory_0 -> i64
fn RotationAnimationFactory__s_createFactory_0 ()
    returning i64
    (RotationAnimationFactory__clinit)
    local l_totalAngle : i64 = (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RotationAnimationFactory__new_2 (deref l_totalAngle) (jr_i16 (jidiv (deref l_totalAngle) (jm_getGameControlFidelity_0 (GameConfigurationCentral__s_getInstance_0)))))
# jsig RotationAnimationFactory__init_2 i64 i64 i64 -> i64
fn RotationAnimationFactory__init_2 (this p_totalAngle p_angleIncrement)
    returning i64
    let this = (jI this)
    let p_totalAngle = (jI p_totalAngle)
    let p_angleIncrement = (jI p_angleIncrement)
    local l_totalAngle : i64 = p_totalAngle
    local l_angleIncrement : i64 = p_angleIncrement
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationAnimationFactory__initFields this)
    (RotationAnimationFactory__uset_totalAngle this (deref l_totalAngle))
    (RotationAnimationFactory__uset_angleIncrement this (deref l_angleIncrement))
    return 0:i64
# jsig RotationAnimationFactory__new_2 i64 i64 -> i64
fn RotationAnimationFactory__new_2 (p_totalAngle p_angleIncrement)
    returning i64
    let p_totalAngle = (jI p_totalAngle)
    let p_angleIncrement = (jI p_angleIncrement)
    (RotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_RotationAnimationFactory) (deref jsize_RotationAnimationFactory))
    (RotationAnimationFactory__init_2 (deref this) p_totalAngle p_angleIncrement)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn RotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (NullRotationAnimation__s_createTotalAngle_3__hUIU (AngleInfo__s_getInstance_1__hI (RotationAnimationFactory__uget_angleIncrement this)) (RotationAnimationFactory__uget_totalAngle this) (AnimationBehavior__s_getInstance_0))
# jsig RotationAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn RotationAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (NullRotationAnimation__s_createTotalAngle_3__hUIU (AngleInfo__s_getInstance_1__hI (RotationAnimationFactory__uget_angleIncrement this)) (RotationAnimationFactory__uget_totalAngle this) (AnimationBehavior__s_getInstance_0))
# jsig RotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn RotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

