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
# jclass MotionEventProcessor extends Object
global MotionEventProcessor__sinit = 0:i64
# jsig MotionEventProcessor__clinit -> i64
fn MotionEventProcessor__clinit ()
    returning i64
    if ((deref MotionEventProcessor__sinit) != 0:i64)
        return 0:i64
    MotionEventProcessor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionEventProcessor__initFields i64 -> i64
fn MotionEventProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionEventProcessor__init_0 i64 -> i64
fn MotionEventProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionEventProcessor__initFields this)
    return 0:i64
# jsig MotionEventProcessor__new_0 -> i64
fn MotionEventProcessor__new_0 ()
    returning i64
    (MotionEventProcessor__clinit)
    local this : i64 = (jnew (deref jcid_MotionEventProcessor) (deref jsize_MotionEventProcessor))
    (MotionEventProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionEventProcessor__m_process_1__pO__xMotionEvent i64 i64 -> i64
fn MotionEventProcessor__m_process_1__pO__xMotionEvent (this p_motionEvent)
    returning i64
    let this = (jI this)
    let p_motionEvent = (jI p_motionEvent)
    local l_motionEvent : i64 = p_motionEvent
    return 0:i64

