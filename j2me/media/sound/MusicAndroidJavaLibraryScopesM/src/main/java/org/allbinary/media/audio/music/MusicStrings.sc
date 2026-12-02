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
# jpackage org.allbinary.media.audio.music
# jclass MusicStrings extends Object
# jfield MusicStrings SONG_EXTRA LEFT_VOLUME RIGHT_VOLUME
global MusicStrings__sinit = 0:i64
global MusicStrings__sv_instance = 0:i64
# jsig MusicStrings__sget_instance -> i64
fn MusicStrings__sget_instance ()
    returning i64
    (MusicStrings__clinit)
    return (deref MusicStrings__sv_instance)
# jsig MusicStrings__sset_instance i64 -> i64
fn MusicStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (MusicStrings__clinit)
    MusicStrings__sv_instance = v
    return v
# jsig MusicStrings__clinit -> i64
fn MusicStrings__clinit ()
    returning i64
    if ((deref MusicStrings__sinit) != 0:i64)
        return 0:i64
    MusicStrings__sinit = 1:i64
    (Object__clinit)
    MusicStrings__sv_instance = (MusicStrings__new_0)
    return 0:i64
# jsig MusicStrings__initFields i64 -> i64
fn MusicStrings__initFields (this)
    returning i64
    let this = (jI this)
    (MusicStrings__uset_SONG_EXTRA this (jr_str "SONG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicStrings__uset_LEFT_VOLUME this (jr_str "LEFT_VOLUME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MusicStrings__uset_RIGHT_VOLUME this (jr_str "RIGHT_VOLUME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MusicStrings__init_0 i64 -> i64
fn MusicStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MusicStrings__initFields this)
# jsig MusicStrings__new_0 -> i64
fn MusicStrings__new_0 ()
    returning i64
    (MusicStrings__clinit)
    local this : i64 = (jnew (deref jcid_MusicStrings) (deref jsize_MusicStrings))
    (MusicStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MusicStrings__s_getInstance_0 -> i64
fn MusicStrings__s_getInstance_0 ()
    returning i64
    (MusicStrings__clinit)
    return (MusicStrings__sget_instance)

