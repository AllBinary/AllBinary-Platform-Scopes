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
# jpackage org.allbinary.game.input.mapping
# jclass MotionInputMappingEventListener extends Object implements InputMappingEventListenerInterface
global MotionInputMappingEventListener__sinit = 0:i64
# jsig MotionInputMappingEventListener__clinit -> i64
fn MotionInputMappingEventListener__clinit ()
    returning i64
    if ((deref MotionInputMappingEventListener__sinit) != 0:i64)
        return 0:i64
    MotionInputMappingEventListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionInputMappingEventListener__initFields i64 -> i64
fn MotionInputMappingEventListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MotionInputMappingEventListener__init_0 i64 -> i64
fn MotionInputMappingEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MotionInputMappingEventListener__initFields this)
# jsig MotionInputMappingEventListener__new_0 -> i64
fn MotionInputMappingEventListener__new_0 ()
    returning i64
    (MotionInputMappingEventListener__clinit)
    local this : i64 = (jnew (deref jcid_MotionInputMappingEventListener) (deref jsize_MotionInputMappingEventListener))
    (MotionInputMappingEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionInputMappingEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn MotionInputMappingEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionInputMappingEventListener__m_onInputMappingEvent_1__pO__xInputMappingEvent i64 i64 -> i64
fn MotionInputMappingEventListener__m_onInputMappingEvent_1__pO__xInputMappingEvent (this p_inputMappingEvent)
    returning i64
    let this = (jI this)
    let p_inputMappingEvent = (jI p_inputMappingEvent)
    local l_inputMappingEvent : i64 = p_inputMappingEvent
    (jm_updateAll_0 (GameKeyCompleteMotionGestureInputEventFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateAll_1__hU (BasicTouchInputFactory__s_getInstance_0) (jm_getInputToGameKeyMapping_0 (deref l_inputMappingEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

