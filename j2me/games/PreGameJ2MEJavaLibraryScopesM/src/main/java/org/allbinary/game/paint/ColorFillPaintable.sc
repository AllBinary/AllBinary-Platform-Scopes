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
# jclass ColorFillPaintable extends ColorFillBasePaintable
# jfield ColorFillPaintable displayInfoSingleton
global ColorFillPaintable__sinit = 0:i64
# jsig ColorFillPaintable__clinit -> i64
fn ColorFillPaintable__clinit ()
    returning i64
    if ((deref ColorFillPaintable__sinit) != 0:i64)
        return 0:i64
    ColorFillPaintable__sinit = 1:i64
    (ColorFillBasePaintable__clinit)
    return 0:i64
# jsig ColorFillPaintable__initFields i64 -> i64
fn ColorFillPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (ColorFillPaintable__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ColorFillPaintable__init_1 i64 i64 -> i64
fn ColorFillPaintable__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (ColorFillBasePaintable__init_1 this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorFillPaintable__initFields this)
    return 0:i64
# jsig ColorFillPaintable__new_1 i64 -> i64
fn ColorFillPaintable__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (ColorFillPaintable__clinit)
    local this : i64 = (jnew (deref jcid_ColorFillPaintable) (deref jsize_ColorFillPaintable))
    (ColorFillPaintable__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorFillPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ColorFillPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setColor_1__hU (deref l_graphics) (ColorFillPaintable__uget_colorP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hIIII (deref l_graphics) 0:i64 0:i64 (jm_getLastWidth_0 (ColorFillPaintable__uget_displayInfoSingleton this)) (jm_getLastHeight_0 (ColorFillPaintable__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

