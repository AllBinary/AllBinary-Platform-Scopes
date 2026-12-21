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
# jpackage org.allbinary.animation.vector
# jclass LineAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
# jfield LineAnimationFactory basicColor
global LineAnimationFactory__sinit = 0:i64
# jsig LineAnimationFactory__clinit -> i64
fn LineAnimationFactory__clinit ()
    returning i64
    if ((deref LineAnimationFactory__sinit) != 0:i64)
        return 0:i64
    LineAnimationFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LineAnimationFactory__initFields i64 -> i64
fn LineAnimationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LineAnimationFactory__init_1 i64 i64 -> i64
fn LineAnimationFactory__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineAnimationFactory__initFields this)
    (LineAnimationFactory__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig LineAnimationFactory__new_1 i64 -> i64
fn LineAnimationFactory__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (LineAnimationFactory__clinit)
    local this : i64 = (jnew (deref jcid_LineAnimationFactory) (deref jsize_LineAnimationFactory))
    (LineAnimationFactory__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LineAnimationFactory__m_getInstance_1__pI i64 i64 -> i64
fn LineAnimationFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return (LineAnimation__new_1 (LineAnimationFactory__uget_basicColor this))
# jsig LineAnimationFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn LineAnimationFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

