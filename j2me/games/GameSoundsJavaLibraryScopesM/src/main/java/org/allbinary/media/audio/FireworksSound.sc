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
# jclass FireworksSound extends CompositeSound
global FireworksSound__sinit = 0:i64
global FireworksSound__sv_soundInterface = 0:i64
# jsig FireworksSound__sget_soundInterface -> i64
fn FireworksSound__sget_soundInterface ()
    returning i64
    (FireworksSound__clinit)
    return (deref FireworksSound__sv_soundInterface)
# jsig FireworksSound__sset_soundInterface i64 -> i64
fn FireworksSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (FireworksSound__clinit)
    FireworksSound__sv_soundInterface = v
    return v
# jsig FireworksSound__clinit -> i64
fn FireworksSound__clinit ()
    returning i64
    if ((deref FireworksSound__sinit) != 0:i64)
        return 0:i64
    FireworksSound__sinit = 1:i64
    (CompositeSound__clinit)
    FireworksSound__sv_soundInterface = (FireworksSound__new_0)
    return 0:i64
# jsig FireworksSound__initFields i64 -> i64
fn FireworksSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FireworksSound__init_0 i64 -> i64
fn FireworksSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/fireworks.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FireworksSound__initFields this)
    return 0:i64
# jsig FireworksSound__new_0 -> i64
fn FireworksSound__new_0 ()
    returning i64
    (FireworksSound__clinit)
    local this : i64 = (jnew (deref jcid_FireworksSound) (deref jsize_FireworksSound))
    (FireworksSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FireworksSound__s_getInstance_0 -> i64
fn FireworksSound__s_getInstance_0 ()
    returning i64
    (FireworksSound__clinit)
    return (FireworksSound__sget_soundInterface)

