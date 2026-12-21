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
# jclass VelocityWidget extends BasicHud
# jfield VelocityWidget KILOMETERS_PER_HOUR_STR totalChars velocity maxVelocity string totalDigits powerOfTenVelocity primitiveLongUtil offset offset2
global VelocityWidget__sinit = 0:i64
# jsig VelocityWidget__clinit -> i64
fn VelocityWidget__clinit ()
    returning i64
    if ((deref VelocityWidget__sinit) != 0:i64)
        return 0:i64
    VelocityWidget__sinit = 1:i64
    (BasicHud__clinit)
    return 0:i64
# jsig VelocityWidget__initFields i64 -> i64
fn VelocityWidget__initFields (this)
    returning i64
    let this = (jI this)
    (VelocityWidget__uset_KILOMETERS_PER_HOUR_STR this (do (let ja1 = (jr_newArray 5:i64)) (jr_aput ja1 0:i64 32:i64) (jr_aput ja1 1:i64 107:i64) (jr_aput ja1 2:i64 109:i64) (jr_aput ja1 3:i64 47:i64) (jr_aput ja1 4:i64 104:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_totalChars this (jr_alen (VelocityWidget__uget_KILOMETERS_PER_HOUR_STR this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_string this (jgetf_ZERO (PrimitiveLongSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_totalDigits this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_offset this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_offset2 this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityWidget__init_4 i64 i64 i64 i64 i64 -> i64
fn VelocityWidget__init_4 (this p_powerOfTenVelocity p_location p_direction p_basicColor)
    returning i64
    let this = (jI this)
    let p_powerOfTenVelocity = (jI p_powerOfTenVelocity)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    local l_powerOfTenVelocity : i64 = p_powerOfTenVelocity
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_basicColor : i64 = p_basicColor
    (BasicHud__init_4 this (deref l_location) (deref l_direction) 2:i64 (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__initFields this)
    (VelocityWidget__uset_powerOfTenVelocity this (deref l_powerOfTenVelocity))
    (VelocityWidget__uset_maxVelocity this (deref l_powerOfTenVelocity))
    (VelocityWidget__uset_velocity this 0:i64)
    (VelocityWidget__uset_primitiveLongUtil this (PrimitiveLongUtil__s_createPowerOfTen_1__hI (deref l_powerOfTenVelocity)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_updateMaxHeight this 14:i64)
    return 0:i64
# jsig VelocityWidget__new_4 i64 i64 i64 i64 -> i64
fn VelocityWidget__new_4 (p_powerOfTenVelocity p_location p_direction p_basicColor)
    returning i64
    let p_powerOfTenVelocity = (jI p_powerOfTenVelocity)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_basicColor = (jI p_basicColor)
    (VelocityWidget__clinit)
    local this : i64 = (jnew (deref jcid_VelocityWidget) (deref jsize_VelocityWidget))
    (VelocityWidget__init_4 (deref this) p_powerOfTenVelocity p_location p_direction p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VelocityWidget__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn VelocityWidget__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_updateMaxWidth this (ji ((jm_getSize_0 (deref l_font)) * (ji ((ji (5:i64 + (jm_getTotalDigits_1__hI (MathUtil__s_getInstance_0) (VelocityWidget__uget_powerOfTenVelocity this)))) + 1:i64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_offset this (ji ((MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) (jm_getMaxDigits_0 (VelocityWidget__uget_primitiveLongUtil this))) + (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (VelocityWidget__uset_offset2 this (ji ((ji ((VelocityWidget__uget_offset this) - (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) (VelocityWidget__uget_totalDigits this)))) - (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityWidget__m_get_0 i64 -> i64
fn VelocityWidget__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (VelocityWidget__uget_velocity this)
# jsig VelocityWidget__m_add_1__pI i64 i64 -> i64
fn VelocityWidget__m_add_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_set_1__hI this (ji ((VelocityWidget__uget_velocity this) + (deref l_value))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityWidget__m_set_1__pI i64 i64 -> i64
fn VelocityWidget__m_set_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    local l_lastVelocity : i64 = (VelocityWidget__uget_velocity this)
    (VelocityWidget__uset_velocity this (deref l_value))
    if (jt (jb ((VelocityWidget__uget_velocity this) > (VelocityWidget__uget_maxVelocity this))))
        (VelocityWidget__uset_velocity this 0:i64)
        _;
    if (jt (jb ((deref l_lastVelocity) != (VelocityWidget__uget_velocity this))))
        (VelocityWidget__uset_string this (jm_getCharArray_1__hI (VelocityWidget__uget_primitiveLongUtil this) (ji ((VelocityWidget__uget_velocity this) * 18:i64))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isAnyThreed_0 (OpenGLFeatureUtil__s_getInstance_0)))
            (VelocityWidget__uset_totalDigits this (ji ((jm_getCurrentTotalDigits_0 (VelocityWidget__uget_primitiveLongUtil this)) + 1:i64)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (VelocityWidget__uset_totalDigits this (jm_getCurrentTotalDigits_0 (VelocityWidget__uget_primitiveLongUtil this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (VelocityWidget__uset_myFontProcessor this (VelocityWidget__uget_updateMyFontProcessor this))
        _;
    return 0:i64
# jsig VelocityWidget__m_reduce_1__pI i64 i64 -> i64
fn VelocityWidget__m_reduce_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (jm_set_1__hI this (ji ((VelocityWidget__uget_velocity this) - (deref l_value))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig VelocityWidget__m_paint_1__pO__xGraphics i64 i64 -> i64
fn VelocityWidget__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (BasicHud__m_paintDXY_9__hOAIIAIIII this (deref l_graphics) (VelocityWidget__uget_string this) 0:i64 (VelocityWidget__uget_totalDigits this) (VelocityWidget__uget_KILOMETERS_PER_HOUR_STR this) 0:i64 (VelocityWidget__uget_totalChars this) (VelocityWidget__uget_offset2 this) (VelocityWidget__uget_offset this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

