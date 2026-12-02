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
# jclass AngleInfo extends Object
# jfield AngleInfo angleIncrementInfo angle frameUtil
global AngleInfo__sinit = 0:i64
global AngleInfo__sv_ANGLE = 0:i64
# jsig AngleInfo__sget_ANGLE -> i64
fn AngleInfo__sget_ANGLE ()
    returning i64
    (AngleInfo__clinit)
    return (deref AngleInfo__sv_ANGLE)
# jsig AngleInfo__sset_ANGLE i64 -> i64
fn AngleInfo__sset_ANGLE (v)
    returning i64
    let v = (jI v)
    (AngleInfo__clinit)
    AngleInfo__sv_ANGLE = v
    return v
# jsig AngleInfo__clinit -> i64
fn AngleInfo__clinit ()
    returning i64
    if ((deref AngleInfo__sinit) != 0:i64)
        return 0:i64
    AngleInfo__sinit = 1:i64
    (Object__clinit)
    AngleInfo__sv_ANGLE = (jr_str "Angle: ")
    return 0:i64
# jsig AngleInfo__initFields i64 -> i64
fn AngleInfo__initFields (this)
    returning i64
    let this = (jI this)
    (AngleInfo__uset_angle this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleInfo__uset_frameUtil this (FrameUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleInfo__s_getInstance_1__pI i64 -> i64
fn AngleInfo__s_getInstance_1__pI (p_angleIncrement)
    returning i64
    let p_angleIncrement = (jI p_angleIncrement)
    (AngleInfo__clinit)
    local l_angleIncrement : i64 = p_angleIncrement
    return (AngleInfo__new_1 (jm_getAt_1__hI (AngleIncrementInfoFactory__s_getInstance_0) (deref l_angleIncrement)))
# jsig AngleInfo__init_1 i64 i64 -> i64
fn AngleInfo__init_1 (this p_angleIncrementInfo)
    returning i64
    let this = (jI this)
    let p_angleIncrementInfo = (jI p_angleIncrementInfo)
    local l_angleIncrementInfo : i64 = p_angleIncrementInfo
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AngleInfo__initFields this)
    (AngleInfo__uset_angleIncrementInfo this (deref l_angleIncrementInfo))
    return 0:i64
# jsig AngleInfo__new_1 i64 -> i64
fn AngleInfo__new_1 (p_angleIncrementInfo)
    returning i64
    let p_angleIncrementInfo = (jI p_angleIncrementInfo)
    (AngleInfo__clinit)
    local this : i64 = (jnew (deref jcid_AngleInfo) (deref jsize_AngleInfo))
    (AngleInfo__init_1 (deref this) p_angleIncrementInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AngleInfo__m_adjustAngle_1__pI i64 i64 -> i64
fn AngleInfo__m_adjustAngle_1__pI (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_newAngle : i64 = (ji ((ji ((jm_getAngleIncrement_0 (AngleInfo__uget_angleIncrementInfo this)) * (deref l_frame))) - 90:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAngle_1__hI this (jr_i16 (jm_adjustAngleToFrameAngle_1__hI (AngleInfo__uget_frameUtil this) (deref l_newAngle))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AngleInfo__m_getAngle_0 i64 -> i64
fn AngleInfo__m_getAngle_0 (this)
    returning i64
    let this = (jI this)
    return (AngleInfo__uget_angle this)
# jsig AngleInfo__m_setAngle_1__pI i64 i64 -> i64
fn AngleInfo__m_setAngle_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (AngleInfo__uset_angle this (deref l_angle))
    return 0:i64
# jsig AngleInfo__m_getAngleIncrementInfo_0 i64 -> i64
fn AngleInfo__m_getAngleIncrementInfo_0 (this)
    returning i64
    let this = (jI this)
    return (AngleInfo__uget_angleIncrementInfo this)
# jsig AngleInfo__m_toString_0 i64 -> i64
fn AngleInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (AngleInfo__sget_ANGLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (AngleInfo__uget_angle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (jm_getAngleIncrementInfo_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

