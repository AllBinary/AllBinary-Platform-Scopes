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
# jpackage org.allbinary.animation.image
# jclass AdjustedLeftToRightImageAnimation extends LeftToRightImageAnimation
# jfield AdjustedLeftToRightImageAnimation dx dy
global AdjustedLeftToRightImageAnimation__sinit = 0:i64
# jsig AdjustedLeftToRightImageAnimation__clinit -> i64
fn AdjustedLeftToRightImageAnimation__clinit ()
    returning i64
    if ((deref AdjustedLeftToRightImageAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedLeftToRightImageAnimation__sinit = 1:i64
    (LeftToRightImageAnimation__clinit)
    return 0:i64
# jsig AdjustedLeftToRightImageAnimation__initFields i64 -> i64
fn AdjustedLeftToRightImageAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedLeftToRightImageAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedLeftToRightImageAnimation__init_5 (this p_image p_sequenceArray p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_sequenceArray : i64 = p_sequenceArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (LeftToRightImageAnimation__init_3 this (deref l_image) (deref l_sequenceArray) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedLeftToRightImageAnimation__initFields this)
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedLeftToRightImageAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AdjustedLeftToRightImageAnimation__new_5 (p_image p_sequenceArray p_dx p_dy p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_sequenceArray = (jI p_sequenceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedLeftToRightImageAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedLeftToRightImageAnimation) (deref jsize_AdjustedLeftToRightImageAnimation))
    (AdjustedLeftToRightImageAnimation__init_5 (deref this) p_image p_sequenceArray p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedLeftToRightImageAnimation__m_init_2__pII i64 i64 i64 -> i64
fn AdjustedLeftToRightImageAnimation__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (AdjustedLeftToRightImageAnimation__uset_dx this (deref l_dx))
    (AdjustedLeftToRightImageAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedLeftToRightImageAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedLeftToRightImageAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (LeftToRightImageAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustedLeftToRightImageAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedLeftToRightImageAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

