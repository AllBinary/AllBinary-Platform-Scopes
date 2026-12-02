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
# jclass AllBinaryVibrationME extends Object
global AllBinaryVibrationME__sinit = 0:i64
# jsig AllBinaryVibrationME__clinit -> i64
fn AllBinaryVibrationME__clinit ()
    returning i64
    if ((deref AllBinaryVibrationME__sinit) != 0:i64)
        return 0:i64
    AllBinaryVibrationME__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AllBinaryVibrationME__initFields i64 -> i64
fn AllBinaryVibrationME__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryVibrationME__init_0 i64 -> i64
fn AllBinaryVibrationME__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryVibrationME__initFields this)
# jsig AllBinaryVibrationME__new_0 -> i64
fn AllBinaryVibrationME__new_0 ()
    returning i64
    (AllBinaryVibrationME__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryVibrationME) (deref jsize_AllBinaryVibrationME))
    (AllBinaryVibrationME__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryVibrationME__m_vibrate_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryVibrationME__m_vibrate_3__pIII (this p_duration p_type p_volume)
    returning i64
    let this = (jI this)
    let p_duration = (jI p_duration)
    let p_type = (jI p_type)
    let p_volume = (jI p_volume)
    local l_duration : i64 = p_duration
    local l_type : i64 = p_type
    local l_volume : i64 = p_volume
    return 0:i64

