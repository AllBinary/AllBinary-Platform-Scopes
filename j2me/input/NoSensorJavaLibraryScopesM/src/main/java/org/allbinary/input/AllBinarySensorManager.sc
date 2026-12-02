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
# jpackage org.allbinary.input
# jclass AllBinarySensorManager extends Object
# jfield AllBinarySensorManager logUtil commonStrings ORIENTATION_SENSOR_INPUT ORIENTATION_TYPE list
global AllBinarySensorManager__sinit = 0:i64
global AllBinarySensorManager__sv_instance = 0:i64
# jsig AllBinarySensorManager__sget_instance -> i64
fn AllBinarySensorManager__sget_instance ()
    returning i64
    (AllBinarySensorManager__clinit)
    return (deref AllBinarySensorManager__sv_instance)
# jsig AllBinarySensorManager__sset_instance i64 -> i64
fn AllBinarySensorManager__sset_instance (v)
    returning i64
    let v = (jI v)
    (AllBinarySensorManager__clinit)
    AllBinarySensorManager__sv_instance = v
    return v
# jsig AllBinarySensorManager__clinit -> i64
fn AllBinarySensorManager__clinit ()
    returning i64
    if ((deref AllBinarySensorManager__sinit) != 0:i64)
        return 0:i64
    AllBinarySensorManager__sinit = 1:i64
    (Object__clinit)
    AllBinarySensorManager__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig AllBinarySensorManager__initFields i64 -> i64
fn AllBinarySensorManager__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinarySensorManager__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensorManager__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensorManager__uset_ORIENTATION_SENSOR_INPUT this (jr_str "Orientation Sensor Input"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensorManager__uset_ORIENTATION_TYPE this (jr_str "Orientation Type"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensorManager__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySensorManager__s_getInstance_0 -> i64
fn AllBinarySensorManager__s_getInstance_0 ()
    returning i64
    (AllBinarySensorManager__clinit)
    if (jt (jb ((AllBinarySensorManager__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (AllBinarySensorManager__sset_instance (AllBinarySensorManager__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AllBinarySensorManager__sget_instance)
# jsig AllBinarySensorManager__init_0 i64 -> i64
fn AllBinarySensorManager__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensorManager__initFields this)
    loop ()
        (GyroSensorFactory__s_init_0)
        if ((deref jexc) != 0:i64)
            break;
        (AccelerometerSensorFactory__s_init_0)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (AllBinarySensorManager__uget_logUtil this) (jgetf_EXCEPTION (AllBinarySensorManager__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (AllBinarySensorManager__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySensorManager__new_0 -> i64
fn AllBinarySensorManager__new_0 ()
    returning i64
    (AllBinarySensorManager__clinit)
    local this : i64 = (jnew (deref jcid_AllBinarySensorManager) (deref jsize_AllBinarySensorManager))
    (AllBinarySensorManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinarySensorManager__m_init_0 i64 -> i64
fn AllBinarySensorManager__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinarySensorManager__m_getSensorNamesList_0 i64 -> i64
fn AllBinarySensorManager__m_getSensorNamesList_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinarySensorManager__uget_list this)
# jsig AllBinarySensorManager__m_shutdown_0 i64 -> i64
fn AllBinarySensorManager__m_shutdown_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

