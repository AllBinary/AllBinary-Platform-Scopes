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
# jpackage org.allbinary.game.input.mapping.event
# jclass InputMappingEventHandler extends BasicEventHandler
global InputMappingEventHandler__sinit = 0:i64
global InputMappingEventHandler__sv_gameKeyEventHandler = 0:i64
# jsig InputMappingEventHandler__sget_gameKeyEventHandler -> i64
fn InputMappingEventHandler__sget_gameKeyEventHandler ()
    returning i64
    (InputMappingEventHandler__clinit)
    return (deref InputMappingEventHandler__sv_gameKeyEventHandler)
# jsig InputMappingEventHandler__sset_gameKeyEventHandler i64 -> i64
fn InputMappingEventHandler__sset_gameKeyEventHandler (v)
    returning i64
    let v = (jI v)
    (InputMappingEventHandler__clinit)
    InputMappingEventHandler__sv_gameKeyEventHandler = v
    return v
# jsig InputMappingEventHandler__clinit -> i64
fn InputMappingEventHandler__clinit ()
    returning i64
    if ((deref InputMappingEventHandler__sinit) != 0:i64)
        return 0:i64
    InputMappingEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    InputMappingEventHandler__sv_gameKeyEventHandler = (InputMappingEventHandler__new_0)
    return 0:i64
# jsig InputMappingEventHandler__initFields i64 -> i64
fn InputMappingEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InputMappingEventHandler__init_0 i64 -> i64
fn InputMappingEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputMappingEventHandler__initFields this)
    return 0:i64
# jsig InputMappingEventHandler__new_0 -> i64
fn InputMappingEventHandler__new_0 ()
    returning i64
    (InputMappingEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_InputMappingEventHandler) (deref jsize_InputMappingEventHandler))
    (InputMappingEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputMappingEventHandler__s_getInstance_0 -> i64
fn InputMappingEventHandler__s_getInstance_0 ()
    returning i64
    (InputMappingEventHandler__clinit)
    return (InputMappingEventHandler__sget_gameKeyEventHandler)
# jsig InputMappingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface i64 i64 i64 -> i64
fn InputMappingEventHandler__m_process_2__pOO__xAllBinaryEventObject_EventListenerInterface (this p_eventObject p_eventListenerInterface)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    let p_eventListenerInterface = (jI p_eventListenerInterface)
    local l_eventObject : i64 = p_eventObject
    local l_eventListenerInterface : i64 = p_eventListenerInterface
    local l_inputMappingEventListenerInterface : i64 = (deref l_eventListenerInterface)
    (jm_onInputMappingEvent_1__hO__xInputMappingEvent (deref l_inputMappingEventListenerInterface) (deref l_eventObject))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

