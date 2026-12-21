#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass NullInputMappingEventListener extends Object implements InputMappingEventListenerInterface
global NullInputMappingEventListener__sinit = 0:i64
global NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER = 0:i64
# jsig NullInputMappingEventListener__sget_NULL_INPUT_MAPPING_EVENT_LISTENER -> i64
fn NullInputMappingEventListener__sget_NULL_INPUT_MAPPING_EVENT_LISTENER ()
    returning i64
    (NullInputMappingEventListener__clinit)
    return (deref NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER)
# jsig NullInputMappingEventListener__sset_NULL_INPUT_MAPPING_EVENT_LISTENER i64 -> i64
fn NullInputMappingEventListener__sset_NULL_INPUT_MAPPING_EVENT_LISTENER (v)
    returning i64
    let v = (jI v)
    (NullInputMappingEventListener__clinit)
    NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER = v
    return v
# jsig NullInputMappingEventListener__clinit -> i64
fn NullInputMappingEventListener__clinit ()
    returning i64
    if ((deref NullInputMappingEventListener__sinit) != 0:i64)
        return 0:i64
    NullInputMappingEventListener__sinit = 1:i64
    (Object__clinit)
    NullInputMappingEventListener__sv_NULL_INPUT_MAPPING_EVENT_LISTENER = (NullInputMappingEventListener__new_0)
    return 0:i64
# jsig NullInputMappingEventListener__initFields i64 -> i64
fn NullInputMappingEventListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullInputMappingEventListener__init_0 i64 -> i64
fn NullInputMappingEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullInputMappingEventListener__initFields this)
# jsig NullInputMappingEventListener__new_0 -> i64
fn NullInputMappingEventListener__new_0 ()
    returning i64
    (NullInputMappingEventListener__clinit)
    local this : i64 = (jnew (deref jcid_NullInputMappingEventListener) (deref jsize_NullInputMappingEventListener))
    (NullInputMappingEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullInputMappingEventListener__m_onInputMappingEvent_1__pO__xInputMappingEvent i64 i64 -> i64
fn NullInputMappingEventListener__m_onInputMappingEvent_1__pO__xInputMappingEvent (this p_inputMappingEvent)
    returning i64
    let this = (jI this)
    let p_inputMappingEvent = (jI p_inputMappingEvent)
    local l_inputMappingEvent : i64 = p_inputMappingEvent
    return 0:i64
# jsig NullInputMappingEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn NullInputMappingEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    return 0:i64

