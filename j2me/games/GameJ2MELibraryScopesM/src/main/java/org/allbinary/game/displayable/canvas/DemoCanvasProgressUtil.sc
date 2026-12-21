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
# jclass DemoCanvasProgressUtil extends Object
global DemoCanvasProgressUtil__sinit = 0:i64
# jsig DemoCanvasProgressUtil__clinit -> i64
fn DemoCanvasProgressUtil__clinit ()
    returning i64
    if ((deref DemoCanvasProgressUtil__sinit) != 0:i64)
        return 0:i64
    DemoCanvasProgressUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DemoCanvasProgressUtil__initFields i64 -> i64
fn DemoCanvasProgressUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoCanvasProgressUtil__init_0 i64 -> i64
fn DemoCanvasProgressUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DemoCanvasProgressUtil__initFields this)
# jsig DemoCanvasProgressUtil__new_0 -> i64
fn DemoCanvasProgressUtil__new_0 ()
    returning i64
    (DemoCanvasProgressUtil__clinit)
    local this : i64 = (jnew (deref jcid_DemoCanvasProgressUtil) (deref jsize_DemoCanvasProgressUtil))
    (DemoCanvasProgressUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoCanvasProgressUtil__s_showProgress_1__pO i64 -> i64
fn DemoCanvasProgressUtil__s_showProgress_1__pO (p_demoCanvas)
    returning i64
    let p_demoCanvas = (jI p_demoCanvas)
    (DemoCanvasProgressUtil__clinit)
    local l_demoCanvas : i64 = p_demoCanvas
    (DemoCanvasProgressUtil__s_showProgressOptionallyInTheBackground_2__hOZ__xDemoCanvas_boolean (deref l_demoCanvas) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoCanvasProgressUtil__s_showProgressOptionallyInTheBackground_2__pOZ i64 i64 -> i64
fn DemoCanvasProgressUtil__s_showProgressOptionallyInTheBackground_2__pOZ (p_demoCanvas p_background)
    returning i64
    let p_demoCanvas = (jI p_demoCanvas)
    let p_background = (jI p_background)
    (DemoCanvasProgressUtil__clinit)
    local l_demoCanvas : i64 = p_demoCanvas
    local l_background : i64 = p_background
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_startBackground_1__hZ (deref l_progressCanvas) (deref l_background))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_paintableArray : i64 = (jr_newArray 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_paintableArray) 0:i64 (deref l_progressCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_paintableArray) 1:i64 (jm_getDefaultPaintableInterface_0 (deref l_demoCanvas)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDefaultPaintableInterface_1__hO__xPaintableComposite (deref l_demoCanvas) (PaintableComposite__new_1 (deref l_paintableArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPaintableInterface_1__hU (deref l_demoCanvas) (jm_getDefaultPaintableInterface_0 (deref l_demoCanvas)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

