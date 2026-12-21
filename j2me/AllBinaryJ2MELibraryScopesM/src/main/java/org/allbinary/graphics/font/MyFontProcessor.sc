#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.graphics.font
# jclass MyFontProcessor extends Object
global MyFontProcessor__sinit = 0:i64
global MyFontProcessor__sv_instance = 0:i64
# jsig MyFontProcessor__sget_instance -> i64
fn MyFontProcessor__sget_instance ()
    returning i64
    (MyFontProcessor__clinit)
    return (deref MyFontProcessor__sv_instance)
# jsig MyFontProcessor__sset_instance i64 -> i64
fn MyFontProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (MyFontProcessor__clinit)
    MyFontProcessor__sv_instance = v
    return v
# jsig MyFontProcessor__clinit -> i64
fn MyFontProcessor__clinit ()
    returning i64
    if ((deref MyFontProcessor__sinit) != 0:i64)
        return 0:i64
    MyFontProcessor__sinit = 1:i64
    (Object__clinit)
    MyFontProcessor__sv_instance = (MyFontProcessor__new_0)
    return 0:i64
# jsig MyFontProcessor__initFields i64 -> i64
fn MyFontProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MyFontProcessor__init_0 i64 -> i64
fn MyFontProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MyFontProcessor__initFields this)
# jsig MyFontProcessor__new_0 -> i64
fn MyFontProcessor__new_0 ()
    returning i64
    (MyFontProcessor__clinit)
    local this : i64 = (jnew (deref jcid_MyFontProcessor) (deref jsize_MyFontProcessor))
    (MyFontProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyFontProcessor__s_defaultCharWidth_1__pO i64 -> i64
fn MyFontProcessor__s_defaultCharWidth_1__pO (p_font)
    returning i64
    let p_font = (jI p_font)
    (MyFontProcessor__clinit)
    local l_font : i64 = p_font
    return (jm_charWidth_1__hC (deref l_font) 67:i64)
# jsig MyFontProcessor__s_defaultStringWidth_2__pOI i64 i64 -> i64
fn MyFontProcessor__s_defaultStringWidth_2__pOI (p_font p_size)
    returning i64
    let p_font = (jI p_font)
    let p_size = (jI p_size)
    (MyFontProcessor__clinit)
    local l_font : i64 = p_font
    local l_size : i64 = p_size
    return (ji ((MyFontProcessor__s_defaultCharWidth_1__hO__xFont (deref l_font)) * (deref l_size)))
# jsig MyFontProcessor__s_getInstance_0 -> i64
fn MyFontProcessor__s_getInstance_0 ()
    returning i64
    (MyFontProcessor__clinit)
    return (MyFontProcessor__sget_instance)
# jsig MyFontProcessor__m_process_1__pO__xGraphics i64 i64 -> i64
fn MyFontProcessor__m_process_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

