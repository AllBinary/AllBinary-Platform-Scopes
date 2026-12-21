#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.graphics.displayable.event
# jclass LastDisplayChangeEventHandler extends BasicEventHandler
global LastDisplayChangeEventHandler__sinit = 0:i64
global LastDisplayChangeEventHandler__sv_SINGLETON = 0:i64
# jsig LastDisplayChangeEventHandler__sget_SINGLETON -> i64
fn LastDisplayChangeEventHandler__sget_SINGLETON ()
    returning i64
    (LastDisplayChangeEventHandler__clinit)
    return (deref LastDisplayChangeEventHandler__sv_SINGLETON)
# jsig LastDisplayChangeEventHandler__sset_SINGLETON i64 -> i64
fn LastDisplayChangeEventHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (LastDisplayChangeEventHandler__clinit)
    LastDisplayChangeEventHandler__sv_SINGLETON = v
    return v
# jsig LastDisplayChangeEventHandler__clinit -> i64
fn LastDisplayChangeEventHandler__clinit ()
    returning i64
    if ((deref LastDisplayChangeEventHandler__sinit) != 0:i64)
        return 0:i64
    LastDisplayChangeEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    LastDisplayChangeEventHandler__sv_SINGLETON = (LastDisplayChangeEventHandler__new_0)
    return 0:i64
# jsig LastDisplayChangeEventHandler__initFields i64 -> i64
fn LastDisplayChangeEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LastDisplayChangeEventHandler__s_getInstance_0 -> i64
fn LastDisplayChangeEventHandler__s_getInstance_0 ()
    returning i64
    (LastDisplayChangeEventHandler__clinit)
    return (LastDisplayChangeEventHandler__sget_SINGLETON)
# jsig LastDisplayChangeEventHandler__init_0 i64 -> i64
fn LastDisplayChangeEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LastDisplayChangeEventHandler__initFields this)
    return 0:i64
# jsig LastDisplayChangeEventHandler__new_0 -> i64
fn LastDisplayChangeEventHandler__new_0 ()
    returning i64
    (LastDisplayChangeEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_LastDisplayChangeEventHandler) (deref jsize_LastDisplayChangeEventHandler))
    (LastDisplayChangeEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LastDisplayChangeEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn LastDisplayChangeEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_displayChangeEventListener : i64 = (deref l_eventListenerInterface)
    (jm_onDisplayChangeEvent_1__hO__xDisplayChangeEvent (deref l_displayChangeEventListener) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

