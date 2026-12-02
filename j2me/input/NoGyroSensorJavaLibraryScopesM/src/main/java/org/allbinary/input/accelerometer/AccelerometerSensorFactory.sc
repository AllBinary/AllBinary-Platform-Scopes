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
# jpackage org.allbinary.input.accelerometer
# jclass AccelerometerSensorFactory extends Object
global AccelerometerSensorFactory__sinit = 0:i64
global AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor = 0:i64
# jsig AccelerometerSensorFactory__sget_allBinaryAccelerometerSensor -> i64
fn AccelerometerSensorFactory__sget_allBinaryAccelerometerSensor ()
    returning i64
    (AccelerometerSensorFactory__clinit)
    return (deref AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor)
# jsig AccelerometerSensorFactory__sset_allBinaryAccelerometerSensor i64 -> i64
fn AccelerometerSensorFactory__sset_allBinaryAccelerometerSensor (v)
    returning i64
    let v = (jI v)
    (AccelerometerSensorFactory__clinit)
    AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor = v
    return v
# jsig AccelerometerSensorFactory__clinit -> i64
fn AccelerometerSensorFactory__clinit ()
    returning i64
    if ((deref AccelerometerSensorFactory__sinit) != 0:i64)
        return 0:i64
    AccelerometerSensorFactory__sinit = 1:i64
    (Object__clinit)
    AccelerometerSensorFactory__sv_allBinaryAccelerometerSensor = (AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR)
    return 0:i64
# jsig AccelerometerSensorFactory__initFields i64 -> i64
fn AccelerometerSensorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AccelerometerSensorFactory__init_0 i64 -> i64
fn AccelerometerSensorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AccelerometerSensorFactory__initFields this)
# jsig AccelerometerSensorFactory__new_0 -> i64
fn AccelerometerSensorFactory__new_0 ()
    returning i64
    (AccelerometerSensorFactory__clinit)
    local this : i64 = (jnew (deref jcid_AccelerometerSensorFactory) (deref jsize_AccelerometerSensorFactory))
    (AccelerometerSensorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AccelerometerSensorFactory__s_init_0 -> i64
fn AccelerometerSensorFactory__s_init_0 ()
    returning i64
    (AccelerometerSensorFactory__clinit)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sensorFeatureFactory : i64 = (SensorFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_ORIENTATION_SENSORS (deref l_sensorFeatureFactory))))
        (jthrow (Exception__new_1 (jr_str "No Orientation Sensors")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_SIMULATED_ORIENTATION_SENSORS (deref l_sensorFeatureFactory))))
            (jthrow (Exception__new_1 (jr_str "No Simulation Sensors")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_NO_ORIENTATION (deref l_sensorFeatureFactory))))
                (AccelerometerSensorFactory__sset_allBinaryAccelerometerSensor (NoAccelerometerSensor__new_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_str "Not Such SensorFeature")))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig AccelerometerSensorFactory__s_getInstance_0 -> i64
fn AccelerometerSensorFactory__s_getInstance_0 ()
    returning i64
    (AccelerometerSensorFactory__clinit)
    return (AccelerometerSensorFactory__sget_allBinaryAccelerometerSensor)

