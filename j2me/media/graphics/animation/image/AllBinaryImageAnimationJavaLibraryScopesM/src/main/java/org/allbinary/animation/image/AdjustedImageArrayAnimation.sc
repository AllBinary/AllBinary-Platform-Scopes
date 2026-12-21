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
# jclass AdjustedImageArrayAnimation extends ImageArrayAnimation
# jfield AdjustedImageArrayAnimation dx dy
global AdjustedImageArrayAnimation__sinit = 0:i64
# jsig AdjustedImageArrayAnimation__clinit -> i64
fn AdjustedImageArrayAnimation__clinit ()
    returning i64
    if ((deref AdjustedImageArrayAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedImageArrayAnimation__sinit = 1:i64
    (ImageArrayAnimation__clinit)
    return 0:i64
# jsig AdjustedImageArrayAnimation__initFields i64 -> i64
fn AdjustedImageArrayAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedImageArrayAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn AdjustedImageArrayAnimation__init_4 (this p_imageArray p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_imageArray : i64 = p_imageArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageArrayAnimation__init_2 this (deref l_imageArray) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedImageArrayAnimation__initFields this)
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageArrayAnimation__new_4 i64 i64 i64 i64 -> i64
fn AdjustedImageArrayAnimation__new_4 (p_imageArray p_dx p_dy p_animationBehavior)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedImageArrayAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedImageArrayAnimation) (deref jsize_AdjustedImageArrayAnimation))
    (AdjustedImageArrayAnimation__init_4 (deref this) p_imageArray p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedImageArrayAnimation__m_init_2__pII i64 i64 i64 -> i64
fn AdjustedImageArrayAnimation__m_init_2__pII (this p_dx p_dy)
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
# jsig AdjustedImageArrayAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedImageArrayAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (ImageArrayAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustedImageArrayAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedImageArrayAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageArrayAnimation__m_setDx_1__pI i64 i64 -> i64
fn AdjustedImageArrayAnimation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (AdjustedImageArrayAnimation__uset_dx this (deref l_dx))
    return 0:i64
# jsig AdjustedImageArrayAnimation__m_getDx_0 i64 -> i64
fn AdjustedImageArrayAnimation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustedImageArrayAnimation__uget_dx this)
# jsig AdjustedImageArrayAnimation__m_setDy_1__pI i64 i64 -> i64
fn AdjustedImageArrayAnimation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (AdjustedImageArrayAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedImageArrayAnimation__m_getDy_0 i64 -> i64
fn AdjustedImageArrayAnimation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustedImageArrayAnimation__uget_dy this)

