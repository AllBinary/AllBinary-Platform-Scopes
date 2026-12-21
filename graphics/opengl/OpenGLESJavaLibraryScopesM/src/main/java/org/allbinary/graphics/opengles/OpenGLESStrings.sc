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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLESStrings extends Object
global OpenGLESStrings__sinit = 0:i64
# jsig OpenGLESStrings__clinit -> i64
fn OpenGLESStrings__clinit ()
    returning i64
    if ((deref OpenGLESStrings__sinit) != 0:i64)
        return 0:i64
    OpenGLESStrings__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLESStrings__initFields i64 -> i64
fn OpenGLESStrings__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESStrings__init_0 i64 -> i64
fn OpenGLESStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESStrings__initFields this)
# jsig OpenGLESStrings__new_0 -> i64
fn OpenGLESStrings__new_0 ()
    returning i64
    (OpenGLESStrings__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESStrings) (deref jsize_OpenGLESStrings))
    (OpenGLESStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESStrings__m_set_1__pO__xGL10 i64 i64 -> i64
fn OpenGLESStrings__m_set_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_initFont_3__pOII__xGL10_int_int i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_initFont_3__pOII__xGL10_int_int (this p_gl p_width p_height)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_gl : i64 = p_gl
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_update_3__pOII__xGL10_int_int i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_update_3__pOII__xGL10_int_int (this p_gl p_width p_height)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_gl : i64 = p_gl
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_drawChar_6__pOOCIII__xGL10_Graphics_char_int_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_drawChar_6__pOOCIII__xGL10_Graphics_char_int_int_int (this p_gl p_graphics p_character p_x p_y p_anchor)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_graphics = (jI p_graphics)
    let p_character = (jI p_character)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_anchor = (jI p_anchor)
    local l_gl : i64 = p_gl
    local l_graphics : i64 = p_graphics
    local l_character : i64 = p_character
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_anchor : i64 = p_anchor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_drawChars_8__pOOAIIIII__xGL10_Graphics_charA_int_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_drawChars_8__pOOAIIIII__xGL10_Graphics_charA_int_int_int_int_int (this p_gl p_graphics p_data p_offset p_length p_x p_y p_anchor)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_graphics = (jI p_graphics)
    let p_data = (jI p_data)
    let p_offset = (jI p_offset)
    let p_length = (jI p_length)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_anchor = (jI p_anchor)
    local l_gl : i64 = p_gl
    local l_graphics : i64 = p_graphics
    local l_data : i64 = p_data
    local l_offset : i64 = p_offset
    local l_length : i64 = p_length
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_anchor : i64 = p_anchor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_drawString_6__pOOSIII__xGL10_Graphics_String_int_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_drawString_6__pOOSIII__xGL10_Graphics_String_int_int_int (this p_gl p_graphics p_string p_x p_y p_anchor)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_anchor = (jI p_anchor)
    local l_gl : i64 = p_gl
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_anchor : i64 = p_anchor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_drawSubstring_8__pOOSIIIII__xGL10_Graphics_String_int_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_drawSubstring_8__pOOSIIIII__xGL10_Graphics_String_int_int_int_int_int (this p_gl p_graphics p_string p_offset p_len p_x p_y p_anchor)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    let p_offset = (jI p_offset)
    let p_len = (jI p_len)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_anchor = (jI p_anchor)
    local l_gl : i64 = p_gl
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    local l_offset : i64 = p_offset
    local l_len : i64 = p_len
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_anchor : i64 = p_anchor
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_charWidth_1__pC i64 i64 -> i64
fn OpenGLESStrings__m_charWidth_1__pC (this p_ch)
    returning i64
    let this = (jI this)
    let p_ch = (jI p_ch)
    local l_ch : i64 = p_ch
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_charsWidth_3__pAII__xcharA_int_int i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_charsWidth_3__pAII__xcharA_int_int (this p_ch p_offset p_length)
    returning i64
    let this = (jI this)
    let p_ch = (jI p_ch)
    let p_offset = (jI p_offset)
    let p_length = (jI p_length)
    local l_ch : i64 = p_ch
    local l_offset : i64 = p_offset
    local l_length : i64 = p_length
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_stringWidth_1__pS i64 i64 -> i64
fn OpenGLESStrings__m_stringWidth_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESStrings__m_stringWidth_3__pSII i64 i64 i64 i64 -> i64
fn OpenGLESStrings__m_stringWidth_3__pSII (this p_string p_offset p_len)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_offset = (jI p_offset)
    let p_len = (jI p_len)
    local l_string : i64 = p_string
    local l_offset : i64 = p_offset
    local l_len : i64 = p_len
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

