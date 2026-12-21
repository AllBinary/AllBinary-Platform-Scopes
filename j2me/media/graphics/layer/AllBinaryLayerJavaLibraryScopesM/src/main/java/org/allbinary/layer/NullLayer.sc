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
# jpackage org.allbinary.layer
# jclass NullLayer extends Layer
global NullLayer__sinit = 0:i64
global NullLayer__sv_instance = 0:i64
# jsig NullLayer__sget_instance -> i64
fn NullLayer__sget_instance ()
    returning i64
    (NullLayer__clinit)
    return (deref NullLayer__sv_instance)
# jsig NullLayer__sset_instance i64 -> i64
fn NullLayer__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullLayer__clinit)
    NullLayer__sv_instance = v
    return v
# jsig NullLayer__clinit -> i64
fn NullLayer__clinit ()
    returning i64
    if ((deref NullLayer__sinit) != 0:i64)
        return 0:i64
    NullLayer__sinit = 1:i64
    (Layer__clinit)
    NullLayer__sv_instance = (NullLayer__new_0)
    return 0:i64
# jsig NullLayer__initFields i64 -> i64
fn NullLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullLayer__s_getInstance_0 -> i64
fn NullLayer__s_getInstance_0 ()
    returning i64
    (NullLayer__clinit)
    return (NullLayer__sget_instance)
# jsig NullLayer__init_0 i64 -> i64
fn NullLayer__init_0 (this)
    returning i64
    let this = (jI this)
    (Layer__init_2 this 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullLayer__initFields this)
    return 0:i64
# jsig NullLayer__new_0 -> i64
fn NullLayer__new_0 ()
    returning i64
    (NullLayer__clinit)
    local this : i64 = (jnew (deref jcid_NullLayer) (deref jsize_NullLayer))
    (NullLayer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn NullLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64

