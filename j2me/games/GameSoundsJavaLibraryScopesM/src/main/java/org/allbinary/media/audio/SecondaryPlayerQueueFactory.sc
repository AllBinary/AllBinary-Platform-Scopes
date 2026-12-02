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
# jclass SecondaryPlayerQueueFactory extends Object
global SecondaryPlayerQueueFactory__sinit = 0:i64
global SecondaryPlayerQueueFactory__sv_SINGLETON = 0:i64
# jsig SecondaryPlayerQueueFactory__sget_SINGLETON -> i64
fn SecondaryPlayerQueueFactory__sget_SINGLETON ()
    returning i64
    (SecondaryPlayerQueueFactory__clinit)
    return (deref SecondaryPlayerQueueFactory__sv_SINGLETON)
# jsig SecondaryPlayerQueueFactory__sset_SINGLETON i64 -> i64
fn SecondaryPlayerQueueFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (SecondaryPlayerQueueFactory__clinit)
    SecondaryPlayerQueueFactory__sv_SINGLETON = v
    return v
# jsig SecondaryPlayerQueueFactory__clinit -> i64
fn SecondaryPlayerQueueFactory__clinit ()
    returning i64
    if ((deref SecondaryPlayerQueueFactory__sinit) != 0:i64)
        return 0:i64
    SecondaryPlayerQueueFactory__sinit = 1:i64
    (Object__clinit)
    SecondaryPlayerQueueFactory__sv_SINGLETON = (PlayerQueue__new_1 4:i64)
    return 0:i64
# jsig SecondaryPlayerQueueFactory__initFields i64 -> i64
fn SecondaryPlayerQueueFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SecondaryPlayerQueueFactory__init_0 i64 -> i64
fn SecondaryPlayerQueueFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SecondaryPlayerQueueFactory__initFields this)
# jsig SecondaryPlayerQueueFactory__new_0 -> i64
fn SecondaryPlayerQueueFactory__new_0 ()
    returning i64
    (SecondaryPlayerQueueFactory__clinit)
    local this : i64 = (jnew (deref jcid_SecondaryPlayerQueueFactory) (deref jsize_SecondaryPlayerQueueFactory))
    (SecondaryPlayerQueueFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SecondaryPlayerQueueFactory__s_getInstance_0 -> i64
fn SecondaryPlayerQueueFactory__s_getInstance_0 ()
    returning i64
    (SecondaryPlayerQueueFactory__clinit)
    return (SecondaryPlayerQueueFactory__sget_SINGLETON)

