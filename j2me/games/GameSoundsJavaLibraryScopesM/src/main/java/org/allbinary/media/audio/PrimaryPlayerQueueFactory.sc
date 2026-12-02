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
# jpackage org.allbinary.media.audio
# jclass PrimaryPlayerQueueFactory extends Object
global PrimaryPlayerQueueFactory__sinit = 0:i64
global PrimaryPlayerQueueFactory__sv_SINGLETON = 0:i64
# jsig PrimaryPlayerQueueFactory__sget_SINGLETON -> i64
fn PrimaryPlayerQueueFactory__sget_SINGLETON ()
    returning i64
    (PrimaryPlayerQueueFactory__clinit)
    return (deref PrimaryPlayerQueueFactory__sv_SINGLETON)
# jsig PrimaryPlayerQueueFactory__sset_SINGLETON i64 -> i64
fn PrimaryPlayerQueueFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (PrimaryPlayerQueueFactory__clinit)
    PrimaryPlayerQueueFactory__sv_SINGLETON = v
    return v
# jsig PrimaryPlayerQueueFactory__clinit -> i64
fn PrimaryPlayerQueueFactory__clinit ()
    returning i64
    if ((deref PrimaryPlayerQueueFactory__sinit) != 0:i64)
        return 0:i64
    PrimaryPlayerQueueFactory__sinit = 1:i64
    (Object__clinit)
    PrimaryPlayerQueueFactory__sv_SINGLETON = (PlayerQueue__new_1 4:i64)
    return 0:i64
# jsig PrimaryPlayerQueueFactory__initFields i64 -> i64
fn PrimaryPlayerQueueFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PrimaryPlayerQueueFactory__init_0 i64 -> i64
fn PrimaryPlayerQueueFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PrimaryPlayerQueueFactory__initFields this)
# jsig PrimaryPlayerQueueFactory__new_0 -> i64
fn PrimaryPlayerQueueFactory__new_0 ()
    returning i64
    (PrimaryPlayerQueueFactory__clinit)
    local this : i64 = (jnew (deref jcid_PrimaryPlayerQueueFactory) (deref jsize_PrimaryPlayerQueueFactory))
    (PrimaryPlayerQueueFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimaryPlayerQueueFactory__s_getInstance_0 -> i64
fn PrimaryPlayerQueueFactory__s_getInstance_0 ()
    returning i64
    (PrimaryPlayerQueueFactory__clinit)
    return (PrimaryPlayerQueueFactory__sget_SINGLETON)

