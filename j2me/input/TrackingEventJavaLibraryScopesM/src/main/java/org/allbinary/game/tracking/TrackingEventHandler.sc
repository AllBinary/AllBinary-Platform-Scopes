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
# jpackage org.allbinary.game.tracking
# jclass TrackingEventHandler extends BasicEventHandler
global TrackingEventHandler__sinit = 0:i64
global TrackingEventHandler__sv_instance = 0:i64
# jsig TrackingEventHandler__sget_instance -> i64
fn TrackingEventHandler__sget_instance ()
    returning i64
    (TrackingEventHandler__clinit)
    return (deref TrackingEventHandler__sv_instance)
# jsig TrackingEventHandler__sset_instance i64 -> i64
fn TrackingEventHandler__sset_instance (v)
    returning i64
    let v = (jI v)
    (TrackingEventHandler__clinit)
    TrackingEventHandler__sv_instance = v
    return v
# jsig TrackingEventHandler__clinit -> i64
fn TrackingEventHandler__clinit ()
    returning i64
    if ((deref TrackingEventHandler__sinit) != 0:i64)
        return 0:i64
    TrackingEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    TrackingEventHandler__sv_instance = (TrackingEventHandler__new_0)
    return 0:i64
# jsig TrackingEventHandler__initFields i64 -> i64
fn TrackingEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TrackingEventHandler__s_getInstance_0 -> i64
fn TrackingEventHandler__s_getInstance_0 ()
    returning i64
    (TrackingEventHandler__clinit)
    return (TrackingEventHandler__sget_instance)
# jsig TrackingEventHandler__init_0 i64 -> i64
fn TrackingEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackingEventHandler__initFields this)
    return 0:i64
# jsig TrackingEventHandler__new_0 -> i64
fn TrackingEventHandler__new_0 ()
    returning i64
    (TrackingEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_TrackingEventHandler) (deref jsize_TrackingEventHandler))
    (TrackingEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrackingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn TrackingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_trackingEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onMovement_1__hO__xTrackingEvent (deref l_trackingEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

