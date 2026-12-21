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
# jpackage org.allbinary.animation.vector
# jclass LineAnimation extends Animation implements ColorCompositeInterface PositionInterface
# jfield LineAnimation newLine tempLine line
global LineAnimation__sinit = 0:i64
# jsig LineAnimation__clinit -> i64
fn LineAnimation__clinit ()
    returning i64
    if ((deref LineAnimation__sinit) != 0:i64)
        return 0:i64
    LineAnimation__sinit = 1:i64
    (Animation__clinit)
    return 0:i64
# jsig LineAnimation__initFields i64 -> i64
fn LineAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (LineAnimation__uset_newLine this (jr_newArray2 2:i64 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineAnimation__uset_tempLine this (jgetf_NULL_INT_ARRAY_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineAnimation__uset_line this (jr_newArray2 2:i64 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LineAnimation__init_1 i64 i64 -> i64
fn LineAnimation__init_1 (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineAnimation__initFields this)
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LineAnimation__new_1 i64 -> i64
fn LineAnimation__new_1 (p_basicColor)
    returning i64
    let p_basicColor = (jI p_basicColor)
    (LineAnimation__clinit)
    local this : i64 = (jnew (deref jcid_LineAnimation) (deref jsize_LineAnimation))
    (LineAnimation__init_1 (deref this) p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LineAnimation__m_init_2__pII i64 i64 i64 -> i64
fn LineAnimation__m_init_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 0:i64) 0:i64 (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 0:i64) 1:i64 (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 1:i64) 0:i64 (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 1:i64) 1:i64 (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineAnimation__uset_tempLine this (LineAnimation__uget_line this))
    (LineAnimation__uset_line this (LineAnimation__uget_newLine this))
    (LineAnimation__uset_newLine this (LineAnimation__uget_tempLine this))
    return 0:i64
# jsig LineAnimation__m_setPosition_3__pIII i64 i64 i64 i64 -> i64
fn LineAnimation__m_setPosition_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 0:i64) 0:i64 (jr_aget (jr_aget (LineAnimation__uget_line this) 1:i64) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 0:i64) 1:i64 (jr_aget (jr_aget (LineAnimation__uget_line this) 1:i64) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 1:i64) 0:i64 (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (jr_aget (LineAnimation__uget_newLine this) 1:i64) 1:i64 (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LineAnimation__uset_tempLine this (LineAnimation__uget_line this))
    (LineAnimation__uset_line this (LineAnimation__uget_newLine this))
    (LineAnimation__uset_newLine this (LineAnimation__uget_tempLine this))
    return 0:i64
# jsig LineAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn LineAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_currentLine : i64 = (LineAnimation__uget_line this)
    (jm_setBasicColorP3_3__hOOI (LineAnimation__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawLine_4__hUUUU (deref l_graphics) (jr_aget (jr_aget (deref l_currentLine) 0:i64) 0:i64) (jr_aget (jr_aget (deref l_currentLine) 0:i64) 1:i64) (jr_aget (jr_aget (deref l_currentLine) 1:i64) 0:i64) (jr_aget (jr_aget (deref l_currentLine) 1:i64) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LineAnimation__m_nextFrame_0 i64 -> i64
fn LineAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LineAnimation__m_getBasicColorP_0 i64 -> i64
fn LineAnimation__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (Animation__m_getBasicColorP_0 this)
# jsig LineAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn LineAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (Animation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

