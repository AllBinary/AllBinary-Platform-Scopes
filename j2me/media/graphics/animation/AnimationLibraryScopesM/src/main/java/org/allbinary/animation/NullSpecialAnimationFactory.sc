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
# jclass NullSpecialAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
global NullSpecialAnimationFactory__sinit = 0:i64
global NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY = 0:i64
# jsig NullSpecialAnimationFactory__sget_NULL_SPECIAL_ANIMATION_FACTORY -> i64
fn NullSpecialAnimationFactory__sget_NULL_SPECIAL_ANIMATION_FACTORY ()
    returning i64
    (NullSpecialAnimationFactory__clinit)
    return (deref NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY)
# jsig NullSpecialAnimationFactory__sset_NULL_SPECIAL_ANIMATION_FACTORY i64 -> i64
fn NullSpecialAnimationFactory__sset_NULL_SPECIAL_ANIMATION_FACTORY (v)
    returning i64
    let v = (jI v)
    (NullSpecialAnimationFactory__clinit)
    NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY = v
    return v
# jsig NullSpecialAnimationFactory__clinit -> i64
fn NullSpecialAnimationFactory__clinit ()
    returning i64
    if ((deref NullSpecialAnimationFactory__sinit) != 0:i64)
        return 0:i64
    NullSpecialAnimationFactory__sinit = 1:i64
    (Object__clinit)
    NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY = (NullSpecialAnimationFactory__new_0)
    return 0:i64
# jsig NullSpecialAnimationFactory__initFields i64 -> i64
fn NullSpecialAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullSpecialAnimationFactory__init_0 i64 -> i64
fn NullSpecialAnimationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullSpecialAnimationFactory__initFields this)
    return 0:i64
# jsig NullSpecialAnimationFactory__new_0 -> i64
fn NullSpecialAnimationFactory__new_0 ()
    returning i64
    (NullSpecialAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullSpecialAnimationFactory) (deref jsize_NullSpecialAnimationFactory))
    (NullSpecialAnimationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullSpecialAnimationFactory__s_getFactoryInstance_0 -> i64
fn NullSpecialAnimationFactory__s_getFactoryInstance_0 ()
    returning i64
    (NullSpecialAnimationFactory__clinit)
    return (NullSpecialAnimationFactory__sget_NULL_SPECIAL_ANIMATION_FACTORY)
# jsig NullSpecialAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn NullSpecialAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (SpecialAnimation__s_getInstance_0)
# jsig NullSpecialAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn NullSpecialAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (SpecialAnimation__s_getInstance_0)
# jsig NullSpecialAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn NullSpecialAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

