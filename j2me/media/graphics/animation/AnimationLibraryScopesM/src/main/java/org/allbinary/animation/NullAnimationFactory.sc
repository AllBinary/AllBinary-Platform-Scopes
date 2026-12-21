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
# jclass NullAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
# jfield NullAnimationFactory NULL_ANIMATION EMPTY_ARRAY
global NullAnimationFactory__sinit = 0:i64
global NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY = 0:i64
# jsig NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY -> i64
fn NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY ()
    returning i64
    (NullAnimationFactory__clinit)
    return (deref NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY)
# jsig NullAnimationFactory__sset_NULL_NOT_FOR_USE_ANIMATION_FACTORY i64 -> i64
fn NullAnimationFactory__sset_NULL_NOT_FOR_USE_ANIMATION_FACTORY (v)
    returning i64
    let v = (jI v)
    (NullAnimationFactory__clinit)
    NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY = v
    return v
global NullAnimationFactory__sv_NULL_ANIMATION_FACTORY = 0:i64
# jsig NullAnimationFactory__sget_NULL_ANIMATION_FACTORY -> i64
fn NullAnimationFactory__sget_NULL_ANIMATION_FACTORY ()
    returning i64
    (NullAnimationFactory__clinit)
    return (deref NullAnimationFactory__sv_NULL_ANIMATION_FACTORY)
# jsig NullAnimationFactory__sset_NULL_ANIMATION_FACTORY i64 -> i64
fn NullAnimationFactory__sset_NULL_ANIMATION_FACTORY (v)
    returning i64
    let v = (jI v)
    (NullAnimationFactory__clinit)
    NullAnimationFactory__sv_NULL_ANIMATION_FACTORY = v
    return v
# jsig NullAnimationFactory__clinit -> i64
fn NullAnimationFactory__clinit ()
    returning i64
    if ((deref NullAnimationFactory__sinit) != 0:i64)
        return 0:i64
    NullAnimationFactory__sinit = 1:i64
    (Object__clinit)
    NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY = (NullAnimationFactory__new_0)
    NullAnimationFactory__sv_NULL_ANIMATION_FACTORY = (NullAnimationFactory__new_0)
    return 0:i64
# jsig NullAnimationFactory__initFields i64 -> i64
fn NullAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NullAnimationFactory__uset_NULL_ANIMATION this (NullAnimationFactory_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullAnimationFactory__uset_EMPTY_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullAnimationFactory__init_0 i64 -> i64
fn NullAnimationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullAnimationFactory__initFields this)
    return 0:i64
# jsig NullAnimationFactory__new_0 -> i64
fn NullAnimationFactory__new_0 ()
    returning i64
    (NullAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullAnimationFactory) (deref jsize_NullAnimationFactory))
    (NullAnimationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullAnimationFactory__s_getFactoryInstance_0 -> i64
fn NullAnimationFactory__s_getFactoryInstance_0 ()
    returning i64
    (NullAnimationFactory__clinit)
    return (NullAnimationFactory__sget_NULL_ANIMATION_FACTORY)
# jsig NullAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn NullAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (NullAnimationFactory__uget_NULL_ANIMATION this)
# jsig NullAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn NullAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (NullAnimationFactory__uget_NULL_ANIMATION this)
# jsig NullAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn NullAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64
# jclass NullAnimationFactory_1 extends Animation
# jfield NullAnimationFactory_1 jouter
# jouter NullAnimationFactory_1 NullAnimationFactory
# jsig NullAnimationFactory_1__clinit -> i64
fn NullAnimationFactory_1__clinit ()
    returning i64
    return 0:i64
# jsig NullAnimationFactory_1__initFields i64 -> i64
fn NullAnimationFactory_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullAnimationFactory_1__new_1 i64 -> i64
fn NullAnimationFactory_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_NullAnimationFactory_1) (deref jsize_NullAnimationFactory_1))
    (NullAnimationFactory_1__uset_jouter (deref this) p_jouter)
    (Animation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullAnimationFactory_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullAnimationFactory_1__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn NullAnimationFactory_1__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64

