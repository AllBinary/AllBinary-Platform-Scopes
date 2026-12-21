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
# jclass FullScreenPaintable extends Paintable implements UpdateMyFontInterface
# jfield FullScreenPaintable displayInfo myFontProcessor FULLSCREEN_TEXT anchor Y beginWidth
global FullScreenPaintable__sinit = 0:i64
# jsig FullScreenPaintable__clinit -> i64
fn FullScreenPaintable__clinit ()
    returning i64
    if ((deref FullScreenPaintable__sinit) != 0:i64)
        return 0:i64
    FullScreenPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig FullScreenPaintable__initFields i64 -> i64
fn FullScreenPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (FullScreenPaintable__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__uset_FULLSCREEN_TEXT this (jr_str "F11 - Toggle Fullscreen"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FullScreenPaintable__s_getInstance_0 -> i64
fn FullScreenPaintable__s_getInstance_0 ()
    returning i64
    (FullScreenPaintable__clinit)
    return (FullScreenPaintable__new_0)
# jsig FullScreenPaintable__init_0 i64 -> i64
fn FullScreenPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__initFields this)
    return 0:i64
# jsig FullScreenPaintable__new_0 -> i64
fn FullScreenPaintable__new_0 ()
    returning i64
    (FullScreenPaintable__clinit)
    local this : i64 = (jnew (deref jcid_FullScreenPaintable) (deref jsize_FullScreenPaintable))
    (FullScreenPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FullScreenPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn FullScreenPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__uset_Y this (ji (4:i64 * (jm_getHeight_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__uset_beginWidth this (jishr (jm_stringWidth_1__hS (deref l_font) (FullScreenPaintable__uget_FULLSCREEN_TEXT this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FullScreenPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FullScreenPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn FullScreenPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (FullScreenPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jm_getLastHalfWidth_0 (FullScreenPaintable__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getLastHeight_0 (FullScreenPaintable__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (FullScreenPaintable__uget_FULLSCREEN_TEXT this) (ji ((deref l_halfWidth) - (FullScreenPaintable__uget_beginWidth this))) (ji ((deref l_height) - (FullScreenPaintable__uget_Y this))) (FullScreenPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

