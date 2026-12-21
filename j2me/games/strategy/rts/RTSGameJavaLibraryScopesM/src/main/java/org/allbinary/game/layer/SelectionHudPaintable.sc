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
# jclass SelectionHudPaintable extends InitUpdatePaintable implements UpdateMyFontInterface
# jfield SelectionHudPaintable y primitiveLongUtil updateMyFontProcessor myFontProcessor x textX imageX basicColor color width height name animationInterface backgroundColor
global SelectionHudPaintable__sinit = 0:i64
# jsig SelectionHudPaintable__clinit -> i64
fn SelectionHudPaintable__clinit ()
    returning i64
    if ((deref SelectionHudPaintable__sinit) != 0:i64)
        return 0:i64
    SelectionHudPaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig SelectionHudPaintable__initFields i64 -> i64
fn SelectionHudPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__uset_y this (ji ((jgetf_STANDARD_BUTTON_SIZE (CommonButtons__s_getInstance_0)) + 17:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_myFontProcessor this (SelectionHudPaintable__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_basicColor this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_animationInterface this (jm_getInstance_1__hI (NullAnimationFactory__s_getFactoryInstance_0) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_backgroundColor this (jm_intValue_0 (jgetf_GREY (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionHudPaintable__init_0 i64 -> i64
fn SelectionHudPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__initFields this)
    (jm_update_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI 10000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionHudPaintable__new_0 -> i64
fn SelectionHudPaintable__new_0 ()
    returning i64
    (SelectionHudPaintable__clinit)
    local this : i64 = (jnew (deref jcid_SelectionHudPaintable) (deref jsize_SelectionHudPaintable))
    (SelectionHudPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SelectionHudPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn SelectionHudPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_commonButtons : i64 = (CommonButtons__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHeight_1__hU this (ji ((jgetf_STANDARD_BUTTON_SIZE (deref l_commonButtons)) + (jm_getHeight_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionHudPaintable__m_update_0 i64 -> i64
fn SelectionHudPaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_commonButtons : i64 = (CommonButtons__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchButtonLocationHelper : i64 = (TouchButtonLocationHelper__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_x this (ji ((jgetf_STANDARD_BUTTON_SIZE (deref l_commonButtons)) + (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_textX this (ji ((jm_getX_0 this) + 4:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_width this (ji ((jm_getLastWidth_0 (deref l_displayInfoSingleton)) - (ji ((jm_getX_0 this) * 2:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_imageX this (ji ((ji ((jm_getWidth_0 this) + (jm_getColumnsRemainderHalf_0 (deref l_touchButtonLocationHelper)))) - 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SelectionHudPaintable__uset_myFontProcessor this (SelectionHudPaintable__uget_updateMyFontProcessor this))
    return 0:i64
# jsig SelectionHudPaintable__m_updateSelectionInfo_0 i64 -> i64
fn SelectionHudPaintable__m_updateSelectionInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionHudPaintable__m_updateInfo_0 i64 -> i64
fn SelectionHudPaintable__m_updateInfo_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SelectionHudPaintable__m_getPrimitiveLongUtil_0 i64 -> i64
fn SelectionHudPaintable__m_getPrimitiveLongUtil_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_primitiveLongUtil this)
# jsig SelectionHudPaintable__m_setAnimationInterface_1__pO__xAnimation i64 i64 -> i64
fn SelectionHudPaintable__m_setAnimationInterface_1__pO__xAnimation (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (SelectionHudPaintable__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig SelectionHudPaintable__m_getAnimationInterface_0 i64 -> i64
fn SelectionHudPaintable__m_getAnimationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_animationInterface this)
# jsig SelectionHudPaintable__m_setName_1__pS i64 i64 -> i64
fn SelectionHudPaintable__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (SelectionHudPaintable__uset_name this (deref l_name))
    return 0:i64
# jsig SelectionHudPaintable__m_getName_0 i64 -> i64
fn SelectionHudPaintable__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_name this)
# jsig SelectionHudPaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn SelectionHudPaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (SelectionHudPaintable__uset_basicColor this (deref l_basicColor))
    (jm_setColor_1__hI this (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SelectionHudPaintable__m_getBasicColorP_0 i64 -> i64
fn SelectionHudPaintable__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_basicColor this)
# jsig SelectionHudPaintable__m_setColor_1__pI i64 i64 -> i64
fn SelectionHudPaintable__m_setColor_1__pI (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    (SelectionHudPaintable__uset_color this (deref l_color))
    return 0:i64
# jsig SelectionHudPaintable__m_getColor_0 i64 -> i64
fn SelectionHudPaintable__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_color this)
# jsig SelectionHudPaintable__m_getWidth_0 i64 -> i64
fn SelectionHudPaintable__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_width this)
# jsig SelectionHudPaintable__m_setHeight_1__pI i64 i64 -> i64
fn SelectionHudPaintable__m_setHeight_1__pI (this p_height)
    returning i64
    let this = (jI this)
    let p_height = (jI p_height)
    local l_height : i64 = p_height
    (SelectionHudPaintable__uset_height this (deref l_height))
    return 0:i64
# jsig SelectionHudPaintable__m_getHeight_0 i64 -> i64
fn SelectionHudPaintable__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_height this)
# jsig SelectionHudPaintable__m_getX_0 i64 -> i64
fn SelectionHudPaintable__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (SelectionHudPaintable__uget_x this)
# jsig SelectionHudPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn SelectionHudPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (SelectionHudPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (SelectionHudPaintable__uget_backgroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIIII (deref l_graphics) (jm_getX_0 this) (SelectionHudPaintable__uget_y this) (jm_getWidth_0 this) (jm_getHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (jm_getName_0 this) (SelectionHudPaintable__uget_textX this) (SelectionHudPaintable__uget_y this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

