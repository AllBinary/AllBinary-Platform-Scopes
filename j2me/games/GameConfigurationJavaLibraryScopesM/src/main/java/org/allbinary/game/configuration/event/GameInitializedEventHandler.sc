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
# jpackage org.allbinary.game.configuration.event
# jclass GameInitializedEventHandler extends BasicEventHandler
global GameInitializedEventHandler__sinit = 0:i64
global GameInitializedEventHandler__sv_gameKeyEventHandler = 0:i64
# jsig GameInitializedEventHandler__sget_gameKeyEventHandler -> i64
fn GameInitializedEventHandler__sget_gameKeyEventHandler ()
    returning i64
    (GameInitializedEventHandler__clinit)
    return (deref GameInitializedEventHandler__sv_gameKeyEventHandler)
# jsig GameInitializedEventHandler__sset_gameKeyEventHandler i64 -> i64
fn GameInitializedEventHandler__sset_gameKeyEventHandler (v)
    returning i64
    let v = (jI v)
    (GameInitializedEventHandler__clinit)
    GameInitializedEventHandler__sv_gameKeyEventHandler = v
    return v
# jsig GameInitializedEventHandler__clinit -> i64
fn GameInitializedEventHandler__clinit ()
    returning i64
    if ((deref GameInitializedEventHandler__sinit) != 0:i64)
        return 0:i64
    GameInitializedEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    GameInitializedEventHandler__sv_gameKeyEventHandler = (GameInitializedEventHandler__new_0)
    return 0:i64
# jsig GameInitializedEventHandler__initFields i64 -> i64
fn GameInitializedEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInitializedEventHandler__init_0 i64 -> i64
fn GameInitializedEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInitializedEventHandler__initFields this)
    return 0:i64
# jsig GameInitializedEventHandler__new_0 -> i64
fn GameInitializedEventHandler__new_0 ()
    returning i64
    (GameInitializedEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GameInitializedEventHandler) (deref jsize_GameInitializedEventHandler))
    (GameInitializedEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInitializedEventHandler__s_getInstance_0 -> i64
fn GameInitializedEventHandler__s_getInstance_0 ()
    returning i64
    (GameInitializedEventHandler__clinit)
    return (GameInitializedEventHandler__sget_gameKeyEventHandler)
# jsig GameInitializedEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn GameInitializedEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_gameInitializedListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onGameInitialized_1__hO__xGameInitializedEvent (deref l_gameInitializedListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

