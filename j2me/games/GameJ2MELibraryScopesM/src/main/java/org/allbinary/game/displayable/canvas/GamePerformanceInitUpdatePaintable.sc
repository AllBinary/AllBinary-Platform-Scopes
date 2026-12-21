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
# jpackage org.allbinary.game.displayable.canvas
# jclass GamePerformanceInitUpdatePaintable extends InitUpdatePaintable implements UpdateMyFontInterface
# jfield GamePerformanceInitUpdatePaintable halfHeight yArray myFontProcessor baseRefreshHelperCharArray defaultStringWidth RED
global GamePerformanceInitUpdatePaintable__sinit = 0:i64
# jsig GamePerformanceInitUpdatePaintable__clinit -> i64
fn GamePerformanceInitUpdatePaintable__clinit ()
    returning i64
    if ((deref GamePerformanceInitUpdatePaintable__sinit) != 0:i64)
        return 0:i64
    GamePerformanceInitUpdatePaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig GamePerformanceInitUpdatePaintable__initFields i64 -> i64
fn GamePerformanceInitUpdatePaintable__initFields (this)
    returning i64
    let this = (jI this)
    (GamePerformanceInitUpdatePaintable__uset_halfHeight this (jm_getLastHalfHeight_0 (DisplayInfoSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePerformanceInitUpdatePaintable__uset_yArray this (do (let ja1 = (jr_newArray 8:i64)) (jr_aput ja1 0:i64 (ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64))) (jr_aput ja1 1:i64 (ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64))) (jr_aput ja1 2:i64 (ji ((ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64)) + 15:i64))) (jr_aput ja1 3:i64 (ji ((ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64)) + 15:i64))) (jr_aput ja1 4:i64 (ji ((ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64)) + 30:i64))) (jr_aput ja1 5:i64 (ji ((ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64)) + 30:i64))) (jr_aput ja1 6:i64 (ji ((ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64)) + 45:i64))) (jr_aput ja1 7:i64 (ji ((ji ((GamePerformanceInitUpdatePaintable__uget_halfHeight this) + 30:i64)) + 45:i64))) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePerformanceInitUpdatePaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePerformanceInitUpdatePaintable__uset_baseRefreshHelperCharArray this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePerformanceInitUpdatePaintable__uset_RED this (jm_intValue_0 (jgetf_RED (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GamePerformanceInitUpdatePaintable__init_0 i64 -> i64
fn GamePerformanceInitUpdatePaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GamePerformanceInitUpdatePaintable__initFields this)
# jsig GamePerformanceInitUpdatePaintable__new_0 -> i64
fn GamePerformanceInitUpdatePaintable__new_0 ()
    returning i64
    (GamePerformanceInitUpdatePaintable__clinit)
    local this : i64 = (jnew (deref jcid_GamePerformanceInitUpdatePaintable) (deref jsize_GamePerformanceInitUpdatePaintable))
    (GamePerformanceInitUpdatePaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GamePerformanceInitUpdatePaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn GamePerformanceInitUpdatePaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePerformanceInitUpdatePaintable__uset_defaultStringWidth this (MyFontProcessor__s_defaultStringWidth_2__hOI__xFont_int (deref l_font) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePerformanceInitUpdatePaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GamePerformanceInitUpdatePaintable__m_init_0 i64 -> i64
fn GamePerformanceInitUpdatePaintable__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GamePerformanceInitUpdatePaintable__m_update_0 i64 -> i64
fn GamePerformanceInitUpdatePaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    (GamePerformanceInitUpdatePaintable__uset_baseRefreshHelperCharArray this (jm_to2DCharArray_0 (GameStatisticsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GamePerformanceInitUpdatePaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GamePerformanceInitUpdatePaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (GamePerformanceInitUpdatePaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (GamePerformanceInitUpdatePaintable__uget_RED this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_charArray : i64 = 0:i64
    local l_charArray2 : i64 = 0:i64
    local l_size2 : i64 = 0:i64
    local l_size3 : i64 = 0:i64
    local l_size : i64 = (ji ((jr_alen (GamePerformanceInitUpdatePaintable__uget_baseRefreshHelperCharArray this)) - 2:i64))
    local l_index : i64 = (deref l_size)
    local jfirst_N71240 : bool = true
    loop ()
        if (not (deref jfirst_N71240))
            l_index = (ji ((deref l_index) - 2:i64))
            _;
        jfirst_N71240 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_charArray = (jr_aget (GamePerformanceInitUpdatePaintable__uget_baseRefreshHelperCharArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_charArray2 = (jr_aget (GamePerformanceInitUpdatePaintable__uget_baseRefreshHelperCharArray this) (ji ((deref l_index) + 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        l_size2 = (jr_alen (deref l_charArray))
        l_size3 = (jr_alen (deref l_charArray2))
        (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray) 0:i64 (deref l_size2) 0:i64 (jr_aget (GamePerformanceInitUpdatePaintable__uget_yArray this) (deref l_index)) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray2) 0:i64 (deref l_size3) (ji ((deref l_size2) * (GamePerformanceInitUpdatePaintable__uget_defaultStringWidth this))) (jr_aget (GamePerformanceInitUpdatePaintable__uget_yArray this) (ji ((deref l_index) + 1:i64))) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

