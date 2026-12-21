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
# jpackage org.allbinary.animation.text
# jclass AdjustCustomTextAnimation extends CustomTextAnimation
# jfield AdjustCustomTextAnimation dx dy
global AdjustCustomTextAnimation__sinit = 0:i64
# jsig AdjustCustomTextAnimation__clinit -> i64
fn AdjustCustomTextAnimation__clinit ()
    returning i64
    if ((deref AdjustCustomTextAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustCustomTextAnimation__sinit = 1:i64
    (CustomTextAnimation__clinit)
    return 0:i64
# jsig AdjustCustomTextAnimation__initFields i64 -> i64
fn AdjustCustomTextAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustCustomTextAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustCustomTextAnimation__init_5 (this p_text p_fontSize p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_text : i64 = p_text
    local l_fontSize : i64 = p_fontSize
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (CustomTextAnimation__init_3 this (deref l_text) (deref l_fontSize) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustCustomTextAnimation__initFields this)
    (AdjustCustomTextAnimation__uset_dx this (deref l_dx))
    (AdjustCustomTextAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustCustomTextAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AdjustCustomTextAnimation__new_5 (p_text p_fontSize p_dx p_dy p_animationBehavior)
    returning i64
    let p_text = (jI p_text)
    let p_fontSize = (jI p_fontSize)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustCustomTextAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustCustomTextAnimation) (deref jsize_AdjustCustomTextAnimation))
    (AdjustCustomTextAnimation__init_5 (deref this) p_text p_fontSize p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustCustomTextAnimation__m_getDx_0 i64 -> i64
fn AdjustCustomTextAnimation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustCustomTextAnimation__uget_dx this)
# jsig AdjustCustomTextAnimation__m_setDx_1__pI i64 i64 -> i64
fn AdjustCustomTextAnimation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (AdjustCustomTextAnimation__uset_dx this (deref l_dx))
    return 0:i64
# jsig AdjustCustomTextAnimation__m_getDy_0 i64 -> i64
fn AdjustCustomTextAnimation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustCustomTextAnimation__uget_dy this)
# jsig AdjustCustomTextAnimation__m_setDy_1__pI i64 i64 -> i64
fn AdjustCustomTextAnimation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (AdjustCustomTextAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustCustomTextAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustCustomTextAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (CustomTextAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustCustomTextAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustCustomTextAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

