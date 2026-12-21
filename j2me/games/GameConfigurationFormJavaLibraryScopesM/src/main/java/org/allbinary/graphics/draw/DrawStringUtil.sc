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
# jpackage org.allbinary.graphics.draw
# jclass DrawStringUtil extends Object
# jfield DrawStringUtil EMPTY_STRING anchor
global DrawStringUtil__sinit = 0:i64
global DrawStringUtil__sv_instance = 0:i64
# jsig DrawStringUtil__sget_instance -> i64
fn DrawStringUtil__sget_instance ()
    returning i64
    (DrawStringUtil__clinit)
    return (deref DrawStringUtil__sv_instance)
# jsig DrawStringUtil__sset_instance i64 -> i64
fn DrawStringUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (DrawStringUtil__clinit)
    DrawStringUtil__sv_instance = v
    return v
# jsig DrawStringUtil__clinit -> i64
fn DrawStringUtil__clinit ()
    returning i64
    if ((deref DrawStringUtil__sinit) != 0:i64)
        return 0:i64
    DrawStringUtil__sinit = 1:i64
    (Object__clinit)
    DrawStringUtil__sv_instance = (DrawStringUtil__new_0)
    return 0:i64
# jsig DrawStringUtil__initFields i64 -> i64
fn DrawStringUtil__initFields (this)
    returning i64
    let this = (jI this)
    (DrawStringUtil__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DrawStringUtil__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DrawStringUtil__init_0 i64 -> i64
fn DrawStringUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DrawStringUtil__initFields this)
# jsig DrawStringUtil__new_0 -> i64
fn DrawStringUtil__new_0 ()
    returning i64
    (DrawStringUtil__clinit)
    local this : i64 = (jnew (deref jcid_DrawStringUtil) (deref jsize_DrawStringUtil))
    (DrawStringUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DrawStringUtil__s_getInstance_0 -> i64
fn DrawStringUtil__s_getInstance_0 ()
    returning i64
    (DrawStringUtil__clinit)
    return (DrawStringUtil__sget_instance)
# jsig DrawStringUtil__m_drawCenterString_6__pOSIIII__xGraphics_String_int_int_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn DrawStringUtil__m_drawCenterString_6__pOSIIII__xGraphics_String_int_int_int_int (this p_graphics p_string p_offset p_length p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    let p_offset = (jI p_offset)
    let p_length = (jI p_length)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    local l_offset : i64 = p_offset
    local l_length : i64 = p_length
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = (jishr (jm_substringWidth_3__hSII (jm_getFont_0 (deref l_graphics)) (deref l_string) (deref l_offset) (deref l_length)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_drawSubstring_6__hSIIIII (deref l_graphics) (deref l_string) (deref l_offset) (deref l_length) (ji ((deref l_x) - (deref l_width))) (deref l_y) (DrawStringUtil__uget_anchor this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Exception: stringLength: ")) (jm_length_0 (deref l_string))) (jr_str " offset: ")) (deref l_offset)) (jr_str " currentLength: ")) (deref l_length))) this (jr_str "drawCenterString"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DrawStringUtil__m_drawCenterStrings_6__pOAIIII__xGraphics_StringA_int_int_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn DrawStringUtil__m_drawCenterStrings_6__pOAIIII__xGraphics_StringA_int_int_int_int (this p_graphics p_stringArray p_maxWidth p_charHeight p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_stringArray = (jI p_stringArray)
    let p_maxWidth = (jI p_maxWidth)
    let p_charHeight = (jI p_charHeight)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_stringArray : i64 = p_stringArray
    local l_maxWidth : i64 = p_maxWidth
    local l_charHeight : i64 = p_charHeight
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_extraLines : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69122 : bool = true
    loop ()
        if (not (deref jfirst_N69122))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69122 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_stringArray))))))
            break;
        local l_string : i64 = (jr_aget (deref l_stringArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_string) != (DrawStringUtil__uget_EMPTY_STRING this))))
            local l_width : i64 = (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (deref l_string))
            if ((deref jexc) != 0:i64)
                break;
            local l_minTotalLines : i64 = 1:i64
            if (jt (jb ((deref l_width) > (deref l_maxWidth))))
                l_minTotalLines = (ji ((jidiv (deref l_width) (deref l_maxWidth)) + 1:i64))
                _;
            local l_linePortion : i64 = (jidiv (jm_length_0 (deref l_string)) (deref l_minTotalLines))
            if ((deref jexc) != 0:i64)
                break;
            local l_offset : i64 = 0:i64
            local l_currentLength : i64 = (deref l_linePortion)
            local l_size : i64 = (jm_length_0 (deref l_string))
            if ((deref jexc) != 0:i64)
                break;
            loop ()
                if (jt (jb ((deref l_offset) < (deref l_size))))
                    if (jt (jb ((ji ((deref l_offset) + (deref l_currentLength))) > (deref l_size))))
                        l_currentLength = (ji ((deref l_size) - (deref l_offset)))
                        _;
                    if (jt (jb ((ji ((deref l_offset) + (deref l_currentLength))) != (deref l_size))))
                        loop ()
                            if (jt (jb ((jt (jb ((deref l_currentLength) > 0:i64))) and (jt (jb ((jm_charAt_1__hI (jr_aget (deref l_stringArray) (deref l_index)) (ji ((deref l_offset) + (deref l_currentLength)))) != 32:i64))))))
                                l_currentLength = (ji ((deref l_currentLength) - 1:i64))
                                repeat;
                            else
                                break;
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((deref l_currentLength) <= 4:i64)))
                            l_currentLength = (deref l_linePortion)
                            _;
                        _;
                    (jm_drawCenterString_6__hOSIIII__xGraphics_String_int_int_int_int this (deref l_graphics) (deref l_string) (deref l_offset) (deref l_currentLength) (deref l_x) (ji ((deref l_y) + (ji ((ji ((deref l_index) + (do (let jo1 = (deref l_extraLines)) (l_extraLines = (ji (jo1 + 1:i64))) jo1))) * (deref l_charHeight))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_offset = (ji ((deref l_offset) + (deref l_currentLength)))
                    l_currentLength = (deref l_linePortion)
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            l_extraLines = (ji ((deref l_extraLines) - 1:i64))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

