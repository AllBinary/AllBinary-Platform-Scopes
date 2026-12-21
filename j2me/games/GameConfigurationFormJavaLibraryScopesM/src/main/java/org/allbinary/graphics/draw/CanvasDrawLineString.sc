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
# jpackage org.allbinary.graphics.draw
# jclass CanvasDrawLineString extends Object implements UpdateMyFontInterface
# jfield CanvasDrawLineString drawStringUtil myFontProcessor x y fontHeight
global CanvasDrawLineString__sinit = 0:i64
global CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING = 0:i64
# jsig CanvasDrawLineString__sget_NULL_CANVAS_DRAW_LINE_STRING -> i64
fn CanvasDrawLineString__sget_NULL_CANVAS_DRAW_LINE_STRING ()
    returning i64
    (CanvasDrawLineString__clinit)
    return (deref CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING)
# jsig CanvasDrawLineString__sset_NULL_CANVAS_DRAW_LINE_STRING i64 -> i64
fn CanvasDrawLineString__sset_NULL_CANVAS_DRAW_LINE_STRING (v)
    returning i64
    let v = (jI v)
    (CanvasDrawLineString__clinit)
    CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING = v
    return v
# jsig CanvasDrawLineString__clinit -> i64
fn CanvasDrawLineString__clinit ()
    returning i64
    if ((deref CanvasDrawLineString__sinit) != 0:i64)
        return 0:i64
    CanvasDrawLineString__sinit = 1:i64
    (Object__clinit)
    CanvasDrawLineString__sv_NULL_CANVAS_DRAW_LINE_STRING = (CanvasDrawLineString__new_2 0:i64 0:i64)
    return 0:i64
# jsig CanvasDrawLineString__initFields i64 -> i64
fn CanvasDrawLineString__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasDrawLineString__uset_drawStringUtil this (DrawStringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDrawLineString__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDrawLineString__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasDrawLineString__init_2 i64 i64 i64 -> i64
fn CanvasDrawLineString__init_2 (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDrawLineString__initFields this)
    (CanvasDrawLineString__uset_x this (deref l_x))
    (CanvasDrawLineString__uset_y this (deref l_y))
    return 0:i64
# jsig CanvasDrawLineString__new_2 i64 i64 -> i64
fn CanvasDrawLineString__new_2 (p_x p_y)
    returning i64
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    (CanvasDrawLineString__clinit)
    local this : i64 = (jnew (deref jcid_CanvasDrawLineString) (deref jsize_CanvasDrawLineString))
    (CanvasDrawLineString__init_2 (deref this) p_x p_y)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasDrawLineString__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn CanvasDrawLineString__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDrawLineString__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasDrawLineString__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasDrawLineString__m_paint_3__pOSI__xGraphics_String_int i64 i64 i64 i64 -> i64
fn CanvasDrawLineString__m_paint_3__pOSI__xGraphics_String_int (this p_graphics p_string p_line)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    let p_line = (jI p_line)
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    local l_line : i64 = p_line
    (jm_process_1__hO__xGraphics (CanvasDrawLineString__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawCenterString_6__hOSIIII__xGraphics_String_int_int_int_int (CanvasDrawLineString__uget_drawStringUtil this) (deref l_graphics) (deref l_string) 0:i64 (jm_length_0 (deref l_string)) (CanvasDrawLineString__uget_x this) (ji ((CanvasDrawLineString__uget_y this) + (ji ((deref l_line) * (CanvasDrawLineString__uget_fontHeight this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

