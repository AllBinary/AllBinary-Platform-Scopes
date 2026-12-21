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
# jpackage org.allbinary.layer.event
# jclass ScrollMapEventHandler extends BasicEventHandler
global ScrollMapEventHandler__sinit = 0:i64
global ScrollMapEventHandler__sv_SINGLETON = 0:i64
# jsig ScrollMapEventHandler__sget_SINGLETON -> i64
fn ScrollMapEventHandler__sget_SINGLETON ()
    returning i64
    (ScrollMapEventHandler__clinit)
    return (deref ScrollMapEventHandler__sv_SINGLETON)
# jsig ScrollMapEventHandler__sset_SINGLETON i64 -> i64
fn ScrollMapEventHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (ScrollMapEventHandler__clinit)
    ScrollMapEventHandler__sv_SINGLETON = v
    return v
# jsig ScrollMapEventHandler__clinit -> i64
fn ScrollMapEventHandler__clinit ()
    returning i64
    if ((deref ScrollMapEventHandler__sinit) != 0:i64)
        return 0:i64
    ScrollMapEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    ScrollMapEventHandler__sv_SINGLETON = (ScrollMapEventHandler__new_0)
    return 0:i64
# jsig ScrollMapEventHandler__initFields i64 -> i64
fn ScrollMapEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScrollMapEventHandler__init_0 i64 -> i64
fn ScrollMapEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapEventHandler__initFields this)
    return 0:i64
# jsig ScrollMapEventHandler__new_0 -> i64
fn ScrollMapEventHandler__new_0 ()
    returning i64
    (ScrollMapEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_ScrollMapEventHandler) (deref jsize_ScrollMapEventHandler))
    (ScrollMapEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollMapEventHandler__s_getInstance_0 -> i64
fn ScrollMapEventHandler__s_getInstance_0 ()
    returning i64
    (ScrollMapEventHandler__clinit)
    return (ScrollMapEventHandler__sget_SINGLETON)
# jsig ScrollMapEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn ScrollMapEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_scrollMapEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onMoveEvent_1__hO__xScrollMapEvent (deref l_scrollMapEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

