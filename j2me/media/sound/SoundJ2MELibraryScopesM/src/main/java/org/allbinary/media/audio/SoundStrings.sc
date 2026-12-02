#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass SoundStrings extends Object
# jfield SoundStrings STOP_ALL CLOSE_ALL SOUND INIT_SOUND STOPPING_SOUND CLOSING_SOUND
global SoundStrings__sinit = 0:i64
global SoundStrings__sv_instance = 0:i64
# jsig SoundStrings__sget_instance -> i64
fn SoundStrings__sget_instance ()
    returning i64
    (SoundStrings__clinit)
    return (deref SoundStrings__sv_instance)
# jsig SoundStrings__sset_instance i64 -> i64
fn SoundStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (SoundStrings__clinit)
    SoundStrings__sv_instance = v
    return v
# jsig SoundStrings__clinit -> i64
fn SoundStrings__clinit ()
    returning i64
    if ((deref SoundStrings__sinit) != 0:i64)
        return 0:i64
    SoundStrings__sinit = 1:i64
    (Object__clinit)
    SoundStrings__sv_instance = (SoundStrings__new_0)
    return 0:i64
# jsig SoundStrings__initFields i64 -> i64
fn SoundStrings__initFields (this)
    returning i64
    let this = (jI this)
    (SoundStrings__uset_STOP_ALL this (jr_str "stopAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SoundStrings__uset_CLOSE_ALL this (jr_str "closeAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SoundStrings__uset_SOUND this (jr_str " Sound: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SoundStrings__uset_INIT_SOUND this (jr_str "Initializing Sound: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SoundStrings__uset_STOPPING_SOUND this (jr_str "Stopping Sound: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SoundStrings__uset_CLOSING_SOUND this (jr_str "Closing Sound: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SoundStrings__init_0 i64 -> i64
fn SoundStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SoundStrings__initFields this)
# jsig SoundStrings__new_0 -> i64
fn SoundStrings__new_0 ()
    returning i64
    (SoundStrings__clinit)
    local this : i64 = (jnew (deref jcid_SoundStrings) (deref jsize_SoundStrings))
    (SoundStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SoundStrings__s_getInstance_0 -> i64
fn SoundStrings__s_getInstance_0 ()
    returning i64
    (SoundStrings__clinit)
    return (SoundStrings__sget_instance)

