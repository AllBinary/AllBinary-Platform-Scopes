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
# jpackage org.allbinary.game.midlet
# jclass DemoGameMidletEventHandler extends BasicEventHandler
global DemoGameMidletEventHandler__sinit = 0:i64
global DemoGameMidletEventHandler__sv_gameKeyEventHandler = 0:i64
# jsig DemoGameMidletEventHandler__sget_gameKeyEventHandler -> i64
fn DemoGameMidletEventHandler__sget_gameKeyEventHandler ()
    returning i64
    (DemoGameMidletEventHandler__clinit)
    return (deref DemoGameMidletEventHandler__sv_gameKeyEventHandler)
# jsig DemoGameMidletEventHandler__sset_gameKeyEventHandler i64 -> i64
fn DemoGameMidletEventHandler__sset_gameKeyEventHandler (v)
    returning i64
    let v = (jI v)
    (DemoGameMidletEventHandler__clinit)
    DemoGameMidletEventHandler__sv_gameKeyEventHandler = v
    return v
# jsig DemoGameMidletEventHandler__clinit -> i64
fn DemoGameMidletEventHandler__clinit ()
    returning i64
    if ((deref DemoGameMidletEventHandler__sinit) != 0:i64)
        return 0:i64
    DemoGameMidletEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    DemoGameMidletEventHandler__sv_gameKeyEventHandler = (DemoGameMidletEventHandler__new_0)
    return 0:i64
# jsig DemoGameMidletEventHandler__initFields i64 -> i64
fn DemoGameMidletEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoGameMidletEventHandler__init_0 i64 -> i64
fn DemoGameMidletEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoGameMidletEventHandler__initFields this)
    return 0:i64
# jsig DemoGameMidletEventHandler__new_0 -> i64
fn DemoGameMidletEventHandler__new_0 ()
    returning i64
    (DemoGameMidletEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_DemoGameMidletEventHandler) (deref jsize_DemoGameMidletEventHandler))
    (DemoGameMidletEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoGameMidletEventHandler__s_getInstance_0 -> i64
fn DemoGameMidletEventHandler__s_getInstance_0 ()
    returning i64
    (DemoGameMidletEventHandler__clinit)
    return (DemoGameMidletEventHandler__sget_gameKeyEventHandler)
# jsig DemoGameMidletEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn DemoGameMidletEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_demoGameMidletEventListener : i64 = (deref l_eventListenerInterface)
    (jm_onDemoGameMidletEvent_1__hO__xDemoGameMidletEvent (deref l_demoGameMidletEventListener) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

