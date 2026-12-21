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
# jpackage org.allbinary.graphics.form.item
# jclass SelectableTextItem extends ABTextItem
global SelectableTextItem__sinit = 0:i64
# jsig SelectableTextItem__clinit -> i64
fn SelectableTextItem__clinit ()
    returning i64
    if ((deref SelectableTextItem__sinit) != 0:i64)
        return 0:i64
    SelectableTextItem__sinit = 1:i64
    (ABTextItem__clinit)
    return 0:i64
# jsig SelectableTextItem__initFields i64 -> i64
fn SelectableTextItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectableTextItem__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn SelectableTextItem__init_5 (this p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_label : i64 = p_label
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ABTextItem__init_5 this (deref l_label) (deref l_layout) (deref l_altText) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectableTextItem__initFields this)
    return 0:i64
# jsig SelectableTextItem__new_5 i64 i64 i64 i64 i64 -> i64
fn SelectableTextItem__new_5 (p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_label = (jI p_label)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (SelectableTextItem__clinit)
    local this : i64 = (jnew (deref jcid_SelectableTextItem) (deref jsize_SelectableTextItem))
    (SelectableTextItem__init_5 (deref this) p_label p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectableTextItem__m_isFocusable_0 i64 -> i64
fn SelectableTextItem__m_isFocusable_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig SelectableTextItem__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn SelectableTextItem__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (SelectableTextItem__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringComponent : i64 = (jm_getLabelStringComponent_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_stringComponent) != 0:i64)))
        (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jm_getForegroundBasicColor_0 (deref l_stringComponent))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_drawString_4__hUIII (deref l_graphics) (jm_getLabel_0 this) (ji ((deref l_x) + 2:i64)) (deref l_y) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

