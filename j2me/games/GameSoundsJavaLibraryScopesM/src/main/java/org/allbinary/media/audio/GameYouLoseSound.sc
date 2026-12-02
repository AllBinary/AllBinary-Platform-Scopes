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
# jclass GameYouLoseSound extends CompositeSound
global GameYouLoseSound__sinit = 0:i64
global GameYouLoseSound__sv_soundInterface = 0:i64
# jsig GameYouLoseSound__sget_soundInterface -> i64
fn GameYouLoseSound__sget_soundInterface ()
    returning i64
    (GameYouLoseSound__clinit)
    return (deref GameYouLoseSound__sv_soundInterface)
# jsig GameYouLoseSound__sset_soundInterface i64 -> i64
fn GameYouLoseSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (GameYouLoseSound__clinit)
    GameYouLoseSound__sv_soundInterface = v
    return v
# jsig GameYouLoseSound__clinit -> i64
fn GameYouLoseSound__clinit ()
    returning i64
    if ((deref GameYouLoseSound__sinit) != 0:i64)
        return 0:i64
    GameYouLoseSound__sinit = 1:i64
    (CompositeSound__clinit)
    GameYouLoseSound__sv_soundInterface = (GameYouLoseSound__new_0)
    return 0:i64
# jsig GameYouLoseSound__initFields i64 -> i64
fn GameYouLoseSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameYouLoseSound__init_0 i64 -> i64
fn GameYouLoseSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/youlose.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameYouLoseSound__initFields this)
    return 0:i64
# jsig GameYouLoseSound__new_0 -> i64
fn GameYouLoseSound__new_0 ()
    returning i64
    (GameYouLoseSound__clinit)
    local this : i64 = (jnew (deref jcid_GameYouLoseSound) (deref jsize_GameYouLoseSound))
    (GameYouLoseSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameYouLoseSound__s_getInstance_0 -> i64
fn GameYouLoseSound__s_getInstance_0 ()
    returning i64
    (GameYouLoseSound__clinit)
    return (GameYouLoseSound__sget_soundInterface)

