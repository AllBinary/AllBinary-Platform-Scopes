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
# jpackage org.allbinary.media.audio.music
# jclass BaseMusicService extends Object
global BaseMusicService__sinit = 0:i64
# jsig BaseMusicService__clinit -> i64
fn BaseMusicService__clinit ()
    returning i64
    if ((deref BaseMusicService__sinit) != 0:i64)
        return 0:i64
    BaseMusicService__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseMusicService__initFields i64 -> i64
fn BaseMusicService__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseMusicService__init_0 i64 -> i64
fn BaseMusicService__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseMusicService__initFields this)
# jsig BaseMusicService__new_0 -> i64
fn BaseMusicService__new_0 ()
    returning i64
    (BaseMusicService__clinit)
    local this : i64 = (jnew (deref jcid_BaseMusicService) (deref jsize_BaseMusicService))
    (BaseMusicService__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

