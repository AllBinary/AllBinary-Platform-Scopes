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
# jclass PreGameSelectorPaintable extends InitUpdatePaintable
# jfield PreGameSelectorPaintable title canvasDrawLineString preGameScrollSelectionForm
global PreGameSelectorPaintable__sinit = 0:i64
# jsig PreGameSelectorPaintable__clinit -> i64
fn PreGameSelectorPaintable__clinit ()
    returning i64
    if ((deref PreGameSelectorPaintable__sinit) != 0:i64)
        return 0:i64
    PreGameSelectorPaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig PreGameSelectorPaintable__initFields i64 -> i64
fn PreGameSelectorPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreGameSelectorPaintable__init_2 i64 i64 i64 -> i64
fn PreGameSelectorPaintable__init_2 (this p_title p_preGameScrollSelectionForm)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_preGameScrollSelectionForm = (jI p_preGameScrollSelectionForm)
    local l_title : i64 = p_title
    local l_preGameScrollSelectionForm : i64 = p_preGameScrollSelectionForm
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectorPaintable__initFields this)
    (PreGameSelectorPaintable__uset_title this (deref l_title))
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectorPaintable__uset_canvasDrawLineString this (CanvasDrawLineString__new_2 (jm_getLastHalfWidth_0 (deref l_displayInfo)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectorPaintable__uset_preGameScrollSelectionForm this (deref l_preGameScrollSelectionForm))
    return 0:i64
# jsig PreGameSelectorPaintable__new_2 i64 i64 -> i64
fn PreGameSelectorPaintable__new_2 (p_title p_preGameScrollSelectionForm)
    returning i64
    let p_title = (jI p_title)
    let p_preGameScrollSelectionForm = (jI p_preGameScrollSelectionForm)
    (PreGameSelectorPaintable__clinit)
    local this : i64 = (jnew (deref jcid_PreGameSelectorPaintable) (deref jsize_PreGameSelectorPaintable))
    (PreGameSelectorPaintable__init_2 (deref this) p_title p_preGameScrollSelectionForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameSelectorPaintable__m_update_0 i64 -> i64
fn PreGameSelectorPaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameSelectorPaintable__uset_canvasDrawLineString this (CanvasDrawLineString__new_2 (jm_getLastHalfWidth_0 (deref l_displayInfo)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameSelectorPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PreGameSelectorPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_3__hOSI__xGraphics_String_int (PreGameSelectorPaintable__uget_canvasDrawLineString this) (deref l_graphics) (PreGameSelectorPaintable__uget_title this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (jm_getPreGameSelectionForm_0 this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PreGameSelectorPaintable__m_getPreGameSelectionForm_0 i64 -> i64
fn PreGameSelectorPaintable__m_getPreGameSelectionForm_0 (this)
    returning i64
    let this = (jI this)
    return (PreGameSelectorPaintable__uget_preGameScrollSelectionForm this)

