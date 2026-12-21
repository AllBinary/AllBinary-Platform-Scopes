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
# jpackage org.allbinary.graphics.form
# jclass MultipleScrollSelectionFormRectPaintable extends Paintable
# jfield MultipleScrollSelectionFormRectPaintable multipleScrollSelectionForm
global MultipleScrollSelectionFormRectPaintable__sinit = 0:i64
# jsig MultipleScrollSelectionFormRectPaintable__clinit -> i64
fn MultipleScrollSelectionFormRectPaintable__clinit ()
    returning i64
    if ((deref MultipleScrollSelectionFormRectPaintable__sinit) != 0:i64)
        return 0:i64
    MultipleScrollSelectionFormRectPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig MultipleScrollSelectionFormRectPaintable__initFields i64 -> i64
fn MultipleScrollSelectionFormRectPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipleScrollSelectionFormRectPaintable__init_1 i64 i64 -> i64
fn MultipleScrollSelectionFormRectPaintable__init_1 (this p_multipleScrollSelectionForm)
    returning i64
    let this = (jI this)
    let p_multipleScrollSelectionForm = (jI p_multipleScrollSelectionForm)
    local l_multipleScrollSelectionForm : i64 = p_multipleScrollSelectionForm
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionFormRectPaintable__initFields this)
    (MultipleScrollSelectionFormRectPaintable__uset_multipleScrollSelectionForm this (deref l_multipleScrollSelectionForm))
    return 0:i64
# jsig MultipleScrollSelectionFormRectPaintable__new_1 i64 -> i64
fn MultipleScrollSelectionFormRectPaintable__new_1 (p_multipleScrollSelectionForm)
    returning i64
    let p_multipleScrollSelectionForm = (jI p_multipleScrollSelectionForm)
    (MultipleScrollSelectionFormRectPaintable__clinit)
    local this : i64 = (jnew (deref jcid_MultipleScrollSelectionFormRectPaintable) (deref jsize_MultipleScrollSelectionFormRectPaintable))
    (MultipleScrollSelectionFormRectPaintable__init_1 (deref this) p_multipleScrollSelectionForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipleScrollSelectionFormRectPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MultipleScrollSelectionFormRectPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_fillRect_1__hO__xGraphics (MultipleScrollSelectionFormRectPaintable__uget_multipleScrollSelectionForm this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

