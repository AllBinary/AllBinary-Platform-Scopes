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
# jpackage org.allbinary.ag.weapon.media.audio
# jclass ExplosionBasicSound extends CompositeSound
global ExplosionBasicSound__sinit = 0:i64
global ExplosionBasicSound__sv_soundInterface = 0:i64
# jsig ExplosionBasicSound__sget_soundInterface -> i64
fn ExplosionBasicSound__sget_soundInterface ()
    returning i64
    (ExplosionBasicSound__clinit)
    return (deref ExplosionBasicSound__sv_soundInterface)
# jsig ExplosionBasicSound__sset_soundInterface i64 -> i64
fn ExplosionBasicSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (ExplosionBasicSound__clinit)
    ExplosionBasicSound__sv_soundInterface = v
    return v
# jsig ExplosionBasicSound__clinit -> i64
fn ExplosionBasicSound__clinit ()
    returning i64
    if ((deref ExplosionBasicSound__sinit) != 0:i64)
        return 0:i64
    ExplosionBasicSound__sinit = 1:i64
    (CompositeSound__clinit)
    ExplosionBasicSound__sv_soundInterface = (ExplosionBasicSound__new_0)
    return 0:i64
# jsig ExplosionBasicSound__initFields i64 -> i64
fn ExplosionBasicSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ExplosionBasicSound__init_0 i64 -> i64
fn ExplosionBasicSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/explosion.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExplosionBasicSound__initFields this)
    return 0:i64
# jsig ExplosionBasicSound__new_0 -> i64
fn ExplosionBasicSound__new_0 ()
    returning i64
    (ExplosionBasicSound__clinit)
    local this : i64 = (jnew (deref jcid_ExplosionBasicSound) (deref jsize_ExplosionBasicSound))
    (ExplosionBasicSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ExplosionBasicSound__s_getInstance_0 -> i64
fn ExplosionBasicSound__s_getInstance_0 ()
    returning i64
    (ExplosionBasicSound__clinit)
    return (ExplosionBasicSound__sget_soundInterface)

