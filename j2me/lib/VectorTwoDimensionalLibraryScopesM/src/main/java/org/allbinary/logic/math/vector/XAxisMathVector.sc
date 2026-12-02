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
# jclass XAxisMathVector extends MathVector
global XAxisMathVector__sinit = 0:i64
# jsig XAxisMathVector__clinit -> i64
fn XAxisMathVector__clinit ()
    returning i64
    if ((deref XAxisMathVector__sinit) != 0:i64)
        return 0:i64
    XAxisMathVector__sinit = 1:i64
    (MathVector__clinit)
    return 0:i64
# jsig XAxisMathVector__initFields i64 -> i64
fn XAxisMathVector__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XAxisMathVector__init_2 i64 i64 i64 -> i64
fn XAxisMathVector__init_2 (this p_magnitudeBasicDecimal p_direction)
    returning i64
    let this = (jI this)
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_direction = (jI p_direction)
    local l_magnitudeBasicDecimal : i64 = p_magnitudeBasicDecimal
    local l_direction : i64 = p_direction
    (MathVector__init_2 this (deref l_magnitudeBasicDecimal) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XAxisMathVector__initFields this)
    (jm_calculate_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XAxisMathVector__new_2 i64 i64 -> i64
fn XAxisMathVector__new_2 (p_magnitudeBasicDecimal p_direction)
    returning i64
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_direction = (jI p_direction)
    (XAxisMathVector__clinit)
    local this : i64 = (jnew (deref jcid_XAxisMathVector) (deref jsize_XAxisMathVector))
    (XAxisMathVector__init_2 (deref this) p_magnitudeBasicDecimal p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XAxisMathVector__m_calculate_0 i64 -> i64
fn XAxisMathVector__m_calculate_0 (this)
    returning i64
    let this = (jI this)
    local l_result : i64 = (YAxisMathVectorUtil__s_calculate_2__hLI (jm_getUnscaled_0 (jm_getMagnitude_0 this)) (jm_getDirection_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XAxisMathVector__uset_resultBasicDecimal this (BasicDecimal__new_1 (deref l_result)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

