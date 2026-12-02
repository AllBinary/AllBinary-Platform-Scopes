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
# jpackage org.allbinary.media.audio.music
# jclass MusicManagerFactory extends Object
global MusicManagerFactory__sinit = 0:i64
# jsig MusicManagerFactory__clinit -> i64
fn MusicManagerFactory__clinit ()
    returning i64
    if ((deref MusicManagerFactory__sinit) != 0:i64)
        return 0:i64
    MusicManagerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MusicManagerFactory__initFields i64 -> i64
fn MusicManagerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MusicManagerFactory__init_0 i64 -> i64
fn MusicManagerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MusicManagerFactory__initFields this)
# jsig MusicManagerFactory__new_0 -> i64
fn MusicManagerFactory__new_0 ()
    returning i64
    (MusicManagerFactory__clinit)
    local this : i64 = (jnew (deref jcid_MusicManagerFactory) (deref jsize_MusicManagerFactory))
    (MusicManagerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MusicManagerFactory__s_createMusicManager_1__pO i64 -> i64
fn MusicManagerFactory__s_createMusicManager_1__pO (p_soundList)
    returning i64
    let p_soundList = (jI p_soundList)
    (MusicManagerFactory__clinit)
    local l_soundList : i64 = p_soundList
    return (MusicManager__new_2 (jr_str "MusicService") (deref l_soundList))

