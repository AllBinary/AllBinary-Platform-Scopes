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
# jpackage org.allbinary.input.motion.gesture.observer
# jclass ScrolledMotionGesturesHandler extends BasicEventHandler
global ScrolledMotionGesturesHandler__sinit = 0:i64
global ScrolledMotionGesturesHandler__sv_SINGLETON = 0:i64
# jsig ScrolledMotionGesturesHandler__sget_SINGLETON -> i64
fn ScrolledMotionGesturesHandler__sget_SINGLETON ()
    returning i64
    (ScrolledMotionGesturesHandler__clinit)
    return (deref ScrolledMotionGesturesHandler__sv_SINGLETON)
# jsig ScrolledMotionGesturesHandler__sset_SINGLETON i64 -> i64
fn ScrolledMotionGesturesHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (ScrolledMotionGesturesHandler__clinit)
    ScrolledMotionGesturesHandler__sv_SINGLETON = v
    return v
# jsig ScrolledMotionGesturesHandler__clinit -> i64
fn ScrolledMotionGesturesHandler__clinit ()
    returning i64
    if ((deref ScrolledMotionGesturesHandler__sinit) != 0:i64)
        return 0:i64
    ScrolledMotionGesturesHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    ScrolledMotionGesturesHandler__sv_SINGLETON = (ScrolledMotionGesturesHandler__new_0)
    return 0:i64
# jsig ScrolledMotionGesturesHandler__initFields i64 -> i64
fn ScrolledMotionGesturesHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrolledMotionGesturesHandler__s_getInstance_0 -> i64
fn ScrolledMotionGesturesHandler__s_getInstance_0 ()
    returning i64
    (ScrolledMotionGesturesHandler__clinit)
    return (ScrolledMotionGesturesHandler__sget_SINGLETON)
# jsig ScrolledMotionGesturesHandler__init_0 i64 -> i64
fn ScrolledMotionGesturesHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrolledMotionGesturesHandler__initFields this)
    return 0:i64
# jsig ScrolledMotionGesturesHandler__new_0 -> i64
fn ScrolledMotionGesturesHandler__new_0 ()
    returning i64
    (ScrolledMotionGesturesHandler__clinit)
    local this : i64 = (jnew (deref jcid_ScrolledMotionGesturesHandler) (deref jsize_ScrolledMotionGesturesHandler))
    (ScrolledMotionGesturesHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrolledMotionGesturesHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn ScrolledMotionGesturesHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_baseMotionGestureEventListener : i64 = (deref l_eventListenerInterface)
    (jm_onScrolledMotionGestureEvent_1__hO__xMotionGestureEvent (deref l_baseMotionGestureEventListener) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

