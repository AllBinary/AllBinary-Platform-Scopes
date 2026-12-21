#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.graphics.threed
# jclass SWTJOGLProcessor extends Object implements Runnable
# jfield SWTJOGLProcessor glHolder
global SWTJOGLProcessor__sinit = 0:i64
global SWTJOGLProcessor__sv_instance = 0:i64
# jsig SWTJOGLProcessor__sget_instance -> i64
fn SWTJOGLProcessor__sget_instance ()
    returning i64
    (SWTJOGLProcessor__clinit)
    return (deref SWTJOGLProcessor__sv_instance)
# jsig SWTJOGLProcessor__sset_instance i64 -> i64
fn SWTJOGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (SWTJOGLProcessor__clinit)
    SWTJOGLProcessor__sv_instance = v
    return v
# jsig SWTJOGLProcessor__clinit -> i64
fn SWTJOGLProcessor__clinit ()
    returning i64
    if ((deref SWTJOGLProcessor__sinit) != 0:i64)
        return 0:i64
    SWTJOGLProcessor__sinit = 1:i64
    (Object__clinit)
    SWTJOGLProcessor__sv_instance = (SWTJOGLProcessor__new_0)
    return 0:i64
# jsig SWTJOGLProcessor__initFields i64 -> i64
fn SWTJOGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (SWTJOGLProcessor__uset_glHolder this (SWTJOGLProcessor_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTJOGLProcessor__init_0 i64 -> i64
fn SWTJOGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SWTJOGLProcessor__initFields this)
# jsig SWTJOGLProcessor__new_0 -> i64
fn SWTJOGLProcessor__new_0 ()
    returning i64
    (SWTJOGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SWTJOGLProcessor) (deref jsize_SWTJOGLProcessor))
    (SWTJOGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SWTJOGLProcessor__s_getInstance_0 -> i64
fn SWTJOGLProcessor__s_getInstance_0 ()
    returning i64
    (SWTJOGLProcessor__clinit)
    return (SWTJOGLProcessor__sget_instance)
# jsig SWTJOGLProcessor__m_init_2__pOO__xAny_Any i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_init_2__pOO__xAny_Any (this p_display p_comp)
    returning i64
    let this = (jI this)
    let p_display = (jI p_display)
    let p_comp = (jI p_comp)
    local l_display : i64 = p_display
    local l_comp : i64 = p_comp
    return 0:i64
# jsig SWTJOGLProcessor__m_isHolderCreated_0 i64 -> i64
fn SWTJOGLProcessor__m_isHolderCreated_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_isCreated (SWTJOGLProcessor__uget_glHolder this))
# jsig SWTJOGLProcessor__m_setRenderer_1__pO__xAny i64 i64 -> i64
fn SWTJOGLProcessor__m_setRenderer_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    return 0:i64
# jsig SWTJOGLProcessor__m_isJOGL_0 i64 -> i64
fn SWTJOGLProcessor__m_isJOGL_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_createSurface_0 i64 -> i64
fn SWTJOGLProcessor__m_createSurface_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_onSurfaceCreated_0 i64 -> i64
fn SWTJOGLProcessor__m_onSurfaceCreated_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_onSurfaceChangedForEvent_1__pO__xAny i64 i64 -> i64
fn SWTJOGLProcessor__m_onSurfaceChangedForEvent_1__pO__xAny (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    return 0:i64
# jsig SWTJOGLProcessor__m_onSurfaceChanged_0 i64 -> i64
fn SWTJOGLProcessor__m_onSurfaceChanged_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_onSurfaceChangedWH_2__pII i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_onSurfaceChangedWH_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return 0:i64
# jsig SWTJOGLProcessor__m_addListener_0 i64 -> i64
fn SWTJOGLProcessor__m_addListener_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_addListeners_1__pO__xMIDlet i64 i64 -> i64
fn SWTJOGLProcessor__m_addListeners_1__pO__xMIDlet (this p_midlet)
    returning i64
    let this = (jI this)
    let p_midlet = (jI p_midlet)
    local l_midlet : i64 = p_midlet
    return 0:i64
# jsig SWTJOGLProcessor__m_run_0 i64 -> i64
fn SWTJOGLProcessor__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_clear_0 i64 -> i64
fn SWTJOGLProcessor__m_clear_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor__m_setCustom_3__pIID i64 i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_setCustom_3__pIID (this p_width p_height p_ratio)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_ratio = (jI p_ratio)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_ratio : i64 = p_ratio
    return 0:i64
# jsig SWTJOGLProcessor__m_setRatioProcessor_1__pO__xRatioProcessor i64 i64 -> i64
fn SWTJOGLProcessor__m_setRatioProcessor_1__pO__xRatioProcessor (this p_ratioProcessor)
    returning i64
    let this = (jI this)
    let p_ratioProcessor = (jI p_ratioProcessor)
    local l_ratioProcessor : i64 = p_ratioProcessor
    return 0:i64
# jsig SWTJOGLProcessor__m_charWidth_2__pOC__xFont_char i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_charWidth_2__pOC__xFont_char (this p_font p_ch)
    returning i64
    let this = (jI this)
    let p_font = (jI p_font)
    let p_ch = (jI p_ch)
    local l_font : i64 = p_font
    local l_ch : i64 = p_ch
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTJOGLProcessor__m_charsWidth_4__pOAII__xFont_charA_int_int i64 i64 i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_charsWidth_4__pOAII__xFont_charA_int_int (this p_font p_ch p_offset p_length)
    returning i64
    let this = (jI this)
    let p_font = (jI p_font)
    let p_ch = (jI p_ch)
    let p_offset = (jI p_offset)
    let p_length = (jI p_length)
    local l_font : i64 = p_font
    local l_ch : i64 = p_ch
    local l_offset : i64 = p_offset
    local l_length : i64 = p_length
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTJOGLProcessor__m_stringWidth_2__pOS__xFont_String i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_stringWidth_2__pOS__xFont_String (this p_font p_str)
    returning i64
    let this = (jI this)
    let p_font = (jI p_font)
    let p_str = (jI p_str)
    local l_font : i64 = p_font
    local l_str : i64 = p_str
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SWTJOGLProcessor__m_substringWidth_4__pOSII__xFont_String_int_int i64 i64 i64 i64 i64 -> i64
fn SWTJOGLProcessor__m_substringWidth_4__pOSII__xFont_String_int_int (this p_font p_str p_offset p_len)
    returning i64
    let this = (jI this)
    let p_font = (jI p_font)
    let p_str = (jI p_str)
    let p_offset = (jI p_offset)
    let p_len = (jI p_len)
    local l_font : i64 = p_font
    local l_str : i64 = p_str
    local l_offset : i64 = p_offset
    local l_len : i64 = p_len
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass SWTJOGLProcessor_1 extends GLHolder
# jfield SWTJOGLProcessor_1 jouter
# jouter SWTJOGLProcessor_1 SWTJOGLProcessor
# jsig SWTJOGLProcessor_1__clinit -> i64
fn SWTJOGLProcessor_1__clinit ()
    returning i64
    return 0:i64
# jsig SWTJOGLProcessor_1__initFields i64 -> i64
fn SWTJOGLProcessor_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTJOGLProcessor_1__new_1 i64 -> i64
fn SWTJOGLProcessor_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_SWTJOGLProcessor_1) (deref jsize_SWTJOGLProcessor_1))
    (SWTJOGLProcessor_1__uset_jouter (deref this) p_jouter)
    (GLHolder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SWTJOGLProcessor_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SWTJOGLProcessor_1__m_run_1__pO__xAny i64 i64 -> i64
fn SWTJOGLProcessor_1__m_run_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    return 0:i64

