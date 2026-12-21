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
# jclass BasicPaintablesCanvas extends GameCommandCanvas
# jfield BasicPaintablesCanvas paintableArray colorFillPaintable
global BasicPaintablesCanvas__sinit = 0:i64
# jsig BasicPaintablesCanvas__clinit -> i64
fn BasicPaintablesCanvas__clinit ()
    returning i64
    if ((deref BasicPaintablesCanvas__sinit) != 0:i64)
        return 0:i64
    BasicPaintablesCanvas__sinit = 1:i64
    (GameCommandCanvas__clinit)
    return 0:i64
# jsig BasicPaintablesCanvas__initFields i64 -> i64
fn BasicPaintablesCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicPaintablesCanvas__init_4 i64 i64 i64 i64 i64 -> i64
fn BasicPaintablesCanvas__init_4 (this p_cmdListener p_name p_allBinaryGameLayerManager p_paintableArray)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_paintableArray = (jI p_paintableArray)
    local l_cmdListener : i64 = p_cmdListener
    local l_name : i64 = p_name
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_paintableArray : i64 = p_paintableArray
    (GameCommandCanvas__init_4 this (deref l_cmdListener) (deref l_name) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) (jm_getForegroundBasicColor_0 (deref l_allBinaryGameLayerManager)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPaintablesCanvas__initFields this)
    (BasicPaintablesCanvas__uset_paintableArray this (deref l_paintableArray))
    (BasicPaintablesCanvas__uset_colorFillPaintable this (jm_getInstance_2__hUZ (ColorFillPaintableFactory__s_getInstance_0) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPaintablesCanvas__new_4 i64 i64 i64 i64 -> i64
fn BasicPaintablesCanvas__new_4 (p_cmdListener p_name p_allBinaryGameLayerManager p_paintableArray)
    returning i64
    let p_cmdListener = (jI p_cmdListener)
    let p_name = (jI p_name)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_paintableArray = (jI p_paintableArray)
    (BasicPaintablesCanvas__clinit)
    local this : i64 = (jnew (deref jcid_BasicPaintablesCanvas) (deref jsize_BasicPaintablesCanvas))
    (BasicPaintablesCanvas__init_4 (deref this) p_cmdListener p_name p_allBinaryGameLayerManager p_paintableArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPaintablesCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BasicPaintablesCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (BasicPaintablesCanvas__uget_colorFillPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hU (deref l_graphics) (BasicPaintablesCanvas__uget_foregroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (BasicPaintablesCanvas__uget_paintableArray this)) - 1:i64))
    local jfirst_N79104 : bool = true
    loop ()
        if (not (deref jfirst_N79104))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N79104 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_paint_1__hO__xGraphics (jr_aget (BasicPaintablesCanvas__uget_paintableArray this) (deref l_index)) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

