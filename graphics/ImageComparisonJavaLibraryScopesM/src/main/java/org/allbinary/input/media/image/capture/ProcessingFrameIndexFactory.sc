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
# jpackage org.allbinary.input.media.image.capture
# jclass ProcessingFrameIndexFactory extends Object
global ProcessingFrameIndexFactory__sinit = 0:i64
global ProcessingFrameIndexFactory__sv_currentFrame = 0:i64
# jsig ProcessingFrameIndexFactory__sget_currentFrame -> i64
fn ProcessingFrameIndexFactory__sget_currentFrame ()
    returning i64
    (ProcessingFrameIndexFactory__clinit)
    return (deref ProcessingFrameIndexFactory__sv_currentFrame)
# jsig ProcessingFrameIndexFactory__sset_currentFrame i64 -> i64
fn ProcessingFrameIndexFactory__sset_currentFrame (v)
    returning i64
    let v = (jI v)
    (ProcessingFrameIndexFactory__clinit)
    ProcessingFrameIndexFactory__sv_currentFrame = v
    return v
# jsig ProcessingFrameIndexFactory__clinit -> i64
fn ProcessingFrameIndexFactory__clinit ()
    returning i64
    if ((deref ProcessingFrameIndexFactory__sinit) != 0:i64)
        return 0:i64
    ProcessingFrameIndexFactory__sinit = 1:i64
    (Object__clinit)
    ProcessingFrameIndexFactory__sv_currentFrame = 0:i64
    return 0:i64
# jsig ProcessingFrameIndexFactory__initFields i64 -> i64
fn ProcessingFrameIndexFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProcessingFrameIndexFactory__init_0 i64 -> i64
fn ProcessingFrameIndexFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProcessingFrameIndexFactory__initFields this)
    return 0:i64
# jsig ProcessingFrameIndexFactory__new_0 -> i64
fn ProcessingFrameIndexFactory__new_0 ()
    returning i64
    (ProcessingFrameIndexFactory__clinit)
    local this : i64 = (jnew (deref jcid_ProcessingFrameIndexFactory) (deref jsize_ProcessingFrameIndexFactory))
    (ProcessingFrameIndexFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProcessingFrameIndexFactory__s_next_0 -> i64
fn ProcessingFrameIndexFactory__s_next_0 ()
    returning i64
    (ProcessingFrameIndexFactory__clinit)
    return (jlsub (ProcessingFrameIndexFactory__sset_currentFrame (jladd (ProcessingFrameIndexFactory__sget_currentFrame) 1:i64)) 1:i64)

