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
# jclass LocationPaintable extends Object implements LocationPaintableInterface
global LocationPaintable__sinit = 0:i64
global LocationPaintable__sv_instance = 0:i64
# jsig LocationPaintable__sget_instance -> i64
fn LocationPaintable__sget_instance ()
    returning i64
    (LocationPaintable__clinit)
    return (deref LocationPaintable__sv_instance)
# jsig LocationPaintable__sset_instance i64 -> i64
fn LocationPaintable__sset_instance (v)
    returning i64
    let v = (jI v)
    (LocationPaintable__clinit)
    LocationPaintable__sv_instance = v
    return v
# jsig LocationPaintable__clinit -> i64
fn LocationPaintable__clinit ()
    returning i64
    if ((deref LocationPaintable__sinit) != 0:i64)
        return 0:i64
    LocationPaintable__sinit = 1:i64
    (Object__clinit)
    LocationPaintable__sv_instance = (LocationPaintable__new_0)
    return 0:i64
# jsig LocationPaintable__initFields i64 -> i64
fn LocationPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LocationPaintable__init_0 i64 -> i64
fn LocationPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LocationPaintable__initFields this)
# jsig LocationPaintable__new_0 -> i64
fn LocationPaintable__new_0 ()
    returning i64
    (LocationPaintable__clinit)
    local this : i64 = (jnew (deref jcid_LocationPaintable) (deref jsize_LocationPaintable))
    (LocationPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LocationPaintable__s_getInstance_0 -> i64
fn LocationPaintable__s_getInstance_0 ()
    returning i64
    (LocationPaintable__clinit)
    return (LocationPaintable__sget_instance)
# jsig LocationPaintable__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn LocationPaintable__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64

