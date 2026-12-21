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
# jclass RTSLayerCompositePaintable extends Paintable
# jfield RTSLayerCompositePaintable upgradeCost downGradeCost UPGRADE DOWNGRADE upgradableRTSLayerHudPaintable
global RTSLayerCompositePaintable__sinit = 0:i64
# jsig RTSLayerCompositePaintable__clinit -> i64
fn RTSLayerCompositePaintable__clinit ()
    returning i64
    if ((deref RTSLayerCompositePaintable__sinit) != 0:i64)
        return 0:i64
    RTSLayerCompositePaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig RTSLayerCompositePaintable__initFields i64 -> i64
fn RTSLayerCompositePaintable__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerCompositePaintable__uset_upgradeCost this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCompositePaintable__uset_downGradeCost this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCompositePaintable__uset_UPGRADE this (jr_str "Up: $"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCompositePaintable__uset_DOWNGRADE this (jr_str "Down: $-"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCompositePaintable__init_1 i64 i64 -> i64
fn RTSLayerCompositePaintable__init_1 (this p_upgradableRTSLayerHudPaintable)
    returning i64
    let this = (jI this)
    let p_upgradableRTSLayerHudPaintable = (jI p_upgradableRTSLayerHudPaintable)
    local l_upgradableRTSLayerHudPaintable : i64 = p_upgradableRTSLayerHudPaintable
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerCompositePaintable__initFields this)
    (RTSLayerCompositePaintable__uset_upgradableRTSLayerHudPaintable this (deref l_upgradableRTSLayerHudPaintable))
    return 0:i64
# jsig RTSLayerCompositePaintable__new_1 i64 -> i64
fn RTSLayerCompositePaintable__new_1 (p_upgradableRTSLayerHudPaintable)
    returning i64
    let p_upgradableRTSLayerHudPaintable = (jI p_upgradableRTSLayerHudPaintable)
    (RTSLayerCompositePaintable__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerCompositePaintable) (deref jsize_RTSLayerCompositePaintable))
    (RTSLayerCompositePaintable__init_1 (deref this) p_upgradableRTSLayerHudPaintable)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerCompositePaintable__m_update_1__pO__xRTSLayer i64 i64 -> i64
fn RTSLayerCompositePaintable__m_update_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    if (jt (jm_isUpgradeable_0 (deref l_rtsLayer)))
        (jm_setUpgradeCost_1__hS this (jm_toString_0 (jm_appendint_1__hU (jm_append_1__hS (StringMaker__new_0) (RTSLayerCompositePaintable__uget_UPGRADE this)) (ji (jm_getUpgradeCost_0 (deref l_rtsLayer))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setUpgradeCost_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isDowngradeable_0 (deref l_rtsLayer)))
        (jm_setDownGradeCost_1__hS this (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (RTSLayerCompositePaintable__uget_DOWNGRADE this)) (jm_getDowngradeCost_0 (deref l_rtsLayer)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setDownGradeCost_1__hS this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig RTSLayerCompositePaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn RTSLayerCompositePaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_drawString_4__hOIII (deref l_graphics) (jm_getDownGradeCost_0 this) (jgetf_textX (RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable this)) (jgetf_costY1 (RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable this)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hOIII (deref l_graphics) (jm_getUpgradeCost_0 this) (jgetf_textX (RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable this)) (jgetf_costY (RTSLayerCompositePaintable__uget_upgradableRTSLayerHudPaintable this)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerCompositePaintable__m_setUpgradeCost_1__pS i64 i64 -> i64
fn RTSLayerCompositePaintable__m_setUpgradeCost_1__pS (this p_upgradeCost)
    returning i64
    let this = (jI this)
    let p_upgradeCost = (jI p_upgradeCost)
    local l_upgradeCost : i64 = p_upgradeCost
    (RTSLayerCompositePaintable__uset_upgradeCost this (deref l_upgradeCost))
    return 0:i64
# jsig RTSLayerCompositePaintable__m_getUpgradeCost_0 i64 -> i64
fn RTSLayerCompositePaintable__m_getUpgradeCost_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayerCompositePaintable__uget_upgradeCost this)
# jsig RTSLayerCompositePaintable__m_setDownGradeCost_1__pS i64 i64 -> i64
fn RTSLayerCompositePaintable__m_setDownGradeCost_1__pS (this p_downGradeCost)
    returning i64
    let this = (jI this)
    let p_downGradeCost = (jI p_downGradeCost)
    local l_downGradeCost : i64 = p_downGradeCost
    (RTSLayerCompositePaintable__uset_downGradeCost this (deref l_downGradeCost))
    return 0:i64
# jsig RTSLayerCompositePaintable__m_getDownGradeCost_0 i64 -> i64
fn RTSLayerCompositePaintable__m_getDownGradeCost_0 (this)
    returning i64
    let this = (jI this)
    return (RTSLayerCompositePaintable__uget_downGradeCost this)

