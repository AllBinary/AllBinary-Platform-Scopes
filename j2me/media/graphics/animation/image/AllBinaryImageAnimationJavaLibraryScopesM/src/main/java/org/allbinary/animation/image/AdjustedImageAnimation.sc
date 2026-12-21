#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass AdjustedImageAnimation extends ImageAnimation
# jfield AdjustedImageAnimation dx dy
global AdjustedImageAnimation__sinit = 0:i64
# jsig AdjustedImageAnimation__clinit -> i64
fn AdjustedImageAnimation__clinit ()
    returning i64
    if ((deref AdjustedImageAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedImageAnimation__sinit = 1:i64
    (ImageAnimation__clinit)
    return 0:i64
# jsig AdjustedImageAnimation__initFields i64 -> i64
fn AdjustedImageAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedImageAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn AdjustedImageAnimation__init_4 (this p_image p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageAnimation__init_2 this (deref l_image) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedImageAnimation__initFields this)
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageAnimation__new_4 i64 i64 i64 i64 -> i64
fn AdjustedImageAnimation__new_4 (p_image p_dx p_dy p_animationBehavior)
    returning i64
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedImageAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedImageAnimation) (deref jsize_AdjustedImageAnimation))
    (AdjustedImageAnimation__init_4 (deref this) p_image p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedImageAnimation__m_init_2__pII i64 i64 i64 -> i64
fn AdjustedImageAnimation__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jm_setDx_1__hI this (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDy_1__hI this (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedImageAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (ImageAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustedImageAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedImageAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageAnimation__m_setDx_1__pI i64 i64 -> i64
fn AdjustedImageAnimation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (AdjustedImageAnimation__uset_dx this (deref l_dx))
    return 0:i64
# jsig AdjustedImageAnimation__m_getDx_0 i64 -> i64
fn AdjustedImageAnimation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustedImageAnimation__uget_dx this)
# jsig AdjustedImageAnimation__m_setDy_1__pI i64 i64 -> i64
fn AdjustedImageAnimation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (AdjustedImageAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedImageAnimation__m_getDy_0 i64 -> i64
fn AdjustedImageAnimation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustedImageAnimation__uget_dy this)

