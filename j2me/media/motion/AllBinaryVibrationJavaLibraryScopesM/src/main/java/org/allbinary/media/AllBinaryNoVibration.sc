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
# jclass AllBinaryNoVibration extends AllBinaryVibrationME
global AllBinaryNoVibration__sinit = 0:i64
global AllBinaryNoVibration__sv_NO_VIBRATION = 0:i64
# jsig AllBinaryNoVibration__sget_NO_VIBRATION -> i64
fn AllBinaryNoVibration__sget_NO_VIBRATION ()
    returning i64
    (AllBinaryNoVibration__clinit)
    return (deref AllBinaryNoVibration__sv_NO_VIBRATION)
# jsig AllBinaryNoVibration__sset_NO_VIBRATION i64 -> i64
fn AllBinaryNoVibration__sset_NO_VIBRATION (v)
    returning i64
    let v = (jI v)
    (AllBinaryNoVibration__clinit)
    AllBinaryNoVibration__sv_NO_VIBRATION = v
    return v
# jsig AllBinaryNoVibration__clinit -> i64
fn AllBinaryNoVibration__clinit ()
    returning i64
    if ((deref AllBinaryNoVibration__sinit) != 0:i64)
        return 0:i64
    AllBinaryNoVibration__sinit = 1:i64
    (AllBinaryVibrationME__clinit)
    AllBinaryNoVibration__sv_NO_VIBRATION = (AllBinaryNoVibration__new_0)
    return 0:i64
# jsig AllBinaryNoVibration__initFields i64 -> i64
fn AllBinaryNoVibration__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryNoVibration__init_0 i64 -> i64
fn AllBinaryNoVibration__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryVibrationME__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryNoVibration__initFields this)
# jsig AllBinaryNoVibration__new_0 -> i64
fn AllBinaryNoVibration__new_0 ()
    returning i64
    (AllBinaryNoVibration__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryNoVibration) (deref jsize_AllBinaryNoVibration))
    (AllBinaryNoVibration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryNoVibration__m_vibrate_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryNoVibration__m_vibrate_3__pIII (this p_duration p_type p_volume)
    returning i64
    let this = (jI this)
    let p_duration = (jI p_duration)
    let p_type = (jI p_type)
    let p_volume = (jI p_volume)
    local l_duration : i64 = p_duration
    local l_type : i64 = p_type
    local l_volume : i64 = p_volume
    return 0:i64

