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
# jpackage org.allbinary.media.audio
# jclass EarlySoundsFactory extends BaseSoundsFactory
global EarlySoundsFactory__sinit = 0:i64
global EarlySoundsFactory__sv_instance = 0:i64
# jsig EarlySoundsFactory__sget_instance -> i64
fn EarlySoundsFactory__sget_instance ()
    returning i64
    (EarlySoundsFactory__clinit)
    return (deref EarlySoundsFactory__sv_instance)
# jsig EarlySoundsFactory__sset_instance i64 -> i64
fn EarlySoundsFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (EarlySoundsFactory__clinit)
    EarlySoundsFactory__sv_instance = v
    return v
# jsig EarlySoundsFactory__clinit -> i64
fn EarlySoundsFactory__clinit ()
    returning i64
    if ((deref EarlySoundsFactory__sinit) != 0:i64)
        return 0:i64
    EarlySoundsFactory__sinit = 1:i64
    (BaseSoundsFactory__clinit)
    EarlySoundsFactory__sv_instance = (EarlySoundsFactory__new_0)
    return 0:i64
# jsig EarlySoundsFactory__initFields i64 -> i64
fn EarlySoundsFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EarlySoundsFactory__init_0 i64 -> i64
fn EarlySoundsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseSoundsFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EarlySoundsFactory__initFields this)
# jsig EarlySoundsFactory__new_0 -> i64
fn EarlySoundsFactory__new_0 ()
    returning i64
    (EarlySoundsFactory__clinit)
    local this : i64 = (jnew (deref jcid_EarlySoundsFactory) (deref jsize_EarlySoundsFactory))
    (EarlySoundsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EarlySoundsFactory__m_getSoundInterfaceArray_0 i64 -> i64
fn EarlySoundsFactory__m_getSoundInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    local l_soundInterfaceArray : i64 = (jr_newArray 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    (jr_aset (deref l_soundInterfaceArray) (do (let jo1 = (deref l_index)) (l_index = (ji (jo1 + 1:i64))) jo1) (SelectSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_soundInterfaceArray) (do (let jo2 = (deref l_index)) (l_index = (ji (jo2 + 1:i64))) jo2) (ErrorSound__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_soundInterfaceArray)
# jsig EarlySoundsFactory__s_getInstance_0 -> i64
fn EarlySoundsFactory__s_getInstance_0 ()
    returning i64
    (EarlySoundsFactory__clinit)
    return (EarlySoundsFactory__sget_instance)

