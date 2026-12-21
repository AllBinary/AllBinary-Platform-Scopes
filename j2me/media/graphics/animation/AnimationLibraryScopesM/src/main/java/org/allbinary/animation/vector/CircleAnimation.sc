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
# jclass CircleAnimation extends Animation implements ColorCompositeInterface
# jfield CircleAnimation TOTAL_ANGLE width height
global CircleAnimation__sinit = 0:i64
# jsig CircleAnimation__clinit -> i64
fn CircleAnimation__clinit ()
    returning i64
    if ((deref CircleAnimation__sinit) != 0:i64)
        return 0:i64
    CircleAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig CircleAnimation__initFields i64 -> i64
fn CircleAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (CircleAnimation__uset_TOTAL_ANGLE this (ji (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CircleAnimation__init_3 i64 i64 i64 i64 -> i64
fn CircleAnimation__init_3 (this p_width p_height p_basicColor)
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
    (CircleAnimation__initFields this)
    (CircleAnimation__uset_width this (deref l_width))
    (CircleAnimation__uset_height this (deref l_height))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CircleAnimation__new_3 i64 i64 i64 -> i64
fn CircleAnimation__new_3 (p_width p_height p_basicColor)
    returning i64
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_basicColor = (jI p_basicColor)
    (CircleAnimation__clinit)
    local this : i64 = (jnew (deref jcid_CircleAnimation) (deref jsize_CircleAnimation))
    (CircleAnimation__init_3 (deref this) p_width p_height p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CircleAnimation__m_nextFrame_0 i64 -> i64
fn CircleAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CircleAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CircleAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setBasicColorP3_3__hOOI (CircleAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawArc_6__hIIIIII (deref l_graphics) (deref l_x) (deref l_y) (CircleAnimation__uget_width this) (CircleAnimation__uget_height this) 0:i64 (CircleAnimation__uget_TOTAL_ANGLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CircleAnimation__m_getBasicColorP_0 i64 -> i64
fn CircleAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__m_getBasicColorP_0 this)
# jsig CircleAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn CircleAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

