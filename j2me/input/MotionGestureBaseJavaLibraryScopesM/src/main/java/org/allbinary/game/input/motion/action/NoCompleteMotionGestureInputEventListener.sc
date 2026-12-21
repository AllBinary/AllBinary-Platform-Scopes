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
# jpackage org.allbinary.game.input.motion.action
# jclass NoCompleteMotionGestureInputEventListener extends CompleteMotionGestureInputEventListener
global NoCompleteMotionGestureInputEventListener__sinit = 0:i64
global NoCompleteMotionGestureInputEventListener__sv_instance = 0:i64
# jsig NoCompleteMotionGestureInputEventListener__sget_instance -> i64
fn NoCompleteMotionGestureInputEventListener__sget_instance ()
    returning i64
    (NoCompleteMotionGestureInputEventListener__clinit)
    return (deref NoCompleteMotionGestureInputEventListener__sv_instance)
# jsig NoCompleteMotionGestureInputEventListener__sset_instance i64 -> i64
fn NoCompleteMotionGestureInputEventListener__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoCompleteMotionGestureInputEventListener__clinit)
    NoCompleteMotionGestureInputEventListener__sv_instance = v
    return v
# jsig NoCompleteMotionGestureInputEventListener__clinit -> i64
fn NoCompleteMotionGestureInputEventListener__clinit ()
    returning i64
    if ((deref NoCompleteMotionGestureInputEventListener__sinit) != 0:i64)
        return 0:i64
    NoCompleteMotionGestureInputEventListener__sinit = 1:i64
    (CompleteMotionGestureInputEventListener__clinit)
    NoCompleteMotionGestureInputEventListener__sv_instance = (NoCompleteMotionGestureInputEventListener__new_0)
    return 0:i64
# jsig NoCompleteMotionGestureInputEventListener__initFields i64 -> i64
fn NoCompleteMotionGestureInputEventListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoCompleteMotionGestureInputEventListener__init_0 i64 -> i64
fn NoCompleteMotionGestureInputEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (CompleteMotionGestureInputEventListener__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoCompleteMotionGestureInputEventListener__initFields this)
    return 0:i64
# jsig NoCompleteMotionGestureInputEventListener__new_0 -> i64
fn NoCompleteMotionGestureInputEventListener__new_0 ()
    returning i64
    (NoCompleteMotionGestureInputEventListener__clinit)
    local this : i64 = (jnew (deref jcid_NoCompleteMotionGestureInputEventListener) (deref jsize_NoCompleteMotionGestureInputEventListener))
    (NoCompleteMotionGestureInputEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoCompleteMotionGestureInputEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn NoCompleteMotionGestureInputEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoCompleteMotionGestureInputEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent i64 i64 -> i64
fn NoCompleteMotionGestureInputEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent (this p_completeMotionGestureInputEvent)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEvent = (jI p_completeMotionGestureInputEvent)
    local l_completeMotionGestureInputEvent : i64 = p_completeMotionGestureInputEvent
    return 0:i64
# jsig NoCompleteMotionGestureInputEventListener__s_getInstance_0 -> i64
fn NoCompleteMotionGestureInputEventListener__s_getInstance_0 ()
    returning i64
    (NoCompleteMotionGestureInputEventListener__clinit)
    return (NoCompleteMotionGestureInputEventListener__sget_instance)

