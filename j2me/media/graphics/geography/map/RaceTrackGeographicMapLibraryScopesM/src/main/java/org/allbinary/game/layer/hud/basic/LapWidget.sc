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
# jpackage org.allbinary.game.layer.hud.basic
# jclass LapWidget extends BasicHud
# jfield LapWidget LAP_STR OF_STR string
global LapWidget__sinit = 0:i64
# jsig LapWidget__clinit -> i64
fn LapWidget__clinit ()
    returning i64
    if ((deref LapWidget__sinit) != 0:i64)
        return 0:i64
    LapWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig LapWidget__initFields i64 -> i64
fn LapWidget__initFields (this)
    returning i64
    let this = (jI this)
    (LapWidget__uset_LAP_STR this (jr_str "Lap "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LapWidget__uset_OF_STR this (jr_str " of "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LapWidget__uset_string this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LapWidget__init_3 i64 i64 i64 i64 -> i64
fn LapWidget__init_3 (this p_location p_direction p_basicColor)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_basicColor : i64 = p_basicColor
    (BasicHud__init_4 this (deref l_location) (deref l_direction) 2:i64 (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LapWidget__initFields this)
    (LapWidget__uset_updateMaxHeight this 15:i64)
    (LapWidget__uset_updateMaxWidth this 40:i64)
    return 0:i64
# jsig LapWidget__new_3 i64 i64 i64 -> i64
fn LapWidget__new_3 (p_location p_direction p_basicColor)
    returning i64
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    (LapWidget__clinit)
    local this : i64 = (jnew (deref jcid_LapWidget) (deref jsize_LapWidget))
    (LapWidget__init_3 (deref this) p_location p_direction p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LapWidget__m_update_1__pO__xLapInfo i64 i64 -> i64
fn LapWidget__m_update_1__pO__xLapInfo (this p_lapInfo)
    returning i64
    let this = (jI this)
    let p_lapInfo = (jI p_lapInfo)
    local l_lapInfo : i64 = p_lapInfo
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LapWidget__uget_LAP_STR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getCurrentLap_0 (deref l_lapInfo)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (LapWidget__uget_OF_STR this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getTotalLaps_0 (deref l_lapInfo)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LapWidget__uset_string this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LapWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn LapWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_paintString_2__hOS__xGraphics_String this (deref l_graphics) (LapWidget__uget_string this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

