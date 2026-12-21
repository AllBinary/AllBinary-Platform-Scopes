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
# jpackage org.allbinary.input.motion.gesture.observer
# jclass ReleaseControlledMotionGestureListener extends Object implements MotionGestureEventListener
# jfield ReleaseControlledMotionGestureListener logUtil commonStrings currentMotionGesture isMouseGestureOccurring motionGestureCollection signed
global ReleaseControlledMotionGestureListener__sinit = 0:i64
# jsig ReleaseControlledMotionGestureListener__clinit -> i64
fn ReleaseControlledMotionGestureListener__clinit ()
    returning i64
    if ((deref ReleaseControlledMotionGestureListener__sinit) != 0:i64)
        return 0:i64
    ReleaseControlledMotionGestureListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__initFields i64 -> i64
fn ReleaseControlledMotionGestureListener__initFields (this)
    returning i64
    let this = (jI this)
    (ReleaseControlledMotionGestureListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseControlledMotionGestureListener__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseControlledMotionGestureListener__uset_currentMotionGesture this (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseControlledMotionGestureListener__uset_isMouseGestureOccurring this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseControlledMotionGestureListener__uset_motionGestureCollection this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__init_1 i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__init_1 (this p_signed)
    returning i64
    let this = (jI this)
    let p_signed = (jI p_signed)
    local l_signed : i64 = p_signed
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseControlledMotionGestureListener__initFields this)
    (jm_putF_3__hSOS (ReleaseControlledMotionGestureListener__uget_logUtil this) (jgetf_START (ReleaseControlledMotionGestureListener__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ReleaseControlledMotionGestureListener__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseControlledMotionGestureListener__uset_signed this (deref l_signed))
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__new_1 i64 -> i64
fn ReleaseControlledMotionGestureListener__new_1 (p_signed)
    returning i64
    let p_signed = (jI p_signed)
    (ReleaseControlledMotionGestureListener__clinit)
    local this : i64 = (jnew (deref jcid_ReleaseControlledMotionGestureListener) (deref jsize_ReleaseControlledMotionGestureListener))
    (ReleaseControlledMotionGestureListener__init_1 (deref this) p_signed)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ReleaseControlledMotionGestureListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (ReleaseControlledMotionGestureListener__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onUpMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onUpMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onDownMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onDownMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onLeftMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onLeftMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onRightMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onRightMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onDiagonalDownRightMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onDiagonalDownRightMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onDiagonalDownLeftMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onDiagonalDownLeftMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onDiagonalUpRightMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onDiagonalUpRightMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onDiagonalUpLeftMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onDiagonalUpLeftMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onPressedMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onPressedMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (ReleaseControlledMotionGestureListener__uset_isMouseGestureOccurring this 1:i64)
    (ReleaseControlledMotionGestureListener__uset_currentMotionGesture this (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_released_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_released_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    loop ()
        if (jt (jb ((ReleaseControlledMotionGestureListener__uget_isMouseGestureOccurring this) == 0:i64)))
            return 0:i64
        (ReleaseControlledMotionGestureListener__uset_isMouseGestureOccurring this 0:i64)
        (jm_onMotionGestureCompleted_1__hO (ReleaseControlledMotionGestureListener__uget_signed this) (ReleaseControlledMotionGestureListener__uget_motionGestureCollection this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (ReleaseControlledMotionGestureListener__uget_motionGestureCollection this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ReleaseControlledMotionGestureListener__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_EXCEPTION_LABEL (ReleaseControlledMotionGestureListener__uget_commonStrings this))) (jm_toString_1__hU (StringUtil__s_getInstance_0) (jm_getMotionGesture_0 (deref l_ev))))) this (jr_str "release") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseControlledMotionGestureListener__m_onMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ReleaseControlledMotionGestureListener__m_onMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    if (jt (jb ((ReleaseControlledMotionGestureListener__uget_isMouseGestureOccurring this) == 0:i64)))
        return 0:i64
    local l_motionGestureInput : i64 = (jm_getMotionGesture_0 (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_motionGestureInput) == (jgetf_PRESSED (TouchMotionGestureFactory__s_getInstance_0)))))
        (jm_onPressedMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_motionGestureInput) == (jgetf_RELEASED (TouchMotionGestureFactory__s_getInstance_0)))))
            (jm_released_1__hO__xMotionGestureEvent this (deref l_ev))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((ReleaseControlledMotionGestureListener__uget_currentMotionGesture this) != (deref l_motionGestureInput))))
                (ReleaseControlledMotionGestureListener__uset_currentMotionGesture this (deref l_motionGestureInput))
                (jm_add_1__hU (ReleaseControlledMotionGestureListener__uget_motionGestureCollection this) (jm_getMotionGesture_0 (deref l_ev)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64

