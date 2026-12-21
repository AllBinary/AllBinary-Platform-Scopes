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
# jclass MotionGestureEvent extends AllBinaryEventObject
# jfield MotionGestureEvent motionGesture id previousPoint currentPoint commonLabels
global MotionGestureEvent__sinit = 0:i64
global MotionGestureEvent__sv_PREVIOUS = 0:i64
# jsig MotionGestureEvent__sget_PREVIOUS -> i64
fn MotionGestureEvent__sget_PREVIOUS ()
    returning i64
    (MotionGestureEvent__clinit)
    return (deref MotionGestureEvent__sv_PREVIOUS)
# jsig MotionGestureEvent__sset_PREVIOUS i64 -> i64
fn MotionGestureEvent__sset_PREVIOUS (v)
    returning i64
    let v = (jI v)
    (MotionGestureEvent__clinit)
    MotionGestureEvent__sv_PREVIOUS = v
    return v
global MotionGestureEvent__sv_HASHCODE = 0:i64
# jsig MotionGestureEvent__sget_HASHCODE -> i64
fn MotionGestureEvent__sget_HASHCODE ()
    returning i64
    (MotionGestureEvent__clinit)
    return (deref MotionGestureEvent__sv_HASHCODE)
# jsig MotionGestureEvent__sset_HASHCODE i64 -> i64
fn MotionGestureEvent__sset_HASHCODE (v)
    returning i64
    let v = (jI v)
    (MotionGestureEvent__clinit)
    MotionGestureEvent__sv_HASHCODE = v
    return v
# jsig MotionGestureEvent__clinit -> i64
fn MotionGestureEvent__clinit ()
    returning i64
    if ((deref MotionGestureEvent__sinit) != 0:i64)
        return 0:i64
    MotionGestureEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    MotionGestureEvent__sv_PREVIOUS = (jr_str " Previous: ")
    MotionGestureEvent__sv_HASHCODE = (jr_str " hashcode: ")
    return 0:i64
# jsig MotionGestureEvent__initFields i64 -> i64
fn MotionGestureEvent__initFields (this)
    returning i64
    let this = (jI this)
    (MotionGestureEvent__uset_motionGesture this (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureEvent__uset_previousPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureEvent__uset_currentPoint this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureEvent__uset_commonLabels this (CommonLabels__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureEvent__init_3 i64 i64 i64 i64 -> i64
fn MotionGestureEvent__init_3 (this p_source p_id p_motionGesture)
    returning i64
    let this = (jI this)
    let p_source = (jI p_source)
    let p_id = (jI p_id)
    let p_motionGesture = (jI p_motionGesture)
    local l_source : i64 = p_source
    local l_id : i64 = p_id
    local l_motionGesture : i64 = p_motionGesture
    (AllBinaryEventObject__init_1 this (deref l_source))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureEvent__initFields this)
    (MotionGestureEvent__uset_id this (deref l_id))
    (jm_setMotionGesture_1__hO__xMotionGestureInput this (deref l_motionGesture))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureEvent__new_3 i64 i64 i64 -> i64
fn MotionGestureEvent__new_3 (p_source p_id p_motionGesture)
    returning i64
    let p_source = (jI p_source)
    let p_id = (jI p_id)
    let p_motionGesture = (jI p_motionGesture)
    (MotionGestureEvent__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureEvent) (deref jsize_MotionGestureEvent))
    (MotionGestureEvent__init_3 (deref this) p_source p_id p_motionGesture)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionGestureEvent__m_getMotionGesture_0 i64 -> i64
fn MotionGestureEvent__m_getMotionGesture_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureEvent__uget_motionGesture this)
# jsig MotionGestureEvent__m_setMotionGesture_1__pO__xMotionGestureInput i64 i64 -> i64
fn MotionGestureEvent__m_setMotionGesture_1__pO__xMotionGestureInput (this p_motionGesture)
    returning i64
    let this = (jI this)
    let p_motionGesture = (jI p_motionGesture)
    local l_motionGesture : i64 = p_motionGesture
    (MotionGestureEvent__uset_motionGesture this (deref l_motionGesture))
    return 0:i64
# jsig MotionGestureEvent__m_getPreviousPoint_0 i64 -> i64
fn MotionGestureEvent__m_getPreviousPoint_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureEvent__uget_previousPoint this)
# jsig MotionGestureEvent__m_setPreviousPoint_1__pO__xGPoint i64 i64 -> i64
fn MotionGestureEvent__m_setPreviousPoint_1__pO__xGPoint (this p_previousPoint)
    returning i64
    let this = (jI this)
    let p_previousPoint = (jI p_previousPoint)
    local l_previousPoint : i64 = p_previousPoint
    (MotionGestureEvent__uset_previousPoint this (deref l_previousPoint))
    return 0:i64
# jsig MotionGestureEvent__m_getCurrentPoint_0 i64 -> i64
fn MotionGestureEvent__m_getCurrentPoint_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureEvent__uget_currentPoint this)
# jsig MotionGestureEvent__m_setCurrentPoint_1__pO__xGPoint i64 i64 -> i64
fn MotionGestureEvent__m_setCurrentPoint_1__pO__xGPoint (this p_currentPoint)
    returning i64
    let this = (jI this)
    let p_currentPoint = (jI p_currentPoint)
    local l_currentPoint : i64 = p_currentPoint
    (MotionGestureEvent__uset_currentPoint this (deref l_currentPoint))
    return 0:i64
# jsig MotionGestureEvent__m_toString_0 i64 -> i64
fn MotionGestureEvent__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (MotionGestureEvent__uget_motionGesture this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_CURRENT (MotionGestureEvent__uget_commonLabels this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (MotionGestureEvent__uget_currentPoint this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MotionGestureEvent__sget_PREVIOUS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (deref l_stringUtil) (MotionGestureEvent__uget_previousPoint this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (MotionGestureEvent__sget_HASHCODE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_hashCode_1__hO (TsUtil__s_getInstance_0) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig MotionGestureEvent__m_getId_0 i64 -> i64
fn MotionGestureEvent__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureEvent__uget_id this)

