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
# jpackage org.allbinary.game.health
# jclass HealthBarAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
global HealthBarAnimationInterfaceFactory__sinit = 0:i64
# jsig HealthBarAnimationInterfaceFactory__clinit -> i64
fn HealthBarAnimationInterfaceFactory__clinit ()
    returning i64
    if ((deref HealthBarAnimationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    HealthBarAnimationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HealthBarAnimationInterfaceFactory__initFields i64 -> i64
fn HealthBarAnimationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthBarAnimationInterfaceFactory__init_0 i64 -> i64
fn HealthBarAnimationInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HealthBarAnimationInterfaceFactory__initFields this)
    return 0:i64
# jsig HealthBarAnimationInterfaceFactory__new_0 -> i64
fn HealthBarAnimationInterfaceFactory__new_0 ()
    returning i64
    (HealthBarAnimationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_HealthBarAnimationInterfaceFactory) (deref jsize_HealthBarAnimationInterfaceFactory))
    (HealthBarAnimationInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthBarAnimationInterfaceFactory__m_getInstanceByLocation_2__pOI__xAllBinaryLayer_int i64 i64 i64 -> i64
fn HealthBarAnimationInterfaceFactory__m_getInstanceByLocation_2__pOI__xAllBinaryLayer_int (this p_layerInterface p_location)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_location = (jI p_location)
    local l_layerInterface : i64 = p_layerInterface
    local l_location : i64 = p_location
    return (HealthBarThreedAnimation__new_2 (deref l_layerInterface) (deref l_location))
# jsig HealthBarAnimationInterfaceFactory__m_getInstance_1__pI i64 i64 -> i64
fn HealthBarAnimationInterfaceFactory__m_getInstance_1__pI (this p_instanceId)
    returning i64
    let this = (jI this)
    let p_instanceId = (jI p_instanceId)
    local l_instanceId : i64 = p_instanceId
    return 0:i64
# jsig HealthBarAnimationInterfaceFactory__m_getInstanceAnimation_1__pO__xAnimation i64 i64 -> i64
fn HealthBarAnimationInterfaceFactory__m_getInstanceAnimation_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    return 0:i64
# jsig HealthBarAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties i64 i64 -> i64
fn HealthBarAnimationInterfaceFactory__m_setInitialScale_1__pO__xScaleProperties (this p_scaleProperties)
    returning i64
    let this = (jI this)
    let p_scaleProperties = (jI p_scaleProperties)
    local l_scaleProperties : i64 = p_scaleProperties
    return 0:i64

