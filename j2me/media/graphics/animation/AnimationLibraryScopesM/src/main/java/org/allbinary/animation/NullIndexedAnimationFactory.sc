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
# jclass NullIndexedAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
# jfield NullIndexedAnimationFactory NULL_ANIMATION
global NullIndexedAnimationFactory__sinit = 0:i64
global NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY = 0:i64
# jsig NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_ARRAY -> i64
fn NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_ARRAY ()
    returning i64
    (NullIndexedAnimationFactory__clinit)
    return (deref NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY)
# jsig NullIndexedAnimationFactory__sset_NULL_INDEXED_ANIMATION_ARRAY i64 -> i64
fn NullIndexedAnimationFactory__sset_NULL_INDEXED_ANIMATION_ARRAY (v)
    returning i64
    let v = (jI v)
    (NullIndexedAnimationFactory__clinit)
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY = v
    return v
global NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY = 0:i64
# jsig NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_FACTORY -> i64
fn NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_FACTORY ()
    returning i64
    (NullIndexedAnimationFactory__clinit)
    return (deref NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY)
# jsig NullIndexedAnimationFactory__sset_NULL_INDEXED_ANIMATION_FACTORY i64 -> i64
fn NullIndexedAnimationFactory__sset_NULL_INDEXED_ANIMATION_FACTORY (v)
    returning i64
    let v = (jI v)
    (NullIndexedAnimationFactory__clinit)
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY = v
    return v
# jsig NullIndexedAnimationFactory__clinit -> i64
fn NullIndexedAnimationFactory__clinit ()
    returning i64
    if ((deref NullIndexedAnimationFactory__sinit) != 0:i64)
        return 0:i64
    NullIndexedAnimationFactory__sinit = 1:i64
    (Object__clinit)
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY = (jr_newArray 0:i64)
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY = (NullIndexedAnimationFactory__new_0)
    return 0:i64
# jsig NullIndexedAnimationFactory__initFields i64 -> i64
fn NullIndexedAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (NullIndexedAnimationFactory__uset_NULL_ANIMATION this (NullIndexedAnimationInner__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullIndexedAnimationFactory__init_0 i64 -> i64
fn NullIndexedAnimationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullIndexedAnimationFactory__initFields this)
    return 0:i64
# jsig NullIndexedAnimationFactory__new_0 -> i64
fn NullIndexedAnimationFactory__new_0 ()
    returning i64
    (NullIndexedAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_NullIndexedAnimationFactory) (deref jsize_NullIndexedAnimationFactory))
    (NullIndexedAnimationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullIndexedAnimationFactory__s_getFactoryInstance_0 -> i64
fn NullIndexedAnimationFactory__s_getFactoryInstance_0 ()
    returning i64
    (NullIndexedAnimationFactory__clinit)
    return (NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_FACTORY)
# jsig NullIndexedAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn NullIndexedAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (NullIndexedAnimationFactory__uget_NULL_ANIMATION this)
# jsig NullIndexedAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn NullIndexedAnimationFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return (NullIndexedAnimationFactory__uget_NULL_ANIMATION this)
# jsig NullIndexedAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn NullIndexedAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

