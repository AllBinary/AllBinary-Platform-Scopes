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
# jpackage org.allbinary.game.configuration.feature
# jclass SensorFeatureFactory extends Object
# jfield SensorFeatureFactory NO_ORIENTATION ORIENTATION_SENSORS SIMULATED_ORIENTATION_SENSORS YAW YAW_MINUS_RIGHT_PLUS_LEFT YAW_MINUS_LEFT_PLUS_RIGHT PITCH ROLL
global SensorFeatureFactory__sinit = 0:i64
global SensorFeatureFactory__sv_instance = 0:i64
# jsig SensorFeatureFactory__sget_instance -> i64
fn SensorFeatureFactory__sget_instance ()
    returning i64
    (SensorFeatureFactory__clinit)
    return (deref SensorFeatureFactory__sv_instance)
# jsig SensorFeatureFactory__sset_instance i64 -> i64
fn SensorFeatureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SensorFeatureFactory__clinit)
    SensorFeatureFactory__sv_instance = v
    return v
# jsig SensorFeatureFactory__clinit -> i64
fn SensorFeatureFactory__clinit ()
    returning i64
    if ((deref SensorFeatureFactory__sinit) != 0:i64)
        return 0:i64
    SensorFeatureFactory__sinit = 1:i64
    (Object__clinit)
    SensorFeatureFactory__sv_instance = (SensorFeatureFactory__new_0)
    return 0:i64
# jsig SensorFeatureFactory__initFields i64 -> i64
fn SensorFeatureFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SensorFeatureFactory__uset_NO_ORIENTATION this (SensorFeature__new_1 (jr_str "No Orientation")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_ORIENTATION_SENSORS this (SensorFeature__new_1 (jr_str "Orientation Sensors")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_SIMULATED_ORIENTATION_SENSORS this (SensorFeature__new_1 (jr_str "Simulated Orientation Sensors")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_YAW this (SensorFeature__new_1 (jr_str "Yaw")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_YAW_MINUS_RIGHT_PLUS_LEFT this (SensorFeature__new_1 (jr_str "Yaw -Right +Left")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_YAW_MINUS_LEFT_PLUS_RIGHT this (SensorFeature__new_1 (jr_str "Yaw -Left +Right ")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_PITCH this (SensorFeature__new_1 (jr_str "Pitch")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__uset_ROLL this (SensorFeature__new_1 (jr_str "Roll")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SensorFeatureFactory__s_getInstance_0 -> i64
fn SensorFeatureFactory__s_getInstance_0 ()
    returning i64
    (SensorFeatureFactory__clinit)
    return (SensorFeatureFactory__sget_instance)
# jsig SensorFeatureFactory__init_0 i64 -> i64
fn SensorFeatureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SensorFeatureFactory__initFields this)
    return 0:i64
# jsig SensorFeatureFactory__new_0 -> i64
fn SensorFeatureFactory__new_0 ()
    returning i64
    (SensorFeatureFactory__clinit)
    local this : i64 = (jnew (deref jcid_SensorFeatureFactory) (deref jsize_SensorFeatureFactory))
    (SensorFeatureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

