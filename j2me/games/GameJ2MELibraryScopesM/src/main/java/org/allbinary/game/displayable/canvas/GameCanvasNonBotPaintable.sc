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
# jpackage org.allbinary.game.displayable.canvas
# jclass GameCanvasNonBotPaintable extends Paintable
# jfield GameCanvasNonBotPaintable gameCanvas
global GameCanvasNonBotPaintable__sinit = 0:i64
# jsig GameCanvasNonBotPaintable__clinit -> i64
fn GameCanvasNonBotPaintable__clinit ()
    returning i64
    if ((deref GameCanvasNonBotPaintable__sinit) != 0:i64)
        return 0:i64
    GameCanvasNonBotPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig GameCanvasNonBotPaintable__initFields i64 -> i64
fn GameCanvasNonBotPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameCanvasNonBotPaintable__init_1 i64 i64 -> i64
fn GameCanvasNonBotPaintable__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasNonBotPaintable__initFields this)
    (GameCanvasNonBotPaintable__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig GameCanvasNonBotPaintable__new_1 i64 -> i64
fn GameCanvasNonBotPaintable__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (GameCanvasNonBotPaintable__clinit)
    local this : i64 = (jnew (deref jcid_GameCanvasNonBotPaintable) (deref jsize_GameCanvasNonBotPaintable))
    (GameCanvasNonBotPaintable__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameCanvasNonBotPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameCanvasNonBotPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_nonBotPaint_1__hO__xGraphics (GameCanvasNonBotPaintable__uget_gameCanvas this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

