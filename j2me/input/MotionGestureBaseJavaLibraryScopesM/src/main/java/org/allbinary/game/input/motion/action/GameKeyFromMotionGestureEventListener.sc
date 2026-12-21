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
# jclass GameKeyFromMotionGestureEventListener extends CompleteMotionGestureInputEventListener
# jfield GameKeyFromMotionGestureEventListener logUtil previousGameKeyEvent
global GameKeyFromMotionGestureEventListener__sinit = 0:i64
# jsig GameKeyFromMotionGestureEventListener__clinit -> i64
fn GameKeyFromMotionGestureEventListener__clinit ()
    returning i64
    if ((deref GameKeyFromMotionGestureEventListener__sinit) != 0:i64)
        return 0:i64
    GameKeyFromMotionGestureEventListener__sinit = 1:i64
    (CompleteMotionGestureInputEventListener__clinit)
    return 0:i64
# jsig GameKeyFromMotionGestureEventListener__initFields i64 -> i64
fn GameKeyFromMotionGestureEventListener__initFields (this)
    returning i64
    let this = (jI this)
    (GameKeyFromMotionGestureEventListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameKeyFromMotionGestureEventListener__uset_previousGameKeyEvent this (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyFromMotionGestureEventListener__init_0 i64 -> i64
fn GameKeyFromMotionGestureEventListener__init_0 (this)
    returning i64
    let this = (jI this)
    (CompleteMotionGestureInputEventListener__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameKeyFromMotionGestureEventListener__initFields this)
# jsig GameKeyFromMotionGestureEventListener__new_0 -> i64
fn GameKeyFromMotionGestureEventListener__new_0 ()
    returning i64
    (GameKeyFromMotionGestureEventListener__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyFromMotionGestureEventListener) (deref jsize_GameKeyFromMotionGestureEventListener))
    (GameKeyFromMotionGestureEventListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyFromMotionGestureEventListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameKeyFromMotionGestureEventListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameKeyFromMotionGestureEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent i64 i64 -> i64
fn GameKeyFromMotionGestureEventListener__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent (this p_completeMotionGestureInputEvent)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEvent = (jI p_completeMotionGestureInputEvent)
    local l_completeMotionGestureInputEvent : i64 = p_completeMotionGestureInputEvent
    loop ()
        local l_gameKeyCompleteMotionGestureInputEvent : i64 = (deref l_completeMotionGestureInputEvent)
        local l_gameKeyEvent : i64 = (jm_getGameKeyEvent_0 (deref l_gameKeyCompleteMotionGestureInputEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_gameKeyEvent) != (GameKeyFromMotionGestureEventListener__uget_previousGameKeyEvent this))))
            if (jt (jb ((GameKeyFromMotionGestureEventListener__uget_previousGameKeyEvent this) != (GameKeyEvent__sget_NONE))))
                (jm_fireEvent_1__hO (UpGameKeyEventHandler__s_getInstance_0) (GameKeyFromMotionGestureEventListener__uget_previousGameKeyEvent this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (GameKeyFromMotionGestureEventListener__uset_previousGameKeyEvent this (deref l_gameKeyEvent))
            if (jt (jb ((jt (jb ((deref l_gameKeyEvent) != 0:i64))) and (jt (jb ((deref l_gameKeyEvent) != (GameKeyEvent__sget_NONE)))))))
                (jm_fireEvent_1__hO__xGameKeyEvent (DownGameKeyEventHandler__s_getInstance_0) (deref l_gameKeyEvent))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameKeyFromMotionGestureEventListener__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "onCompleteMotionGestureInputEvent") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

