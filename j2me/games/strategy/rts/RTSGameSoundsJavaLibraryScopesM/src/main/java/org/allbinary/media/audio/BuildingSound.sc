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
# jclass BuildingSound extends CompositeSound
global BuildingSound__sinit = 0:i64
global BuildingSound__sv_soundInterface = 0:i64
# jsig BuildingSound__sget_soundInterface -> i64
fn BuildingSound__sget_soundInterface ()
    returning i64
    (BuildingSound__clinit)
    return (deref BuildingSound__sv_soundInterface)
# jsig BuildingSound__sset_soundInterface i64 -> i64
fn BuildingSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (BuildingSound__clinit)
    BuildingSound__sv_soundInterface = v
    return v
# jsig BuildingSound__clinit -> i64
fn BuildingSound__clinit ()
    returning i64
    if ((deref BuildingSound__sinit) != 0:i64)
        return 0:i64
    BuildingSound__sinit = 1:i64
    (CompositeSound__clinit)
    BuildingSound__sv_soundInterface = (BuildingSound__new_0)
    return 0:i64
# jsig BuildingSound__initFields i64 -> i64
fn BuildingSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BuildingSound__init_0 i64 -> i64
fn BuildingSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/building.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BuildingSound__initFields this)
    return 0:i64
# jsig BuildingSound__new_0 -> i64
fn BuildingSound__new_0 ()
    returning i64
    (BuildingSound__clinit)
    local this : i64 = (jnew (deref jcid_BuildingSound) (deref jsize_BuildingSound))
    (BuildingSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BuildingSound__s_getInstance_0 -> i64
fn BuildingSound__s_getInstance_0 ()
    returning i64
    (BuildingSound__clinit)
    return (BuildingSound__sget_soundInterface)

