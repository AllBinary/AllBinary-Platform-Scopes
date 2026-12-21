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
# jpackage org.allbinary.animation
# jclass RotationAnimation extends IndexedAnimation implements RotationAnimationInterface
# jfield RotationAnimation frameUtil directionUtil angleInfo circularIndexUtil
global RotationAnimation__sinit = 0:i64
# jsig RotationAnimation__clinit -> i64
fn RotationAnimation__clinit ()
    returning i64
    if ((deref RotationAnimation__sinit) != 0:i64)
        return 0:i64
    RotationAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig RotationAnimation__initFields i64 -> i64
fn RotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (RotationAnimation__uset_frameUtil this (FrameUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationAnimation__uset_directionUtil this (DirectionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__init_3 i64 i64 i64 i64 -> i64
fn RotationAnimation__init_3 (this p_angleInfo p_circularIndexUtil p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_angleInfo = (jI p_angleInfo)
    let p_circularIndexUtil = (jI p_circularIndexUtil)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_angleInfo : i64 = p_angleInfo
    local l_circularIndexUtil : i64 = p_circularIndexUtil
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RotationAnimation__initFields this)
    (RotationAnimation__uset_angleInfo this (deref l_angleInfo))
    (RotationAnimation__uset_circularIndexUtil this (deref l_circularIndexUtil))
    return 0:i64
# jsig RotationAnimation__new_3 i64 i64 i64 -> i64
fn RotationAnimation__new_3 (p_angleInfo p_circularIndexUtil p_animationBehavior)
    returning i64
    let p_angleInfo = (jI p_angleInfo)
    let p_circularIndexUtil = (jI p_circularIndexUtil)
    let p_animationBehavior = (jI p_animationBehavior)
    (RotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_RotationAnimation) (deref jsize_RotationAnimation))
    (RotationAnimation__init_3 (deref this) p_angleInfo p_circularIndexUtil p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RotationAnimation__m_nextRotationX_0 i64 -> i64
fn RotationAnimation__m_nextRotationX_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationAnimation__m_previousRotationX_0 i64 -> i64
fn RotationAnimation__m_previousRotationX_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationAnimation__m_nextRotation_0 i64 -> i64
fn RotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_adjustAngle_1__hI (RotationAnimation__uget_angleInfo this) (jm_next_0 (RotationAnimation__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_previousRotation_0 i64 -> i64
fn RotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_adjustAngle_1__hI (RotationAnimation__uget_angleInfo this) (jm_previous_0 (RotationAnimation__uget_circularIndexUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_nextRotationZ_0 i64 -> i64
fn RotationAnimation__m_nextRotationZ_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationAnimation__m_previousRotationZ_0 i64 -> i64
fn RotationAnimation__m_previousRotationZ_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn RotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setIndex_1__hI (RotationAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newFrame : i64 = (jm_getIndex_0 (RotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (RotationAnimation__uget_angleInfo this) (deref l_newFrame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_setFrameByDirection_1__pO__xDirection i64 i64 -> i64
fn RotationAnimation__m_setFrameByDirection_1__pO__xDirection (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    local l_angle : i64 = (jm_getFrameAngle_1__hO__xDirection (RotationAnimation__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustFrameToAngle_1__hO__xAngle this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_setFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn RotationAnimation__m_setFrameToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_adjustFrameToAngle_1__hO__xAngle this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_adjustFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn RotationAnimation__m_adjustFrameToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_adjustFrame_1__hI this (jm_getValue_0 (deref l_angle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_adjustFrame_1__pI i64 i64 -> i64
fn RotationAnimation__m_adjustFrame_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_setFrame_1__hI this (jm_getFrameForAngle_2__hII (RotationAnimation__uget_frameUtil this) (deref l_angle) (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (RotationAnimation__uget_angleInfo this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RotationAnimation__m_getFrame_0 i64 -> i64
fn RotationAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getIndex_0 (RotationAnimation__uget_circularIndexUtil this))
# jsig RotationAnimation__m_getSize_0 i64 -> i64
fn RotationAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (RotationAnimation__uget_circularIndexUtil this))
# jsig RotationAnimation__m_getAngleInfoP_0 i64 -> i64
fn RotationAnimation__m_getAngleInfoP_0 (this)
    returning i64
    let this = (jI this)
    return (RotationAnimation__uget_angleInfo this)
# jsig RotationAnimation__m_toString_0 i64 -> i64
fn RotationAnimation__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (IndexedAnimation__m_toString_0 this)) (jr_str "circularIndexUtil: ")) (jm_toString_0 (RotationAnimation__uget_circularIndexUtil this))) (jr_str "angleInfo: ")) (jm_toString_0 (RotationAnimation__uget_angleInfo this))))

