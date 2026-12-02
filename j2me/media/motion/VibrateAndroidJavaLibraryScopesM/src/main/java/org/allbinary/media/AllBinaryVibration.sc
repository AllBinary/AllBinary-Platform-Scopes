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
# jpackage org.allbinary.media
# jclass AllBinaryVibration extends AllBinaryVibrationME
# jfield AllBinaryVibration vibrator
global AllBinaryVibration__sinit = 0:i64
global AllBinaryVibration__sv_VIBRATION = 0:i64
# jsig AllBinaryVibration__sget_VIBRATION -> i64
fn AllBinaryVibration__sget_VIBRATION ()
    returning i64
    (AllBinaryVibration__clinit)
    return (deref AllBinaryVibration__sv_VIBRATION)
# jsig AllBinaryVibration__sset_VIBRATION i64 -> i64
fn AllBinaryVibration__sset_VIBRATION (v)
    returning i64
    let v = (jI v)
    (AllBinaryVibration__clinit)
    AllBinaryVibration__sv_VIBRATION = v
    return v
# jsig AllBinaryVibration__clinit -> i64
fn AllBinaryVibration__clinit ()
    returning i64
    if ((deref AllBinaryVibration__sinit) != 0:i64)
        return 0:i64
    AllBinaryVibration__sinit = 1:i64
    (AllBinaryVibrationME__clinit)
    AllBinaryVibration__sv_VIBRATION = (AllBinaryNoVibration__sget_NO_VIBRATION)
    return 0:i64
# jsig AllBinaryVibration__initFields i64 -> i64
fn AllBinaryVibration__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryVibration__uset_vibrator this (jm_getSystemService_1__hU (jm_getContext_0 (ResourceUtil__s_getInstance_0)) (Context__sget_VIBRATOR_SERVICE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryVibration__init_0 i64 -> i64
fn AllBinaryVibration__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryVibrationME__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVibration__initFields this)
    return 0:i64
# jsig AllBinaryVibration__new_0 -> i64
fn AllBinaryVibration__new_0 ()
    returning i64
    (AllBinaryVibration__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryVibration) (deref jsize_AllBinaryVibration))
    (AllBinaryVibration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryVibration__s_getInstance_0 -> i64
fn AllBinaryVibration__s_getInstance_0 ()
    returning i64
    (AllBinaryVibration__clinit)
    return (AllBinaryVibration__sget_VIBRATION)
# jsig AllBinaryVibration__s_init_0 -> i64
fn AllBinaryVibration__s_init_0 ()
    returning i64
    (AllBinaryVibration__clinit)
    if (jt (jb ((jm_intValue_0 (jm_getValue_0 (jgetf_VIBRATION (GameConfigurationCentral__s_getInstance_0)))) == 0:i64)))
        (AllBinaryVibration__sset_VIBRATION (AllBinaryNoVibration__sget_NO_VIBRATION))
        _;
    else
        (AllBinaryVibration__sset_VIBRATION (AllBinaryVibration__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryVibration__m_vibrate_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryVibration__m_vibrate_3__pIII (this p_duration p_type p_volume)
    returning i64
    let this = (jI this)
    let p_duration = (jI p_duration)
    let p_type = (jI p_type)
    let p_volume = (jI p_volume)
    local l_duration : i64 = p_duration
    local l_type : i64 = p_type
    local l_volume : i64 = p_volume
    (jm_vibrate_1__hL (AllBinaryVibration__uget_vibrator this) (deref l_duration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

