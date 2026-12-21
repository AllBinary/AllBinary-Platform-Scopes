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
# jpackage org.allbinary.game.part
# jclass CountedLayersHudPaintable extends Object implements PaintableInterface UpdateMyFontInterface
# jfield CountedLayersHudPaintable displayInfoSingleton partInterfaceArray countedTotalStringColor countedPartsBorder startIndex dropSize myFontProcessor height
global CountedLayersHudPaintable__sinit = 0:i64
global CountedLayersHudPaintable__sv_XXStringWidth = 0:i64
# jsig CountedLayersHudPaintable__sget_XXStringWidth -> i64
fn CountedLayersHudPaintable__sget_XXStringWidth ()
    returning i64
    (CountedLayersHudPaintable__clinit)
    return (deref CountedLayersHudPaintable__sv_XXStringWidth)
# jsig CountedLayersHudPaintable__sset_XXStringWidth i64 -> i64
fn CountedLayersHudPaintable__sset_XXStringWidth (v)
    returning i64
    let v = (jI v)
    (CountedLayersHudPaintable__clinit)
    CountedLayersHudPaintable__sv_XXStringWidth = v
    return v
# jsig CountedLayersHudPaintable__clinit -> i64
fn CountedLayersHudPaintable__clinit ()
    returning i64
    if ((deref CountedLayersHudPaintable__sinit) != 0:i64)
        return 0:i64
    CountedLayersHudPaintable__sinit = 1:i64
    (Object__clinit)
    CountedLayersHudPaintable__sv_XXStringWidth = 0:i64
    return 0:i64
# jsig CountedLayersHudPaintable__initFields i64 -> i64
fn CountedLayersHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (CountedLayersHudPaintable__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CountedLayersHudPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CountedLayersHudPaintable__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn CountedLayersHudPaintable__init_5 (this p_partInterfaceArray p_dropSize p_startIndex p_countedTotalStringColor p_countedPartsBorder)
    returning i64
    let this = (jI this)
    let p_partInterfaceArray = (jI p_partInterfaceArray)
    let p_dropSize = (jI p_dropSize)
    let p_startIndex = (jI p_startIndex)
    let p_countedTotalStringColor = (jI p_countedTotalStringColor)
    let p_countedPartsBorder = (jI p_countedPartsBorder)
    local l_partInterfaceArray : i64 = p_partInterfaceArray
    local l_dropSize : i64 = p_dropSize
    local l_startIndex : i64 = p_startIndex
    local l_countedTotalStringColor : i64 = p_countedTotalStringColor
    local l_countedPartsBorder : i64 = p_countedPartsBorder
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CountedLayersHudPaintable__initFields this)
    (CountedLayersHudPaintable__uset_partInterfaceArray this (deref l_partInterfaceArray))
    (CountedLayersHudPaintable__uset_startIndex this (deref l_startIndex))
    (CountedLayersHudPaintable__uset_countedTotalStringColor this (deref l_countedTotalStringColor))
    (CountedLayersHudPaintable__uset_countedPartsBorder this (deref l_countedPartsBorder))
    (CountedLayersHudPaintable__uset_dropSize this (deref l_dropSize))
    return 0:i64
# jsig CountedLayersHudPaintable__new_5 i64 i64 i64 i64 i64 -> i64
fn CountedLayersHudPaintable__new_5 (p_partInterfaceArray p_dropSize p_startIndex p_countedTotalStringColor p_countedPartsBorder)
    returning i64
    let p_partInterfaceArray = (jI p_partInterfaceArray)
    let p_dropSize = (jI p_dropSize)
    let p_startIndex = (jI p_startIndex)
    let p_countedTotalStringColor = (jI p_countedTotalStringColor)
    let p_countedPartsBorder = (jI p_countedPartsBorder)
    (CountedLayersHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_CountedLayersHudPaintable) (deref jsize_CountedLayersHudPaintable))
    (CountedLayersHudPaintable__init_5 (deref this) p_partInterfaceArray p_dropSize p_startIndex p_countedTotalStringColor p_countedPartsBorder)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CountedLayersHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn CountedLayersHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CountedLayersHudPaintable__uset_height this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((CountedLayersHudPaintable__uget_dropSize this) > (jm_getHeight_0 (deref l_font)))))
        (CountedLayersHudPaintable__uset_height this (CountedLayersHudPaintable__uget_dropSize this))
        _;
    if (jt (jb ((CountedLayersHudPaintable__sget_XXStringWidth) == 0:i64)))
        local l_XXString : i64 = (jr_str "XX")
        (CountedLayersHudPaintable__sset_XXStringWidth (jm_stringWidth_1__hS (deref l_font) (deref l_XXString)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (CountedLayersHudPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CountedLayersHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn CountedLayersHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (CountedLayersHudPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_lastWidth : i64 = (jm_getLastWidth_0 (CountedLayersHudPaintable__uget_displayInfoSingleton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_widthEdge : i64 = (ji ((deref l_lastWidth) - (CountedLayersHudPaintable__uget_dropSize this)))
    local l_size : i64 = (jr_alen (CountedLayersHudPaintable__uget_partInterfaceArray this))
    local l_count : i64 = 0:i64
    local l_y : i64 = 0:i64
    local l_countedLayerInterfaceFactory : i64 = 0:i64
    local l_pickedUpLayerInterfaceFactoryInterface : i64 = 0:i64
    local l_layerInterface : i64 = 0:i64
    local l_charArray : i64 = 0:i64
    local l_index : i64 = (CountedLayersHudPaintable__uget_startIndex this)
    local jfirst_N73091 : bool = true
    loop ()
        if (not (deref jfirst_N73091))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73091 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_countedLayerInterfaceFactory = (jr_aget (CountedLayersHudPaintable__uget_partInterfaceArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getTotal_0 (deref l_countedLayerInterfaceFactory)) > 0:i64)))
            l_pickedUpLayerInterfaceFactoryInterface = (jm_getCountedPickedUpLayerInterfaceFactory_0 (deref l_countedLayerInterfaceFactory))
            if ((deref jexc) != 0:i64)
                break;
            l_layerInterface = (jm_getIconLayer_0 (deref l_pickedUpLayerInterfaceFactoryInterface))
            if ((deref jexc) != 0:i64)
                break;
            l_y = (ji (40:i64 + (ji ((deref l_count) * (CountedLayersHudPaintable__uget_height this)))))
            (jm_setPosition_3__hIII (deref l_layerInterface) (deref l_widthEdge) (deref l_y) (jm_getZP_0 (deref l_layerInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_paint_1__hO__xGraphics (deref l_layerInterface) (deref l_graphics))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setColor_1__hI (deref l_graphics) (CountedLayersHudPaintable__uget_countedTotalStringColor this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_paint_1__hO__xGraphics (deref l_countedLayerInterfaceFactory) (deref l_graphics))
            if ((deref jexc) != 0:i64)
                break;
            l_charArray = (jm_getTotalString_0 (deref l_countedLayerInterfaceFactory))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray) 0:i64 (jr_alen (deref l_charArray)) (ji ((deref l_widthEdge) - (jm_getXOffset_0 (deref l_countedLayerInterfaceFactory)))) (deref l_y) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_count = (ji ((deref l_count) + 1:i64))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_count) > 0:i64)))
        (jm_setColor_1__hI (deref l_graphics) (CountedLayersHudPaintable__uget_countedPartsBorder this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drawRect_4__hIIII (deref l_graphics) (ji ((deref l_lastWidth) - (ji ((CountedLayersHudPaintable__sget_XXStringWidth) + (CountedLayersHudPaintable__uget_dropSize this))))) 40:i64 (ji ((CountedLayersHudPaintable__sget_XXStringWidth) + (CountedLayersHudPaintable__uget_dropSize this))) (ji ((ji ((deref l_count) * (CountedLayersHudPaintable__uget_height this))) + 3:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig CountedLayersHudPaintable__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn CountedLayersHudPaintable__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

