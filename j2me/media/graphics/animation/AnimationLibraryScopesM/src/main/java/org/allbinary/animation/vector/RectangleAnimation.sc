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
# jclass RectangleAnimation extends Animation implements ColorCompositeInterface
# jfield RectangleAnimation width height
global RectangleAnimation__sinit = 0:i64
# jsig RectangleAnimation__clinit -> i64
fn RectangleAnimation__clinit ()
    returning i64
    if ((deref RectangleAnimation__sinit) != 0:i64)
        return 0:i64
    RectangleAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig RectangleAnimation__initFields i64 -> i64
fn RectangleAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleAnimation__init_3 i64 i64 i64 i64 -> i64
fn RectangleAnimation__init_3 (this p_width p_height p_basicColor)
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
    (RectangleAnimation__initFields this)
    (RectangleAnimation__uset_width this (deref l_width))
    (RectangleAnimation__uset_height this (deref l_height))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RectangleAnimation__new_3 i64 i64 i64 -> i64
fn RectangleAnimation__new_3 (p_width p_height p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_basicColor = (jI p_basicColor)
    (RectangleAnimation__clinit)
    local this : i64 = (jnew (deref jcid_RectangleAnimation) (deref jsize_RectangleAnimation))
    (RectangleAnimation__init_3 (deref this) p_width p_height p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RectangleAnimation__m_nextFrame_0 i64 -> i64
fn RectangleAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn RectangleAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOOI (RectangleAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (deref l_x) (deref l_y) (RectangleAnimation__uget_width this) (RectangleAnimation__uget_height this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RectangleAnimation__m_setWidth_1__pI i64 i64 -> i64
fn RectangleAnimation__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (RectangleAnimation__uset_width this (deref l_width))
    return 0:i64
# jsig RectangleAnimation__m_setHeight_1__pI i64 i64 -> i64
fn RectangleAnimation__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (RectangleAnimation__uset_height this (deref l_height))
    return 0:i64
# jsig RectangleAnimation__m_getBasicColorP_0 i64 -> i64
fn RectangleAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__m_getBasicColorP_0 this)
# jsig RectangleAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn RectangleAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

