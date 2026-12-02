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
# jclass ErrorSound extends CompositeSound
global ErrorSound__sinit = 0:i64
global ErrorSound__sv_soundInterface = 0:i64
# jsig ErrorSound__sget_soundInterface -> i64
fn ErrorSound__sget_soundInterface ()
    returning i64
    (ErrorSound__clinit)
    return (deref ErrorSound__sv_soundInterface)
# jsig ErrorSound__sset_soundInterface i64 -> i64
fn ErrorSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (ErrorSound__clinit)
    ErrorSound__sv_soundInterface = v
    return v
# jsig ErrorSound__clinit -> i64
fn ErrorSound__clinit ()
    returning i64
    if ((deref ErrorSound__sinit) != 0:i64)
        return 0:i64
    ErrorSound__sinit = 1:i64
    (CompositeSound__clinit)
    ErrorSound__sv_soundInterface = (ErrorSound__new_0)
    return 0:i64
# jsig ErrorSound__initFields i64 -> i64
fn ErrorSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ErrorSound__init_0 i64 -> i64
fn ErrorSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/error.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ErrorSound__initFields this)
    return 0:i64
# jsig ErrorSound__new_0 -> i64
fn ErrorSound__new_0 ()
    returning i64
    (ErrorSound__clinit)
    local this : i64 = (jnew (deref jcid_ErrorSound) (deref jsize_ErrorSound))
    (ErrorSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ErrorSound__s_getInstance_0 -> i64
fn ErrorSound__s_getInstance_0 ()
    returning i64
    (ErrorSound__clinit)
    return (ErrorSound__sget_soundInterface)

