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
# jpackage org.allbinary.game.layer
# jclass PaintableLayerComposite extends Paintable
# jfield PaintableLayerComposite paintableArray
global PaintableLayerComposite__sinit = 0:i64
# jsig PaintableLayerComposite__clinit -> i64
fn PaintableLayerComposite__clinit ()
    returning i64
    if ((deref PaintableLayerComposite__sinit) != 0:i64)
        return 0:i64
    PaintableLayerComposite__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig PaintableLayerComposite__initFields i64 -> i64
fn PaintableLayerComposite__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaintableLayerComposite__init_1 i64 i64 -> i64
fn PaintableLayerComposite__init_1 (this p_paintableArray)
    returning i64
    let this = (jI this)
    let p_paintableArray = (jI p_paintableArray)
    local l_paintableArray : i64 = p_paintableArray
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaintableLayerComposite__initFields this)
    (PaintableLayerComposite__uset_paintableArray this (deref l_paintableArray))
    return 0:i64
# jsig PaintableLayerComposite__new_1 i64 -> i64
fn PaintableLayerComposite__new_1 (p_paintableArray)
    returning i64
    let p_paintableArray = (jI p_paintableArray)
    (PaintableLayerComposite__clinit)
    local this : i64 = (jnew (deref jcid_PaintableLayerComposite) (deref jsize_PaintableLayerComposite))
    (PaintableLayerComposite__init_1 (deref this) p_paintableArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaintableLayerComposite__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PaintableLayerComposite__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_index : i64 = (jr_alen (PaintableLayerComposite__uget_paintableArray this))
    local jfirst_N67620 : bool = true
    loop ()
        jfirst_N67620 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_paint_1__hO__xGraphics (jr_aget (PaintableLayerComposite__uget_paintableArray this) (deref l_index)) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaintableLayerComposite__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn PaintableLayerComposite__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_paintableInterface : i64 = 0:i64
    local l_index : i64 = (jr_alen (PaintableLayerComposite__uget_paintableArray this))
    local jfirst_N67830 : bool = true
    loop ()
        jfirst_N67830 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_paintableInterface = (jr_aget (PaintableLayerComposite__uget_paintableArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_paintThreed_1__hO__xGraphics (deref l_paintableInterface) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

