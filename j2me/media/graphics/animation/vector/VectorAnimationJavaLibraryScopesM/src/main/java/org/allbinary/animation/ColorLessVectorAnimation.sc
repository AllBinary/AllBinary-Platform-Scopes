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
# jclass ColorLessVectorAnimation extends VectorAnimation
global ColorLessVectorAnimation__sinit = 0:i64
# jsig ColorLessVectorAnimation__clinit -> i64
fn ColorLessVectorAnimation__clinit ()
    returning i64
    if ((deref ColorLessVectorAnimation__sinit) != 0:i64)
        return 0:i64
    ColorLessVectorAnimation__sinit = 1:i64
    (VectorAnimation__clinit)
    return 0:i64
# jsig ColorLessVectorAnimation__initFields i64 -> i64
fn ColorLessVectorAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorLessVectorAnimation__init_2 i64 i64 i64 -> i64
fn ColorLessVectorAnimation__init_2 (this p_currentPoints p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_currentPoints : i64 = p_currentPoints
    local l_animationBehavior : i64 = p_animationBehavior
    (VectorAnimation__init_3 this (deref l_currentPoints) (jgetf_WHITE (BasicColorFactory__s_getInstance_0)) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorLessVectorAnimation__initFields this)
    return 0:i64
# jsig ColorLessVectorAnimation__new_2 i64 i64 -> i64
fn ColorLessVectorAnimation__new_2 (p_currentPoints p_animationBehavior)
    returning i64
    let p_currentPoints = (jI p_currentPoints)
    let p_animationBehavior = (jI p_animationBehavior)
    (ColorLessVectorAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ColorLessVectorAnimation) (deref jsize_ColorLessVectorAnimation))
    (ColorLessVectorAnimation__init_2 (deref this) p_currentPoints p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorLessVectorAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn ColorLessVectorAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_paintVectors_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

