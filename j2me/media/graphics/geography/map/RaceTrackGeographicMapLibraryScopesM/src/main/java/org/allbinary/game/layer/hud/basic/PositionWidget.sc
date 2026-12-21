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
# jclass PositionWidget extends BasicHud
# jfield PositionWidget position positionString
global PositionWidget__sinit = 0:i64
# jsig PositionWidget__clinit -> i64
fn PositionWidget__clinit ()
    returning i64
    if ((deref PositionWidget__sinit) != 0:i64)
        return 0:i64
    PositionWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig PositionWidget__initFields i64 -> i64
fn PositionWidget__initFields (this)
    returning i64
    let this = (jI this)
    (PositionWidget__uset_positionString this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PositionWidget__init_4 i64 i64 i64 i64 i64 -> i64
fn PositionWidget__init_4 (this p_position p_location p_direction p_basicColor)
    returning i64
    let this = (jI this)
    let p_position = (jI p_position)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    local l_position : i64 = p_position
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_basicColor : i64 = p_basicColor
    (BasicHud__init_4 this (deref l_location) (deref l_direction) 2:i64 (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionWidget__initFields this)
    (PositionWidget__uset_updateMaxHeight this 10:i64)
    (PositionWidget__uset_updateMaxWidth this 40:i64)
    return 0:i64
# jsig PositionWidget__new_4 i64 i64 i64 i64 -> i64
fn PositionWidget__new_4 (p_position p_location p_direction p_basicColor)
    returning i64
    let p_position = (jI p_position)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    (PositionWidget__clinit)
    local this : i64 = (jnew (deref jcid_PositionWidget) (deref jsize_PositionWidget))
    (PositionWidget__init_4 (deref this) p_position p_location p_direction p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PositionWidget__m_get_0 i64 -> i64
fn PositionWidget__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (PositionWidget__uget_position this)
# jsig PositionWidget__m_set_1__pI i64 i64 -> i64
fn PositionWidget__m_set_1__pI (this p_position)
    returning i64
    let this = (jI this)
    let p_position = (jI p_position)
    local l_position : i64 = p_position
    (PositionWidget__uset_position this (deref l_position))
    (PositionWidget__uset_positionString this (PositionWidget__s_toString_1__hI (jm_get_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PositionWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PositionWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_paintString_2__hOS__xGraphics_String this (deref l_graphics) (PositionWidget__uget_positionString this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PositionWidget__s_toString_1__pI i64 -> i64
fn PositionWidget__s_toString_1__pI (p_position)
    returning i64
    let p_position = (jI p_position)
    (PositionWidget__clinit)
    local l_position : i64 = p_position
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_strOfLong (deref l_position)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_position) == 1:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "st"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_position) == 2:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "nd"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_position) == 3:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "rd"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "th"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return (jm_toString_0 (deref l_stringBuffer))

