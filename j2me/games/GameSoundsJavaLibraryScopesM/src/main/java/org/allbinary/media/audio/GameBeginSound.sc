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
# jclass GameBeginSound extends CompositeSound
global GameBeginSound__sinit = 0:i64
global GameBeginSound__sv_soundInterface = 0:i64
# jsig GameBeginSound__sget_soundInterface -> i64
fn GameBeginSound__sget_soundInterface ()
    returning i64
    (GameBeginSound__clinit)
    return (deref GameBeginSound__sv_soundInterface)
# jsig GameBeginSound__sset_soundInterface i64 -> i64
fn GameBeginSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (GameBeginSound__clinit)
    GameBeginSound__sv_soundInterface = v
    return v
# jsig GameBeginSound__clinit -> i64
fn GameBeginSound__clinit ()
    returning i64
    if ((deref GameBeginSound__sinit) != 0:i64)
        return 0:i64
    GameBeginSound__sinit = 1:i64
    (CompositeSound__clinit)
    GameBeginSound__sv_soundInterface = (GameBeginSound__new_0)
    return 0:i64
# jsig GameBeginSound__initFields i64 -> i64
fn GameBeginSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameBeginSound__init_0 i64 -> i64
fn GameBeginSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/begin.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameBeginSound__initFields this)
    return 0:i64
# jsig GameBeginSound__new_0 -> i64
fn GameBeginSound__new_0 ()
    returning i64
    (GameBeginSound__clinit)
    local this : i64 = (jnew (deref jcid_GameBeginSound) (deref jsize_GameBeginSound))
    (GameBeginSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameBeginSound__s_getInstance_0 -> i64
fn GameBeginSound__s_getInstance_0 ()
    returning i64
    (GameBeginSound__clinit)
    return (GameBeginSound__sget_soundInterface)

