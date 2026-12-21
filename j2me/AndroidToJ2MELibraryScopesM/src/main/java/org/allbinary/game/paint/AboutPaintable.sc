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
# jclass AboutPaintable extends Paintable implements UpdateMyFontInterface
# jfield AboutPaintable displayInfoSingleton ABOUT info developers paintableArray myFontProcessor charHeight aboutBeginWidth infoBeginWidth developersBeginWidth anchor
global AboutPaintable__sinit = 0:i64
# jsig AboutPaintable__clinit -> i64
fn AboutPaintable__clinit ()
    returning i64
    if ((deref AboutPaintable__sinit) != 0:i64)
        return 0:i64
    AboutPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig AboutPaintable__initFields i64 -> i64
fn AboutPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (AboutPaintable__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_ABOUT this (jgetf_ABOUT (CanvasStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_paintableArray this (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 this) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AboutPaintable__s_getInstance_2__pAA i64 i64 -> i64
fn AboutPaintable__s_getInstance_2__pAA (p_info p_developers)
    returning i64
    let p_info = (jI p_info)
    let p_developers = (jI p_developers)
    (AboutPaintable__clinit)
    local l_info : i64 = p_info
    local l_developers : i64 = p_developers
    return (AboutPaintable__new_2 (deref l_info) (deref l_developers))
# jsig AboutPaintable__init_2 i64 i64 i64 -> i64
fn AboutPaintable__init_2 (this p_info p_developers)
    returning i64
    let this = (jI this)
    let p_info = (jI p_info)
    let p_developers = (jI p_developers)
    local l_info : i64 = p_info
    local l_developers : i64 = p_developers
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__initFields this)
    (AboutPaintable__uset_info this (deref l_info))
    (AboutPaintable__uset_infoBeginWidth this (jr_newArray (jr_alen (AboutPaintable__uget_info this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_developers this (deref l_developers))
    (AboutPaintable__uset_developersBeginWidth this (jr_newArray (jr_alen (AboutPaintable__uget_developers this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AboutPaintable__new_2 i64 i64 -> i64
fn AboutPaintable__new_2 (p_info p_developers)
    returning i64
    let p_info = (jI p_info)
    let p_developers = (jI p_developers)
    (AboutPaintable__clinit)
    local this : i64 = (jnew (deref jcid_AboutPaintable) (deref jsize_AboutPaintable))
    (AboutPaintable__init_2 (deref this) p_info p_developers)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AboutPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn AboutPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_charHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_aboutBeginWidth this (jishr (jm_stringWidth_1__hS (deref l_font) (AboutPaintable__uget_ABOUT this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_infoSize : i64 = (jr_alen (AboutPaintable__uget_info this))
    local l_index : i64 = 0:i64
    local jfirst_N70383 : bool = true
    loop ()
        if (not (deref jfirst_N70383))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70383 = false
        if (not (jt (jb ((deref l_index) < (deref l_infoSize)))))
            break;
        (jr_aset (AboutPaintable__uget_infoBeginWidth this) (deref l_index) (jishr (jm_stringWidth_1__hS (deref l_font) (jr_aget (AboutPaintable__uget_info this) (deref l_index))) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AboutPaintable__uget_developers this))
    local l_index : i64 = 0:i64
    local jfirst_N70593 : bool = true
    loop ()
        if (not (deref jfirst_N70593))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70593 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (AboutPaintable__uget_developersBeginWidth this) (deref l_index) (jishr (jm_stringWidth_1__hS (deref l_font) (jr_aget (AboutPaintable__uget_developers this) (deref l_index))) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AboutPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AboutPaintable__m_getPaintableArrayInstance_0 i64 -> i64
fn AboutPaintable__m_getPaintableArrayInstance_0 (this)
    returning i64
    let this = (jI this)
    return (AboutPaintable__uget_paintableArray this)
# jsig AboutPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AboutPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (AboutPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jm_getLastHalfWidth_0 (AboutPaintable__uget_displayInfoSingleton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (AboutPaintable__uget_ABOUT this) (ji ((deref l_halfWidth) - (AboutPaintable__uget_aboutBeginWidth this))) (ji (2:i64 * (AboutPaintable__uget_charHeight this))) (AboutPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_infoSize : i64 = (jr_alen (AboutPaintable__uget_info this))
    local l_index : i64 = 0:i64
    local jfirst_N71124 : bool = true
    loop ()
        if (not (deref jfirst_N71124))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71124 = false
        if (not (jt (jb ((deref l_index) < (deref l_infoSize)))))
            break;
        (jm_drawString_4__hSIII (deref l_graphics) (jr_aget (AboutPaintable__uget_info this) (deref l_index)) (ji ((deref l_halfWidth) - (jr_aget (AboutPaintable__uget_infoBeginWidth this) (deref l_index)))) (ji ((ji (4:i64 + (deref l_index))) * (AboutPaintable__uget_charHeight this))) (AboutPaintable__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AboutPaintable__uget_developers this))
    local l_index : i64 = 0:i64
    local jfirst_N71377 : bool = true
    loop ()
        if (not (deref jfirst_N71377))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71377 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_drawString_4__hSIII (deref l_graphics) (jr_aget (AboutPaintable__uget_developers this) (deref l_index)) (ji ((deref l_halfWidth) - (jr_aget (AboutPaintable__uget_developersBeginWidth this) (deref l_index)))) (ji ((ji ((ji (5:i64 + (deref l_infoSize))) + (deref l_index))) * (AboutPaintable__uget_charHeight this))) (AboutPaintable__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

