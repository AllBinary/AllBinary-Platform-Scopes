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
# jclass StringLocationPaintable extends LocationPaintable
# jfield StringLocationPaintable value
global StringLocationPaintable__sinit = 0:i64
# jsig StringLocationPaintable__clinit -> i64
fn StringLocationPaintable__clinit ()
    returning i64
    if ((deref StringLocationPaintable__sinit) != 0:i64)
        return 0:i64
    StringLocationPaintable__sinit = 1:i64
    (LocationPaintable__clinit)
    return 0:i64
# jsig StringLocationPaintable__initFields i64 -> i64
fn StringLocationPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StringLocationPaintable__init_1 i64 i64 -> i64
fn StringLocationPaintable__init_1 (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (LocationPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringLocationPaintable__initFields this)
    (StringLocationPaintable__uset_value this (deref l_value))
    return 0:i64
# jsig StringLocationPaintable__new_1 i64 -> i64
fn StringLocationPaintable__new_1 (p_value)
    returning i64
    let p_value = (jI p_value)
    (StringLocationPaintable__clinit)
    local this : i64 = (jnew (deref jcid_StringLocationPaintable) (deref jsize_StringLocationPaintable))
    (StringLocationPaintable__init_1 (deref this) p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StringLocationPaintable__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn StringLocationPaintable__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawString_4__hSIII (deref l_graphics) (StringLocationPaintable__uget_value this) (deref l_x) (deref l_y) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

