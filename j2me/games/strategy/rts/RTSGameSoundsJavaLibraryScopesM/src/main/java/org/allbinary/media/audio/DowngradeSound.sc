#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.media.audio
# jclass DowngradeSound extends CompositeSound
global DowngradeSound__sinit = 0:i64
global DowngradeSound__sv_soundInterface = 0:i64
# jsig DowngradeSound__sget_soundInterface -> i64
fn DowngradeSound__sget_soundInterface ()
    returning i64
    (DowngradeSound__clinit)
    return (deref DowngradeSound__sv_soundInterface)
# jsig DowngradeSound__sset_soundInterface i64 -> i64
fn DowngradeSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (DowngradeSound__clinit)
    DowngradeSound__sv_soundInterface = v
    return v
# jsig DowngradeSound__clinit -> i64
fn DowngradeSound__clinit ()
    returning i64
    if ((deref DowngradeSound__sinit) != 0:i64)
        return 0:i64
    DowngradeSound__sinit = 1:i64
    (CompositeSound__clinit)
    DowngradeSound__sv_soundInterface = (DowngradeSound__new_0)
    return 0:i64
# jsig DowngradeSound__initFields i64 -> i64
fn DowngradeSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DowngradeSound__init_0 i64 -> i64
fn DowngradeSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/downgrade.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DowngradeSound__initFields this)
    return 0:i64
# jsig DowngradeSound__new_0 -> i64
fn DowngradeSound__new_0 ()
    returning i64
    (DowngradeSound__clinit)
    local this : i64 = (jnew (deref jcid_DowngradeSound) (deref jsize_DowngradeSound))
    (DowngradeSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DowngradeSound__s_getInstance_0 -> i64
fn DowngradeSound__s_getInstance_0 ()
    returning i64
    (DowngradeSound__clinit)
    return (DowngradeSound__sget_soundInterface)

