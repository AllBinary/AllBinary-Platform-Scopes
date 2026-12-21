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
# jpackage org.allbinary.graphics.displayable.event
# jclass DisplayChangeEventHandler extends BasicEventHandler
global DisplayChangeEventHandler__sinit = 0:i64
global DisplayChangeEventHandler__sv_SINGLETON = 0:i64
# jsig DisplayChangeEventHandler__sget_SINGLETON -> i64
fn DisplayChangeEventHandler__sget_SINGLETON ()
    returning i64
    (DisplayChangeEventHandler__clinit)
    return (deref DisplayChangeEventHandler__sv_SINGLETON)
# jsig DisplayChangeEventHandler__sset_SINGLETON i64 -> i64
fn DisplayChangeEventHandler__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (DisplayChangeEventHandler__clinit)
    DisplayChangeEventHandler__sv_SINGLETON = v
    return v
# jsig DisplayChangeEventHandler__clinit -> i64
fn DisplayChangeEventHandler__clinit ()
    returning i64
    if ((deref DisplayChangeEventHandler__sinit) != 0:i64)
        return 0:i64
    DisplayChangeEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    DisplayChangeEventHandler__sv_SINGLETON = (DisplayChangeEventHandler__new_0)
    return 0:i64
# jsig DisplayChangeEventHandler__initFields i64 -> i64
fn DisplayChangeEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DisplayChangeEventHandler__s_getInstance_0 -> i64
fn DisplayChangeEventHandler__s_getInstance_0 ()
    returning i64
    (DisplayChangeEventHandler__clinit)
    return (DisplayChangeEventHandler__sget_SINGLETON)
# jsig DisplayChangeEventHandler__init_0 i64 -> i64
fn DisplayChangeEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayChangeEventHandler__initFields this)
    return 0:i64
# jsig DisplayChangeEventHandler__new_0 -> i64
fn DisplayChangeEventHandler__new_0 ()
    returning i64
    (DisplayChangeEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_DisplayChangeEventHandler) (deref jsize_DisplayChangeEventHandler))
    (DisplayChangeEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DisplayChangeEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn DisplayChangeEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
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

