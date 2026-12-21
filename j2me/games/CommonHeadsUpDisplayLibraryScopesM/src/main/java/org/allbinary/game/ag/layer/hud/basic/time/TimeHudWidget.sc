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
# jpackage org.allbinary.game.ag.layer.hud.basic.time
# jclass TimeHudWidget extends BasicHud
# jfield TimeHudWidget TIME_STRING TIME_CHAR_ARRAY offset string totalDigits timer
global TimeHudWidget__sinit = 0:i64
# jsig TimeHudWidget__clinit -> i64
fn TimeHudWidget__clinit ()
    returning i64
    if ((deref TimeHudWidget__sinit) != 0:i64)
        return 0:i64
    TimeHudWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig TimeHudWidget__initFields i64 -> i64
fn TimeHudWidget__initFields (this)
    returning i64
    let this = (jI this)
    (TimeHudWidget__uset_TIME_STRING this (jr_str "Time "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_TIME_CHAR_ARRAY this (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 84:i64) (jr_aput ja1 1:i64 105:i64) (jr_aput ja1 2:i64 109:i64) (jr_aput ja1 3:i64 101:i64) (jr_aput ja1 4:i64 32:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_string this (jgetf_ZERO (PrimitiveLongSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_totalDigits this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeHudWidget__s_getInstance_4__pIIOO i64 i64 i64 i64 -> i64
fn TimeHudWidget__s_getInstance_4__pIIOO (p_location p_direction p_basicColor p_timer)
    returning i64
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    let p_timer = (jI p_timer)
    (TimeHudWidget__clinit)
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_basicColor : i64 = p_basicColor
    local l_timer : i64 = p_timer
    return (TimeHudWidget__new_5 (deref l_location) (deref l_direction) 2:i64 (deref l_basicColor) (deref l_timer))
# jsig TimeHudWidget__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn TimeHudWidget__init_5 (this p_location p_direction p_bufferZone p_basicColor p_timer)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    let p_timer = (jI p_timer)
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_bufferZone : i64 = p_bufferZone
    local l_basicColor : i64 = p_basicColor
    local l_timer : i64 = p_timer
    (BasicHud__init_4 this (deref l_location) (deref l_direction) (deref l_bufferZone) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__initFields this)
    (TimeHudWidget__uset_timer this (deref l_timer))
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_updateMaxHeight this 14:i64)
    return 0:i64
# jsig TimeHudWidget__new_5 i64 i64 i64 i64 i64 -> i64
fn TimeHudWidget__new_5 (p_location p_direction p_bufferZone p_basicColor p_timer)
    returning i64
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    let p_timer = (jI p_timer)
    (TimeHudWidget__clinit)
    local this : i64 = (jnew (deref jcid_TimeHudWidget) (deref jsize_TimeHudWidget))
    (TimeHudWidget__init_5 (deref this) p_location p_direction p_bufferZone p_basicColor p_timer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TimeHudWidget__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn TimeHudWidget__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_updateMaxWidth this (ji ((jm_getSize_0 (deref l_font)) * 5:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_offset this (ji ((jm_stringWidth_1__hS (deref l_font) (TimeHudWidget__uget_TIME_STRING this)) + (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) 3:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeHudWidget__m_update_0 i64 -> i64
fn TimeHudWidget__m_update_0 (this)
    returning i64
    let this = (jI this)
    (jm_update_0 (TimeHudWidget__uget_timer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeHudWidget__m_set_0 i64 -> i64
fn TimeHudWidget__m_set_0 (this)
    returning i64
    let this = (jI this)
    (TimeHudWidget__uset_string this (jm_getTimeChars_0 (TimeHudWidget__uget_timer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeHudWidget__uset_totalDigits this (jm_getCurrentTotalDigits_0 (TimeHudWidget__uget_timer this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeHudWidget__m_getTimer_0 i64 -> i64
fn TimeHudWidget__m_getTimer_0 (this)
    returning i64
    let this = (jI this)
    return (TimeHudWidget__uget_timer this)
# jsig TimeHudWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn TimeHudWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_paintDX_8__hOAIIAIII this (deref l_graphics) (TimeHudWidget__uget_TIME_CHAR_ARRAY this) 0:i64 (jr_alen (TimeHudWidget__uget_TIME_CHAR_ARRAY this)) (TimeHudWidget__uget_string this) 0:i64 (TimeHudWidget__uget_totalDigits this) (TimeHudWidget__uget_offset this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

