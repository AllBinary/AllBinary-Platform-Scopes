#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.waypoint
# jclass WaypointInfoHudPaintable extends SelectionHudPaintable
# jfield WaypointInfoHudPaintable keyvalueDrawString rtsLayerP textLine2Y
global WaypointInfoHudPaintable__sinit = 0:i64
# jsig WaypointInfoHudPaintable__clinit -> i64
fn WaypointInfoHudPaintable__clinit ()
    returning i64
    if ((deref WaypointInfoHudPaintable__sinit) != 0:i64)
        return 0:i64
    WaypointInfoHudPaintable__sinit = 1:i64
    (SelectionHudPaintable__clinit)
    return 0:i64
# jsig WaypointInfoHudPaintable__initFields i64 -> i64
fn WaypointInfoHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (WaypointInfoHudPaintable__uset_rtsLayerP this (NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointInfoHudPaintable__init_0 i64 -> i64
fn WaypointInfoHudPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointInfoHudPaintable__initFields this)
    (WaypointInfoHudPaintable__uset_keyvalueDrawString this (KeyValueDrawString__new_2 (jr_str "Owner: ") (WaypointInfoHudPaintable__uget_textX this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointInfoHudPaintable__new_0 -> i64
fn WaypointInfoHudPaintable__new_0 ()
    returning i64
    (WaypointInfoHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_WaypointInfoHudPaintable) (deref jsize_WaypointInfoHudPaintable))
    (WaypointInfoHudPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WaypointInfoHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn WaypointInfoHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WaypointInfoHudPaintable__uset_textLine2Y this (ji ((WaypointInfoHudPaintable__uget_y this) + (jm_getHeight_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointInfoHudPaintable__m_updateSelectionInfo_0 i64 -> i64
fn WaypointInfoHudPaintable__m_updateSelectionInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayer : i64 = (WaypointInfoHudPaintable__uget_rtsLayerP this)
    (jm_setName_1__hS this (jm_getName_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAnimationInterface_1__hU this (jm_getVerticleBuildAnimationInterface_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hS (WaypointInfoHudPaintable__uget_keyvalueDrawString this) (jm_getName_0 (jm_getParentLayer_0 (deref l_rtsLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig WaypointInfoHudPaintable__m_setRtsLayer_1__pO__xRTSLayer i64 i64 -> i64
fn WaypointInfoHudPaintable__m_setRtsLayer_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (WaypointInfoHudPaintable__uset_rtsLayerP this (deref l_rtsLayer))
    return 0:i64
# jsig WaypointInfoHudPaintable__m_getRtsLayer_0 i64 -> i64
fn WaypointInfoHudPaintable__m_getRtsLayer_0 (this)
    returning i64
    let this = (jI this)
    return (WaypointInfoHudPaintable__uget_rtsLayerP this)
# jsig WaypointInfoHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn WaypointInfoHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_2__hOI__xGraphics_int (WaypointInfoHudPaintable__uget_keyvalueDrawString this) (deref l_graphics) (WaypointInfoHudPaintable__uget_textLine2Y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOUU (jm_getAnimationInterface_0 this) (deref l_graphics) (WaypointInfoHudPaintable__uget_imageX this) (WaypointInfoHudPaintable__uget_y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

