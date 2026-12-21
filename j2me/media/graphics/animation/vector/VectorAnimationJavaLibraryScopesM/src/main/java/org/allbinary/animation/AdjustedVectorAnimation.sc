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
# jclass AdjustedVectorAnimation extends VectorAnimation
# jfield AdjustedVectorAnimation dx dy
global AdjustedVectorAnimation__sinit = 0:i64
# jsig AdjustedVectorAnimation__clinit -> i64
fn AdjustedVectorAnimation__clinit ()
    returning i64
    if ((deref AdjustedVectorAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedVectorAnimation__sinit = 1:i64
    (VectorAnimation__clinit)
    return 0:i64
# jsig AdjustedVectorAnimation__initFields i64 -> i64
fn AdjustedVectorAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedVectorAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedVectorAnimation__init_5 (this p_currentPoints p_basicColor p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_currentPoints : i64 = p_currentPoints
    local l_basicColor : i64 = p_basicColor
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (VectorAnimation__init_3 this (deref l_currentPoints) (deref l_basicColor) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedVectorAnimation__initFields this)
    (AdjustedVectorAnimation__uset_dx this (deref l_dx))
    (AdjustedVectorAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedVectorAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AdjustedVectorAnimation__new_5 (p_currentPoints p_basicColor p_dx p_dy p_animationBehavior)
    returning i64
    let p_currentPoints = (jI p_currentPoints)
    let p_basicColor = (jI p_basicColor)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedVectorAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedVectorAnimation) (deref jsize_AdjustedVectorAnimation))
    (AdjustedVectorAnimation__init_5 (deref this) p_currentPoints p_basicColor p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedVectorAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedVectorAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (VectorAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustedVectorAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedVectorAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

