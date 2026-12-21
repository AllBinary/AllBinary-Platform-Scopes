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
# jpackage org.allbinary.animation.compound
# jclass AutoCompoundRotationAnimation extends RotationAnimation implements CompoundAnimationInterface
# jfield AutoCompoundRotationAnimation animationInterfaceArray
global AutoCompoundRotationAnimation__sinit = 0:i64
# jsig AutoCompoundRotationAnimation__clinit -> i64
fn AutoCompoundRotationAnimation__clinit ()
    returning i64
    if ((deref AutoCompoundRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AutoCompoundRotationAnimation__sinit = 1:i64
    (RotationAnimation__clinit)
    return 0:i64
# jsig AutoCompoundRotationAnimation__initFields i64 -> i64
fn AutoCompoundRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AutoCompoundRotationAnimation__init_2 i64 i64 i64 -> i64
fn AutoCompoundRotationAnimation__init_2 (this p_animationInterfaceArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    local l_animationBehavior : i64 = p_animationBehavior
    (RotationAnimation__init_3 this (AngleInfo__s_getInstance_1__hI (jgetf_QUARTER_TOTAL_ANGLE (AngleFactory__s_getInstance_0))) (CircularIndexUtil__s_createInstance_1__hI 4:i64) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AutoCompoundRotationAnimation__initFields this)
    (AutoCompoundRotationAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    (AutoCompoundRotationAnimation__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (jr_alen (AutoCompoundRotationAnimation__uget_animationInterfaceArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__new_2 i64 i64 -> i64
fn AutoCompoundRotationAnimation__new_2 (p_animationInterfaceArray p_animationBehavior)
    returning i64
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (AutoCompoundRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AutoCompoundRotationAnimation) (deref jsize_AutoCompoundRotationAnimation))
    (AutoCompoundRotationAnimation__init_2 (deref this) p_animationInterfaceArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AutoCompoundRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setFrame_1__hI (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_getFrame_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
# jsig AutoCompoundRotationAnimation__m_getAnimationSize_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAnimationSize_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
# jsig AutoCompoundRotationAnimation__m_getSize_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
# jsig AutoCompoundRotationAnimation__m_previousFrame_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_previous_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_previousFrame_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_nextFrame_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    (jm_next_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_nextFrame_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_previousRotation_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_previousRotation_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_nextRotation_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_nextRotation_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_getSequence_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig AutoCompoundRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))) (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))) (deref l_graphics) (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_getCurrentAnimation_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getCurrentAnimation_0 (this)
    returning i64
    let this = (jI this)
    return (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this)))
# jsig AutoCompoundRotationAnimation__m_nextAnimation_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_nextAnimation_0 (this)
    returning i64
    let this = (jI this)
    local l_frame : i64 = (jm_getFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_previousAnimation_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_previousAnimation_0 (this)
    returning i64
    let this = (jI this)
    local l_frame : i64 = (jm_getFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_previous_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_setAnimation_1__pI i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_setAnimation_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_frame : i64 = (jm_getFrame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setIndex_1__hI (AutoCompoundRotationAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFrame_1__hI this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_setFrameByDirection_1__pO__xDirection i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_setFrameByDirection_1__pO__xDirection (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    (jm_setFrameByDirection_1__hO__xDirection (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_setFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_setFrameToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_setFrameToAngle_1__hO__xAngle (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))) (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_adjustFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_adjustFrameToAngle_1__pO__xAngle (this p_newAngle)
    returning i64
    let this = (jI this)
    let p_newAngle = (jI p_newAngle)
    local l_newAngle : i64 = p_newAngle
    (jm_adjustFrame_1__hI this (jm_getValue_0 (deref l_newAngle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_adjustFrame_1__pI i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_adjustFrame_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_adjustFrame_1__hI (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))) (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_getAngleInfoP_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getAngleInfoP_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAngleInfoP_0 (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (jm_getIndex_0 (AutoCompoundRotationAnimation__uget_circularIndexUtil this))))
# jsig AutoCompoundRotationAnimation__m_getAnimationInterfaceArray_0 i64 -> i64
fn AutoCompoundRotationAnimation__m_getAnimationInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (AutoCompoundRotationAnimation__uget_animationInterfaceArray this)
# jsig AutoCompoundRotationAnimation__m_setAnimationInterfaceArray_1__pA__xRotationAnimationA i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_setAnimationInterfaceArray_1__pA__xRotationAnimationA (this p_animationInterfaceArray)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    (AutoCompoundRotationAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    return 0:i64
# jsig AutoCompoundRotationAnimation__m_set_1__pO__xGL i64 i64 -> i64
fn AutoCompoundRotationAnimation__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_index : i64 = (jr_alen (AutoCompoundRotationAnimation__uget_animationInterfaceArray this))
    local jfirst_N71643 : bool = true
    loop ()
        jfirst_N71643 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_set_1__hO__xGL (jr_aget (AutoCompoundRotationAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_gl))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

