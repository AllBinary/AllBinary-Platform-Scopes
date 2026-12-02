#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass NoSound extends Sound
global NoSound__sinit = 0:i64
global NoSound__sv_instance = 0:i64
# jsig NoSound__sget_instance -> i64
fn NoSound__sget_instance ()
    returning i64
    (NoSound__clinit)
    return (deref NoSound__sv_instance)
# jsig NoSound__sset_instance i64 -> i64
fn NoSound__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoSound__clinit)
    NoSound__sv_instance = v
    return v
# jsig NoSound__clinit -> i64
fn NoSound__clinit ()
    returning i64
    if ((deref NoSound__sinit) != 0:i64)
        return 0:i64
    NoSound__sinit = 1:i64
    (Sound__clinit)
    NoSound__sv_instance = (NoSound__new_0)
    return 0:i64
# jsig NoSound__initFields i64 -> i64
fn NoSound__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoSound__s_getInstance_0 -> i64
fn NoSound__s_getInstance_0 ()
    returning i64
    (NoSound__clinit)
    return (NoSound__sget_instance)
# jsig NoSound__init_0 i64 -> i64
fn NoSound__init_0 (this)
    returning i64
    let this = (jI this)
    (Sound__init_1 this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoSound__initFields this)
    (jm_setPlayerP_1__hU this (NoPlayer__sget_NO_PLAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoSound__new_0 -> i64
fn NoSound__new_0 ()
    returning i64
    (NoSound__clinit)
    local this : i64 = (jnew (deref jcid_NoSound) (deref jsize_NoSound))
    (NoSound__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

