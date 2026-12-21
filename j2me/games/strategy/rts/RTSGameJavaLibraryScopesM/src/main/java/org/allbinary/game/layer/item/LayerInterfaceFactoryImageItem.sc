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
# jclass LayerInterfaceFactoryImageItem extends ABCustomImageItem
# jfield LayerInterfaceFactoryImageItem animationArray layerInterfaceFactoryInterface
global LayerInterfaceFactoryImageItem__sinit = 0:i64
# jsig LayerInterfaceFactoryImageItem__clinit -> i64
fn LayerInterfaceFactoryImageItem__clinit ()
    returning i64
    if ((deref LayerInterfaceFactoryImageItem__sinit) != 0:i64)
        return 0:i64
    LayerInterfaceFactoryImageItem__sinit = 1:i64
    (ABCustomImageItem__clinit)
    return 0:i64
# jsig LayerInterfaceFactoryImageItem__initFields i64 -> i64
fn LayerInterfaceFactoryImageItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerInterfaceFactoryImageItem__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn LayerInterfaceFactoryImageItem__init_7 (this p_label p_img p_layout p_altText p_basicColor p_animationArray p_layerInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_img = (jI p_img)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_basicColor = (jI p_basicColor)
    let p_animationArray = (jI p_animationArray)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    local l_label : i64 = p_label
    local l_img : i64 = p_img
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_basicColor : i64 = p_basicColor
    local l_animationArray : i64 = p_animationArray
    local l_layerInterfaceFactoryInterface : i64 = p_layerInterfaceFactoryInterface
    (ABCustomImageItem__init_6 this (deref l_label) (deref l_img) (deref l_layout) (deref l_altText) (deref l_basicColor) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerInterfaceFactoryImageItem__initFields this)
    (LayerInterfaceFactoryImageItem__uset_animationArray this (deref l_animationArray))
    (LayerInterfaceFactoryImageItem__uset_layerInterfaceFactoryInterface this (deref l_layerInterfaceFactoryInterface))
    return 0:i64
# jsig LayerInterfaceFactoryImageItem__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn LayerInterfaceFactoryImageItem__new_7 (p_label p_img p_layout p_altText p_basicColor p_animationArray p_layerInterfaceFactoryInterface)
    returning i64
    let p_label = (jI p_label)
    let p_img = (jI p_img)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_basicColor = (jI p_basicColor)
    let p_animationArray = (jI p_animationArray)
    let p_layerInterfaceFactoryInterface = (jI p_layerInterfaceFactoryInterface)
    (LayerInterfaceFactoryImageItem__clinit)
    local this : i64 = (jnew (deref jcid_LayerInterfaceFactoryImageItem) (deref jsize_LayerInterfaceFactoryImageItem))
    (LayerInterfaceFactoryImageItem__init_7 (deref this) p_label p_img p_layout p_altText p_basicColor p_animationArray p_layerInterfaceFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerInterfaceFactoryImageItem__m_getLayerInterfaceFactoryInterface_0 i64 -> i64
fn LayerInterfaceFactoryImageItem__m_getLayerInterfaceFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (LayerInterfaceFactoryImageItem__uget_layerInterfaceFactoryInterface this)
# jsig LayerInterfaceFactoryImageItem__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn LayerInterfaceFactoryImageItem__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (ABCustomImageItem__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (LayerInterfaceFactoryImageItem__uget_animationArray this))
    local jfirst_N76032 : bool = true
    loop ()
        jfirst_N76032 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (LayerInterfaceFactoryImageItem__uget_animationArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

