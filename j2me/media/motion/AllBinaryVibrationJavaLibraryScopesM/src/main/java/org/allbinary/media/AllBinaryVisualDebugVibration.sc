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
# jpackage org.allbinary.media
# jclass AllBinaryVisualDebugVibration extends AllBinaryVibrationME implements UpdateMyFontInterface
# jfield AllBinaryVisualDebugVibration displayInfoSingleton timeDelayHelper VIBRATING myFontProcessor anchor width
global AllBinaryVisualDebugVibration__sinit = 0:i64
# jsig AllBinaryVisualDebugVibration__clinit -> i64
fn AllBinaryVisualDebugVibration__clinit ()
    returning i64
    if ((deref AllBinaryVisualDebugVibration__sinit) != 0:i64)
        return 0:i64
    AllBinaryVisualDebugVibration__sinit = 1:i64
    (AllBinaryVibrationME__clinit)
    return 0:i64
# jsig AllBinaryVisualDebugVibration__initFields i64 -> i64
fn AllBinaryVisualDebugVibration__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryVisualDebugVibration__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVisualDebugVibration__uset_timeDelayHelper this (TimeDelayHelper__new_1 (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVisualDebugVibration__uset_VIBRATING this (jr_str "Vibrating"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVisualDebugVibration__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVisualDebugVibration__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryVisualDebugVibration__init_0 i64 -> i64
fn AllBinaryVisualDebugVibration__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryVibrationME__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryVisualDebugVibration__initFields this)
# jsig AllBinaryVisualDebugVibration__new_0 -> i64
fn AllBinaryVisualDebugVibration__new_0 ()
    returning i64
    (AllBinaryVisualDebugVibration__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryVisualDebugVibration) (deref jsize_AllBinaryVisualDebugVibration))
    (AllBinaryVisualDebugVibration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryVisualDebugVibration__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryVisualDebugVibration__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVisualDebugVibration__uset_width this (jm_stringWidth_1__hS (deref l_font) (AllBinaryVisualDebugVibration__uget_VIBRATING this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryVisualDebugVibration__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryVisualDebugVibration__m_vibrate_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryVisualDebugVibration__m_vibrate_3__pIII (this p_duration p_type p_volume)
    returning i64
    let this = (jI this)
    let p_duration = (jI p_duration)
    let p_type = (jI p_type)
    let p_volume = (jI p_volume)
    local l_duration : i64 = p_duration
    local l_type : i64 = p_type
    local l_volume : i64 = p_volume
    (jsetf_delay (AllBinaryVisualDebugVibration__uget_timeDelayHelper this) (deref l_duration))
    return 0:i64
# jsig AllBinaryVisualDebugVibration__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryVisualDebugVibration__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    if (jt (jm_isTimeTNT_0 (AllBinaryVisualDebugVibration__uget_timeDelayHelper this)))
        (jsetf_delay (AllBinaryVisualDebugVibration__uget_timeDelayHelper this) (Integer__sget_MAX_VALUE))
        (jm_process_1__hO__xGraphics (AllBinaryVisualDebugVibration__uget_myFontProcessor this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drawString_4__hSIII (deref l_graphics) (AllBinaryVisualDebugVibration__uget_VIBRATING this) (ji ((jm_getLastHalfWidth_0 (AllBinaryVisualDebugVibration__uget_displayInfoSingleton this)) - (jishr (AllBinaryVisualDebugVibration__uget_width this) 1:i64))) 0:i64 (AllBinaryVisualDebugVibration__uget_anchor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

