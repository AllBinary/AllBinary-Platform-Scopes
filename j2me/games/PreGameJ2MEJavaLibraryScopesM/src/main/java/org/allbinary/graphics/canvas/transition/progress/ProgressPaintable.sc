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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass ProgressPaintable extends Paintable
# jfield ProgressPaintable progressCanvas
global ProgressPaintable__sinit = 0:i64
# jsig ProgressPaintable__clinit -> i64
fn ProgressPaintable__clinit ()
    returning i64
    if ((deref ProgressPaintable__sinit) != 0:i64)
        return 0:i64
    ProgressPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig ProgressPaintable__initFields i64 -> i64
fn ProgressPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressPaintable__init_1 i64 i64 -> i64
fn ProgressPaintable__init_1 (this p_progressCanvas)
    returning i64
    let this = (jI this)
    let p_progressCanvas = (jI p_progressCanvas)
    local l_progressCanvas : i64 = p_progressCanvas
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressPaintable__initFields this)
    (ProgressPaintable__uset_progressCanvas this (deref l_progressCanvas))
    return 0:i64
# jsig ProgressPaintable__new_1 i64 -> i64
fn ProgressPaintable__new_1 (p_progressCanvas)
    returning i64
    let p_progressCanvas = (jI p_progressCanvas)
    (ProgressPaintable__clinit)
    local this : i64 = (jnew (deref jcid_ProgressPaintable) (deref jsize_ProgressPaintable))
    (ProgressPaintable__init_1 (deref this) p_progressCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ProgressPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint2_1__hO__xGraphics (ProgressPaintable__uget_progressCanvas this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

