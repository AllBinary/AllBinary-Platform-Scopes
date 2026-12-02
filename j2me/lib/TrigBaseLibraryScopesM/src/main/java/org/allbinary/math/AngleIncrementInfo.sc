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
# jpackage org.allbinary.math
# jclass AngleIncrementInfo extends Object
# jfield AngleIncrementInfo angleIncrement DOWN_FRAME UP_FRAME LEFT_FRAME RIGHT_FRAME frameUtil
global AngleIncrementInfo__sinit = 0:i64
global AngleIncrementInfo__sv_INCREMENT = 0:i64
# jsig AngleIncrementInfo__sget_INCREMENT -> i64
fn AngleIncrementInfo__sget_INCREMENT ()
    returning i64
    (AngleIncrementInfo__clinit)
    return (deref AngleIncrementInfo__sv_INCREMENT)
# jsig AngleIncrementInfo__sset_INCREMENT i64 -> i64
fn AngleIncrementInfo__sset_INCREMENT (v)
    returning i64
    let v = (jI v)
    (AngleIncrementInfo__clinit)
    AngleIncrementInfo__sv_INCREMENT = v
    return v
# jsig AngleIncrementInfo__clinit -> i64
fn AngleIncrementInfo__clinit ()
    returning i64
    if ((deref AngleIncrementInfo__sinit) != 0:i64)
        return 0:i64
    AngleIncrementInfo__sinit = 1:i64
    (Object__clinit)
    AngleIncrementInfo__sv_INCREMENT = (jr_str "Inc: ")
    return 0:i64
# jsig AngleIncrementInfo__initFields i64 -> i64
fn AngleIncrementInfo__initFields (this)
    returning i64
    let this = (jI this)
    (AngleIncrementInfo__uset_frameUtil this (FrameUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleIncrementInfo__init_1 i64 i64 -> i64
fn AngleIncrementInfo__init_1 (this p_angleIncrement)
    returning i64
    let this = (jI this)
    let p_angleIncrement = (jI p_angleIncrement)
    local l_angleIncrement : i64 = p_angleIncrement
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleIncrementInfo__initFields this)
    (AngleIncrementInfo__uset_angleIncrement this (deref l_angleIncrement))
    local l_angleFactory : i64 = (AngleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleIncrementInfo__uset_DOWN_FRAME this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jidiv (jm_getValue_0 (jgetf_DOWN (deref l_angleFactory))) (AngleIncrementInfo__uget_angleIncrement this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleIncrementInfo__uset_UP_FRAME this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jm_getValue_0 (jgetf_UP (deref l_angleFactory)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleIncrementInfo__uset_LEFT_FRAME this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jidiv (jm_getValue_0 (jgetf_LEFT (deref l_angleFactory))) (AngleIncrementInfo__uget_angleIncrement this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleIncrementInfo__uset_RIGHT_FRAME this (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jidiv (jm_getValue_0 (jgetf_RIGHT (deref l_angleFactory))) (AngleIncrementInfo__uget_angleIncrement this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleIncrementInfo__new_1 i64 -> i64
fn AngleIncrementInfo__new_1 (p_angleIncrement)
    returning i64
    let p_angleIncrement = (jI p_angleIncrement)
    (AngleIncrementInfo__clinit)
    local this : i64 = (jnew (deref jcid_AngleIncrementInfo) (deref jsize_AngleIncrementInfo))
    (AngleIncrementInfo__init_1 (deref this) p_angleIncrement)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AngleIncrementInfo__m_getFrameAngle_1__pI i64 i64 -> i64
fn AngleIncrementInfo__m_getFrameAngle_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    return (jm_getFrameAngle_2__hII (AngleIncrementInfo__uget_frameUtil this) (deref l_frame) (AngleIncrementInfo__uget_angleIncrement this))
# jsig AngleIncrementInfo__m_getAngleIncrement_0 i64 -> i64
fn AngleIncrementInfo__m_getAngleIncrement_0 (this)
    returning i64
    let this = (jI this)
    return (AngleIncrementInfo__uget_angleIncrement this)
# jsig AngleIncrementInfo__m_toString_0 i64 -> i64
fn AngleIncrementInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendshort_1__hI (jm_append_1__hS (StringMaker__new_0) (AngleIncrementInfo__sget_INCREMENT)) (AngleIncrementInfo__uget_angleIncrement this)))
# jsig AngleIncrementInfo__m_getClosestGeneralDirection_1__pI i64 i64 -> i64
fn AngleIncrementInfo__m_getClosestGeneralDirection_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    local l_closestDirection : i64 = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 360:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ji ((jm_intValue_0 (AngleIncrementInfo__uget_UP_FRAME this)) - (deref l_angle))) < (ji ((jm_intValue_0 (deref l_closestDirection)) - (deref l_angle))))))
        l_closestDirection = (AngleIncrementInfo__uget_UP_FRAME this)
        _;
    if (jt (jb ((ji ((jm_intValue_0 (AngleIncrementInfo__uget_DOWN_FRAME this)) - (deref l_angle))) < (ji ((jm_intValue_0 (deref l_closestDirection)) - (deref l_angle))))))
        l_closestDirection = (AngleIncrementInfo__uget_DOWN_FRAME this)
        _;
    if (jt (jb ((ji ((jm_intValue_0 (AngleIncrementInfo__uget_LEFT_FRAME this)) - (deref l_angle))) < (ji ((jm_intValue_0 (deref l_closestDirection)) - (deref l_angle))))))
        l_closestDirection = (AngleIncrementInfo__uget_LEFT_FRAME this)
        _;
    if (jt (jb ((ji ((jm_intValue_0 (AngleIncrementInfo__uget_RIGHT_FRAME this)) - (deref l_angle))) < (ji ((jm_intValue_0 (deref l_closestDirection)) - (deref l_angle))))))
        l_closestDirection = (AngleIncrementInfo__uget_RIGHT_FRAME this)
        _;
    return (jm_intValue_0 (deref l_closestDirection))

