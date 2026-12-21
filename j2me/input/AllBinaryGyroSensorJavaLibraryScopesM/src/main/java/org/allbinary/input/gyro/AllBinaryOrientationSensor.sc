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
# jclass AllBinaryOrientationSensor extends AllBinarySensor
# jfield AllBinaryOrientationSensor sensorDataFloatArray listener
global AllBinaryOrientationSensor__sinit = 0:i64
global AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR = 0:i64
# jsig AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR -> i64
fn AllBinaryOrientationSensor__sget_NULL_ALLBINARY_ORIENTATION_SENSOR ()
    returning i64
    (AllBinaryOrientationSensor__clinit)
    return (deref AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR)
# jsig AllBinaryOrientationSensor__sset_NULL_ALLBINARY_ORIENTATION_SENSOR i64 -> i64
fn AllBinaryOrientationSensor__sset_NULL_ALLBINARY_ORIENTATION_SENSOR (v)
    returning i64
    let v = (jI v)
    (AllBinaryOrientationSensor__clinit)
    AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR = v
    return v
# jsig AllBinaryOrientationSensor__clinit -> i64
fn AllBinaryOrientationSensor__clinit ()
    returning i64
    if ((deref AllBinaryOrientationSensor__sinit) != 0:i64)
        return 0:i64
    AllBinaryOrientationSensor__sinit = 1:i64
    (AllBinarySensor__clinit)
    AllBinaryOrientationSensor__sv_NULL_ALLBINARY_ORIENTATION_SENSOR = (AllBinaryOrientationSensor__new_0)
    return 0:i64
# jsig AllBinaryOrientationSensor__initFields i64 -> i64
fn AllBinaryOrientationSensor__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryOrientationSensor__uset_sensorDataFloatArray this (PrimitiveFloatUtil__s_getArrayInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryOrientationSensor__uset_listener this (NoCompleteMotionGestureInputEventListener__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryOrientationSensor__m_setCompleteMotionGestureInputEventListener_1__pO__xCompleteMotionGestureInputEventListenerInterface i64 i64 -> i64
fn AllBinaryOrientationSensor__m_setCompleteMotionGestureInputEventListener_1__pO__xCompleteMotionGestureInputEventListenerInterface (this p_completeMotionGestureInputEventListenerInterface)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEventListenerInterface = (jI p_completeMotionGestureInputEventListenerInterface)
    local l_completeMotionGestureInputEventListenerInterface : i64 = p_completeMotionGestureInputEventListenerInterface
    (AllBinaryOrientationSensor__uset_listener this (deref l_completeMotionGestureInputEventListenerInterface))
    return 0:i64
# jsig AllBinaryOrientationSensor__init_0 i64 -> i64
fn AllBinaryOrientationSensor__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinarySensor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryOrientationSensor__initFields this)
    return 0:i64
# jsig AllBinaryOrientationSensor__new_0 -> i64
fn AllBinaryOrientationSensor__new_0 ()
    returning i64
    (AllBinaryOrientationSensor__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryOrientationSensor) (deref jsize_AllBinaryOrientationSensor))
    (AllBinaryOrientationSensor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryOrientationSensor__m_getOrientation_0 i64 -> i64
fn AllBinaryOrientationSensor__m_getOrientation_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (AllBinaryOrientationSensor__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

