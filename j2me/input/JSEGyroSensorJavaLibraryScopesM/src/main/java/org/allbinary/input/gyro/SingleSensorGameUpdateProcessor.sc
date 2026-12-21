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
# jclass SingleSensorGameUpdateProcessor extends SensorGameUpdateProcessor
# jfield SingleSensorGameUpdateProcessor accelerometerSensorUpdateProcessor gyroSensorUpdateProcessor
global SingleSensorGameUpdateProcessor__sinit = 0:i64
# jsig SingleSensorGameUpdateProcessor__clinit -> i64
fn SingleSensorGameUpdateProcessor__clinit ()
    returning i64
    if ((deref SingleSensorGameUpdateProcessor__sinit) != 0:i64)
        return 0:i64
    SingleSensorGameUpdateProcessor__sinit = 1:i64
    (SensorGameUpdateProcessor__clinit)
    return 0:i64
# jsig SingleSensorGameUpdateProcessor__initFields i64 -> i64
fn SingleSensorGameUpdateProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (SingleSensorGameUpdateProcessor__uset_accelerometerSensorUpdateProcessor this (AccelerometerSensorUpdateProcessor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SingleSensorGameUpdateProcessor__uset_gyroSensorUpdateProcessor this (GyroSensorUpdateProcessor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SingleSensorGameUpdateProcessor__init_0 i64 -> i64
fn SingleSensorGameUpdateProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (SensorGameUpdateProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SingleSensorGameUpdateProcessor__initFields this)
# jsig SingleSensorGameUpdateProcessor__new_0 -> i64
fn SingleSensorGameUpdateProcessor__new_0 ()
    returning i64
    (SingleSensorGameUpdateProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SingleSensorGameUpdateProcessor) (deref jsize_SingleSensorGameUpdateProcessor))
    (SingleSensorGameUpdateProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SingleSensorGameUpdateProcessor__m_process_1__pO__xAny i64 i64 -> i64
fn SingleSensorGameUpdateProcessor__m_process_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    (jm_setNoSensors_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SingleSensorGameUpdateProcessor__m_sendNotifications_1__pO__xAny i64 i64 -> i64
fn SingleSensorGameUpdateProcessor__m_sendNotifications_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return 0:i64

