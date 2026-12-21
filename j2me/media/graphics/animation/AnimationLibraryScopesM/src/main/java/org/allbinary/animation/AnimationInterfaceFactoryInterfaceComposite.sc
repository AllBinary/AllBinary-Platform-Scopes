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
# jclass AnimationInterfaceFactoryInterfaceComposite extends Object implements AnimationInterfaceFactoryInterface
# jfield AnimationInterfaceFactoryInterfaceComposite animationInterfaceFactoryInterfaceArray
global AnimationInterfaceFactoryInterfaceComposite__sinit = 0:i64
# jsig AnimationInterfaceFactoryInterfaceComposite__clinit -> i64
fn AnimationInterfaceFactoryInterfaceComposite__clinit ()
    returning i64
    if ((deref AnimationInterfaceFactoryInterfaceComposite__sinit) != 0:i64)
        return 0:i64
    AnimationInterfaceFactoryInterfaceComposite__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AnimationInterfaceFactoryInterfaceComposite__initFields i64 -> i64
fn AnimationInterfaceFactoryInterfaceComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationInterfaceFactoryInterfaceComposite__init_1 i64 i64 -> i64
fn AnimationInterfaceFactoryInterfaceComposite__init_1 (this p_basicAnimationInterfaceFactoryInterfaceArray)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationInterfaceFactoryInterfaceComposite__initFields this)
    (AnimationInterfaceFactoryInterfaceComposite__uset_animationInterfaceFactoryInterfaceArray this (deref l_basicAnimationInterfaceFactoryInterfaceArray))
    return 0:i64
# jsig AnimationInterfaceFactoryInterfaceComposite__new_1 i64 -> i64
fn AnimationInterfaceFactoryInterfaceComposite__new_1 (p_basicAnimationInterfaceFactoryInterfaceArray)
    returning i64
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    (AnimationInterfaceFactoryInterfaceComposite__clinit)
    local this : i64 = (jnew (deref jcid_AnimationInterfaceFactoryInterfaceComposite) (deref jsize_AnimationInterfaceFactoryInterfaceComposite))
    (AnimationInterfaceFactoryInterfaceComposite__init_1 (deref this) p_basicAnimationInterfaceFactoryInterfaceArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationInterfaceFactoryInterfaceComposite__m_getInstance_1__pI i64 i64 -> i64
fn AnimationInterfaceFactoryInterfaceComposite__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
# jsig AnimationInterfaceFactoryInterfaceComposite__m_getAnimationInterfaceFactoryInterfaceArray_0 i64 -> i64
fn AnimationInterfaceFactoryInterfaceComposite__m_getAnimationInterfaceFactoryInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (AnimationInterfaceFactoryInterfaceComposite__uget_animationInterfaceFactoryInterfaceArray this)
# jsig AnimationInterfaceFactoryInterfaceComposite__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn AnimationInterfaceFactoryInterfaceComposite__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

