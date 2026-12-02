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
# jpackage org.allbinary.input.magnetic.field
# jclass NoMagneticFieldSensor extends AllBinaryMagneticFieldSensor implements AllBinarySensorListener
global NoMagneticFieldSensor__sinit = 0:i64
# jsig NoMagneticFieldSensor__clinit -> i64
fn NoMagneticFieldSensor__clinit ()
    returning i64
    if ((deref NoMagneticFieldSensor__sinit) != 0:i64)
        return 0:i64
    NoMagneticFieldSensor__sinit = 1:i64
    (AllBinaryMagneticFieldSensor__clinit)
    return 0:i64
# jsig NoMagneticFieldSensor__initFields i64 -> i64
fn NoMagneticFieldSensor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoMagneticFieldSensor__init_0 i64 -> i64
fn NoMagneticFieldSensor__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryMagneticFieldSensor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoMagneticFieldSensor__initFields this)
# jsig NoMagneticFieldSensor__new_0 -> i64
fn NoMagneticFieldSensor__new_0 ()
    returning i64
    (NoMagneticFieldSensor__clinit)
    local this : i64 = (jnew (deref jcid_NoMagneticFieldSensor) (deref jsize_NoMagneticFieldSensor))
    (NoMagneticFieldSensor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoMagneticFieldSensor__m_getOrientation_0 i64 -> i64
fn NoMagneticFieldSensor__m_getOrientation_0 (this)
    returning i64
    let this = (jI this)
    return (Orientation__sget_NONE)
# jsig NoMagneticFieldSensor__m_onSensorChange_0 i64 -> i64
fn NoMagneticFieldSensor__m_onSensorChange_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

