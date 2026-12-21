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
# jclass VectorRotationAnimation extends VectorBaseRotationAnimation
global VectorRotationAnimation__sinit = 0:i64
# jsig VectorRotationAnimation__clinit -> i64
fn VectorRotationAnimation__clinit ()
    returning i64
    if ((deref VectorRotationAnimation__sinit) != 0:i64)
        return 0:i64
    VectorRotationAnimation__sinit = 1:i64
    (VectorBaseRotationAnimation__clinit)
    return 0:i64
# jsig VectorRotationAnimation__initFields i64 -> i64
fn VectorRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VectorRotationAnimation__init_3 i64 i64 i64 i64 -> i64
fn VectorRotationAnimation__init_3 (this p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_currentPoints : i64 = p_currentPoints
    local l_basicColor : i64 = p_basicColor
    local l_animationBehavior : i64 = p_animationBehavior
    (VectorBaseRotationAnimation__init_4 this (AngleInfo__s_getInstance_1__hI (jr_i16 (jidiv (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jr_alen (deref l_currentPoints))))) (deref l_currentPoints) (deref l_basicColor) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VectorRotationAnimation__initFields this)
    (jm_adjustAngle_1__hI (VectorRotationAnimation__uget_angleInfo this) (jm_getFrame_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationAnimation__new_3 i64 i64 i64 -> i64
fn VectorRotationAnimation__new_3 (p_currentPoints p_basicColor p_animationBehavior)
    returning i64
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_animationBehavior = (jI p_animationBehavior)
    (VectorRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_VectorRotationAnimation) (deref jsize_VectorRotationAnimation))
    (VectorRotationAnimation__init_3 (deref this) p_currentPoints p_basicColor p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VectorRotationAnimation__m_setFrameByDirection_1__pO__xDirection i64 i64 -> i64
fn VectorRotationAnimation__m_setFrameByDirection_1__pO__xDirection (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    local l_angle : i64 = (jm_getFrameAngle_1__hO__xDirection (VectorRotationAnimation__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustFrameToAngle_1__hO__xAngle this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationAnimation__m_setFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn VectorRotationAnimation__m_setFrameToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_adjustFrameToAngle_1__hO__xAngle this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn VectorRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (VectorBaseRotationAnimation__m_setFrame_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (VectorRotationAnimation__uget_angleInfo this) (jm_getFrame_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationAnimation__m_adjustFrame_1__pI i64 i64 -> i64
fn VectorRotationAnimation__m_adjustFrame_1__pI (this p_newAngle)
    returning i64
    let this = (jI this)
    let p_newAngle = (jI p_newAngle)
    local l_newAngle : i64 = p_newAngle
    (jm_setFrame_1__hI this (jm_getFrameForAngle_2__hII (VectorRotationAnimation__uget_frameUtil this) (deref l_newAngle) (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (VectorRotationAnimation__uget_angleInfo this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VectorRotationAnimation__m_adjustFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn VectorRotationAnimation__m_adjustFrameToAngle_1__pO__xAngle (this p_newAngle)
    returning i64
    let this = (jI this)
    let p_newAngle = (jI p_newAngle)
    local l_newAngle : i64 = p_newAngle
    (jm_adjustFrame_1__hI this (jm_getValue_0 (deref l_newAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

