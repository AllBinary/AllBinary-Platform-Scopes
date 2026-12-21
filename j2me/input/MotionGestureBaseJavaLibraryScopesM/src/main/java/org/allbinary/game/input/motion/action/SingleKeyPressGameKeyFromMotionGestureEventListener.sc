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
# jpackage org.allbinary.game.input.motion.action
# jclass SingleKeyPressGameKeyFromMotionGestureEventListener extends CompleteMotionGestureInputEventListener
# jfield SingleKeyPressGameKeyFromMotionGestureEventListener logUtil
global SingleKeyPressGameKeyFromMotionGestureEventListener__sinit = 0:i64
# jsig SingleKeyPressGameKeyFromMotionGestureEventListener__clinit -> i64
fn SingleKeyPressGameKeyFromMotionGestureEventListener__clinit ()
    returning i64
    if ((deref SingleKeyPressGameKeyFromMotionGestureEventListener__sinit) != 0:i64)
        return 0:i64
    SingleKeyPressGameKeyFromMotionGestureEventListener__sinit = 1:i64
    (CompleteMotionGestureInputEventListener__clinit)
    return 0:i64
# jsig SingleKeyPressGameKeyFromMotionGestureEventListener__initFields i64 -> i64
fn SingleKeyPressGameKeyFromMotionGestureEventListener__initFields (this)
    returning i64
    let this = (jI this)
    (SingleKeyPressGameKeyFromMotionGestureEventListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SingleKeyPressGameKeyFromMotionGestureEventListener__init_0 i64 -> i64
fn SingleKeyPressGameKeyFromMotionGestureEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (CompleteMotionGestureInputEventListener__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SingleKeyPressGameKeyFromMotionGestureEventListener__initFields this)
# jsig SingleKeyPressGameKeyFromMotionGestureEventListener__new_0 -> i64
fn SingleKeyPressGameKeyFromMotionGestureEventListener__new_0 ()
    returning i64
    (SingleKeyPressGameKeyFromMotionGestureEventListener__clinit)
    local this : i64 = (jnew (deref jcid_SingleKeyPressGameKeyFromMotionGestureEventListener) (deref jsize_SingleKeyPressGameKeyFromMotionGestureEventListener))
    (SingleKeyPressGameKeyFromMotionGestureEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SingleKeyPressGameKeyFromMotionGestureEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn SingleKeyPressGameKeyFromMotionGestureEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SingleKeyPressGameKeyFromMotionGestureEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent i64 i64 -> i64
fn SingleKeyPressGameKeyFromMotionGestureEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent (this p_completeMotionGestureInputEvent)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEvent = (jI p_completeMotionGestureInputEvent)
    local l_completeMotionGestureInputEvent : i64 = p_completeMotionGestureInputEvent
    loop ()
        local l_gameKeyCompleteMotionGestureInputEvent : i64 = (deref l_completeMotionGestureInputEvent)
        local l_gameKeyEvent : i64 = (jm_getGameKeyEvent_0 (deref l_gameKeyCompleteMotionGestureInputEvent))
        if ((deref jexc) != 0:i64)
            break;
        (jm_fireEvent_1__hO__xGameKeyEvent (PressGameKeyEventHandler__s_getInstance_0) (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (SingleKeyPressGameKeyFromMotionGestureEventListener__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "onCompleteMotionGestureInputEvent") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

