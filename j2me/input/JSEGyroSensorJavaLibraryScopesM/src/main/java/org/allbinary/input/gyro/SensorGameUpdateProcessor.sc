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
# jclass SensorGameUpdateProcessor extends Object
# jfield SensorGameUpdateProcessor inputSensor
global SensorGameUpdateProcessor__sinit = 0:i64
# jsig SensorGameUpdateProcessor__clinit -> i64
fn SensorGameUpdateProcessor__clinit ()
    returning i64
    if ((deref SensorGameUpdateProcessor__sinit) != 0:i64)
        return 0:i64
    SensorGameUpdateProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SensorGameUpdateProcessor__initFields i64 -> i64
fn SensorGameUpdateProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SensorGameUpdateProcessor__init_0 i64 -> i64
fn SensorGameUpdateProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SensorGameUpdateProcessor__initFields this)
# jsig SensorGameUpdateProcessor__new_0 -> i64
fn SensorGameUpdateProcessor__new_0 ()
    returning i64
    (SensorGameUpdateProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SensorGameUpdateProcessor) (deref jsize_SensorGameUpdateProcessor))
    (SensorGameUpdateProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SensorGameUpdateProcessor__m_setInputSensor_1__pO__xAllBinarySensor i64 i64 -> i64
fn SensorGameUpdateProcessor__m_setInputSensor_1__pO__xAllBinarySensor (this p_inputSensor)
    returning i64
    let this = (jI this)
    let p_inputSensor = (jI p_inputSensor)
    local l_inputSensor : i64 = p_inputSensor
    (SensorGameUpdateProcessor__uset_inputSensor this (deref l_inputSensor))
    return 0:i64
# jsig SensorGameUpdateProcessor__m_getInputSensor_0 i64 -> i64
fn SensorGameUpdateProcessor__m_getInputSensor_0 (this)
    returning i64
    let this = (jI this)
    return (SensorGameUpdateProcessor__uget_inputSensor this)
# jsig SensorGameUpdateProcessor__m_process_1__pO__xAny i64 i64 -> i64
fn SensorGameUpdateProcessor__m_process_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return 0:i64
# jsig SensorGameUpdateProcessor__m_sendNotifications_1__pO__xAny i64 i64 -> i64
fn SensorGameUpdateProcessor__m_sendNotifications_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return 0:i64
# jsig SensorGameUpdateProcessor__m_isAnySensor_0 i64 -> i64
fn SensorGameUpdateProcessor__m_isAnySensor_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((SensorGameUpdateProcessor__uget_inputSensor this) == (NoAllBinarySensor__s_getInstance_0))))
        return 0:i64
    else
        return 1:i64
# jsig SensorGameUpdateProcessor__m_setNoSensors_0 i64 -> i64
fn SensorGameUpdateProcessor__m_setNoSensors_0 (this)
    returning i64
    let this = (jI this)
    (jm_setCompleteMotionGestureInputEventListener_1__hU (GyroSensorFactory__s_getInstance_0) (NoCompleteMotionGestureInputEventListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCompleteMotionGestureInputEventListener_1__hU (AccelerometerSensorFactory__s_getInstance_0) (NoCompleteMotionGestureInputEventListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInputSensor_1__hU this (NoAllBinarySensor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

