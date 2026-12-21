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
# jclass ItemPaintable extends Object
global ItemPaintable__sinit = 0:i64
# jsig ItemPaintable__clinit -> i64
fn ItemPaintable__clinit ()
    returning i64
    if ((deref ItemPaintable__sinit) != 0:i64)
        return 0:i64
    ItemPaintable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ItemPaintable__initFields i64 -> i64
fn ItemPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemPaintable__init_0 i64 -> i64
fn ItemPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ItemPaintable__initFields this)
# jsig ItemPaintable__new_0 -> i64
fn ItemPaintable__new_0 ()
    returning i64
    (ItemPaintable__clinit)
    local this : i64 = (jnew (deref jcid_ItemPaintable) (deref jsize_ItemPaintable))
    (ItemPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemPaintable__m_paint_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn ItemPaintable__m_paint_4__pOIII__xGraphics_int_int_int (this p_graphics p_currentIndex p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_currentIndex = (jI p_currentIndex)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_currentIndex : i64 = p_currentIndex
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64

