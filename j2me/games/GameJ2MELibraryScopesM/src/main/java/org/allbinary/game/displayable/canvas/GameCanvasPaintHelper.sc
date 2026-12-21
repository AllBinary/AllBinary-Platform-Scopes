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
# jclass GameCanvasPaintHelper extends ProcessPaintable
# jfield GameCanvasPaintHelper gameCanvas
global GameCanvasPaintHelper__sinit = 0:i64
# jsig GameCanvasPaintHelper__clinit -> i64
fn GameCanvasPaintHelper__clinit ()
    returning i64
    if ((deref GameCanvasPaintHelper__sinit) != 0:i64)
        return 0:i64
    GameCanvasPaintHelper__sinit = 1:i64
    (ProcessPaintable__clinit)
    return 0:i64
# jsig GameCanvasPaintHelper__initFields i64 -> i64
fn GameCanvasPaintHelper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameCanvasPaintHelper__init_1 i64 i64 -> i64
fn GameCanvasPaintHelper__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (ProcessPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCanvasPaintHelper__initFields this)
    (GameCanvasPaintHelper__uset_gameCanvas this (deref l_gameCanvas))
    return 0:i64
# jsig GameCanvasPaintHelper__new_1 i64 -> i64
fn GameCanvasPaintHelper__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (GameCanvasPaintHelper__clinit)
    local this : i64 = (jnew (deref jcid_GameCanvasPaintHelper) (deref jsize_GameCanvasPaintHelper))
    (GameCanvasPaintHelper__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameCanvasPaintHelper__m_process_0 i64 -> i64
fn GameCanvasPaintHelper__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameCanvasPaintHelper__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameCanvasPaintHelper__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_draw_1__hO__xGraphics (GameCanvasPaintHelper__uget_gameCanvas this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

