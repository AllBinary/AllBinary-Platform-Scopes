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
# jclass RectangleAdjustedAnimation extends Animation implements ColorCompositeInterface
# jfield RectangleAdjustedAnimation width height offsetX offsetY
global RectangleAdjustedAnimation__sinit = 0:i64
# jsig RectangleAdjustedAnimation__clinit -> i64
fn RectangleAdjustedAnimation__clinit ()
    returning i64
    if ((deref RectangleAdjustedAnimation__sinit) != 0:i64)
        return 0:i64
    RectangleAdjustedAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig RectangleAdjustedAnimation__initFields i64 -> i64
fn RectangleAdjustedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleAdjustedAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn RectangleAdjustedAnimation__init_5 (this p_width p_height p_offsetX p_offsetY p_basicColor)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_offsetX = (jI p_offsetX)
    let p_offsetY = (jI p_offsetY)
    let p_basicColor = (jI p_basicColor)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_offsetX : i64 = p_offsetX
    local l_offsetY : i64 = p_offsetY
    local l_basicColor : i64 = p_basicColor
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RectangleAdjustedAnimation__initFields this)
    (RectangleAdjustedAnimation__uset_width this (deref l_width))
    (RectangleAdjustedAnimation__uset_height this (deref l_height))
    (RectangleAdjustedAnimation__uset_offsetX this (deref l_offsetX))
    (RectangleAdjustedAnimation__uset_offsetY this (deref l_offsetY))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RectangleAdjustedAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn RectangleAdjustedAnimation__new_5 (p_width p_height p_offsetX p_offsetY p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_offsetX = (jI p_offsetX)
    let p_offsetY = (jI p_offsetY)
    let p_basicColor = (jI p_basicColor)
    (RectangleAdjustedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_RectangleAdjustedAnimation) (deref jsize_RectangleAdjustedAnimation))
    (RectangleAdjustedAnimation__init_5 (deref this) p_width p_height p_offsetX p_offsetY p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RectangleAdjustedAnimation__m_nextFrame_0 i64 -> i64
fn RectangleAdjustedAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RectangleAdjustedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn RectangleAdjustedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOOI (RectangleAdjustedAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (ji ((deref l_x) + (RectangleAdjustedAnimation__uget_offsetX this))) (ji ((deref l_y) + (RectangleAdjustedAnimation__uget_offsetY this))) (RectangleAdjustedAnimation__uget_width this) (RectangleAdjustedAnimation__uget_height this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RectangleAdjustedAnimation__m_setWidth_1__pI i64 i64 -> i64
fn RectangleAdjustedAnimation__m_setWidth_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    (RectangleAdjustedAnimation__uset_width this (deref l_width))
    return 0:i64
# jsig RectangleAdjustedAnimation__m_setHeight_1__pI i64 i64 -> i64
fn RectangleAdjustedAnimation__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (RectangleAdjustedAnimation__uset_height this (deref l_height))
    return 0:i64
# jsig RectangleAdjustedAnimation__m_setOffsetX_1__pI i64 i64 -> i64
fn RectangleAdjustedAnimation__m_setOffsetX_1__pI (this p_offsetX)
    returning i64
    let this = (jI this)
    let p_offsetX = (jI p_offsetX)
    local l_offsetX : i64 = p_offsetX
    (RectangleAdjustedAnimation__uset_offsetX this (deref l_offsetX))
    return 0:i64
# jsig RectangleAdjustedAnimation__m_setOffsetY_1__pI i64 i64 -> i64
fn RectangleAdjustedAnimation__m_setOffsetY_1__pI (this p_offsetY)
    returning i64
    let this = (jI this)
    let p_offsetY = (jI p_offsetY)
    local l_offsetY : i64 = p_offsetY
    (RectangleAdjustedAnimation__uset_offsetY this (deref l_offsetY))
    return 0:i64
# jsig RectangleAdjustedAnimation__m_getBasicColorP_0 i64 -> i64
fn RectangleAdjustedAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__m_getBasicColorP_0 this)
# jsig RectangleAdjustedAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn RectangleAdjustedAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

