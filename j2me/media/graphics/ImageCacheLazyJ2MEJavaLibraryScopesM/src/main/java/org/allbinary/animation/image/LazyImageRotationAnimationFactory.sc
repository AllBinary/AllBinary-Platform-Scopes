#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.animation.image
# jclass LazyImageRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield LazyImageRotationAnimationFactory layoutIndex animationInterfaceFactoryInterface scaleProperties
global LazyImageRotationAnimationFactory__sinit = 0:i64
# jsig LazyImageRotationAnimationFactory__clinit -> i64
fn LazyImageRotationAnimationFactory__clinit ()
    returning i64
    if ((deref LazyImageRotationAnimationFactory__sinit) != 0:i64)
        return 0:i64
    LazyImageRotationAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LazyImageRotationAnimationFactory__initFields i64 -> i64
fn LazyImageRotationAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LazyImageRotationAnimationFactory__uset_scaleProperties this (ScaleProperties__sget_instance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LazyImageRotationAnimationFactory__init_3 i64 i64 i64 i64 -> i64
fn LazyImageRotationAnimationFactory__init_3 (this p_layoutIndex p_associatedLazyAnimationId p_animationInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_layoutIndex = (jI p_layoutIndex)
    let p_associatedLazyAnimationId = (jI p_associatedLazyAnimationId)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    local l_layoutIndex : i64 = p_layoutIndex
    local l_associatedLazyAnimationId : i64 = p_associatedLazyAnimationId
    local l_animationInterfaceFactoryInterface : i64 = p_animationInterfaceFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LazyImageRotationAnimationFactory__initFields this)
    (LazyImageRotationAnimationFactory__uset_layoutIndex this (deref l_layoutIndex))
    (LazyImageRotationAnimationFactory__uset_animationInterfaceFactoryInterface this (deref l_animationInterfaceFactoryInterface))
    (jsetf_hasAnyLazyAnimationFactories (ImageCacheFactory__s_getInstance_0) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_animationBehaviorFactory (LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface this)) == (AnimationBehaviorFactory__s_getInstance_0))))
        (ForcedLogUtil__s_log_2__hSO (jr_str "Using default AnimationBehaviorFactory with IndexedAnimationFactory") this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig LazyImageRotationAnimationFactory__new_3 i64 i64 i64 -> i64
fn LazyImageRotationAnimationFactory__new_3 (p_layoutIndex p_associatedLazyAnimationId p_animationInterfaceFactoryInterface)
    returning i64
    let p_layoutIndex = (jI p_layoutIndex)
    let p_associatedLazyAnimationId = (jI p_associatedLazyAnimationId)
    let p_animationInterfaceFactoryInterface = (jI p_animationInterfaceFactoryInterface)
    (LazyImageRotationAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_LazyImageRotationAnimationFactory) (deref jsize_LazyImageRotationAnimationFactory))
    (LazyImageRotationAnimationFactory__init_3 (deref this) p_layoutIndex p_associatedLazyAnimationId p_animationInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LazyImageRotationAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn LazyImageRotationAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    if (jt (jm_isReady_0 (jm_getImage_0 (LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface this))))
        (jm_setInitialScale_1__hO (LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface this) (LazyImageRotationAnimationFactory__uget_scaleProperties this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getInstance_1__hI (LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface this) (deref l_instanceId))
    else
        return (LazyImageRotationAnimation__new_5 (LazyImageRotationAnimationFactory__uget_layoutIndex this) (deref l_instanceId) (LazyImageRotationAnimationFactory__uget_scaleProperties this) (LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface this) (jm_getOrCreateInstance_0 (jgetf_animationBehaviorFactory (LazyImageRotationAnimationFactory__uget_animationInterfaceFactoryInterface this))))
# jsig LazyImageRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn LazyImageRotationAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    (LazyImageRotationAnimationFactory__uset_scaleProperties this (deref l_scaleProperties))
    return 0:i64

