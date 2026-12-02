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
# jclass GyroSensorFactory extends Object
global GyroSensorFactory__sinit = 0:i64
global GyroSensorFactory__sv_allBinaryGyroSensor = 0:i64
# jsig GyroSensorFactory__sget_allBinaryGyroSensor -> i64
fn GyroSensorFactory__sget_allBinaryGyroSensor ()
    returning i64
    (GyroSensorFactory__clinit)
    return (deref GyroSensorFactory__sv_allBinaryGyroSensor)
# jsig GyroSensorFactory__sset_allBinaryGyroSensor i64 -> i64
fn GyroSensorFactory__sset_allBinaryGyroSensor (v)
    returning i64
    let v = (jI v)
    (GyroSensorFactory__clinit)
    GyroSensorFactory__sv_allBinaryGyroSensor = v
    return v
# jsig GyroSensorFactory__clinit -> i64
fn GyroSensorFactory__clinit ()
    returning i64
    if ((deref GyroSensorFactory__sinit) != 0:i64)
        return 0:i64
    GyroSensorFactory__sinit = 1:i64
    (Object__clinit)
    GyroSensorFactory__sv_allBinaryGyroSensor = (AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR)
    return 0:i64
# jsig GyroSensorFactory__initFields i64 -> i64
fn GyroSensorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GyroSensorFactory__init_0 i64 -> i64
fn GyroSensorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GyroSensorFactory__initFields this)
# jsig GyroSensorFactory__new_0 -> i64
fn GyroSensorFactory__new_0 ()
    returning i64
    (GyroSensorFactory__clinit)
    local this : i64 = (jnew (deref jcid_GyroSensorFactory) (deref jsize_GyroSensorFactory))
    (GyroSensorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GyroSensorFactory__s_init_0 -> i64
fn GyroSensorFactory__s_init_0 ()
    returning i64
    (GyroSensorFactory__clinit)
    (GyroSensorFactory__sset_allBinaryGyroSensor (NoGyroSensor__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GyroSensorFactory__s_getInstance_0 -> i64
fn GyroSensorFactory__s_getInstance_0 ()
    returning i64
    (GyroSensorFactory__clinit)
    return (GyroSensorFactory__sget_allBinaryGyroSensor)

