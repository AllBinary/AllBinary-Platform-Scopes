#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2009 AllBinary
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
# jpackage org.allbinary.android.input.motion
# jclass NoMotionEventProcessor extends MotionEventProcessor
global NoMotionEventProcessor__sinit = 0:i64
global NoMotionEventProcessor__sv_SINGLETON = 0:i64
# jsig NoMotionEventProcessor__sget_SINGLETON -> i64
fn NoMotionEventProcessor__sget_SINGLETON ()
    returning i64
    (NoMotionEventProcessor__clinit)
    return (deref NoMotionEventProcessor__sv_SINGLETON)
# jsig NoMotionEventProcessor__sset_SINGLETON i64 -> i64
fn NoMotionEventProcessor__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (NoMotionEventProcessor__clinit)
    NoMotionEventProcessor__sv_SINGLETON = v
    return v
# jsig NoMotionEventProcessor__clinit -> i64
fn NoMotionEventProcessor__clinit ()
    returning i64
    if ((deref NoMotionEventProcessor__sinit) != 0:i64)
        return 0:i64
    NoMotionEventProcessor__sinit = 1:i64
    (MotionEventProcessor__clinit)
    NoMotionEventProcessor__sv_SINGLETON = (MotionEventProcessor__new_0)
    return 0:i64
# jsig NoMotionEventProcessor__initFields i64 -> i64
fn NoMotionEventProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoMotionEventProcessor__init_0 i64 -> i64
fn NoMotionEventProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionEventProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoMotionEventProcessor__initFields this)
# jsig NoMotionEventProcessor__new_0 -> i64
fn NoMotionEventProcessor__new_0 ()
    returning i64
    (NoMotionEventProcessor__clinit)
    local this : i64 = (jnew (deref jcid_NoMotionEventProcessor) (deref jsize_NoMotionEventProcessor))
    (NoMotionEventProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoMotionEventProcessor__s_getInstance_0 -> i64
fn NoMotionEventProcessor__s_getInstance_0 ()
    returning i64
    (NoMotionEventProcessor__clinit)
    return (NoMotionEventProcessor__sget_SINGLETON)

