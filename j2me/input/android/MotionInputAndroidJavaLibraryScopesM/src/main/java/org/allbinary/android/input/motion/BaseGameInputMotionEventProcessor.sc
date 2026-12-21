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
# jclass BaseGameInputMotionEventProcessor extends MotionEventProcessor
# jfield BaseGameInputMotionEventProcessor commonStrings gameMotionGestureListener
global BaseGameInputMotionEventProcessor__sinit = 0:i64
# jsig BaseGameInputMotionEventProcessor__clinit -> i64
fn BaseGameInputMotionEventProcessor__clinit ()
    returning i64
    if ((deref BaseGameInputMotionEventProcessor__sinit) != 0:i64)
        return 0:i64
    BaseGameInputMotionEventProcessor__sinit = 1:i64
    (MotionEventProcessor__clinit)
    return 0:i64
# jsig BaseGameInputMotionEventProcessor__initFields i64 -> i64
fn BaseGameInputMotionEventProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (BaseGameInputMotionEventProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameInputMotionEventProcessor__init_0 i64 -> i64
fn BaseGameInputMotionEventProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionEventProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BaseGameInputMotionEventProcessor__initFields this)
    (BaseGameInputMotionEventProcessor__uset_gameMotionGestureListener this (GameMotionGestureListener__new_1 (MotionGestureReceiveInterfaceFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListener_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BaseGameInputMotionEventProcessor__new_0 -> i64
fn BaseGameInputMotionEventProcessor__new_0 ()
    returning i64
    (BaseGameInputMotionEventProcessor__clinit)
    local this : i64 = (jnew (deref jcid_BaseGameInputMotionEventProcessor) (deref jsize_BaseGameInputMotionEventProcessor))
    (BaseGameInputMotionEventProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseGameInputMotionEventProcessor__m_process_1__pO__xMotionEvent i64 i64 -> i64
fn BaseGameInputMotionEventProcessor__m_process_1__pO__xMotionEvent (this p_motionEvent)
    returning i64
    let this = (jI this)
    let p_motionEvent = (jI p_motionEvent)
    local l_motionEvent : i64 = p_motionEvent
    return 0:i64
# jsig BaseGameInputMotionEventProcessor__m_addListener_0 i64 -> i64
fn BaseGameInputMotionEventProcessor__m_addListener_0 (this)
    returning i64
    let this = (jI this)
    local l_motionGesturesHandler : i64 = (BasicMotionGesturesHandler__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (deref l_motionGesturesHandler) (BaseGameInputMotionEventProcessor__uget_gameMotionGestureListener this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

