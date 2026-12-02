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
# jclass SelectBuildingSound extends CompositeSound
global SelectBuildingSound__sinit = 0:i64
global SelectBuildingSound__sv_soundInterface = 0:i64
# jsig SelectBuildingSound__sget_soundInterface -> i64
fn SelectBuildingSound__sget_soundInterface ()
    returning i64
    (SelectBuildingSound__clinit)
    return (deref SelectBuildingSound__sv_soundInterface)
# jsig SelectBuildingSound__sset_soundInterface i64 -> i64
fn SelectBuildingSound__sset_soundInterface (v)
    returning i64
    let v = (jI v)
    (SelectBuildingSound__clinit)
    SelectBuildingSound__sv_soundInterface = v
    return v
# jsig SelectBuildingSound__clinit -> i64
fn SelectBuildingSound__clinit ()
    returning i64
    if ((deref SelectBuildingSound__sinit) != 0:i64)
        return 0:i64
    SelectBuildingSound__sinit = 1:i64
    (CompositeSound__clinit)
    SelectBuildingSound__sv_soundInterface = (SelectBuildingSound__new_0)
    return 0:i64
# jsig SelectBuildingSound__initFields i64 -> i64
fn SelectBuildingSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectBuildingSound__init_0 i64 -> i64
fn SelectBuildingSound__init_0 (this)
    returning i64
    let this = (jI this)
    (CompositeSound__init_1 this (jr_str "resource:/wav/select_building.wav"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectBuildingSound__initFields this)
    return 0:i64
# jsig SelectBuildingSound__new_0 -> i64
fn SelectBuildingSound__new_0 ()
    returning i64
    (SelectBuildingSound__clinit)
    local this : i64 = (jnew (deref jcid_SelectBuildingSound) (deref jsize_SelectBuildingSound))
    (SelectBuildingSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectBuildingSound__s_getInstance_0 -> i64
fn SelectBuildingSound__s_getInstance_0 ()
    returning i64
    (SelectBuildingSound__clinit)
    return (SelectBuildingSound__sget_soundInterface)

