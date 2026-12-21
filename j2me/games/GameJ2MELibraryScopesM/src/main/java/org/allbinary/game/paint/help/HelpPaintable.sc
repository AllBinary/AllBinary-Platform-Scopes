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
# jpackage org.allbinary.game.paint.help
# jclass HelpPaintable extends Paintable implements UpdateMyFontInterface
# jfield HelpPaintable displayInfo updateMyFontProcessor myFontProcessor anchor title inputInfo basicColor titleBeginWidth beginWidthArray charHeight
global HelpPaintable__sinit = 0:i64
# jsig HelpPaintable__clinit -> i64
fn HelpPaintable__clinit ()
    returning i64
    if ((deref HelpPaintable__sinit) != 0:i64)
        return 0:i64
    HelpPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig HelpPaintable__initFields i64 -> i64
fn HelpPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (HelpPaintable__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_myFontProcessor this (HelpPaintable__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_inputInfo this (jm_getArrayInstance_0 (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_beginWidthArray this (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelpPaintable__init_3 i64 i64 i64 i64 -> i64
fn HelpPaintable__init_3 (this p_title p_backgroundBasicColor p_basicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_basicColor = (jI p_basicColor)
    local l_title : i64 = p_title
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_basicColor : i64 = p_basicColor
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__initFields this)
    (HelpPaintable__uset_title this (deref l_title))
    (HelpPaintable__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig HelpPaintable__new_3 i64 i64 i64 -> i64
fn HelpPaintable__new_3 (p_title p_backgroundBasicColor p_basicColor)
    returning i64
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_basicColor = (jI p_basicColor)
    (HelpPaintable__clinit)
    local this : i64 = (jnew (deref jcid_HelpPaintable) (deref jsize_HelpPaintable))
    (HelpPaintable__init_3 (deref this) p_title p_backgroundBasicColor p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HelpPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn HelpPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_titleBeginWidth this (jishr (jm_stringWidth_1__hS (deref l_font) (HelpPaintable__uget_title this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_charHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (HelpPaintable__uget_inputInfo this))
    local l_index : i64 = 0:i64
    local jfirst_N70491 : bool = true
    loop ()
        if (not (deref jfirst_N70491))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70491 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (HelpPaintable__uget_beginWidthArray this) (deref l_index) (jishr (jm_stringWidth_1__hS (deref l_font) (jr_aget (HelpPaintable__uget_inputInfo this) (deref l_index))) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HelpPaintable__m_setInputInfoP_1__pA__xStringA i64 i64 -> i64
fn HelpPaintable__m_setInputInfoP_1__pA__xStringA (this p_inputInfo)
    returning i64
    let this = (jI this)
    let p_inputInfo = (jI p_inputInfo)
    local l_inputInfo : i64 = p_inputInfo
    (HelpPaintable__uset_inputInfo this (deref l_inputInfo))
    (HelpPaintable__uset_beginWidthArray this (jr_newArray (jr_alen (HelpPaintable__uget_inputInfo this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HelpPaintable__uset_myFontProcessor this (HelpPaintable__uget_updateMyFontProcessor this))
    return 0:i64
# jsig HelpPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HelpPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (HelpPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jm_getLastHalfWidth_0 (HelpPaintable__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (HelpPaintable__uget_basicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (HelpPaintable__uget_title this) (ji ((deref l_halfWidth) - (HelpPaintable__uget_titleBeginWidth this))) (HelpPaintable__uget_charHeight this) (HelpPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (HelpPaintable__uget_inputInfo this))
    local l_index : i64 = 0:i64
    local jfirst_N71179 : bool = true
    loop ()
        if (not (deref jfirst_N71179))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71179 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_drawString_4__hSIII (deref l_graphics) (jr_aget (HelpPaintable__uget_inputInfo this) (deref l_index)) (ji ((deref l_halfWidth) - (jr_aget (HelpPaintable__uget_beginWidthArray this) (deref l_index)))) (ji ((ji ((deref l_index) + 3:i64)) * (HelpPaintable__uget_charHeight this))) (HelpPaintable__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

