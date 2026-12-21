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
# jpackage org.allbinary.game.paint
# jclass ColorFillBasePaintable extends Paintable implements ColorCompositeInterface
# jfield ColorFillBasePaintable basicColor colorP
global ColorFillBasePaintable__sinit = 0:i64
# jsig ColorFillBasePaintable__clinit -> i64
fn ColorFillBasePaintable__clinit ()
    returning i64
    if ((deref ColorFillBasePaintable__sinit) != 0:i64)
        return 0:i64
    ColorFillBasePaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig ColorFillBasePaintable__initFields i64 -> i64
fn ColorFillBasePaintable__initFields (this)
    returning i64
    let this = (jI this)
    (ColorFillBasePaintable__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorFillBasePaintable__init_1 i64 i64 -> i64
fn ColorFillBasePaintable__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorFillBasePaintable__initFields this)
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorFillBasePaintable__new_1 i64 -> i64
fn ColorFillBasePaintable__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (ColorFillBasePaintable__clinit)
    local this : i64 = (jnew (deref jcid_ColorFillBasePaintable) (deref jsize_ColorFillBasePaintable))
    (ColorFillBasePaintable__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorFillBasePaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn ColorFillBasePaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (ColorFillBasePaintable__uset_basicColor this (deref l_basicColor))
    (jm_setColor_1__hI this (jm_intValue_0 (jm_getBasicColorP_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorFillBasePaintable__m_getBasicColorP_0 i64 -> i64
fn ColorFillBasePaintable__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (ColorFillBasePaintable__uget_basicColor this)
# jsig ColorFillBasePaintable__m_getColor_0 i64 -> i64
fn ColorFillBasePaintable__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (ColorFillBasePaintable__uget_colorP this)
# jsig ColorFillBasePaintable__m_setColor_1__pI i64 i64 -> i64
fn ColorFillBasePaintable__m_setColor_1__pI (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    (ColorFillBasePaintable__uset_colorP this (deref l_color))
    return 0:i64
# jsig ColorFillBasePaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ColorFillBasePaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

