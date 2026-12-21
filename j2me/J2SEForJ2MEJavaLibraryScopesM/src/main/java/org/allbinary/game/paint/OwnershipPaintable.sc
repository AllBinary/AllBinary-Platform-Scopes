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
# jclass OwnershipPaintable extends Paintable implements UpdateMyFontInterface
# jfield OwnershipPaintable logUtil displayInfo myFontProcessor COPYRIGHT basicColor color anchor COPYRIGHT_Y beginWidth
global OwnershipPaintable__sinit = 0:i64
# jsig OwnershipPaintable__clinit -> i64
fn OwnershipPaintable__clinit ()
    returning i64
    if ((deref OwnershipPaintable__sinit) != 0:i64)
        return 0:i64
    OwnershipPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig OwnershipPaintable__initFields i64 -> i64
fn OwnershipPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (OwnershipPaintable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_COPYRIGHT this (jr_str "AllBinary Copyright (c) 2011"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_color this (jm_intValue_0 (OwnershipPaintable__uget_basicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OwnershipPaintable__s_getInstance_0 -> i64
fn OwnershipPaintable__s_getInstance_0 ()
    returning i64
    (OwnershipPaintable__clinit)
    return (OwnershipPaintable__new_0)
# jsig OwnershipPaintable__init_0 i64 -> i64
fn OwnershipPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__initFields this)
    return 0:i64
# jsig OwnershipPaintable__new_0 -> i64
fn OwnershipPaintable__new_0 ()
    returning i64
    (OwnershipPaintable__clinit)
    local this : i64 = (jnew (deref jcid_OwnershipPaintable) (deref jsize_OwnershipPaintable))
    (OwnershipPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OwnershipPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn OwnershipPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_COPYRIGHT_Y this (ji (2:i64 * (jm_getHeight_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_beginWidth this (jishr (jm_stringWidth_1__hS (deref l_font) (OwnershipPaintable__uget_COPYRIGHT this)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OwnershipPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OwnershipPaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn OwnershipPaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (OwnershipPaintable__uset_basicColor this (deref l_basicColor))
    (OwnershipPaintable__uset_color this (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OwnershipPaintable__m_getBasicColorP_0 i64 -> i64
fn OwnershipPaintable__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (OwnershipPaintable__uget_basicColor this)
# jsig OwnershipPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn OwnershipPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (OwnershipPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (OwnershipPaintable__uget_color this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jm_getLastHalfWidth_0 (OwnershipPaintable__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getLastHeight_0 (OwnershipPaintable__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (OwnershipPaintable__uget_COPYRIGHT this) (ji ((deref l_halfWidth) - (OwnershipPaintable__uget_beginWidth this))) (ji ((deref l_height) - (OwnershipPaintable__uget_COPYRIGHT_Y this))) (OwnershipPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

