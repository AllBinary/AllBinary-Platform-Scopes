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
# jpackage org.allbinary.bounds.event
# jclass BoundsChangeEventHandler extends BasicEventHandler
global BoundsChangeEventHandler__sinit = 0:i64
global BoundsChangeEventHandler__sv_SINGLETON = 0:i64
# jsig BoundsChangeEventHandler__sget_SINGLETON -> i64
fn BoundsChangeEventHandler__sget_SINGLETON ()
    returning i64
    (BoundsChangeEventHandler__clinit)
    return (deref BoundsChangeEventHandler__sv_SINGLETON)
# jsig BoundsChangeEventHandler__sset_SINGLETON i64 -> i64
fn BoundsChangeEventHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (BoundsChangeEventHandler__clinit)
    BoundsChangeEventHandler__sv_SINGLETON = v
    return v
# jsig BoundsChangeEventHandler__clinit -> i64
fn BoundsChangeEventHandler__clinit ()
    returning i64
    if ((deref BoundsChangeEventHandler__sinit) != 0:i64)
        return 0:i64
    BoundsChangeEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    BoundsChangeEventHandler__sv_SINGLETON = (BoundsChangeEventHandler__new_0)
    return 0:i64
# jsig BoundsChangeEventHandler__initFields i64 -> i64
fn BoundsChangeEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BoundsChangeEventHandler__init_0 i64 -> i64
fn BoundsChangeEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BoundsChangeEventHandler__initFields this)
    return 0:i64
# jsig BoundsChangeEventHandler__new_0 -> i64
fn BoundsChangeEventHandler__new_0 ()
    returning i64
    (BoundsChangeEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_BoundsChangeEventHandler) (deref jsize_BoundsChangeEventHandler))
    (BoundsChangeEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BoundsChangeEventHandler__s_getInstance_0 -> i64
fn BoundsChangeEventHandler__s_getInstance_0 ()
    returning i64
    (BoundsChangeEventHandler__clinit)
    return (BoundsChangeEventHandler__sget_SINGLETON)
# jsig BoundsChangeEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn BoundsChangeEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_boundsChangeEventListener : i64 = (deref l_eventListenerInterface)
    (jm_onBoundsChangeEvent_1__hO__xBoundsChangeEvent (deref l_boundsChangeEventListener) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

