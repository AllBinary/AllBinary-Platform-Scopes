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
# jclass OverScanColorFillPaintable extends ColorFillPaintable
global OverScanColorFillPaintable__sinit = 0:i64
# jsig OverScanColorFillPaintable__clinit -> i64
fn OverScanColorFillPaintable__clinit ()
    returning i64
    if ((deref OverScanColorFillPaintable__sinit) != 0:i64)
        return 0:i64
    OverScanColorFillPaintable__sinit = 1:i64
    (ColorFillPaintable__clinit)
    return 0:i64
# jsig OverScanColorFillPaintable__initFields i64 -> i64
fn OverScanColorFillPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OverScanColorFillPaintable__init_1 i64 i64 -> i64
fn OverScanColorFillPaintable__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (ColorFillPaintable__init_1 this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OverScanColorFillPaintable__initFields this)
    return 0:i64
# jsig OverScanColorFillPaintable__new_1 i64 -> i64
fn OverScanColorFillPaintable__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (OverScanColorFillPaintable__clinit)
    local this : i64 = (jnew (deref jcid_OverScanColorFillPaintable) (deref jsize_OverScanColorFillPaintable))
    (OverScanColorFillPaintable__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OverScanColorFillPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn OverScanColorFillPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setColor_1__hU (deref l_graphics) (OverScanColorFillPaintable__uget_colorP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hIIII (deref l_graphics) (ji (0:i64 - (jm_getClipX_0 (deref l_graphics)))) (ji (0:i64 - (jm_getClipY_0 (deref l_graphics)))) (ji ((jm_getLastWidth_0 (OverScanColorFillPaintable__uget_displayInfoSingleton this)) + (ji ((jm_getClipX_0 (deref l_graphics)) * 2:i64)))) (ji ((jm_getLastHeight_0 (OverScanColorFillPaintable__uget_displayInfoSingleton this)) + (ji ((jm_getClipY_0 (deref l_graphics)) * 2:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

