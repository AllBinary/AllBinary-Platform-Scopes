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
# jclass GameFeatureEventHandler extends BasicEventHandler
global GameFeatureEventHandler__sinit = 0:i64
global GameFeatureEventHandler__sv_gameKeyEventHandler = 0:i64
# jsig GameFeatureEventHandler__sget_gameKeyEventHandler -> i64
fn GameFeatureEventHandler__sget_gameKeyEventHandler ()
    returning i64
    (GameFeatureEventHandler__clinit)
    return (deref GameFeatureEventHandler__sv_gameKeyEventHandler)
# jsig GameFeatureEventHandler__sset_gameKeyEventHandler i64 -> i64
fn GameFeatureEventHandler__sset_gameKeyEventHandler (v)
    returning i64
    let v = (jI v)
    (GameFeatureEventHandler__clinit)
    GameFeatureEventHandler__sv_gameKeyEventHandler = v
    return v
# jsig GameFeatureEventHandler__clinit -> i64
fn GameFeatureEventHandler__clinit ()
    returning i64
    if ((deref GameFeatureEventHandler__sinit) != 0:i64)
        return 0:i64
    GameFeatureEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    GameFeatureEventHandler__sv_gameKeyEventHandler = (GameFeatureEventHandler__new_0)
    return 0:i64
# jsig GameFeatureEventHandler__initFields i64 -> i64
fn GameFeatureEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameFeatureEventHandler__init_0 i64 -> i64
fn GameFeatureEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureEventHandler__initFields this)
    return 0:i64
# jsig GameFeatureEventHandler__new_0 -> i64
fn GameFeatureEventHandler__new_0 ()
    returning i64
    (GameFeatureEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureEventHandler) (deref jsize_GameFeatureEventHandler))
    (GameFeatureEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureEventHandler__s_getInstance_0 -> i64
fn GameFeatureEventHandler__s_getInstance_0 ()
    returning i64
    (GameFeatureEventHandler__clinit)
    return (GameFeatureEventHandler__sget_gameKeyEventHandler)
# jsig GameFeatureEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn GameFeatureEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_gameFeatureListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onGameFeatureChange_1__hO__xGameFeatureEvent (deref l_gameFeatureListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

