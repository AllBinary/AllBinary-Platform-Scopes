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
# jclass UpgradableRTSLayerHudPaintable extends SelectionHudPaintable
# jfield UpgradableRTSLayerHudPaintable PERCENT rtsLayer costY costY1 percentCompleteX2 rtsLayerCompositePaintableLateInit charHeight charWidth percentComplete percentCompleteX percentCompleteArray currentTotalDigits
global UpgradableRTSLayerHudPaintable__sinit = 0:i64
global UpgradableRTSLayerHudPaintable__sv_instance = 0:i64
# jsig UpgradableRTSLayerHudPaintable__sget_instance -> i64
fn UpgradableRTSLayerHudPaintable__sget_instance ()
    returning i64
    (UpgradableRTSLayerHudPaintable__clinit)
    return (deref UpgradableRTSLayerHudPaintable__sv_instance)
# jsig UpgradableRTSLayerHudPaintable__sset_instance i64 -> i64
fn UpgradableRTSLayerHudPaintable__sset_instance (v)
    returning i64
    let v = (jI v)
    (UpgradableRTSLayerHudPaintable__clinit)
    UpgradableRTSLayerHudPaintable__sv_instance = v
    return v
# jsig UpgradableRTSLayerHudPaintable__clinit -> i64
fn UpgradableRTSLayerHudPaintable__clinit ()
    returning i64
    if ((deref UpgradableRTSLayerHudPaintable__sinit) != 0:i64)
        return 0:i64
    UpgradableRTSLayerHudPaintable__sinit = 1:i64
    (SelectionHudPaintable__clinit)
    UpgradableRTSLayerHudPaintable__sv_instance = (UpgradableRTSLayerHudPaintable__new_0)
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__initFields i64 -> i64
fn UpgradableRTSLayerHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (UpgradableRTSLayerHudPaintable__uset_PERCENT this (jr_str "%"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__uset_rtsLayer this (CollidableDestroyableDamageableLayer__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__uset_percentCompleteArray this (jm_getZeroCharArray_0 (CharArrayFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__s_getInstance_0 -> i64
fn UpgradableRTSLayerHudPaintable__s_getInstance_0 ()
    returning i64
    (UpgradableRTSLayerHudPaintable__clinit)
    return (UpgradableRTSLayerHudPaintable__sget_instance)
# jsig UpgradableRTSLayerHudPaintable__init_0 i64 -> i64
fn UpgradableRTSLayerHudPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__initFields this)
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__new_0 -> i64
fn UpgradableRTSLayerHudPaintable__new_0 ()
    returning i64
    (UpgradableRTSLayerHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_UpgradableRTSLayerHudPaintable) (deref jsize_UpgradableRTSLayerHudPaintable))
    (UpgradableRTSLayerHudPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpgradableRTSLayerHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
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
    (UpgradableRTSLayerHudPaintable__uset_charHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__uset_charWidth this (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__m_update_0 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__m_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonButtons : i64 = (CommonButtons__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__uset_costY this (ji ((UpgradableRTSLayerHudPaintable__uget_y this) + (jgetf_STANDARD_BUTTON_SIZE (deref l_commonButtons)))))
    (UpgradableRTSLayerHudPaintable__uset_costY1 this (ji ((ji ((UpgradableRTSLayerHudPaintable__uget_y this) + (jgetf_STANDARD_BUTTON_SIZE (deref l_commonButtons)))) - (UpgradableRTSLayerHudPaintable__uget_charHeight this))))
    (UpgradableRTSLayerHudPaintable__uset_percentCompleteX2 this (ji ((ji ((UpgradableRTSLayerHudPaintable__uget_imageX this) + (jgetf_STANDARD_BUTTON_SIZE (deref l_commonButtons)))) - (UpgradableRTSLayerHudPaintable__uget_charWidth this))))
    local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getLastWidth_0 (deref l_displayInfoSingleton)) > 320:i64)))
        (UpgradableRTSLayerHudPaintable__uset_rtsLayerCompositePaintableLateInit this (UpgradableWideRTSLayerPaintable__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (UpgradableRTSLayerHudPaintable__uset_rtsLayerCompositePaintableLateInit this (RTSLayerCompositePaintable__new_1 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__m_updateSelectionInfo_0 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_updateSelectionInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayer : i64 = (jm_getRtsLayer_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hO__xRTSLayer (UpgradableRTSLayerHudPaintable__uget_rtsLayerCompositePaintableLateInit this) (deref l_rtsLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAnimationInterface_1__hU this (jm_getVerticleBuildAnimationInterface_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS this (jm_getName_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__m_updateInfo_0 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_updateInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_rtsLayer : i64 = (jm_getRtsLayer_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__uset_percentComplete this (jm_getPercentComplete_0 (deref l_rtsLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((UpgradableRTSLayerHudPaintable__uget_percentComplete this) < 10:i64)))
        (UpgradableRTSLayerHudPaintable__uset_percentCompleteX this 32:i64)
        _;
    else
        if (jt (jb ((UpgradableRTSLayerHudPaintable__uget_percentComplete this) < 100:i64)))
            (UpgradableRTSLayerHudPaintable__uset_percentCompleteX this 24:i64)
            _;
        else
            (UpgradableRTSLayerHudPaintable__uset_percentCompleteX this 16:i64)
            _;
        _;
    (UpgradableRTSLayerHudPaintable__uset_percentCompleteArray this (jm_getCharArray_1__hI (jm_getPrimitiveLongUtil_0 this) (UpgradableRTSLayerHudPaintable__uget_percentComplete this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpgradableRTSLayerHudPaintable__uset_currentTotalDigits this (jm_getCurrentTotalDigits_0 (jm_getPrimitiveLongUtil_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (UpgradableRTSLayerHudPaintable__uget_rtsLayerCompositePaintableLateInit this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIUII (deref l_graphics) (UpgradableRTSLayerHudPaintable__uget_percentCompleteArray this) 0:i64 (UpgradableRTSLayerHudPaintable__uget_currentTotalDigits this) (ji ((UpgradableRTSLayerHudPaintable__uget_imageX this) + (UpgradableRTSLayerHudPaintable__uget_percentCompleteX this))) (UpgradableRTSLayerHudPaintable__uget_costY this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (UpgradableRTSLayerHudPaintable__uget_PERCENT this) (UpgradableRTSLayerHudPaintable__uget_percentCompleteX2 this) (UpgradableRTSLayerHudPaintable__uget_costY this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOUU (jm_getAnimationInterface_0 this) (deref l_graphics) (UpgradableRTSLayerHudPaintable__uget_imageX this) (UpgradableRTSLayerHudPaintable__uget_y this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__m_setRtsLayer_1__pO__xRTSLayer i64 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_setRtsLayer_1__pO__xRTSLayer (this p_rtsLayer)
    returning i64
    let this = (jI this)
    let p_rtsLayer = (jI p_rtsLayer)
    local l_rtsLayer : i64 = p_rtsLayer
    (UpgradableRTSLayerHudPaintable__uset_rtsLayer this (deref l_rtsLayer))
    return 0:i64
# jsig UpgradableRTSLayerHudPaintable__m_getRtsLayer_0 i64 -> i64
fn UpgradableRTSLayerHudPaintable__m_getRtsLayer_0 (this)
    returning i64
    let this = (jI this)
    return (UpgradableRTSLayerHudPaintable__uget_rtsLayer this)

