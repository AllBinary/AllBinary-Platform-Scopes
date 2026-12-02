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
# jclass AllBinarySensor extends Object implements AllBinarySensorListener
# jfield AllBinarySensor logUtil commonStrings
global AllBinarySensor__sinit = 0:i64
global AllBinarySensor__sv_NULL_ALLBINARY_SENSOR = 0:i64
# jsig AllBinarySensor__sget_NULL_ALLBINARY_SENSOR -> i64
fn AllBinarySensor__sget_NULL_ALLBINARY_SENSOR ()
    returning i64
    (AllBinarySensor__clinit)
    return (deref AllBinarySensor__sv_NULL_ALLBINARY_SENSOR)
# jsig AllBinarySensor__sset_NULL_ALLBINARY_SENSOR i64 -> i64
fn AllBinarySensor__sset_NULL_ALLBINARY_SENSOR (v)
    returning i64
    let v = (jI v)
    (AllBinarySensor__clinit)
    AllBinarySensor__sv_NULL_ALLBINARY_SENSOR = v
    return v
global AllBinarySensor__sv_max = 0:i64
# jsig AllBinarySensor__sget_max -> i64
fn AllBinarySensor__sget_max ()
    returning i64
    (AllBinarySensor__clinit)
    return (deref AllBinarySensor__sv_max)
# jsig AllBinarySensor__sset_max i64 -> i64
fn AllBinarySensor__sset_max (v)
    returning i64
    let v = (jI v)
    (AllBinarySensor__clinit)
    AllBinarySensor__sv_max = v
    return v
# jsig AllBinarySensor__clinit -> i64
fn AllBinarySensor__clinit ()
    returning i64
    if ((deref AllBinarySensor__sinit) != 0:i64)
        return 0:i64
    AllBinarySensor__sinit = 1:i64
    (Object__clinit)
    AllBinarySensor__sv_NULL_ALLBINARY_SENSOR = (AllBinarySensor__new_0)
    AllBinarySensor__sv_max = 100:i64
    return 0:i64
# jsig AllBinarySensor__initFields i64 -> i64
fn AllBinarySensor__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinarySensor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySensor__init_0 i64 -> i64
fn AllBinarySensor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySensor__initFields this)
    return 0:i64
# jsig AllBinarySensor__new_0 -> i64
fn AllBinarySensor__new_0 ()
    returning i64
    (AllBinarySensor__clinit)
    local this : i64 = (jnew (deref jcid_AllBinarySensor) (deref jsize_AllBinarySensor))
    (AllBinarySensor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinarySensor__m_init_0 i64 -> i64
fn AllBinarySensor__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinarySensor__m_update_0 i64 -> i64
fn AllBinarySensor__m_update_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinarySensor__s_setMax_1__pI i64 -> i64
fn AllBinarySensor__s_setMax_1__pI (p_max)
    returning i64
    let p_max = (jI p_max)
    (AllBinarySensor__clinit)
    local l_max : i64 = p_max
    (AllBinarySensor__sset_max (deref l_max))
    return 0:i64
# jsig AllBinarySensor__s_getMax_0 -> i64
fn AllBinarySensor__s_getMax_0 ()
    returning i64
    (AllBinarySensor__clinit)
    return (AllBinarySensor__sget_max)
# jsig AllBinarySensor__m_getId_0 i64 -> i64
fn AllBinarySensor__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinarySensor__s_getMax_0)
# jsig AllBinarySensor__m_shutdown_0 i64 -> i64
fn AllBinarySensor__m_shutdown_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (AllBinarySensor__uget_logUtil this) (jgetf_START (AllBinarySensor__uget_commonStrings this)) this (jr_str "shutdown"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySensor__m_onSensorChange_0 i64 -> i64
fn AllBinarySensor__m_onSensorChange_0 (this)
    returning i64
    let this = (jI this)
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (AllBinarySensor__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

