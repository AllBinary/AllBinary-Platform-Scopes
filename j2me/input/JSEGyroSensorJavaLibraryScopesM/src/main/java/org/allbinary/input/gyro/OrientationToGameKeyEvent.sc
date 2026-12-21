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
# jclass OrientationToGameKeyEvent extends Object
# jfield OrientationToGameKeyEvent allBinaryGyroSensor MIN
global OrientationToGameKeyEvent__sinit = 0:i64
# jsig OrientationToGameKeyEvent__clinit -> i64
fn OrientationToGameKeyEvent__clinit ()
    returning i64
    if ((deref OrientationToGameKeyEvent__sinit) != 0:i64)
        return 0:i64
    OrientationToGameKeyEvent__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OrientationToGameKeyEvent__initFields i64 -> i64
fn OrientationToGameKeyEvent__initFields (this)
    returning i64
    let this = (jI this)
    (OrientationToGameKeyEvent__uset_MIN this 15:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrientationToGameKeyEvent__init_0 i64 -> i64
fn OrientationToGameKeyEvent__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationToGameKeyEvent__initFields this)
    if (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_NO_ORIENTATION (SensorFeatureFactory__s_getInstance_0))))
        (OrientationToGameKeyEvent__uset_allBinaryGyroSensor this (NoGyroSensor__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_str "Not Such Feature")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OrientationToGameKeyEvent__new_0 -> i64
fn OrientationToGameKeyEvent__new_0 ()
    returning i64
    (OrientationToGameKeyEvent__clinit)
    local this : i64 = (jnew (deref jcid_OrientationToGameKeyEvent) (deref jsize_OrientationToGameKeyEvent))
    (OrientationToGameKeyEvent__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrientationToGameKeyEvent__m_setAllBinaryGyroSensor_1__pO__xAllBinaryOrientationSensor i64 i64 -> i64
fn OrientationToGameKeyEvent__m_setAllBinaryGyroSensor_1__pO__xAllBinaryOrientationSensor (this p_allBinaryGyroSensor)
    returning i64
    let this = (jI this)
    let p_allBinaryGyroSensor = (jI p_allBinaryGyroSensor)
    local l_allBinaryGyroSensor : i64 = p_allBinaryGyroSensor
    (OrientationToGameKeyEvent__uset_allBinaryGyroSensor this (deref l_allBinaryGyroSensor))
    return 0:i64
# jsig OrientationToGameKeyEvent__m_getAllBinaryGyroSensor_0 i64 -> i64
fn OrientationToGameKeyEvent__m_getAllBinaryGyroSensor_0 (this)
    returning i64
    let this = (jI this)
    return (OrientationToGameKeyEvent__uget_allBinaryGyroSensor this)
# jsig OrientationToGameKeyEvent__m_process_0 i64 -> i64
fn OrientationToGameKeyEvent__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrientationToGameKeyEvent__m_updateGameKeyEvents_4__pOIII__xOrientation_int_int_int i64 i64 i64 i64 i64 -> i64
fn OrientationToGameKeyEvent__m_updateGameKeyEvents_4__pOIII__xOrientation_int_int_int (this p_orientation p_yaw p_pitch p_roll)
    returning i64
    let this = (jI this)
    let p_orientation = (jI p_orientation)
    let p_yaw = (jI p_yaw)
    let p_pitch = (jI p_pitch)
    let p_roll = (jI p_roll)
    local l_orientation : i64 = p_orientation
    local l_yaw : i64 = p_yaw
    local l_pitch : i64 = p_pitch
    local l_roll : i64 = p_roll
    return 0:i64

