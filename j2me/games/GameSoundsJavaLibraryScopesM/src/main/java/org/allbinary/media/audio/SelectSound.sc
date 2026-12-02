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
# jclass SelectSound extends CompositeSound
global SelectSound__sinit = 0:i64
global SelectSound__sv_soundInterface = 0:i64
# jsig SelectSound__sget_soundInterface -> i64
fn SelectSound__sget_soundInterface ()
    returning i64
    (SelectSound__clinit)
    return (deref SelectSound__sv_soundInterface)
# jsig SelectSound__sset_soundInterface i64 -> i64
fn SelectSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (SelectSound__clinit)
    SelectSound__sv_soundInterface = v
    return v
# jsig SelectSound__clinit -> i64
fn SelectSound__clinit ()
    returning i64
    if ((deref SelectSound__sinit) != 0:i64)
        return 0:i64
    SelectSound__sinit = 1:i64
    (CompositeSound__clinit)
    SelectSound__sv_soundInterface = (SelectSound__new_0)
    return 0:i64
# jsig SelectSound__initFields i64 -> i64
fn SelectSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectSound__init_0 i64 -> i64
fn SelectSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/select.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectSound__initFields this)
    return 0:i64
# jsig SelectSound__new_0 -> i64
fn SelectSound__new_0 ()
    returning i64
    (SelectSound__clinit)
    local this : i64 = (jnew (deref jcid_SelectSound) (deref jsize_SelectSound))
    (SelectSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectSound__s_getInstance_0 -> i64
fn SelectSound__s_getInstance_0 ()
    returning i64
    (SelectSound__clinit)
    return (SelectSound__sget_soundInterface)

