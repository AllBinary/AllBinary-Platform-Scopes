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
# jpackage org.allbinary.animation.vector
# jclass RectangleFilledAnimation extends Animation implements ColorCompositeInterface
# jfield RectangleFilledAnimation widthP heightP
global RectangleFilledAnimation__sinit = 0:i64
# jsig RectangleFilledAnimation__clinit -> i64
fn RectangleFilledAnimation__clinit ()
    returning i64
    if ((deref RectangleFilledAnimation__sinit) != 0:i64)
        return 0:i64
    RectangleFilledAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig RectangleFilledAnimation__initFields i64 -> i64
fn RectangleFilledAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleFilledAnimation__init_3 i64 i64 i64 i64 -> i64
fn RectangleFilledAnimation__init_3 (this p_width p_height p_basicColor)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_basicColor = (jI p_basicColor)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_basicColor : i64 = p_basicColor
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RectangleFilledAnimation__initFields this)
    (RectangleFilledAnimation__uset_widthP this (deref l_width))
    (RectangleFilledAnimation__uset_heightP this (deref l_height))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RectangleFilledAnimation__new_3 i64 i64 i64 -> i64
fn RectangleFilledAnimation__new_3 (p_width p_height p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_basicColor = (jI p_basicColor)
    (RectangleFilledAnimation__clinit)
    local this : i64 = (jnew (deref jcid_RectangleFilledAnimation) (deref jsize_RectangleFilledAnimation))
    (RectangleFilledAnimation__init_3 (deref this) p_width p_height p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RectangleFilledAnimation__m_nextFrame_0 i64 -> i64
fn RectangleFilledAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleFilledAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn RectangleFilledAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOOI (RectangleFilledAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hIIII (deref l_graphics) (deref l_x) (deref l_y) (RectangleFilledAnimation__uget_widthP this) (RectangleFilledAnimation__uget_heightP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RectangleFilledAnimation__m_setWidth_1__pI i64 i64 -> i64
fn RectangleFilledAnimation__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (RectangleFilledAnimation__uset_widthP this (deref l_width))
    return 0:i64
# jsig RectangleFilledAnimation__m_setHeight_1__pI i64 i64 -> i64
fn RectangleFilledAnimation__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (RectangleFilledAnimation__uset_heightP this (deref l_height))
    return 0:i64
# jsig RectangleFilledAnimation__m_getBasicColorP_0 i64 -> i64
fn RectangleFilledAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__m_getBasicColorP_0 this)
# jsig RectangleFilledAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn RectangleFilledAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

