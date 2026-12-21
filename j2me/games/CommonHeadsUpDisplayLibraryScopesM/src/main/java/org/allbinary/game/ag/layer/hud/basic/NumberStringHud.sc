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
# jpackage org.allbinary.game.ag.layer.hud.basic
# jclass NumberStringHud extends BasicHud implements PaintableInterface
# jfield NumberStringHud primitiveLongUtil prependString PREPEND_STRING value max offset valueString valueTotalDigits
global NumberStringHud__sinit = 0:i64
# jsig NumberStringHud__clinit -> i64
fn NumberStringHud__clinit ()
    returning i64
    if ((deref NumberStringHud__sinit) != 0:i64)
        return 0:i64
    NumberStringHud__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig NumberStringHud__initFields i64 -> i64
fn NumberStringHud__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NumberStringHud__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn NumberStringHud__init_6 (this p_prependString p_max p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let this = (jI this)
    let p_prependString = (jI p_prependString)
    let p_max = (jI p_max)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    local l_prependString : i64 = p_prependString
    local l_max : i64 = p_max
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_bufferZone : i64 = p_bufferZone
    local l_basicColor : i64 = p_basicColor
    (BasicHud__init_4 this (deref l_location) (deref l_direction) (deref l_bufferZone) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__initFields this)
    (NumberStringHud__uset_prependString this (deref l_prependString))
    (NumberStringHud__uset_PREPEND_STRING this (jm_toCharArray_0 (deref l_prependString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__uset_valueString this (jr_aget (jgetf_NUMBER_CHAR_ARRAYS (PrimitiveLongSingleton__s_getInstance_0)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI (ji ((deref l_max) + 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__uset_max this (deref l_max))
    (NumberStringHud__uset_value this 0:i64)
    if (jt (jb ((deref l_direction) == 0:i64)))
        (jthrow (RuntimeException__new_1 (jgetf_DIRECTION_EXCEPTION (BasicHudFactory__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig NumberStringHud__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn NumberStringHud__new_6 (p_prependString p_max p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let p_prependString = (jI p_prependString)
    let p_max = (jI p_max)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    (NumberStringHud__clinit)
    local this : i64 = (jnew (deref jcid_NumberStringHud) (deref jsize_NumberStringHud))
    (NumberStringHud__init_6 (deref this) p_prependString p_max p_location p_direction p_bufferZone p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NumberStringHud__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn NumberStringHud__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__uset_offset this (ji ((jm_stringWidth_1__hS (deref l_font) (NumberStringHud__uget_prependString this)) + (MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHud__m_get_0 i64 -> i64
fn NumberStringHud__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (NumberStringHud__uget_value this)
# jsig NumberStringHud__m_add_1__pI i64 i64 -> i64
fn NumberStringHud__m_add_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_set_1__hI this (ji ((NumberStringHud__uget_value this) + (deref l_value))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHud__m_set_1__pI i64 i64 -> i64
fn NumberStringHud__m_set_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (NumberStringHud__uset_value this (deref l_value))
    if (jt (jb ((NumberStringHud__uget_value this) > (NumberStringHud__uget_max this))))
        (NumberStringHud__uset_value this 0:i64)
        _;
    (NumberStringHud__uset_valueString this (jm_getCharArray_1__hI (NumberStringHud__uget_primitiveLongUtil this) (NumberStringHud__uget_value this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NumberStringHud__uset_valueTotalDigits this (jm_getCurrentTotalDigits_0 (NumberStringHud__uget_primitiveLongUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHud__m_reduce_1__pI i64 i64 -> i64
fn NumberStringHud__m_reduce_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_set_1__hI this (ji ((NumberStringHud__uget_value this) - (deref l_value))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHud__m_paint_1__pO__xGraphics i64 i64 -> i64
fn NumberStringHud__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_paintDX_8__hOAIIAIII this (deref l_graphics) (NumberStringHud__uget_PREPEND_STRING this) 0:i64 (jr_alen (NumberStringHud__uget_PREPEND_STRING this)) (NumberStringHud__uget_valueString this) 0:i64 (NumberStringHud__uget_valueTotalDigits this) (NumberStringHud__uget_offset this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHud__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn NumberStringHud__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_process_1__hO__xGraphics (NumberStringHud__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_charArray : i64 = (NumberStringHud__uget_PREPEND_STRING this)
    local l_len : i64 = (jr_alen (NumberStringHud__uget_PREPEND_STRING this))
    local l_charArray2 : i64 = (NumberStringHud__uget_valueString this)
    local l_len2 : i64 = (NumberStringHud__uget_valueTotalDigits this)
    (jm_setBasicColorP_2__hOU (NumberStringHud__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray) 0:i64 (deref l_len) (deref l_x) (deref l_y) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray2) 0:i64 (deref l_len2) (ji ((deref l_x) - (NumberStringHud__uget_offset this))) (deref l_y) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NumberStringHud__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn NumberStringHud__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

