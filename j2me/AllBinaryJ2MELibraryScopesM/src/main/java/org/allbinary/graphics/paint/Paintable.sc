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
# jclass Paintable extends Object implements PaintableInterface
global Paintable__sinit = 0:i64
# jsig Paintable__clinit -> i64
fn Paintable__clinit ()
    returning i64
    if ((deref Paintable__sinit) != 0:i64)
        return 0:i64
    Paintable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Paintable__initFields i64 -> i64
fn Paintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Paintable__init_0 i64 -> i64
fn Paintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Paintable__initFields this)
# jsig Paintable__new_0 -> i64
fn Paintable__new_0 ()
    returning i64
    (Paintable__clinit)
    local this : i64 = (jnew (deref jcid_Paintable) (deref jsize_Paintable))
    (Paintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Paintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn Paintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    return 0:i64
# jsig Paintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn Paintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig Paintable__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn Paintable__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

