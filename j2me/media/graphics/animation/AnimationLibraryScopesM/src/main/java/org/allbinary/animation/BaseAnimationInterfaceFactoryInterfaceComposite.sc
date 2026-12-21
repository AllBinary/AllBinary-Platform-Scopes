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
# jclass BaseAnimationInterfaceFactoryInterfaceComposite extends Object implements AnimationInterfaceFactoryInterface
# jfield BaseAnimationInterfaceFactoryInterfaceComposite basicAnimationInterfaceFactoryInterfaceArray
global BaseAnimationInterfaceFactoryInterfaceComposite__sinit = 0:i64
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__clinit -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__clinit ()
    returning i64
    if ((deref BaseAnimationInterfaceFactoryInterfaceComposite__sinit) != 0:i64)
        return 0:i64
    BaseAnimationInterfaceFactoryInterfaceComposite__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__initFields i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__init_1 i64 i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__init_1 (this p_basicAnimationInterfaceFactoryInterfaceArray)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseAnimationInterfaceFactoryInterfaceComposite__initFields this)
    (BaseAnimationInterfaceFactoryInterfaceComposite__uset_basicAnimationInterfaceFactoryInterfaceArray this (deref l_basicAnimationInterfaceFactoryInterfaceArray))
    return 0:i64
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__new_1 i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__new_1 (p_basicAnimationInterfaceFactoryInterfaceArray)
    returning i64
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    (BaseAnimationInterfaceFactoryInterfaceComposite__clinit)
    local this : i64 = (jnew (deref jcid_BaseAnimationInterfaceFactoryInterfaceComposite) (deref jsize_BaseAnimationInterfaceFactoryInterfaceComposite))
    (BaseAnimationInterfaceFactoryInterfaceComposite__init_1 (deref this) p_basicAnimationInterfaceFactoryInterfaceArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__m_getInstance_1__pI i64 i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__m_getBasicAnimationInterfaceFactoryInterfaceArray_0 i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__m_getBasicAnimationInterfaceFactoryInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (BaseAnimationInterfaceFactoryInterfaceComposite__uget_basicAnimationInterfaceFactoryInterfaceArray this)
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__m_setBasicAnimationInterfaceFactoryInterfaceArray_1__pA__xBasicAnimationInterfaceFactoryInterfaceA i64 i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__m_setBasicAnimationInterfaceFactoryInterfaceArray_1__pA__xBasicAnimationInterfaceFactoryInterfaceA (this p_basicAnimationInterfaceFactoryInterfaceArray)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    (BaseAnimationInterfaceFactoryInterfaceComposite__uset_basicAnimationInterfaceFactoryInterfaceArray this (deref l_basicAnimationInterfaceFactoryInterfaceArray))
    return 0:i64
# jsig BaseAnimationInterfaceFactoryInterfaceComposite__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn BaseAnimationInterfaceFactoryInterfaceComposite__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

