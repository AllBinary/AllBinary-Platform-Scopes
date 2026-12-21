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
# jclass PreGameScrollSelectionForm extends ScrollCurrentSelectionForm
global PreGameScrollSelectionForm__sinit = 0:i64
# jsig PreGameScrollSelectionForm__clinit -> i64
fn PreGameScrollSelectionForm__clinit ()
    returning i64
    if ((deref PreGameScrollSelectionForm__sinit) != 0:i64)
        return 0:i64
    PreGameScrollSelectionForm__sinit = 1:i64
    (ScrollCurrentSelectionForm__clinit)
    return 0:i64
# jsig PreGameScrollSelectionForm__initFields i64 -> i64
fn PreGameScrollSelectionForm__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreGameScrollSelectionForm__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn PreGameScrollSelectionForm__init_5 (this p_title p_items p_formPaintableFactory p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_items : i64 = p_items
    local l_formPaintableFactory : i64 = p_formPaintableFactory
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ScrollCurrentSelectionForm__init_8 this (deref l_title) (deref l_items) (deref l_formPaintableFactory) 0:i64 3:i64 0:i64 (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreGameScrollSelectionForm__initFields this)
    return 0:i64
# jsig PreGameScrollSelectionForm__new_5 i64 i64 i64 i64 i64 -> i64
fn PreGameScrollSelectionForm__new_5 (p_title p_items p_formPaintableFactory p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_items = (jI p_items)
    let p_formPaintableFactory = (jI p_formPaintableFactory)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (PreGameScrollSelectionForm__clinit)
    local this : i64 = (jnew (deref jcid_PreGameScrollSelectionForm) (deref jsize_PreGameScrollSelectionForm))
    (PreGameScrollSelectionForm__init_5 (deref this) p_title p_items p_formPaintableFactory p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreGameScrollSelectionForm__m_init_1__pO__xRectangle i64 i64 -> i64
fn PreGameScrollSelectionForm__m_init_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (ScrollCurrentSelectionForm__m_init_2__hOU this (deref l_rectangle) (jgetf_TEMP_HORIZONTAL_FORM (FormTypeFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

