#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jclass ItemIndexPaintable extends Object
global ItemIndexPaintable__sinit = 0:i64
global ItemIndexPaintable__sv_instance = 0:i64
# jsig ItemIndexPaintable__sget_instance -> i64
fn ItemIndexPaintable__sget_instance ()
    returning i64
    (ItemIndexPaintable__clinit)
    return (deref ItemIndexPaintable__sv_instance)
# jsig ItemIndexPaintable__sset_instance i64 -> i64
fn ItemIndexPaintable__sset_instance (v)
    returning i64
    let v = (jI v)
    (ItemIndexPaintable__clinit)
    ItemIndexPaintable__sv_instance = v
    return v
# jsig ItemIndexPaintable__clinit -> i64
fn ItemIndexPaintable__clinit ()
    returning i64
    if ((deref ItemIndexPaintable__sinit) != 0:i64)
        return 0:i64
    ItemIndexPaintable__sinit = 1:i64
    (Object__clinit)
    ItemIndexPaintable__sv_instance = (ItemIndexPaintable__new_0)
    return 0:i64
# jsig ItemIndexPaintable__initFields i64 -> i64
fn ItemIndexPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemIndexPaintable__init_0 i64 -> i64
fn ItemIndexPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ItemIndexPaintable__initFields this)
# jsig ItemIndexPaintable__new_0 -> i64
fn ItemIndexPaintable__new_0 ()
    returning i64
    (ItemIndexPaintable__clinit)
    local this : i64 = (jnew (deref jcid_ItemIndexPaintable) (deref jsize_ItemIndexPaintable))
    (ItemIndexPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemIndexPaintable__s_getInstance_0 -> i64
fn ItemIndexPaintable__s_getInstance_0 ()
    returning i64
    (ItemIndexPaintable__clinit)
    return (ItemIndexPaintable__sget_instance)
# jsig ItemIndexPaintable__m_paint_5__pOIOII__xGraphics_int_ABCustomItem_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ItemIndexPaintable__m_paint_5__pOIOII__xGraphics_int_ABCustomItem_int_int (this p_graphics p_index p_item p_dx p_dy)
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
    return 0:i64

