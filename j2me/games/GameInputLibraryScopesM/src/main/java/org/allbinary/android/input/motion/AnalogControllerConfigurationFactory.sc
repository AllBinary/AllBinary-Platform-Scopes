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
# jpackage org.allbinary.android.input.motion
# jclass AnalogControllerConfigurationFactory extends Object
# jfield AnalogControllerConfigurationFactory SCALE_FACTOR SCALE_VALUE available analogControllerConfigurationEvent
global AnalogControllerConfigurationFactory__sinit = 0:i64
global AnalogControllerConfigurationFactory__sv_instance = 0:i64
# jsig AnalogControllerConfigurationFactory__sget_instance -> i64
fn AnalogControllerConfigurationFactory__sget_instance ()
    returning i64
    (AnalogControllerConfigurationFactory__clinit)
    return (deref AnalogControllerConfigurationFactory__sv_instance)
# jsig AnalogControllerConfigurationFactory__sset_instance i64 -> i64
fn AnalogControllerConfigurationFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnalogControllerConfigurationFactory__clinit)
    AnalogControllerConfigurationFactory__sv_instance = v
    return v
# jsig AnalogControllerConfigurationFactory__clinit -> i64
fn AnalogControllerConfigurationFactory__clinit ()
    returning i64
    if ((deref AnalogControllerConfigurationFactory__sinit) != 0:i64)
        return 0:i64
    AnalogControllerConfigurationFactory__sinit = 1:i64
    (Object__clinit)
    AnalogControllerConfigurationFactory__sv_instance = (AnalogControllerConfigurationFactory__new_0)
    return 0:i64
# jsig AnalogControllerConfigurationFactory__initFields i64 -> i64
fn AnalogControllerConfigurationFactory__initFields (this)
    returning i64
    let this = (jI this)
    (AnalogControllerConfigurationFactory__uset_SCALE_FACTOR this (jgetf_DEFAULT_SCALE_FACTOR (ScaleFactorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerConfigurationFactory__uset_SCALE_VALUE this (jgetf_DEFAULT_SCALE_VALUE (ScaleFactorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerConfigurationFactory__uset_analogControllerConfigurationEvent this (AnalogControllerConfigurationEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnalogControllerConfigurationFactory__s_getInstance_0 -> i64
fn AnalogControllerConfigurationFactory__s_getInstance_0 ()
    returning i64
    (AnalogControllerConfigurationFactory__clinit)
    return (AnalogControllerConfigurationFactory__sget_instance)
# jsig AnalogControllerConfigurationFactory__init_0 i64 -> i64
fn AnalogControllerConfigurationFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnalogControllerConfigurationFactory__initFields this)
    return 0:i64
# jsig AnalogControllerConfigurationFactory__new_0 -> i64
fn AnalogControllerConfigurationFactory__new_0 ()
    returning i64
    (AnalogControllerConfigurationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AnalogControllerConfigurationFactory) (deref jsize_AnalogControllerConfigurationFactory))
    (AnalogControllerConfigurationFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnalogControllerConfigurationFactory__m_isAvailable_0 i64 -> i64
fn AnalogControllerConfigurationFactory__m_isAvailable_0 (this)
    returning i64
    let this = (jI this)
    return (AnalogControllerConfigurationFactory__uget_available this)
# jsig AnalogControllerConfigurationFactory__m_setAvailable_1__pZ i64 i64 -> i64
fn AnalogControllerConfigurationFactory__m_setAvailable_1__pZ (this p_available)
    returning i64
    let this = (jI this)
    let p_available = (jI p_available)
    local l_available : i64 = p_available
    (AnalogControllerConfigurationFactory__uset_available this (deref l_available))
    (jm_fireEvent_1__hO (AnalogControllerConfigurationEventHandler__s_getInstance_0) (AnalogControllerConfigurationFactory__uget_analogControllerConfigurationEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

