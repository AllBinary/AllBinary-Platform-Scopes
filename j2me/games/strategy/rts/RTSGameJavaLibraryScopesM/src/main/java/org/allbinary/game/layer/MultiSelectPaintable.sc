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
# jclass MultiSelectPaintable extends SelectionHudPaintable
# jfield MultiSelectPaintable rootNameList totalCharArray rootNamesString TOTAL backgroundColor totalWidth textLine2Y
global MultiSelectPaintable__sinit = 0:i64
# jsig MultiSelectPaintable__clinit -> i64
fn MultiSelectPaintable__clinit ()
    returning i64
    if ((deref MultiSelectPaintable__sinit) != 0:i64)
        return 0:i64
    MultiSelectPaintable__sinit = 1:i64
    (SelectionHudPaintable__clinit)
    return 0:i64
# jsig MultiSelectPaintable__initFields i64 -> i64
fn MultiSelectPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (MultiSelectPaintable__uset_rootNameList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_totalCharArray this (jgetf_NULL_CHAR_ARRAY (NullUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_rootNamesString this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_TOTAL this (jr_str "Total Selected: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_backgroundColor this (jm_intValue_0 (jgetf_GREY (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultiSelectPaintable__init_0 i64 -> i64
fn MultiSelectPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (SelectionHudPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__initFields this)
    return 0:i64
# jsig MultiSelectPaintable__new_0 -> i64
fn MultiSelectPaintable__new_0 ()
    returning i64
    (MultiSelectPaintable__clinit)
    local this : i64 = (jnew (deref jcid_MultiSelectPaintable) (deref jsize_MultiSelectPaintable))
    (MultiSelectPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultiSelectPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn MultiSelectPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (SelectionHudPaintable__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_totalWidth this (jm_stringWidth_1__hS (deref l_font) (MultiSelectPaintable__uget_TOTAL this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_textLine2Y this (ji ((MultiSelectPaintable__uget_y this) + (jm_getHeight_0 (deref l_font)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultiSelectPaintable__m_update_1__pO__xBasicArrayList i64 i64 -> i64
fn MultiSelectPaintable__m_update_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    (jm_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_totalCharArray this (jm_getCharArray_1__hI (jm_getPrimitiveLongUtil_0 this) (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (deref l_list)) - 1:i64))
    local jfirst_N77825 : bool = true
    loop ()
        if (not (deref jfirst_N77825))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N77825 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rtsLayer : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_contains_1__hS (MultiSelectPaintable__uget_rootNameList this) (jm_getRootName_0 (deref l_rtsLayer)))))
            (jm_add_1__hS (MultiSelectPaintable__uget_rootNameList this) (jm_getRootName_0 (deref l_rtsLayer)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_COMMA_SEP : i64 = (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jm_size_0 (MultiSelectPaintable__uget_rootNameList this)) - 1:i64))
    local jfirst_N78182 : bool = true
    loop ()
        if (not (deref jfirst_N78182))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N78182 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_rootName : i64 = (jm_get_1__hI (MultiSelectPaintable__uget_rootNameList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_rootName))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_index) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (deref l_COMMA_SEP))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MultiSelectPaintable__uset_rootNamesString this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultiSelectPaintable__m_clear_0 i64 -> i64
fn MultiSelectPaintable__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (MultiSelectPaintable__uget_rootNameList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MultiSelectPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MultiSelectPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_setColor_1__hI (deref l_graphics) (MultiSelectPaintable__uget_backgroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRect_4__hIUII (deref l_graphics) (jm_getX_0 this) (MultiSelectPaintable__uget_y this) (jm_getWidth_0 this) (jm_getHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSUUI (deref l_graphics) (MultiSelectPaintable__uget_TOTAL this) (MultiSelectPaintable__uget_textX this) (MultiSelectPaintable__uget_y this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIUUI (deref l_graphics) (MultiSelectPaintable__uget_totalCharArray this) 0:i64 (jm_getCurrentTotalDigits_0 (jm_getPrimitiveLongUtil_0 this)) (ji ((MultiSelectPaintable__uget_textX this) + (MultiSelectPaintable__uget_totalWidth this))) (MultiSelectPaintable__uget_y this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSUII (deref l_graphics) (MultiSelectPaintable__uget_rootNamesString this) (MultiSelectPaintable__uget_textX this) (MultiSelectPaintable__uget_textLine2Y this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

