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
# jpackage org.allbinary.input.gyro
# jclass AccelerometerSensorUpdateProcessor extends Processor
global AccelerometerSensorUpdateProcessor__sinit = 0:i64
# jsig AccelerometerSensorUpdateProcessor__clinit -> i64
fn AccelerometerSensorUpdateProcessor__clinit ()
    returning i64
    if ((deref AccelerometerSensorUpdateProcessor__sinit) != 0:i64)
        return 0:i64
    AccelerometerSensorUpdateProcessor__sinit = 1:i64
    (Processor__clinit)
    return 0:i64
# jsig AccelerometerSensorUpdateProcessor__initFields i64 -> i64
fn AccelerometerSensorUpdateProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AccelerometerSensorUpdateProcessor__init_0 i64 -> i64
fn AccelerometerSensorUpdateProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Processor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AccelerometerSensorUpdateProcessor__initFields this)
# jsig AccelerometerSensorUpdateProcessor__new_0 -> i64
fn AccelerometerSensorUpdateProcessor__new_0 ()
    returning i64
    (AccelerometerSensorUpdateProcessor__clinit)
    local this : i64 = (jnew (deref jcid_AccelerometerSensorUpdateProcessor) (deref jsize_AccelerometerSensorUpdateProcessor))
    (AccelerometerSensorUpdateProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AccelerometerSensorUpdateProcessor__m_process_0 i64 -> i64
fn AccelerometerSensorUpdateProcessor__m_process_0 (this)
    returning i64
    let this = (jI this)
    local l_sensorFeatureFactory : i64 = (SensorFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_ORIENTATION_SENSORS (deref l_sensorFeatureFactory))))
        (jm_setCompleteMotionGestureInputEventListener_1__hO__xSingleKeyPressGameKeyFromMotionGestureEventListener (AccelerometerSensorFactory__s_getInstance_0) (SingleKeyPressGameKeyFromMotionGestureEventListener__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SIMULATED_ORIENTATION_SENSORS (deref l_sensorFeatureFactory))))
            (jm_setCompleteMotionGestureInputEventListener_1__hO__xSingleKeyPressGameKeyFromMotionGestureEventListener (AccelerometerSensorFactory__s_getInstance_0) (SingleKeyPressGameKeyFromMotionGestureEventListener__new_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_NO_ORIENTATION (deref l_sensorFeatureFactory))))
                (jm_setCompleteMotionGestureInputEventListener_1__hU (AccelerometerSensorFactory__s_getInstance_0) (NoCompleteMotionGestureInputEventListener__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_str "Sensor Feature Not Set")))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64

