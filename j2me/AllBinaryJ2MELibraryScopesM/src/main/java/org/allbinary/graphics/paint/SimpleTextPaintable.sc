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
# jpackage org.allbinary.graphics.paint
# jclass SimpleTextPaintable extends Paintable implements UpdateMyFontInterface
# jfield SimpleTextPaintable displayInfoSingleton updateMyFontProcessor myFontProcessor text basicColor topScoresWidth fontHeight anchor
global SimpleTextPaintable__sinit = 0:i64
# jsig SimpleTextPaintable__clinit -> i64
fn SimpleTextPaintable__clinit ()
    returning i64
    if ((deref SimpleTextPaintable__sinit) != 0:i64)
        return 0:i64
    SimpleTextPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig SimpleTextPaintable__initFields i64 -> i64
fn SimpleTextPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (SimpleTextPaintable__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_myFontProcessor this (SimpleTextPaintable__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_topScoresWidth this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleTextPaintable__init_2 i64 i64 i64 -> i64
fn SimpleTextPaintable__init_2 (this p_text p_basicColor)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_basicColor = (jI p_basicColor)
    local l_text : i64 = p_text
    local l_basicColor : i64 = p_basicColor
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__initFields this)
    (SimpleTextPaintable__uset_text this (deref l_text))
    (SimpleTextPaintable__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig SimpleTextPaintable__new_2 i64 i64 -> i64
fn SimpleTextPaintable__new_2 (p_text p_basicColor)
    returning i64
    let p_text = (jI p_text)
    let p_basicColor = (jI p_basicColor)
    (SimpleTextPaintable__clinit)
    local this : i64 = (jnew (deref jcid_SimpleTextPaintable) (deref jsize_SimpleTextPaintable))
    (SimpleTextPaintable__init_2 (deref this) p_text p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimpleTextPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn SimpleTextPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_topScoresWidth this (jishr (jm_stringWidth_1__hS (deref l_font) (SimpleTextPaintable__uget_text this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimpleTextPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleTextPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn SimpleTextPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (SimpleTextPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jr_aget (jm_getLast_0 (SimpleTextPaintable__uget_displayInfoSingleton this)) (jgetf_WIDTH (SimpleTextPaintable__uget_displayInfoSingleton this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jm_getBasicColorP_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (SimpleTextPaintable__uget_text this) (ji ((jishr (deref l_width) 1:i64) - (SimpleTextPaintable__uget_topScoresWidth this))) (SimpleTextPaintable__uget_fontHeight this) (SimpleTextPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimpleTextPaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn SimpleTextPaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (SimpleTextPaintable__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig SimpleTextPaintable__m_getBasicColorP_0 i64 -> i64
fn SimpleTextPaintable__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleTextPaintable__uget_basicColor this)
# jsig SimpleTextPaintable__m_setText_1__pS i64 i64 -> i64
fn SimpleTextPaintable__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (SimpleTextPaintable__uset_text this (deref l_text))
    (SimpleTextPaintable__uset_myFontProcessor this (SimpleTextPaintable__uget_updateMyFontProcessor this))
    return 0:i64
# jsig SimpleTextPaintable__m_getText_0 i64 -> i64
fn SimpleTextPaintable__m_getText_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleTextPaintable__uget_text this)

