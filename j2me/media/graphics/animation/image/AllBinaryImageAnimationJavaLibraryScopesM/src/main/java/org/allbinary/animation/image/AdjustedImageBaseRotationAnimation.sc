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
# jclass AdjustedImageBaseRotationAnimation extends ImageBaseRotationAnimation
# jfield AdjustedImageBaseRotationAnimation dx dy
global AdjustedImageBaseRotationAnimation__sinit = 0:i64
# jsig AdjustedImageBaseRotationAnimation__clinit -> i64
fn AdjustedImageBaseRotationAnimation__clinit ()
    returning i64
    if ((deref AdjustedImageBaseRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedImageBaseRotationAnimation__sinit = 1:i64
    (ImageBaseRotationAnimation__clinit)
    return 0:i64
# jsig AdjustedImageBaseRotationAnimation__initFields i64 -> i64
fn AdjustedImageBaseRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedImageBaseRotationAnimation__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedImageBaseRotationAnimation__init_6 (this p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageBaseRotationAnimation__init_4 this (deref l_image) (deref l_angleInfo) (deref l_totalAngle) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedImageBaseRotationAnimation__initFields this)
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageBaseRotationAnimation__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedImageBaseRotationAnimation__new_6 (p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedImageBaseRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedImageBaseRotationAnimation) (deref jsize_AdjustedImageBaseRotationAnimation))
    (AdjustedImageBaseRotationAnimation__init_6 (deref this) p_image p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedImageBaseRotationAnimation__m_init_2__pII i64 i64 i64 -> i64
fn AdjustedImageBaseRotationAnimation__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (AdjustedImageBaseRotationAnimation__uset_dx this (deref l_dx))
    (AdjustedImageBaseRotationAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedImageBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedImageBaseRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (ImageBaseRotationAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustedImageBaseRotationAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedImageBaseRotationAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

