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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonsPaintableComposite extends ProcessPaintable implements CompleteMotionGestureInputEventListenerInterface
# jfield TouchButtonsPaintableComposite logUtil commonStrings inputMappingInterface touchButtonsPaintable timeHelper released METHOD_NAME RELEASE FAST_REPEAT IGNORE
global TouchButtonsPaintableComposite__sinit = 0:i64
# jsig TouchButtonsPaintableComposite__clinit -> i64
fn TouchButtonsPaintableComposite__clinit ()
    returning i64
    if ((deref TouchButtonsPaintableComposite__sinit) != 0:i64)
        return 0:i64
    TouchButtonsPaintableComposite__sinit = 1:i64
    (ProcessPaintable__clinit)
    return 0:i64
# jsig TouchButtonsPaintableComposite__initFields i64 -> i64
fn TouchButtonsPaintableComposite__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonsPaintableComposite__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_timeHelper this (TimeDelayHelper__new_1 250:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_released this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_METHOD_NAME this (jr_str "onCompleteMotionGestureInputEvent"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_RELEASE this (jr_str "Ignoring: MotionGestureInput Release"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_FAST_REPEAT this (jr_str "Ignoring: MotionGestureInput Repeated To Quickly"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_IGNORE this (jr_str "Ignoring: Until Released"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsPaintableComposite__init_2 i64 i64 i64 -> i64
fn TouchButtonsPaintableComposite__init_2 (this p_inputMappingInterface p_basicColor)
    returning i64
    let this = (jI this)
    let p_inputMappingInterface = (jI p_inputMappingInterface)
    let p_basicColor = (jI p_basicColor)
    local l_inputMappingInterface : i64 = p_inputMappingInterface
    local l_basicColor : i64 = p_basicColor
    (ProcessPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__initFields this)
    (TouchButtonsPaintableComposite__uset_inputMappingInterface this (deref l_inputMappingInterface))
    (jm_addListenerInterface_1__hO (CompleteMotionGestureInputEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonsPaintableComposite__uset_touchButtonsPaintable this (TouchButtonsMappingPaintable__new_1 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsPaintableComposite__new_2 i64 i64 -> i64
fn TouchButtonsPaintableComposite__new_2 (p_inputMappingInterface p_basicColor)
    returning i64
    let p_inputMappingInterface = (jI p_inputMappingInterface)
    let p_basicColor = (jI p_basicColor)
    (TouchButtonsPaintableComposite__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonsPaintableComposite) (deref jsize_TouchButtonsPaintableComposite))
    (TouchButtonsPaintableComposite__init_2 (deref this) p_inputMappingInterface p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonsPaintableComposite__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn TouchButtonsPaintableComposite__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsPaintableComposite__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent i64 i64 -> i64
fn TouchButtonsPaintableComposite__m_onCompleteMotionGestureInputEvent_1__pO__xCompleteMotionGestureInputEvent (this p_completeMotionGestureInputEvent)
    returning i64
    let this = (jI this)
    let p_completeMotionGestureInputEvent = (jI p_completeMotionGestureInputEvent)
    local l_completeMotionGestureInputEvent : i64 = p_completeMotionGestureInputEvent
    loop ()
        (jm_putF_3__hSOS (TouchButtonsPaintableComposite__uget_logUtil this) (jgetf_START (TouchButtonsPaintableComposite__uget_commonStrings this)) this (jr_str "onCompleteMotionGestureInputEvent"))
        if ((deref jexc) != 0:i64)
            break;
        local l_touchMotionGestureFactory : i64 = (TouchMotionGestureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_gameKeyCompleteMotionGestureInputEvent : i64 = (deref l_completeMotionGestureInputEvent)
        local l_gameKey : i64 = (jm_getGameKey_0 (deref l_gameKeyCompleteMotionGestureInputEvent))
        if ((deref jexc) != 0:i64)
            break;
        local l_motionGestureInput : i64 = (jm_getMotionGestureInput_0 (deref l_completeMotionGestureInputEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_motionGestureInput) == (jgetf_RELEASED (deref l_touchMotionGestureFactory)))))
            (jm_putF_3__hSOS (TouchButtonsPaintableComposite__uget_logUtil this) (TouchButtonsPaintableComposite__uget_RELEASE this) this (TouchButtonsPaintableComposite__uget_METHOD_NAME this))
            if ((deref jexc) != 0:i64)
                break;
            (TouchButtonsPaintableComposite__uset_released this 1:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((deref l_motionGestureInput) == (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0))))) and (jt (jnot (jm_isTimeTNT_0 (TouchButtonsPaintableComposite__uget_timeHelper this)))))))
            (jm_putF_3__hSOS (TouchButtonsPaintableComposite__uget_logUtil this) (TouchButtonsPaintableComposite__uget_FAST_REPEAT this) this (TouchButtonsPaintableComposite__uget_METHOD_NAME this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        if (jt (jnot (TouchButtonsPaintableComposite__uget_released this)))
            (jm_putF_3__hSOS (TouchButtonsPaintableComposite__uget_logUtil this) (TouchButtonsPaintableComposite__uget_IGNORE this) this (TouchButtonsPaintableComposite__uget_METHOD_NAME this))
            if ((deref jexc) != 0:i64)
                break;
            return 0:i64
        (TouchButtonsPaintableComposite__uset_released this 0:i64)
        (jm_putF_3__hSOS (TouchButtonsPaintableComposite__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "GameKey: ")) (jm_toString_1__hO__xGameKey (StringUtil__s_getInstance_0) (deref l_gameKey))) (jr_str " MotionGestureInput: ")) (jm_toString_1__hO__xMotionGestureInput (StringUtil__s_getInstance_0) (deref l_motionGestureInput)))) this (TouchButtonsPaintableComposite__uget_METHOD_NAME this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_processInputMapping_2__hOO__xGameKey_MotionGestureInput (TouchButtonsPaintableComposite__uget_inputMappingInterface this) (deref l_gameKey) (deref l_motionGestureInput))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (TouchButtonsPaintableComposite__uget_logUtil this) (jgetf_EXCEPTION (TouchButtonsPaintableComposite__uget_commonStrings this)) this (TouchButtonsPaintableComposite__uget_METHOD_NAME this) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonsPaintableComposite__m_process_0 i64 -> i64
fn TouchButtonsPaintableComposite__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeListener_1__hO (CompleteMotionGestureInputEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

