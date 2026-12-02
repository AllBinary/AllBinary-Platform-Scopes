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
# jclass MusicService extends BaseMusicService
global MusicService__sinit = 0:i64
# jsig MusicService__clinit -> i64
fn MusicService__clinit ()
    returning i64
    if ((deref MusicService__sinit) != 0:i64)
        return 0:i64
    MusicService__sinit = 1:i64
    (BaseMusicService__clinit)
    return 0:i64
# jsig MusicService__initFields i64 -> i64
fn MusicService__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MusicService__init_0 i64 -> i64
fn MusicService__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseMusicService__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MusicService__initFields this)
# jsig MusicService__new_0 -> i64
fn MusicService__new_0 ()
    returning i64
    (MusicService__clinit)
    local this : i64 = (jnew (deref jcid_MusicService) (deref jsize_MusicService))
    (MusicService__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

