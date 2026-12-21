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
# jpackage org.allbinary.game.layer
# jclass SWTBlackPaintable extends Paintable
# jfield SWTBlackPaintable basicSetColorUtil BLACK
global SWTBlackPaintable__sinit = 0:i64
# jsig SWTBlackPaintable__clinit -> i64
fn SWTBlackPaintable__clinit ()
    returning i64
    if ((deref SWTBlackPaintable__sinit) != 0:i64)
        return 0:i64
    SWTBlackPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig SWTBlackPaintable__initFields i64 -> i64
fn SWTBlackPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (SWTBlackPaintable__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SWTBlackPaintable__uset_BLACK this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTBlackPaintable__init_0 i64 -> i64
fn SWTBlackPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SWTBlackPaintable__initFields this)
# jsig SWTBlackPaintable__new_0 -> i64
fn SWTBlackPaintable__new_0 ()
    returning i64
    (SWTBlackPaintable__clinit)
    local this : i64 = (jnew (deref jcid_SWTBlackPaintable) (deref jsize_SWTBlackPaintable))
    (SWTBlackPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SWTBlackPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn SWTBlackPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setBasicColorP_2__hOO (SWTBlackPaintable__uget_basicSetColorUtil this) (deref l_graphics) (SWTBlackPaintable__uget_BLACK this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

