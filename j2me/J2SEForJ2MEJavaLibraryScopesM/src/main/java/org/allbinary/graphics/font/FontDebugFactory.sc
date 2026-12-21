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
# jpackage org.allbinary.graphics.font
# jclass FontDebugFactory extends Object
global FontDebugFactory__sinit = 0:i64
global FontDebugFactory__sv_instance = 0:i64
# jsig FontDebugFactory__sget_instance -> i64
fn FontDebugFactory__sget_instance ()
    returning i64
    (FontDebugFactory__clinit)
    return (deref FontDebugFactory__sv_instance)
# jsig FontDebugFactory__sset_instance i64 -> i64
fn FontDebugFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (FontDebugFactory__clinit)
    FontDebugFactory__sv_instance = v
    return v
# jsig FontDebugFactory__clinit -> i64
fn FontDebugFactory__clinit ()
    returning i64
    if ((deref FontDebugFactory__sinit) != 0:i64)
        return 0:i64
    FontDebugFactory__sinit = 1:i64
    (Object__clinit)
    FontDebugFactory__sv_instance = (FontDebugFactory__new_0)
    return 0:i64
# jsig FontDebugFactory__initFields i64 -> i64
fn FontDebugFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FontDebugFactory__init_0 i64 -> i64
fn FontDebugFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FontDebugFactory__initFields this)
# jsig FontDebugFactory__new_0 -> i64
fn FontDebugFactory__new_0 ()
    returning i64
    (FontDebugFactory__clinit)
    local this : i64 = (jnew (deref jcid_FontDebugFactory) (deref jsize_FontDebugFactory))
    (FontDebugFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FontDebugFactory__s_getInstance_0 -> i64
fn FontDebugFactory__s_getInstance_0 ()
    returning i64
    (FontDebugFactory__clinit)
    return (FontDebugFactory__sget_instance)
# jsig FontDebugFactory__m_setFont_2__pOO__xFont_Graphics i64 i64 i64 -> i64
fn FontDebugFactory__m_setFont_2__pOO__xFont_Graphics (this p_font p_graphics)
    returning i64
    let this = (jI this)
    let p_font = (jI p_font)
    let p_graphics = (jI p_graphics)
    local l_font : i64 = p_font
    local l_graphics : i64 = p_graphics
    (jm_setFont_1__hO__xFont (deref l_graphics) (deref l_font))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

