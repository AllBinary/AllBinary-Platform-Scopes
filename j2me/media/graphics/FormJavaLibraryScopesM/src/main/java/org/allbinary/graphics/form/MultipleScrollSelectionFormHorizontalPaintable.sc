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
# jclass MultipleScrollSelectionFormHorizontalPaintable extends ItemIndexPaintable
# jfield MultipleScrollSelectionFormHorizontalPaintable multipleScrollSelectionForm
global MultipleScrollSelectionFormHorizontalPaintable__sinit = 0:i64
# jsig MultipleScrollSelectionFormHorizontalPaintable__clinit -> i64
fn MultipleScrollSelectionFormHorizontalPaintable__clinit ()
    returning i64
    if ((deref MultipleScrollSelectionFormHorizontalPaintable__sinit) != 0:i64)
        return 0:i64
    MultipleScrollSelectionFormHorizontalPaintable__sinit = 1:i64
    (ItemIndexPaintable__clinit)
    return 0:i64
# jsig MultipleScrollSelectionFormHorizontalPaintable__initFields i64 -> i64
fn MultipleScrollSelectionFormHorizontalPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultipleScrollSelectionFormHorizontalPaintable__init_1 i64 i64 -> i64
fn MultipleScrollSelectionFormHorizontalPaintable__init_1 (this p_multipleScrollSelectionForm)
    returning i64
    let this = (jI this)
    let p_multipleScrollSelectionForm = (jI p_multipleScrollSelectionForm)
    local l_multipleScrollSelectionForm : i64 = p_multipleScrollSelectionForm
    (ItemIndexPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultipleScrollSelectionFormHorizontalPaintable__initFields this)
    (MultipleScrollSelectionFormHorizontalPaintable__uset_multipleScrollSelectionForm this (deref l_multipleScrollSelectionForm))
    return 0:i64
# jsig MultipleScrollSelectionFormHorizontalPaintable__new_1 i64 -> i64
fn MultipleScrollSelectionFormHorizontalPaintable__new_1 (p_multipleScrollSelectionForm)
    returning i64
    let p_multipleScrollSelectionForm = (jI p_multipleScrollSelectionForm)
    (MultipleScrollSelectionFormHorizontalPaintable__clinit)
    local this : i64 = (jnew (deref jcid_MultipleScrollSelectionFormHorizontalPaintable) (deref jsize_MultipleScrollSelectionFormHorizontalPaintable))
    (MultipleScrollSelectionFormHorizontalPaintable__init_1 (deref this) p_multipleScrollSelectionForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultipleScrollSelectionFormHorizontalPaintable__m_paint_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn MultipleScrollSelectionFormHorizontalPaintable__m_paint_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return (jm_paintHorizontal_5__hOIOII__xGraphics_int_ABCustomItem_int_int (MultipleScrollSelectionFormHorizontalPaintable__uget_multipleScrollSelectionForm this) (deref l_graphics) (deref l_index) (deref l_item) (deref l_dx) (deref l_dy))

