#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass AdvancedRTSProperties extends Object
# jfield AdvancedRTSProperties shakeListener vibration duration waypointBehaviorBase
global AdvancedRTSProperties__sinit = 0:i64
# jsig AdvancedRTSProperties__clinit -> i64
fn AdvancedRTSProperties__clinit ()
    returning i64
    if ((deref AdvancedRTSProperties__sinit) != 0:i64)
        return 0:i64
    AdvancedRTSProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AdvancedRTSProperties__initFields i64 -> i64
fn AdvancedRTSProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdvancedRTSProperties__s_createPropertiesSimulated_0 -> i64
fn AdvancedRTSProperties__s_createPropertiesSimulated_0 ()
    returning i64
    (AdvancedRTSProperties__clinit)
    return (AdvancedRTSProperties__new_4 (NoShakeAnimationListener__sget_NO_SHAKE_ANIMATION_LISTENER) (AllBinaryNoVibration__sget_NO_VIBRATION) 0:i64 (WaypointBehaviorBase__new_0))
# jsig AdvancedRTSProperties__s_createProperties_0 -> i64
fn AdvancedRTSProperties__s_createProperties_0 ()
    returning i64
    (AdvancedRTSProperties__clinit)
    return (AdvancedRTSProperties__new_4 (ShakeAnimationListenerFactory__s_getInstance_0) (AllBinaryVibration__s_getInstance_0) (ji ((jm_intValue_0 (jm_getValue_0 (jgetf_VIBRATION (GameConfigurationCentral__s_getInstance_0)))) * 100:i64)) (WaypointBehaviorBase__new_0))
# jsig AdvancedRTSProperties__init_4 i64 i64 i64 i64 i64 -> i64
fn AdvancedRTSProperties__init_4 (this p_shakeListener p_vibration p_duration p_waypointBehaviorBase)
    returning i64
    let this = (jI this)
    let p_shakeListener = (jI p_shakeListener)
    let p_vibration = (jI p_vibration)
    let p_duration = (jI p_duration)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    local l_shakeListener : i64 = p_shakeListener
    local l_vibration : i64 = p_vibration
    local l_duration : i64 = p_duration
    local l_waypointBehaviorBase : i64 = p_waypointBehaviorBase
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdvancedRTSProperties__initFields this)
    (AdvancedRTSProperties__uset_shakeListener this (deref l_shakeListener))
    (AdvancedRTSProperties__uset_vibration this (deref l_vibration))
    (AdvancedRTSProperties__uset_duration this (deref l_duration))
    (AdvancedRTSProperties__uset_waypointBehaviorBase this (deref l_waypointBehaviorBase))
    return 0:i64
# jsig AdvancedRTSProperties__new_4 i64 i64 i64 i64 -> i64
fn AdvancedRTSProperties__new_4 (p_shakeListener p_vibration p_duration p_waypointBehaviorBase)
    returning i64
    let p_shakeListener = (jI p_shakeListener)
    let p_vibration = (jI p_vibration)
    let p_duration = (jI p_duration)
    let p_waypointBehaviorBase = (jI p_waypointBehaviorBase)
    (AdvancedRTSProperties__clinit)
    local this : i64 = (jnew (deref jcid_AdvancedRTSProperties) (deref jsize_AdvancedRTSProperties))
    (AdvancedRTSProperties__init_4 (deref this) p_shakeListener p_vibration p_duration p_waypointBehaviorBase)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

