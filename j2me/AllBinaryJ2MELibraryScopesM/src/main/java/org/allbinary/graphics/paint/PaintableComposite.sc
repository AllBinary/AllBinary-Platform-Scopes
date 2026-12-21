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
# jclass PaintableComposite extends Paintable
# jfield PaintableComposite paintableArray
global PaintableComposite__sinit = 0:i64
# jsig PaintableComposite__clinit -> i64
fn PaintableComposite__clinit ()
    returning i64
    if ((deref PaintableComposite__sinit) != 0:i64)
        return 0:i64
    PaintableComposite__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig PaintableComposite__initFields i64 -> i64
fn PaintableComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaintableComposite__init_1 i64 i64 -> i64
fn PaintableComposite__init_1 (this p_paintableArray)
    returning i64
    let this = (jI this)
    let p_paintableArray = (jI p_paintableArray)
    local l_paintableArray : i64 = p_paintableArray
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableComposite__initFields this)
    (PaintableComposite__uset_paintableArray this (deref l_paintableArray))
    return 0:i64
# jsig PaintableComposite__new_1 i64 -> i64
fn PaintableComposite__new_1 (p_paintableArray)
    returning i64
    let p_paintableArray = (jI p_paintableArray)
    (PaintableComposite__clinit)
    local this : i64 = (jnew (deref jcid_PaintableComposite) (deref jsize_PaintableComposite))
    (PaintableComposite__init_1 (deref this) p_paintableArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaintableComposite__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PaintableComposite__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = (ji ((jr_alen (PaintableComposite__uget_paintableArray this)) - 1:i64))
    local jfirst_N66519 : bool = true
    loop ()
        if (not (deref jfirst_N66519))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N66519 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_paint_1__hO__xGraphics (jr_aget (PaintableComposite__uget_paintableArray this) (deref l_index)) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaintableComposite__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn PaintableComposite__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = (ji ((jr_alen (PaintableComposite__uget_paintableArray this)) - 1:i64))
    local jfirst_N66722 : bool = true
    loop ()
        if (not (deref jfirst_N66722))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N66722 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_paintThreed_1__hO__xGraphics (jr_aget (PaintableComposite__uget_paintableArray this) (deref l_index)) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

