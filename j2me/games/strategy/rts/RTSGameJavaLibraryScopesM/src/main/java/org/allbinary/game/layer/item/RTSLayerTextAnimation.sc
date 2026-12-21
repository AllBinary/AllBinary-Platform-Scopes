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
# jpackage org.allbinary.game.layer.item
# jclass RTSLayerTextAnimation extends Animation implements UpdateMyFontInterface
# jfield RTSLayerTextAnimation image text myFontProcessor fontHeight
global RTSLayerTextAnimation__sinit = 0:i64
# jsig RTSLayerTextAnimation__clinit -> i64
fn RTSLayerTextAnimation__clinit ()
    returning i64
    if ((deref RTSLayerTextAnimation__sinit) != 0:i64)
        return 0:i64
    RTSLayerTextAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig RTSLayerTextAnimation__initFields i64 -> i64
fn RTSLayerTextAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (RTSLayerTextAnimation__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerTextAnimation__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerTextAnimation__init_2 i64 i64 i64 -> i64
fn RTSLayerTextAnimation__init_2 (this p_text p_image)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    let p_image = (jI p_image)
    local l_text : i64 = p_text
    local l_image : i64 = p_image
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerTextAnimation__initFields this)
    (RTSLayerTextAnimation__uset_text this (deref l_text))
    (RTSLayerTextAnimation__uset_image this (deref l_image))
    return 0:i64
# jsig RTSLayerTextAnimation__new_2 i64 i64 -> i64
fn RTSLayerTextAnimation__new_2 (p_text p_image)
    returning i64
    let p_text = (jI p_text)
    let p_image = (jI p_image)
    (RTSLayerTextAnimation__clinit)
    local this : i64 = (jnew (deref jcid_RTSLayerTextAnimation) (deref jsize_RTSLayerTextAnimation))
    (RTSLayerTextAnimation__init_2 (deref this) p_text p_image)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RTSLayerTextAnimation__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn RTSLayerTextAnimation__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerTextAnimation__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RTSLayerTextAnimation__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RTSLayerTextAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn RTSLayerTextAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (RTSLayerTextAnimation__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Animation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_adjustedCostY : i64 = (ji ((jm_getHeight_0 (RTSLayerTextAnimation__uget_image this)) - (RTSLayerTextAnimation__uget_fontHeight this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (RTSLayerTextAnimation__uget_text this) (deref l_x) (ji ((deref l_y) + (deref l_adjustedCostY))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

