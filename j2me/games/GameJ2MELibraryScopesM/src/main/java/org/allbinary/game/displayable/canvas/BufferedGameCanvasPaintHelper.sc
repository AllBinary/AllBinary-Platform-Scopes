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
# jclass BufferedGameCanvasPaintHelper extends ProcessPaintable
# jfield BufferedGameCanvasPaintHelper gameCanvas offScreenImage previousImage circularIndexUtil drawCircularIndexUtil anchor
global BufferedGameCanvasPaintHelper__sinit = 0:i64
global BufferedGameCanvasPaintHelper__sv_MAX_IMAGES = 0:i64
# jsig BufferedGameCanvasPaintHelper__sget_MAX_IMAGES -> i64
fn BufferedGameCanvasPaintHelper__sget_MAX_IMAGES ()
    returning i64
    (BufferedGameCanvasPaintHelper__clinit)
    return (deref BufferedGameCanvasPaintHelper__sv_MAX_IMAGES)
# jsig BufferedGameCanvasPaintHelper__sset_MAX_IMAGES i64 -> i64
fn BufferedGameCanvasPaintHelper__sset_MAX_IMAGES (v)
    returning i64
    let v = (jI v)
    (BufferedGameCanvasPaintHelper__clinit)
    BufferedGameCanvasPaintHelper__sv_MAX_IMAGES = v
    return v
# jsig BufferedGameCanvasPaintHelper__clinit -> i64
fn BufferedGameCanvasPaintHelper__clinit ()
    returning i64
    if ((deref BufferedGameCanvasPaintHelper__sinit) != 0:i64)
        return 0:i64
    BufferedGameCanvasPaintHelper__sinit = 1:i64
    (ProcessPaintable__clinit)
    BufferedGameCanvasPaintHelper__sv_MAX_IMAGES = 4:i64
    return 0:i64
# jsig BufferedGameCanvasPaintHelper__initFields i64 -> i64
fn BufferedGameCanvasPaintHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BufferedGameCanvasPaintHelper__uset_gameCanvas this (NullCanvas__sget_NULL_CANVAS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedGameCanvasPaintHelper__uset_offScreenImage this (jr_newArray (BufferedGameCanvasPaintHelper__sget_MAX_IMAGES)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedGameCanvasPaintHelper__uset_previousImage this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedGameCanvasPaintHelper__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (BufferedGameCanvasPaintHelper__sget_MAX_IMAGES)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedGameCanvasPaintHelper__uset_drawCircularIndexUtil this (CircularIndexUtil__s_createInstanceAt_2__hII (ji ((BufferedGameCanvasPaintHelper__sget_MAX_IMAGES) - 1:i64)) (BufferedGameCanvasPaintHelper__sget_MAX_IMAGES)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedGameCanvasPaintHelper__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedGameCanvasPaintHelper__init_1 i64 i64 -> i64
fn BufferedGameCanvasPaintHelper__init_1 (this p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameCanvas : i64 = p_gameCanvas
    (ProcessPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedGameCanvasPaintHelper__initFields this)
    (jthrow (Exception__new_1 (jr_str "No Longer Used")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedGameCanvasPaintHelper__new_1 i64 -> i64
fn BufferedGameCanvasPaintHelper__new_1 (p_gameCanvas)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    (BufferedGameCanvasPaintHelper__clinit)
    local this : i64 = (jnew (deref jcid_BufferedGameCanvasPaintHelper) (deref jsize_BufferedGameCanvasPaintHelper))
    (BufferedGameCanvasPaintHelper__init_1 (deref this) p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedGameCanvasPaintHelper__m_process_0 i64 -> i64
fn BufferedGameCanvasPaintHelper__m_process_0 (this)
    returning i64
    let this = (jI this)
    local l_myCanvas : i64 = (BufferedGameCanvasPaintHelper__uget_gameCanvas this)
    (jm_draw_1__hU (deref l_myCanvas) (jm_getGraphics_0 (jr_aget (BufferedGameCanvasPaintHelper__uget_offScreenImage this) (jm_getIndex_0 (BufferedGameCanvasPaintHelper__uget_circularIndexUtil this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (BufferedGameCanvasPaintHelper__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (BufferedGameCanvasPaintHelper__uget_drawCircularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedGameCanvasPaintHelper__m_paint_1__pO__xGraphics i64 i64 -> i64
fn BufferedGameCanvasPaintHelper__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BufferedGameCanvasPaintHelper__uset_previousImage this (jr_aget (BufferedGameCanvasPaintHelper__uget_offScreenImage this) (jm_getIndex_0 (BufferedGameCanvasPaintHelper__uget_drawCircularIndexUtil this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawImage_4__hOIII (deref l_graphics) (BufferedGameCanvasPaintHelper__uget_previousImage this) 0:i64 0:i64 (BufferedGameCanvasPaintHelper__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

