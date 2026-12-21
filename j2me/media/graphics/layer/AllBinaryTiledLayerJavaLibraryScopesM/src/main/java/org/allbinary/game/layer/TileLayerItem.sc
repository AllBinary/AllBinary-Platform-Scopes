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
# jpackage org.allbinary.game.layer
# jclass TileLayerItem extends ABCustomItem implements ABCustomItemInterface
# jfield TileLayerItem tiledLayer
global TileLayerItem__sinit = 0:i64
# jsig TileLayerItem__clinit -> i64
fn TileLayerItem__clinit ()
    returning i64
    if ((deref TileLayerItem__sinit) != 0:i64)
        return 0:i64
    TileLayerItem__sinit = 1:i64
    (ABCustomItem__clinit)
    return 0:i64
# jsig TileLayerItem__initFields i64 -> i64
fn TileLayerItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TileLayerItem__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TileLayerItem__init_6 (this p_label p_tiledLayer p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_label : i64 = p_label
    local l_tiledLayer : i64 = p_tiledLayer
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ABCustomItem__init_3 this (deref l_label) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TileLayerItem__initFields this)
    (TileLayerItem__uset_tiledLayer this (deref l_tiledLayer))
    return 0:i64
# jsig TileLayerItem__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn TileLayerItem__new_6 (p_label p_tiledLayer p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_label = (jI p_label)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (TileLayerItem__clinit)
    local this : i64 = (jnew (deref jcid_TileLayerItem) (deref jsize_TileLayerItem))
    (TileLayerItem__init_6 (deref this) p_label p_tiledLayer p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TileLayerItem__m_setOwner_1__pO__xScreen i64 i64 -> i64
fn TileLayerItem__m_setOwner_1__pO__xScreen (this p_owner)
    returning i64
    let this = (jI this)
    let p_owner = (jI p_owner)
    local l_owner : i64 = p_owner
    return 0:i64
# jsig TileLayerItem__m_getMinimumWidth_0 i64 -> i64
fn TileLayerItem__m_getMinimumWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWidth_0 (TileLayerItem__uget_tiledLayer this))
# jsig TileLayerItem__m_getMinimumHeight_0 i64 -> i64
fn TileLayerItem__m_getMinimumHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (TileLayerItem__uget_tiledLayer this))
# jsig TileLayerItem__m_getMinContentHeight_0 i64 -> i64
fn TileLayerItem__m_getMinContentHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getHeight_0 (TileLayerItem__uget_tiledLayer this))
# jsig TileLayerItem__m_getMinContentWidth_0 i64 -> i64
fn TileLayerItem__m_getMinContentWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getWidth_0 (TileLayerItem__uget_tiledLayer this))
# jsig TileLayerItem__m_getPrefContentHeight_1__pI i64 i64 -> i64
fn TileLayerItem__m_getPrefContentHeight_1__pI (this p_width)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    local l_width : i64 = p_width
    return (jm_getHeight_0 (TileLayerItem__uget_tiledLayer this))
# jsig TileLayerItem__m_getPrefContentWidth_1__pI i64 i64 -> i64
fn TileLayerItem__m_getPrefContentWidth_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    return (jm_getWidth_0 (TileLayerItem__uget_tiledLayer this))
# jsig TileLayerItem__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TileLayerItem__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setPosition_3__hIII (TileLayerItem__uget_tiledLayer this) (deref l_x) (deref l_y) (jm_getZP_0 (TileLayerItem__uget_tiledLayer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (TileLayerItem__uget_tiledLayer this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TileLayerItem__m_paintUnselected_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TileLayerItem__m_paintUnselected_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig TileLayerItem__m_getLabel_0 i64 -> i64
fn TileLayerItem__m_getLabel_0 (this)
    returning i64
    let this = (jI this)
    return (ABCustomItem__m_getLabel_0 this)

