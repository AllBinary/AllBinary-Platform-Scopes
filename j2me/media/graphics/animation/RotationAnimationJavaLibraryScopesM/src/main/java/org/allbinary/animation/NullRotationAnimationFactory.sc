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
# jclass NullRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
# jfield NullRotationAnimationFactory NULL_ROTATION_ANIMATION_ARRAY NULL_ANIMATION
global NullRotationAnimationFactory__sinit = 0:i64
global NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY = 0:i64
# jsig NullRotationAnimationFactory__sget_NULL_ROTATION_ANIMATION_FACTORY -> i64
fn NullRotationAnimationFactory__sget_NULL_ROTATION_ANIMATION_FACTORY ()
    returning i64
    (NullRotationAnimationFactory__clinit)
    return (deref NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY)
# jsig NullRotationAnimationFactory__sset_NULL_ROTATION_ANIMATION_FACTORY i64 -> i64
fn NullRotationAnimationFactory__sset_NULL_ROTATION_ANIMATION_FACTORY (v)
    returning i64
    let v = (jI v)
    (NullRotationAnimationFactory__clinit)
    NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY = v
    return v
# jsig NullRotationAnimationFactory__clinit -> i64
fn NullRotationAnimationFactory__clinit ()
    returning i64
    if ((deref NullRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    NullRotationAnimationFactory__sinit = 1:i64
    (Object__clinit)
    NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY = (NullRotationAnimationFactory__new_0)
    return 0:i64
# jsig NullRotationAnimationFactory__initFields i64 -> i64
fn NullRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NullRotationAnimationFactory__uset_NULL_ROTATION_ANIMATION_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullRotationAnimationFactory__uset_NULL_ANIMATION this (NullRotationAnimation2__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullRotationAnimationFactory__init_0 i64 -> i64
fn NullRotationAnimationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullRotationAnimationFactory__initFields this)
    return 0:i64
# jsig NullRotationAnimationFactory__new_0 -> i64
fn NullRotationAnimationFactory__new_0 ()
    returning i64
    (NullRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullRotationAnimationFactory) (deref jsize_NullRotationAnimationFactory))
    (NullRotationAnimationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRotationAnimationFactory__s_getFactoryInstance_0 -> i64
fn NullRotationAnimationFactory__s_getFactoryInstance_0 ()
    returning i64
    (NullRotationAnimationFactory__clinit)
    return (NullRotationAnimationFactory__sget_NULL_ROTATION_ANIMATION_FACTORY)
# jsig NullRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn NullRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (NullRotationAnimationFactory__uget_NULL_ANIMATION this)
# jsig NullRotationAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn NullRotationAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (NullRotationAnimationFactory__uget_NULL_ANIMATION this)
# jsig NullRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn NullRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

