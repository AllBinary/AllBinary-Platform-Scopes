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
# jclass PressStartMenuPaintable extends Paintable implements UpdateMyFontInterface
# jfield PressStartMenuPaintable displayInfo PRESS_START KEY_START MENU_START myFontProcessor startString timeDelayHelper flash anchor beginWidth line
global PressStartMenuPaintable__sinit = 0:i64
# jsig PressStartMenuPaintable__clinit -> i64
fn PressStartMenuPaintable__clinit ()
    returning i64
    if ((deref PressStartMenuPaintable__sinit) != 0:i64)
        return 0:i64
    PressStartMenuPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig PressStartMenuPaintable__initFields i64 -> i64
fn PressStartMenuPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (PressStartMenuPaintable__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_PRESS_START this (jr_str "Press Screen To Start"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_KEY_START this (jr_str "Press or Click F2 To Begin"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_MENU_START this (jr_str "Press Start From The Menu To Begin"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_startString this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_timeDelayHelper this (TimeDelayHelper__new_1 1100:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PressStartMenuPaintable__init_0 i64 -> i64
fn PressStartMenuPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__initFields this)
    if (jt (jm_isTouch_0 (TouchScreenFactory__s_getInstance_0)))
        (PressStartMenuPaintable__uset_startString this (PressStartMenuPaintable__uget_PRESS_START this))
        _;
    else
        if (jt (AppletUtil__s_isAppletLoader_1__hO this))
            (PressStartMenuPaintable__uset_startString this (PressStartMenuPaintable__uget_KEY_START this))
            _;
        else
            (PressStartMenuPaintable__uset_startString this (PressStartMenuPaintable__uget_MENU_START this))
            _;
        _;
    return 0:i64
# jsig PressStartMenuPaintable__new_0 -> i64
fn PressStartMenuPaintable__new_0 ()
    returning i64
    (PressStartMenuPaintable__clinit)
    local this : i64 = (jnew (deref jcid_PressStartMenuPaintable) (deref jsize_PressStartMenuPaintable))
    (PressStartMenuPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PressStartMenuPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn PressStartMenuPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_beginWidth this (jishr (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (PressStartMenuPaintable__uget_startString this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_line this (ji ((ji (4:i64 * (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font)))) + (jishr (jm_getHeight_0 (deref l_font)) 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PressStartMenuPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PressStartMenuPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PressStartMenuPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jm_isTimeTNT_0 (PressStartMenuPaintable__uget_timeDelayHelper this)))
        if (jt (jm_isFlash_0 this))
            (jm_setFlash_1__hZ this 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_setFlash_1__hZ this 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (jm_isFlash_0 this))
        (jm_process_1__hO__xGraphics (PressStartMenuPaintable__uget_myFontProcessor this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drawString_4__hSIII (deref l_graphics) (PressStartMenuPaintable__uget_startString this) (ji ((jm_getLastHalfWidth_0 (PressStartMenuPaintable__uget_displayInfo this)) - (PressStartMenuPaintable__uget_beginWidth this))) (ji ((jm_getLastHeight_0 (PressStartMenuPaintable__uget_displayInfo this)) - (PressStartMenuPaintable__uget_line this))) (PressStartMenuPaintable__uget_anchor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PressStartMenuPaintable__m_setFlash_1__pZ i64 i64 -> i64
fn PressStartMenuPaintable__m_setFlash_1__pZ (this p_flash)
    returning i64
    let this = (jI this)
    let p_flash = (jI p_flash)
    local l_flash : i64 = p_flash
    (PressStartMenuPaintable__uset_flash this (deref l_flash))
    return 0:i64
# jsig PressStartMenuPaintable__m_isFlash_0 i64 -> i64
fn PressStartMenuPaintable__m_isFlash_0 (this)
    returning i64
    let this = (jI this)
    return (PressStartMenuPaintable__uget_flash this)

