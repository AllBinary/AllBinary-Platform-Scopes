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
# jpackage org.allbinary.logic.math.vector
# jclass AxisMathVectorUtil extends Object
# jfield AxisMathVectorUtil noDecimalTrigTable
global AxisMathVectorUtil__sinit = 0:i64
global AxisMathVectorUtil__sv_instance = 0:i64
# jsig AxisMathVectorUtil__sget_instance -> i64
fn AxisMathVectorUtil__sget_instance ()
    returning i64
    (AxisMathVectorUtil__clinit)
    return (deref AxisMathVectorUtil__sv_instance)
# jsig AxisMathVectorUtil__sset_instance i64 -> i64
fn AxisMathVectorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AxisMathVectorUtil__clinit)
    AxisMathVectorUtil__sv_instance = v
    return v
# jsig AxisMathVectorUtil__clinit -> i64
fn AxisMathVectorUtil__clinit ()
    returning i64
    if ((deref AxisMathVectorUtil__sinit) != 0:i64)
        return 0:i64
    AxisMathVectorUtil__sinit = 1:i64
    (Object__clinit)
    AxisMathVectorUtil__sv_instance = (AxisMathVectorUtil__new_0)
    return 0:i64
# jsig AxisMathVectorUtil__initFields i64 -> i64
fn AxisMathVectorUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AxisMathVectorUtil__uset_noDecimalTrigTable this (NoDecimalTrigTable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AxisMathVectorUtil__init_0 i64 -> i64
fn AxisMathVectorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AxisMathVectorUtil__initFields this)
# jsig AxisMathVectorUtil__new_0 -> i64
fn AxisMathVectorUtil__new_0 ()
    returning i64
    (AxisMathVectorUtil__clinit)
    local this : i64 = (jnew (deref jcid_AxisMathVectorUtil) (deref jsize_AxisMathVectorUtil))
    (AxisMathVectorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AxisMathVectorUtil__s_getInstance_0 -> i64
fn AxisMathVectorUtil__s_getInstance_0 ()
    returning i64
    (AxisMathVectorUtil__clinit)
    return (AxisMathVectorUtil__sget_instance)
# jsig AxisMathVectorUtil__m_calculateX_2__pLI i64 i64 i64 -> i64
fn AxisMathVectorUtil__m_calculateX_2__pLI (this p_magnitude p_angle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    return (jldiv (jlmul (deref l_magnitude) (jm_cos_1__hI (AxisMathVectorUtil__uget_noDecimalTrigTable this) (deref l_angle))) 10:i64)
# jsig AxisMathVectorUtil__m_calculateY_2__pLI i64 i64 i64 -> i64
fn AxisMathVectorUtil__m_calculateY_2__pLI (this p_magnitude p_angle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_angle = (jI p_angle)
    local l_magnitude : i64 = p_magnitude
    local l_angle : i64 = p_angle
    return (jldiv (jlmul (deref l_magnitude) (jm_sin_1__hI (AxisMathVectorUtil__uget_noDecimalTrigTable this) (deref l_angle))) 10:i64)
# jsig AxisMathVectorUtil__m_calculateZ_2__pLI i64 i64 i64 -> i64
fn AxisMathVectorUtil__m_calculateZ_2__pLI (this p_magnitude p_otherAngle)
    returning i64
    let this = (jI this)
    let p_magnitude = (jI p_magnitude)
    let p_otherAngle = (jI p_otherAngle)
    local l_magnitude : i64 = p_magnitude
    local l_otherAngle : i64 = p_otherAngle
    return (jldiv (jlmul (deref l_magnitude) (jm_sin_1__hI (AxisMathVectorUtil__uget_noDecimalTrigTable this) (deref l_otherAngle))) 10:i64)

