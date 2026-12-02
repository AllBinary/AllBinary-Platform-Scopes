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
# jclass GameYouWinSound extends CompositeSound
global GameYouWinSound__sinit = 0:i64
global GameYouWinSound__sv_soundInterface = 0:i64
# jsig GameYouWinSound__sget_soundInterface -> i64
fn GameYouWinSound__sget_soundInterface ()
    returning i64
    (GameYouWinSound__clinit)
    return (deref GameYouWinSound__sv_soundInterface)
# jsig GameYouWinSound__sset_soundInterface i64 -> i64
fn GameYouWinSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (GameYouWinSound__clinit)
    GameYouWinSound__sv_soundInterface = v
    return v
# jsig GameYouWinSound__clinit -> i64
fn GameYouWinSound__clinit ()
    returning i64
    if ((deref GameYouWinSound__sinit) != 0:i64)
        return 0:i64
    GameYouWinSound__sinit = 1:i64
    (CompositeSound__clinit)
    GameYouWinSound__sv_soundInterface = (GameYouWinSound__new_0)
    return 0:i64
# jsig GameYouWinSound__initFields i64 -> i64
fn GameYouWinSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameYouWinSound__init_0 i64 -> i64
fn GameYouWinSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/youwin.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameYouWinSound__initFields this)
    return 0:i64
# jsig GameYouWinSound__new_0 -> i64
fn GameYouWinSound__new_0 ()
    returning i64
    (GameYouWinSound__clinit)
    local this : i64 = (jnew (deref jcid_GameYouWinSound) (deref jsize_GameYouWinSound))
    (GameYouWinSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameYouWinSound__s_getInstance_0 -> i64
fn GameYouWinSound__s_getInstance_0 ()
    returning i64
    (GameYouWinSound__clinit)
    return (GameYouWinSound__sget_soundInterface)

