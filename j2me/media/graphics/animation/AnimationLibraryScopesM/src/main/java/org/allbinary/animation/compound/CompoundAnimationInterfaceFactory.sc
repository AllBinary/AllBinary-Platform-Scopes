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
# jpackage org.allbinary.animation.compound
# jclass CompoundAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield CompoundAnimationInterfaceFactory basicAnimationInterfaceFactoryInterfaceArrayP animationBehaviorFactory
global CompoundAnimationInterfaceFactory__sinit = 0:i64
# jsig CompoundAnimationInterfaceFactory__clinit -> i64
fn CompoundAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref CompoundAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    CompoundAnimationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CompoundAnimationInterfaceFactory__initFields i64 -> i64
fn CompoundAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CompoundAnimationInterfaceFactory__init_2 i64 i64 i64 -> i64
fn CompoundAnimationInterfaceFactory__init_2 (this p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let this = (jI this)
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    local l_basicAnimationInterfaceFactoryInterfaceArray : i64 = p_basicAnimationInterfaceFactoryInterfaceArray
    local l_animationBehaviorFactory : i64 = p_animationBehaviorFactory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompoundAnimationInterfaceFactory__initFields this)
    (CompoundAnimationInterfaceFactory__uset_basicAnimationInterfaceFactoryInterfaceArrayP this (deref l_basicAnimationInterfaceFactoryInterfaceArray))
    (CompoundAnimationInterfaceFactory__uset_animationBehaviorFactory this (deref l_animationBehaviorFactory))
    return 0:i64
# jsig CompoundAnimationInterfaceFactory__new_2 i64 i64 -> i64
fn CompoundAnimationInterfaceFactory__new_2 (p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    returning i64
    let p_basicAnimationInterfaceFactoryInterfaceArray = (jI p_basicAnimationInterfaceFactoryInterfaceArray)
    let p_animationBehaviorFactory = (jI p_animationBehaviorFactory)
    (CompoundAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_CompoundAnimationInterfaceFactory) (deref jsize_CompoundAnimationInterfaceFactory))
    (CompoundAnimationInterfaceFactory__init_2 (deref this) p_basicAnimationInterfaceFactoryInterfaceArray p_animationBehaviorFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompoundAnimationInterfaceFactory__m_getInstance_1__pI i64 i64 -> i64
fn CompoundAnimationInterfaceFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    local l_size : i64 = (jr_alen (CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP this))
    local l_animationInterfaceArray : i64 = (jm_createArray_1__hI this (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67160 : bool = true
    loop ()
        if (not (deref jfirst_N67160))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67160 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_animationInterfaceArray) (deref l_index) (jm_getInstance_1__hI (jr_aget (CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP this) (deref l_index)) (deref l_instanceId)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_createAnimation_1__hA__xAnimationA this (deref l_animationInterfaceArray))
# jsig CompoundAnimationInterfaceFactory__m_createArray_1__pI i64 i64 -> i64
fn CompoundAnimationInterfaceFactory__m_createArray_1__pI (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    return (jgetf_EMPTY_ARRAY (NullAnimationFactory__s_getFactoryInstance_0))
# jsig CompoundAnimationInterfaceFactory__m_createAnimation_1__pA__xAnimationA i64 i64 -> i64
fn CompoundAnimationInterfaceFactory__m_createAnimation_1__pA__xAnimationA (this p_animationInterfaceArray)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    return (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64)
# jsig CompoundAnimationInterfaceFactory__m_getBasicAnimationInterfaceFactoryInterfaceArray_0 i64 -> i64
fn CompoundAnimationInterfaceFactory__m_getBasicAnimationInterfaceFactoryInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP this)
# jsig CompoundAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn CompoundAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    local l_size : i64 = (jr_alen (CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP this))
    local l_index : i64 = 0:i64
    local jfirst_N67688 : bool = true
    loop ()
        if (not (deref jfirst_N67688))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67688 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_setInitialScale_1__hO__xScaleProperties (jr_aget (CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP this) (deref l_index)) (deref l_scaleProperties))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

