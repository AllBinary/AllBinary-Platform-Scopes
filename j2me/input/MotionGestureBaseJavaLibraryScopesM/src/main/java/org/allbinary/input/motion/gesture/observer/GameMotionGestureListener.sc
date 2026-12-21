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
# jclass GameMotionGestureListener extends Object implements MotionGestureEventListener
# jfield GameMotionGestureListener logUtil commonStrings motionGestureCollection touchGestureCollection signed
global GameMotionGestureListener__sinit = 0:i64
# jsig GameMotionGestureListener__clinit -> i64
fn GameMotionGestureListener__clinit ()
    returning i64
    if ((deref GameMotionGestureListener__sinit) != 0:i64)
        return 0:i64
    GameMotionGestureListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GameMotionGestureListener__initFields i64 -> i64
fn GameMotionGestureListener__initFields (this)
    returning i64
    let this = (jI this)
    (GameMotionGestureListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMotionGestureListener__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMotionGestureListener__uset_motionGestureCollection this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMotionGestureListener__uset_touchGestureCollection this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__init_1 i64 i64 -> i64
fn GameMotionGestureListener__init_1 (this p_signed)
    returning i64
    let this = (jI this)
    let p_signed = (jI p_signed)
    local l_signed : i64 = p_signed
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMotionGestureListener__initFields this)
    (jm_putF_3__hSOS (GameMotionGestureListener__uget_logUtil this) (jgetf_START (GameMotionGestureListener__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GameMotionGestureListener__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameMotionGestureListener__uset_signed this (deref l_signed))
    return 0:i64
# jsig GameMotionGestureListener__new_1 i64 -> i64
fn GameMotionGestureListener__new_1 (p_signed)
    returning i64
    let p_signed = (jI p_signed)
    (GameMotionGestureListener__clinit)
    local this : i64 = (jnew (deref jcid_GameMotionGestureListener) (deref jsize_GameMotionGestureListener))
    (GameMotionGestureListener__init_1 (deref this) p_signed)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameMotionGestureListener__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn GameMotionGestureListener__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_NOT_IMPLEMENTED (GameMotionGestureListener__uget_commonStrings this)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onUpMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onUpMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onDownMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onDownMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onLeftMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onLeftMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onRightMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onRightMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onDiagonalDownRightMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onDiagonalDownRightMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onDiagonalDownLeftMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onDiagonalDownLeftMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onDiagonalUpRightMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onDiagonalUpRightMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onDiagonalUpLeftMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onDiagonalUpLeftMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onPressedMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onPressedMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    (jm_add_1__hU (GameMotionGestureListener__uget_touchGestureCollection this) (jm_getMotionGesture_0 (deref l_ev)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_released_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_released_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    loop ()
        (jm_add_1__hU (GameMotionGestureListener__uget_touchGestureCollection this) (jm_getMotionGesture_0 (deref l_ev)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_onMotionGestureCompleted_1__hO (GameMotionGestureListener__uget_signed this) (GameMotionGestureListener__uget_touchGestureCollection this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (GameMotionGestureListener__uget_touchGestureCollection this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXCEPTION_LABEL (GameMotionGestureListener__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (StringUtil__s_getInstance_0) (jm_getMotionGesture_0 (deref l_ev))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameMotionGestureListener__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "release") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameMotionGestureListener__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onScrolledMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    return 0:i64
# jsig GameMotionGestureListener__m_onMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn GameMotionGestureListener__m_onMotionGestureEvent_1__pO__xMotionGestureEvent (this p_ev)
    returning i64
    let this = (jI this)
    let p_ev = (jI p_ev)
    local l_ev : i64 = p_ev
    loop ()
        local l_motionGestureInput : i64 = (jm_getMotionGesture_0 (deref l_ev))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_motionGestureInput) == (jgetf_PRESSED (TouchMotionGestureFactory__s_getInstance_0)))))
            (jm_onPressedMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_ev))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_motionGestureInput) == (jgetf_RELEASED (TouchMotionGestureFactory__s_getInstance_0)))))
                (jm_released_1__hO__xMotionGestureEvent this (deref l_ev))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_add_1__hO__xMotionGestureInput (GameMotionGestureListener__uget_motionGestureCollection this) (deref l_motionGestureInput))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_onMotionGestureCompleted_1__hO (GameMotionGestureListener__uget_signed this) (GameMotionGestureListener__uget_motionGestureCollection this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_clear_0 (GameMotionGestureListener__uget_motionGestureCollection this))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_clear_0 (GameMotionGestureListener__uget_touchGestureCollection this))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXCEPTION_LABEL (GameMotionGestureListener__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (StringUtil__s_getInstance_0) (jm_getMotionGesture_0 (deref l_ev))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameMotionGestureListener__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "onMotionGestureEvent") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

