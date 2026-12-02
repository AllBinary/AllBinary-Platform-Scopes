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
# jclass DropWeaponSound extends CompositeSound
global DropWeaponSound__sinit = 0:i64
global DropWeaponSound__sv_soundInterface = 0:i64
# jsig DropWeaponSound__sget_soundInterface -> i64
fn DropWeaponSound__sget_soundInterface ()
    returning i64
    (DropWeaponSound__clinit)
    return (deref DropWeaponSound__sv_soundInterface)
# jsig DropWeaponSound__sset_soundInterface i64 -> i64
fn DropWeaponSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (DropWeaponSound__clinit)
    DropWeaponSound__sv_soundInterface = v
    return v
# jsig DropWeaponSound__clinit -> i64
fn DropWeaponSound__clinit ()
    returning i64
    if ((deref DropWeaponSound__sinit) != 0:i64)
        return 0:i64
    DropWeaponSound__sinit = 1:i64
    (CompositeSound__clinit)
    DropWeaponSound__sv_soundInterface = (DropWeaponSound__new_0)
    return 0:i64
# jsig DropWeaponSound__initFields i64 -> i64
fn DropWeaponSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DropWeaponSound__init_0 i64 -> i64
fn DropWeaponSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/mine.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DropWeaponSound__initFields this)
    return 0:i64
# jsig DropWeaponSound__new_0 -> i64
fn DropWeaponSound__new_0 ()
    returning i64
    (DropWeaponSound__clinit)
    local this : i64 = (jnew (deref jcid_DropWeaponSound) (deref jsize_DropWeaponSound))
    (DropWeaponSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DropWeaponSound__s_getInstance_0 -> i64
fn DropWeaponSound__s_getInstance_0 ()
    returning i64
    (DropWeaponSound__clinit)
    return (DropWeaponSound__sget_soundInterface)

