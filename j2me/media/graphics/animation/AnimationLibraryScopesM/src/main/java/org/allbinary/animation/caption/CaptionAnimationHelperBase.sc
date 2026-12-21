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
# jpackage org.allbinary.animation.caption
# jclass CaptionAnimationHelperBase extends Animation
global CaptionAnimationHelperBase__sinit = 0:i64
global CaptionAnimationHelperBase__sv_INSTANCE = 0:i64
# jsig CaptionAnimationHelperBase__sget_INSTANCE -> i64
fn CaptionAnimationHelperBase__sget_INSTANCE ()
    returning i64
    (CaptionAnimationHelperBase__clinit)
    return (deref CaptionAnimationHelperBase__sv_INSTANCE)
# jsig CaptionAnimationHelperBase__sset_INSTANCE i64 -> i64
fn CaptionAnimationHelperBase__sset_INSTANCE (v)
    returning i64
    let v = (jI v)
    (CaptionAnimationHelperBase__clinit)
    CaptionAnimationHelperBase__sv_INSTANCE = v
    return v
# jsig CaptionAnimationHelperBase__clinit -> i64
fn CaptionAnimationHelperBase__clinit ()
    returning i64
    if ((deref CaptionAnimationHelperBase__sinit) != 0:i64)
        return 0:i64
    CaptionAnimationHelperBase__sinit = 1:i64
    (Animation__clinit)
    CaptionAnimationHelperBase__sv_INSTANCE = (CaptionAnimationHelperBase__new_0)
    return 0:i64
# jsig CaptionAnimationHelperBase__initFields i64 -> i64
fn CaptionAnimationHelperBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionAnimationHelperBase__init_0 i64 -> i64
fn CaptionAnimationHelperBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Animation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CaptionAnimationHelperBase__initFields this)
# jsig CaptionAnimationHelperBase__new_0 -> i64
fn CaptionAnimationHelperBase__new_0 ()
    returning i64
    (CaptionAnimationHelperBase__clinit)
    local this : i64 = (jnew (deref jcid_CaptionAnimationHelperBase) (deref jsize_CaptionAnimationHelperBase))
    (CaptionAnimationHelperBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CaptionAnimationHelperBase__m_isShowing_0 i64 -> i64
fn CaptionAnimationHelperBase__m_isShowing_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionAnimationHelperBase__m_tick_0 i64 -> i64
fn CaptionAnimationHelperBase__m_tick_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CaptionAnimationHelperBase__m_update_2__pSO__xString_BasicColor i64 i64 i64 -> i64
fn CaptionAnimationHelperBase__m_update_2__pSO__xString_BasicColor (this p_message p_basicColor)
    returning i64
    let this = (jI this)
    let p_message = (jI p_message)
    let p_basicColor = (jI p_basicColor)
    local l_message : i64 = p_message
    local l_basicColor : i64 = p_basicColor
    return 0:i64
# jsig CaptionAnimationHelperBase__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn CaptionAnimationHelperBase__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64

