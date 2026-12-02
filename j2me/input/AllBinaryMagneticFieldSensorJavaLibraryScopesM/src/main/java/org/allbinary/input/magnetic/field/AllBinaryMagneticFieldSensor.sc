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
# jclass AllBinaryMagneticFieldSensor extends AllBinarySensor
global AllBinaryMagneticFieldSensor__sinit = 0:i64
# jsig AllBinaryMagneticFieldSensor__clinit -> i64
fn AllBinaryMagneticFieldSensor__clinit ()
    returning i64
    if ((deref AllBinaryMagneticFieldSensor__sinit) != 0:i64)
        return 0:i64
    AllBinaryMagneticFieldSensor__sinit = 1:i64
    (AllBinarySensor__clinit)
    return 0:i64
# jsig AllBinaryMagneticFieldSensor__initFields i64 -> i64
fn AllBinaryMagneticFieldSensor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryMagneticFieldSensor__init_0 i64 -> i64
fn AllBinaryMagneticFieldSensor__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinarySensor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryMagneticFieldSensor__initFields this)
    return 0:i64
# jsig AllBinaryMagneticFieldSensor__new_0 -> i64
fn AllBinaryMagneticFieldSensor__new_0 ()
    returning i64
    (AllBinaryMagneticFieldSensor__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryMagneticFieldSensor) (deref jsize_AllBinaryMagneticFieldSensor))
    (AllBinaryMagneticFieldSensor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

