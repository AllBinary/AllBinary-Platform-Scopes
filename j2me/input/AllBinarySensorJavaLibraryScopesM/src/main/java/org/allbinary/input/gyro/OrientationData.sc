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
# jclass OrientationData extends Object
# jfield OrientationData ORIENTATION_SENSOR_INPUT ORIENTATION_TYPE
global OrientationData__sinit = 0:i64
global OrientationData__sv_SINGLETON = 0:i64
# jsig OrientationData__sget_SINGLETON -> i64
fn OrientationData__sget_SINGLETON ()
    returning i64
    (OrientationData__clinit)
    return (deref OrientationData__sv_SINGLETON)
# jsig OrientationData__sset_SINGLETON i64 -> i64
fn OrientationData__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (OrientationData__clinit)
    OrientationData__sv_SINGLETON = v
    return v
# jsig OrientationData__clinit -> i64
fn OrientationData__clinit ()
    returning i64
    if ((deref OrientationData__sinit) != 0:i64)
        return 0:i64
    OrientationData__sinit = 1:i64
    (Object__clinit)
    OrientationData__sv_SINGLETON = (OrientationData__new_0)
    return 0:i64
# jsig OrientationData__initFields i64 -> i64
fn OrientationData__initFields (this)
    returning i64
    let this = (jI this)
    (OrientationData__uset_ORIENTATION_SENSOR_INPUT this (jr_str "Orientation Sensor Input"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationData__uset_ORIENTATION_TYPE this (jr_str "Orientation Type"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrientationData__init_0 i64 -> i64
fn OrientationData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationData__initFields this)
    return 0:i64
# jsig OrientationData__new_0 -> i64
fn OrientationData__new_0 ()
    returning i64
    (OrientationData__clinit)
    local this : i64 = (jnew (deref jcid_OrientationData) (deref jsize_OrientationData))
    (OrientationData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrientationData__s_getInstance_0 -> i64
fn OrientationData__s_getInstance_0 ()
    returning i64
    (OrientationData__clinit)
    return (OrientationData__sget_SINGLETON)

