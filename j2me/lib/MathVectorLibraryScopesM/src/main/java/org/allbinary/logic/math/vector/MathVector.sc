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
# jclass MathVector extends Object implements MathVectorInterface
# jfield MathVector magnitudeBasicDecimal direction resultBasicDecimal
global MathVector__sinit = 0:i64
# jsig MathVector__clinit -> i64
fn MathVector__clinit ()
    returning i64
    if ((deref MathVector__sinit) != 0:i64)
        return 0:i64
    MathVector__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MathVector__initFields i64 -> i64
fn MathVector__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MathVector__init_2 i64 i64 i64 -> i64
fn MathVector__init_2 (this p_magnitudeBasicDecimal p_direction)
    returning i64
    let this = (jI this)
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_direction = (jI p_direction)
    local l_magnitudeBasicDecimal : i64 = p_magnitudeBasicDecimal
    local l_direction : i64 = p_direction
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MathVector__initFields this)
    (MathVector__uset_magnitudeBasicDecimal this (deref l_magnitudeBasicDecimal))
    (MathVector__uset_direction this (deref l_direction))
    return 0:i64
# jsig MathVector__new_2 i64 i64 -> i64
fn MathVector__new_2 (p_magnitudeBasicDecimal p_direction)
    returning i64
    let p_magnitudeBasicDecimal = (jI p_magnitudeBasicDecimal)
    let p_direction = (jI p_direction)
    (MathVector__clinit)
    local this : i64 = (jnew (deref jcid_MathVector) (deref jsize_MathVector))
    (MathVector__init_2 (deref this) p_magnitudeBasicDecimal p_direction)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MathVector__m_getMagnitude_0 i64 -> i64
fn MathVector__m_getMagnitude_0 (this)
    returning i64
    let this = (jI this)
    return (MathVector__uget_magnitudeBasicDecimal this)
# jsig MathVector__m_getDirection_0 i64 -> i64
fn MathVector__m_getDirection_0 (this)
    returning i64
    let this = (jI this)
    return (MathVector__uget_direction this)
# jsig MathVector__m_getResult_0 i64 -> i64
fn MathVector__m_getResult_0 (this)
    returning i64
    let this = (jI this)
    return (MathVector__uget_resultBasicDecimal this)

