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
# jclass UpgradableWideRTSLayerPaintable extends RTSLayerCompositePaintable
# jfield UpgradableWideRTSLayerPaintable cost
global UpgradableWideRTSLayerPaintable__sinit = 0:i64
# jsig UpgradableWideRTSLayerPaintable__clinit -> i64
fn UpgradableWideRTSLayerPaintable__clinit ()
    returning i64
    if ((deref UpgradableWideRTSLayerPaintable__sinit) != 0:i64)
        return 0:i64
    UpgradableWideRTSLayerPaintable__sinit = 1:i64
    (RTSLayerCompositePaintable__clinit)
    return 0:i64
# jsig UpgradableWideRTSLayerPaintable__initFields i64 -> i64
fn UpgradableWideRTSLayerPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (UpgradableWideRTSLayerPaintable__uset_cost this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableWideRTSLayerPaintable__init_1 i64 i64 -> i64
fn UpgradableWideRTSLayerPaintable__init_1 (this p_upgradableRTSLayerHudPaintable)
    returning i64
    let this = (jI this)
    let p_upgradableRTSLayerHudPaintable = (jI p_upgradableRTSLayerHudPaintable)
    local l_upgradableRTSLayerHudPaintable : i64 = p_upgradableRTSLayerHudPaintable
    (RTSLayerCompositePaintable__init_1 this (deref l_upgradableRTSLayerHudPaintable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableWideRTSLayerPaintable__initFields this)
    return 0:i64
# jsig UpgradableWideRTSLayerPaintable__new_1 i64 -> i64
fn UpgradableWideRTSLayerPaintable__new_1 (p_upgradableRTSLayerHudPaintable)
    returning i64
    let p_upgradableRTSLayerHudPaintable = (jI p_upgradableRTSLayerHudPaintable)
    (UpgradableWideRTSLayerPaintable__clinit)
    local this : i64 = (jnew (deref jcid_UpgradableWideRTSLayerPaintable) (deref jsize_UpgradableWideRTSLayerPaintable))
    (UpgradableWideRTSLayerPaintable__init_1 (deref this) p_upgradableRTSLayerHudPaintable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpgradableWideRTSLayerPaintable__m_update_1__pO__xRTSLayer i64 i64 -> i64
fn UpgradableWideRTSLayerPaintable__m_update_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (RTSLayerCompositePaintable__m_update_1__hO__xRTSLayer this (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCost_1__hS this (jm_toString_0 (jm_append_1__hU (jm_append_1__hS (jm_append_1__hU (StringMaker__new_0) (jm_getUpgradeCost_0 this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (jm_getDownGradeCost_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableWideRTSLayerPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn UpgradableWideRTSLayerPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_drawString_4__hOIII (deref l_graphics) (jm_getCost_0 this) (jgetf_textX (UpgradableWideRTSLayerPaintable__uget_upgradableRTSLayerHudPaintable this)) (jgetf_costY (UpgradableWideRTSLayerPaintable__uget_upgradableRTSLayerHudPaintable this)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableWideRTSLayerPaintable__m_setCost_1__pS i64 i64 -> i64
fn UpgradableWideRTSLayerPaintable__m_setCost_1__pS (this p_cost)
    returning i64
    let this = (jI this)
    let p_cost = (jI p_cost)
    local l_cost : i64 = p_cost
    (UpgradableWideRTSLayerPaintable__uset_cost this (deref l_cost))
    return 0:i64
# jsig UpgradableWideRTSLayerPaintable__m_getCost_0 i64 -> i64
fn UpgradableWideRTSLayerPaintable__m_getCost_0 (this)
    returning i64
    let this = (jI this)
    return (UpgradableWideRTSLayerPaintable__uget_cost this)

