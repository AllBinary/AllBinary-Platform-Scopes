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
# jclass TechnologyRTSInterfaceImageItem extends ABCustomImageItem implements UpdateMyFontInterface
# jfield TechnologyRTSInterfaceImageItem rtsInterface primitiveLongUtil LEVEL COST DOLLAR myFontProcessor costString costLength levelString levelLength adjustedCostLabelY adjustedCostX adjustedCostY adjustedLevelX adjustedLevelY
global TechnologyRTSInterfaceImageItem__sinit = 0:i64
# jsig TechnologyRTSInterfaceImageItem__clinit -> i64
fn TechnologyRTSInterfaceImageItem__clinit ()
    returning i64
    if ((deref TechnologyRTSInterfaceImageItem__sinit) != 0:i64)
        return 0:i64
    TechnologyRTSInterfaceImageItem__sinit = 1:i64
    (ABCustomImageItem__clinit)
    return 0:i64
# jsig TechnologyRTSInterfaceImageItem__initFields i64 -> i64
fn TechnologyRTSInterfaceImageItem__initFields (this)
    returning i64
    let this = (jI this)
    (TechnologyRTSInterfaceImageItem__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_LEVEL this (jr_str "Level"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_COST this (jr_str "Cost"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_DOLLAR this (jr_str "$"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_costString this (jm_getZeroCharArray_0 (CharArrayFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_levelString this (jm_getZeroCharArray_0 (CharArrayFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechnologyRTSInterfaceImageItem__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn TechnologyRTSInterfaceImageItem__init_6 (this p_label p_img p_layout p_altText p_basicColor p_rtsInterface)
    returning i64
    let this = (jI this)
    let p_label = (jI p_label)
    let p_img = (jI p_img)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_basicColor = (jI p_basicColor)
    let p_rtsInterface = (jI p_rtsInterface)
    local l_label : i64 = p_label
    local l_img : i64 = p_img
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_basicColor : i64 = p_basicColor
    local l_rtsInterface : i64 = p_rtsInterface
    (ABCustomImageItem__init_6 this (deref l_label) (deref l_img) (deref l_layout) (deref l_altText) (deref l_basicColor) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__initFields this)
    (TechnologyRTSInterfaceImageItem__uset_rtsInterface this (deref l_rtsInterface))
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechnologyRTSInterfaceImageItem__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn TechnologyRTSInterfaceImageItem__new_6 (p_label p_img p_layout p_altText p_basicColor p_rtsInterface)
    returning i64
    let p_label = (jI p_label)
    let p_img = (jI p_img)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_basicColor = (jI p_basicColor)
    let p_rtsInterface = (jI p_rtsInterface)
    (TechnologyRTSInterfaceImageItem__clinit)
    local this : i64 = (jnew (deref jcid_TechnologyRTSInterfaceImageItem) (deref jsize_TechnologyRTSInterfaceImageItem))
    (TechnologyRTSInterfaceImageItem__init_6 (deref this) p_label p_img p_layout p_altText p_basicColor p_rtsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TechnologyRTSInterfaceImageItem__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn TechnologyRTSInterfaceImageItem__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fontHeight : i64 = (jm_getHeight_0 (deref l_font))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageHeight : i64 = 0:i64
    local l_image : i64 = (jm_getImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image) != (NullImage__sget_NULL_IMAGE))))
        l_imageHeight = (jm_getHeight_0 (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (TechnologyRTSInterfaceImageItem__uset_adjustedCostLabelY this (ji ((ji ((ji (0:i64 - (TechnologyRTSInterfaceImageItem__uget_yOffset this))) + (deref l_imageHeight))) - (ji (3:i64 * (deref l_fontHeight))))))
    (TechnologyRTSInterfaceImageItem__uset_adjustedCostY this (ji ((ji ((ji (0:i64 - (TechnologyRTSInterfaceImageItem__uget_yOffset this))) + (deref l_imageHeight))) - (ji (2:i64 * (deref l_fontHeight))))))
    (TechnologyRTSInterfaceImageItem__uset_adjustedCostX this (ji (2:i64 + (ji ((jm_length_0 (TechnologyRTSInterfaceImageItem__uget_DOLLAR this)) * (ji ((deref l_fontHeight) - 1:i64)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_adjustedLevelY this (ji ((ji ((ji (0:i64 - (TechnologyRTSInterfaceImageItem__uget_yOffset this))) + (deref l_imageHeight))) - (deref l_fontHeight))))
    (TechnologyRTSInterfaceImageItem__uset_adjustedLevelX this (ji (2:i64 + (ji ((jm_length_0 (TechnologyRTSInterfaceImageItem__uget_LEVEL this)) * (ji ((deref l_fontHeight) - 1:i64)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechnologyRTSInterfaceImageItem__m_getRtsInterface_0 i64 -> i64
fn TechnologyRTSInterfaceImageItem__m_getRtsInterface_0 (this)
    returning i64
    let this = (jI this)
    return (TechnologyRTSInterfaceImageItem__uget_rtsInterface this)
# jsig TechnologyRTSInterfaceImageItem__m_update_0 i64 -> i64
fn TechnologyRTSInterfaceImageItem__m_update_0 (this)
    returning i64
    let this = (jI this)
    (TechnologyRTSInterfaceImageItem__uset_costString this (jm_getCharArray_1__hI (TechnologyRTSInterfaceImageItem__uget_primitiveLongUtil this) (jm_getUpgradeCost_0 (jm_getRtsInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TechnologyRTSInterfaceImageItem__uset_levelString this (jm_getCharArray_1__hI (TechnologyRTSInterfaceImageItem__uget_primitiveLongUtil this) (jm_getLevel_0 (jm_getRtsInterface_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TechnologyRTSInterfaceImageItem__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn TechnologyRTSInterfaceImageItem__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (TechnologyRTSInterfaceImageItem__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABCustomImageItem__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xa : i64 = (ji ((deref l_x) + 2:i64))
    (jm_drawString_4__hSIII (deref l_graphics) (TechnologyRTSInterfaceImageItem__uget_COST this) (deref l_xa) (ji ((deref l_y) + (TechnologyRTSInterfaceImageItem__uget_adjustedCostLabelY this))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (TechnologyRTSInterfaceImageItem__uget_DOLLAR this) (deref l_xa) (ji ((deref l_y) + (TechnologyRTSInterfaceImageItem__uget_adjustedCostY this))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII (deref l_graphics) (TechnologyRTSInterfaceImageItem__uget_costString this) 0:i64 (TechnologyRTSInterfaceImageItem__uget_costLength this) (ji ((deref l_x) + (TechnologyRTSInterfaceImageItem__uget_adjustedCostX this))) (ji ((deref l_y) + (TechnologyRTSInterfaceImageItem__uget_adjustedCostY this))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (TechnologyRTSInterfaceImageItem__uget_LEVEL this) (deref l_xa) (ji ((deref l_y) + (TechnologyRTSInterfaceImageItem__uget_adjustedLevelY this))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII (deref l_graphics) (TechnologyRTSInterfaceImageItem__uget_levelString this) 0:i64 (TechnologyRTSInterfaceImageItem__uget_levelLength this) (ji ((deref l_x) + (TechnologyRTSInterfaceImageItem__uget_adjustedLevelX this))) (ji ((deref l_y) + (TechnologyRTSInterfaceImageItem__uget_adjustedLevelY this))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

