#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jclass RTSLayerInfoPaintable extends InitUpdatePaintable
# jfield RTSLayerInfoPaintable initUpdatePaintable
global RTSLayerInfoPaintable__sinit = 0:i64
# jsig RTSLayerInfoPaintable__clinit -> i64
fn RTSLayerInfoPaintable__clinit ()
    returning i64
    if ((deref RTSLayerInfoPaintable__sinit) != 0:i64)
        return 0:i64
    RTSLayerInfoPaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig RTSLayerInfoPaintable__initFields i64 -> i64
fn RTSLayerInfoPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerInfoPaintable__uset_initUpdatePaintable this (NullInitUpdatePaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerInfoPaintable__init_0 i64 -> i64
fn RTSLayerInfoPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerInfoPaintable__initFields this)
    return 0:i64
# jsig RTSLayerInfoPaintable__new_0 -> i64
fn RTSLayerInfoPaintable__new_0 ()
    returning i64
    (RTSLayerInfoPaintable__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerInfoPaintable) (deref jsize_RTSLayerInfoPaintable))
    (RTSLayerInfoPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerInfoPaintable__m_update_0 i64 -> i64
fn RTSLayerInfoPaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_0 (RTSLayerInfoPaintable__uget_initUpdatePaintable this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerInfoPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RTSLayerInfoPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (RTSLayerInfoPaintable__uget_initUpdatePaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerInfoPaintable__m_updateRTSLayerInfoInit_1__pO__xInitUpdatePaintable i64 i64 -> i64
fn RTSLayerInfoPaintable__m_updateRTSLayerInfoInit_1__pO__xInitUpdatePaintable (this p_hudPaintable)
    returning i64
    let this = (jI this)
    let p_hudPaintable = (jI p_hudPaintable)
    local l_hudPaintable : i64 = p_hudPaintable
    (RTSLayerInfoPaintable__uset_initUpdatePaintable this (deref l_hudPaintable))
    return 0:i64
# jsig RTSLayerInfoPaintable__m_updateRTSLayerInfoSelection_1__pO__xSelectionHudPaintable i64 i64 -> i64
fn RTSLayerInfoPaintable__m_updateRTSLayerInfoSelection_1__pO__xSelectionHudPaintable (this p_hudPaintable)
    returning i64
    let this = (jI this)
    let p_hudPaintable = (jI p_hudPaintable)
    local l_hudPaintable : i64 = p_hudPaintable
    (jm_updateSelectionInfo_0 (deref l_hudPaintable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerInfoPaintable__uset_initUpdatePaintable this (deref l_hudPaintable))
    return 0:i64

