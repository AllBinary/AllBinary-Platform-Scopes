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
# jpackage org.allbinary.thread
# jclass SoundThreadPool extends Object
global SoundThreadPool__sinit = 0:i64
global SoundThreadPool__sv_instance = 0:i64
# jsig SoundThreadPool__sget_instance -> i64
fn SoundThreadPool__sget_instance ()
    returning i64
    (SoundThreadPool__clinit)
    return (deref SoundThreadPool__sv_instance)
# jsig SoundThreadPool__sset_instance i64 -> i64
fn SoundThreadPool__sset_instance (v)
    returning i64
    let v = (jI v)
    (SoundThreadPool__clinit)
    SoundThreadPool__sv_instance = v
    return v
# jsig SoundThreadPool__clinit -> i64
fn SoundThreadPool__clinit ()
    returning i64
    if ((deref SoundThreadPool__sinit) != 0:i64)
        return 0:i64
    SoundThreadPool__sinit = 1:i64
    (Object__clinit)
    SoundThreadPool__sv_instance = (ThreadPool__new_3 (jr_str "Sound") 1:i64 (ThreadPool__sget_NORMAL_PRIORITY))
    return 0:i64
# jsig SoundThreadPool__initFields i64 -> i64
fn SoundThreadPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SoundThreadPool__init_0 i64 -> i64
fn SoundThreadPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SoundThreadPool__initFields this)
# jsig SoundThreadPool__new_0 -> i64
fn SoundThreadPool__new_0 ()
    returning i64
    (SoundThreadPool__clinit)
    local this : i64 = (jnew (deref jcid_SoundThreadPool) (deref jsize_SoundThreadPool))
    (SoundThreadPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SoundThreadPool__s_getInstance_0 -> i64
fn SoundThreadPool__s_getInstance_0 ()
    returning i64
    (SoundThreadPool__clinit)
    return (SoundThreadPool__sget_instance)

