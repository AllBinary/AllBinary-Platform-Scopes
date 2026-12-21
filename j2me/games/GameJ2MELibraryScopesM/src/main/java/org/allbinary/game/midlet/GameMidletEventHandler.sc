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
# jclass GameMidletEventHandler extends BasicEventHandler
global GameMidletEventHandler__sinit = 0:i64
global GameMidletEventHandler__sv_gameKeyEventHandler = 0:i64
# jsig GameMidletEventHandler__sget_gameKeyEventHandler -> i64
fn GameMidletEventHandler__sget_gameKeyEventHandler ()
    returning i64
    (GameMidletEventHandler__clinit)
    return (deref GameMidletEventHandler__sv_gameKeyEventHandler)
# jsig GameMidletEventHandler__sset_gameKeyEventHandler i64 -> i64
fn GameMidletEventHandler__sset_gameKeyEventHandler (v)
    returning i64
    let v = (jI v)
    (GameMidletEventHandler__clinit)
    GameMidletEventHandler__sv_gameKeyEventHandler = v
    return v
# jsig GameMidletEventHandler__clinit -> i64
fn GameMidletEventHandler__clinit ()
    returning i64
    if ((deref GameMidletEventHandler__sinit) != 0:i64)
        return 0:i64
    GameMidletEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    GameMidletEventHandler__sv_gameKeyEventHandler = (GameMidletEventHandler__new_0)
    return 0:i64
# jsig GameMidletEventHandler__initFields i64 -> i64
fn GameMidletEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameMidletEventHandler__init_0 i64 -> i64
fn GameMidletEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMidletEventHandler__initFields this)
    return 0:i64
# jsig GameMidletEventHandler__new_0 -> i64
fn GameMidletEventHandler__new_0 ()
    returning i64
    (GameMidletEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GameMidletEventHandler) (deref jsize_GameMidletEventHandler))
    (GameMidletEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameMidletEventHandler__s_getInstance_0 -> i64
fn GameMidletEventHandler__s_getInstance_0 ()
    returning i64
    (GameMidletEventHandler__clinit)
    return (GameMidletEventHandler__sget_gameKeyEventHandler)
# jsig GameMidletEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn GameMidletEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_gameMidletEventListener : i64 = (deref l_eventListenerInterface)
    (jm_onGameEnd_1__hO__xAllBinaryEventObject (deref l_gameMidletEventListener) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

