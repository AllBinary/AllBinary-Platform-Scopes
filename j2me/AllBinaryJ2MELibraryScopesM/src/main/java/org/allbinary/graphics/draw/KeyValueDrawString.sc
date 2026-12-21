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
# jpackage org.allbinary.graphics.draw
# jclass KeyValueDrawString extends Object implements UpdateMyFontInterface
# jfield KeyValueDrawString myFontProcessor LABEL labelX valueX value
global KeyValueDrawString__sinit = 0:i64
# jsig KeyValueDrawString__clinit -> i64
fn KeyValueDrawString__clinit ()
    returning i64
    if ((deref KeyValueDrawString__sinit) != 0:i64)
        return 0:i64
    KeyValueDrawString__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig KeyValueDrawString__initFields i64 -> i64
fn KeyValueDrawString__initFields (this)
    returning i64
    let this = (jI this)
    (KeyValueDrawString__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyValueDrawString__uset_value this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValueDrawString__init_2 i64 i64 i64 -> i64
fn KeyValueDrawString__init_2 (this p_label p_x)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_x = (jI p_x)
    local l_label : i64 = p_label
    local l_x : i64 = p_x
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyValueDrawString__initFields this)
    (KeyValueDrawString__uset_LABEL this (deref l_label))
    (KeyValueDrawString__uset_labelX this (deref l_x))
    return 0:i64
# jsig KeyValueDrawString__new_2 i64 i64 -> i64
fn KeyValueDrawString__new_2 (p_label p_x)
    returning i64
    let p_label = (jI p_label)
    let p_x = (jI p_x)
    (KeyValueDrawString__clinit)
    local this : i64 = (jnew (deref jcid_KeyValueDrawString) (deref jsize_KeyValueDrawString))
    (KeyValueDrawString__init_2 (deref this) p_label p_x)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyValueDrawString__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn KeyValueDrawString__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_labelWidth : i64 = (ji ((jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (KeyValueDrawString__uget_LABEL this)) - (jm_length_0 (KeyValueDrawString__uget_LABEL this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyValueDrawString__uset_valueX this (ji ((deref l_labelWidth) + (KeyValueDrawString__uget_labelX this))))
    (KeyValueDrawString__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValueDrawString__m_paint_2__pOI__xGraphics_int i64 i64 i64 -> i64
fn KeyValueDrawString__m_paint_2__pOI__xGraphics_int (this p_graphics p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (KeyValueDrawString__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (KeyValueDrawString__uget_LABEL this) (KeyValueDrawString__uget_labelX this) (deref l_y) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (KeyValueDrawString__uget_value this) (KeyValueDrawString__uget_valueX this) (deref l_y) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValueDrawString__m_update_1__pS i64 i64 -> i64
fn KeyValueDrawString__m_update_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (KeyValueDrawString__uset_value this (deref l_value))
    return 0:i64

