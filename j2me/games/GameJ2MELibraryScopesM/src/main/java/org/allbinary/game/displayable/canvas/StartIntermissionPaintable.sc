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
# jclass StartIntermissionPaintable extends InitUpdatePaintable implements UpdateMyFontInterface
# jfield StartIntermissionPaintable fontDebugFactory basicSetColorUtil gameCanvas stringArray fontSize font lastWidth updateMyFontProcessor myFontProcessor basicColor color lineYOffsetArray hasChanged anchor fontHeightP BEGIN_LEVEL EMPTY_STRING
global StartIntermissionPaintable__sinit = 0:i64
# jsig StartIntermissionPaintable__clinit -> i64
fn StartIntermissionPaintable__clinit ()
    returning i64
    if ((deref StartIntermissionPaintable__sinit) != 0:i64)
        return 0:i64
    StartIntermissionPaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig StartIntermissionPaintable__initFields i64 -> i64
fn StartIntermissionPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (StartIntermissionPaintable__uset_fontDebugFactory this (FontDebugFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_myFontProcessor this (StartIntermissionPaintable__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_basicColor this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_lineYOffsetArray this (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_hasChanged this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_BEGIN_LEVEL this (jr_str "Begin Level "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StartIntermissionPaintable__init_4 i64 i64 i64 i64 i64 -> i64
fn StartIntermissionPaintable__init_4 (this p_gameCanvas p_stringArray p_basicColor p_font)
    returning i64
    let this = (jI this)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_stringArray = (jI p_stringArray)
    let p_basicColor = (jI p_basicColor)
    let p_font = (jI p_font)
    local l_gameCanvas : i64 = p_gameCanvas
    local l_stringArray : i64 = p_stringArray
    local l_basicColor : i64 = p_basicColor
    local l_font : i64 = p_font
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__initFields this)
    (StartIntermissionPaintable__uset_gameCanvas this (deref l_gameCanvas))
    (StartIntermissionPaintable__uset_stringArray this (deref l_stringArray))
    (StartIntermissionPaintable__uset_lastWidth this (jr_newArray (jr_alen (StartIntermissionPaintable__uget_stringArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_color this (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_fontSize this (jm_getSize_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_font this (deref l_font))
    return 0:i64
# jsig StartIntermissionPaintable__new_4 i64 i64 i64 i64 -> i64
fn StartIntermissionPaintable__new_4 (p_gameCanvas p_stringArray p_basicColor p_font)
    returning i64
    let p_gameCanvas = (jI p_gameCanvas)
    let p_stringArray = (jI p_stringArray)
    let p_basicColor = (jI p_basicColor)
    let p_font = (jI p_font)
    (StartIntermissionPaintable__clinit)
    local this : i64 = (jnew (deref jcid_StartIntermissionPaintable) (deref jsize_StartIntermissionPaintable))
    (StartIntermissionPaintable__init_4 (deref this) p_gameCanvas p_stringArray p_basicColor p_font)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StartIntermissionPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn StartIntermissionPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_fontHeightP this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StartIntermissionPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn StartIntermissionPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (StartIntermissionPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_existingFont : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_2__hOO (StartIntermissionPaintable__uget_fontDebugFactory this) (StartIntermissionPaintable__uget_font this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP3_3__hOOI (StartIntermissionPaintable__uget_basicSetColorUtil this) (deref l_graphics) (StartIntermissionPaintable__uget_basicColor this) (StartIntermissionPaintable__uget_color this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_beginWidth : i64 = 0:i64
    local l_index : i64 = (ji ((jr_alen (StartIntermissionPaintable__uget_lineYOffsetArray this)) - 1:i64))
    local jfirst_N83800 : bool = true
    loop ()
        if (not (deref jfirst_N83800))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N83800 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        if (jt (StartIntermissionPaintable__uget_hasChanged this))
            (jr_aset (StartIntermissionPaintable__uget_lastWidth this) (deref l_index) (jishr (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (jr_aget (StartIntermissionPaintable__uget_stringArray this) (deref l_index))) 1:i64))
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_beginWidth = (jr_aget (StartIntermissionPaintable__uget_lastWidth this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawString_4__hSIII (deref l_graphics) (jr_aget (StartIntermissionPaintable__uget_stringArray this) (deref l_index)) (ji ((jm_getLastHalfWidth_0 (deref l_displayInfo)) - (deref l_beginWidth))) (ji ((jm_getLastHalfHeight_0 (deref l_displayInfo)) - (jr_aget (StartIntermissionPaintable__uget_lineYOffsetArray this) (deref l_index)))) (StartIntermissionPaintable__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StartIntermissionPaintable__uset_hasChanged this 0:i64)
    (jm_setFont_2__hOO__xFont_Graphics (StartIntermissionPaintable__uget_fontDebugFactory this) (deref l_existingFont) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StartIntermissionPaintable__m_update_0 i64 -> i64
fn StartIntermissionPaintable__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_level : i64 = (jm_getCurrentLevel_0 (jm_getGameInfo_0 (jm_getLayerManager_0 (StartIntermissionPaintable__uget_gameCanvas this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (StartIntermissionPaintable__uget_stringArray this) 0:i64 (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (StartIntermissionPaintable__uget_BEGIN_LEVEL this)) (deref l_level))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (StartIntermissionPaintable__uget_stringArray this)) - 1:i64))
    local jfirst_N84546 : bool = true
    loop ()
        if (not (deref jfirst_N84546))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N84546 = false
        if (not (jt (jb ((deref l_index) >= 1:i64))))
            break;
        (jr_aset (StartIntermissionPaintable__uget_stringArray this) (deref l_index) (StartIntermissionPaintable__uget_EMPTY_STRING this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StartIntermissionPaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn StartIntermissionPaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (StartIntermissionPaintable__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig StartIntermissionPaintable__m_getBasicColorP_0 i64 -> i64
fn StartIntermissionPaintable__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (StartIntermissionPaintable__uget_basicColor this)

