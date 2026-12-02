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
# jclass NoGyroSensor extends AllBinaryOrientationSensor implements AllBinarySensorListener
global NoGyroSensor__sinit = 0:i64
# jsig NoGyroSensor__clinit -> i64
fn NoGyroSensor__clinit ()
    returning i64
    if ((deref NoGyroSensor__sinit) != 0:i64)
        return 0:i64
    NoGyroSensor__sinit = 1:i64
    (AllBinaryOrientationSensor__clinit)
    return 0:i64
# jsig NoGyroSensor__initFields i64 -> i64
fn NoGyroSensor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoGyroSensor__init_0 i64 -> i64
fn NoGyroSensor__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryOrientationSensor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoGyroSensor__initFields this)
    (jm_putF_3__hSOS (NoGyroSensor__uget_logUtil this) (jgetf_START (NoGyroSensor__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (NoGyroSensor__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoGyroSensor__new_0 -> i64
fn NoGyroSensor__new_0 ()
    returning i64
    (NoGyroSensor__clinit)
    local this : i64 = (jnew (deref jcid_NoGyroSensor) (deref jsize_NoGyroSensor))
    (NoGyroSensor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoGyroSensor__m_getOrientation_0 i64 -> i64
fn NoGyroSensor__m_getOrientation_0 (this)
    returning i64
    let this = (jI this)
    return (Orientation__sget_NONE)
# jsig NoGyroSensor__m_onSensorChange_0 i64 -> i64
fn NoGyroSensor__m_onSensorChange_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

