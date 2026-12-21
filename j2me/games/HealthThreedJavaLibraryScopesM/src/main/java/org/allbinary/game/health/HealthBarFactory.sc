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
# jclass HealthBarFactory extends Object
global HealthBarFactory__sinit = 0:i64
# jsig HealthBarFactory__clinit -> i64
fn HealthBarFactory__clinit ()
    returning i64
    if ((deref HealthBarFactory__sinit) != 0:i64)
        return 0:i64
    HealthBarFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HealthBarFactory__initFields i64 -> i64
fn HealthBarFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealthBarFactory__init_0 i64 -> i64
fn HealthBarFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HealthBarFactory__initFields this)
# jsig HealthBarFactory__new_0 -> i64
fn HealthBarFactory__new_0 ()
    returning i64
    (HealthBarFactory__clinit)
    local this : i64 = (jnew (deref jcid_HealthBarFactory) (deref jsize_HealthBarFactory))
    (HealthBarFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealthBarFactory__m_getInstance_4__pOOII__xAllBinaryLayer_Health_int_int i64 i64 i64 i64 i64 -> i64
fn HealthBarFactory__m_getInstance_4__pOOII__xAllBinaryLayer_Health_int_int (this p_layerInterface p_healthInterface p_location p_direction)
    returning i64
    let this = (jI this)
    let p_layerInterface = (jI p_layerInterface)
    let p_healthInterface = (jI p_healthInterface)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    local l_layerInterface : i64 = p_layerInterface
    local l_healthInterface : i64 = p_healthInterface
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    if (jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0)))
        local l_featuredAnimationInterfaceFactoryInterfaceFactory : i64 = (FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_healthBarAnimationInterfaceFactory : i64 = (jm_get_1__hS (deref l_featuredAnimationInterfaceFactoryInterfaceFactory) (Health__sget_NAME))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (HealthBar__new_4 (deref l_layerInterface) (deref l_healthInterface) (jm_getInstanceByLocation_2__hOI__xAllBinaryLayer_int (deref l_healthBarAnimationInterfaceFactory) (deref l_layerInterface) (deref l_location)) (deref l_direction))
    else
        return (HealthBar__new_4 (deref l_layerInterface) (deref l_healthInterface) (HealthBarTwodAnimation__new_2 (deref l_layerInterface) (deref l_location)) (deref l_direction))

