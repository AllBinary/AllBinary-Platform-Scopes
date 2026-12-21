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
# jpackage org.allbinary.animation
# jclass NullIndexedAnimationInner extends NullIndexedAnimation
global NullIndexedAnimationInner__sinit = 0:i64
# jsig NullIndexedAnimationInner__clinit -> i64
fn NullIndexedAnimationInner__clinit ()
    returning i64
    if ((deref NullIndexedAnimationInner__sinit) != 0:i64)
        return 0:i64
    NullIndexedAnimationInner__sinit = 1:i64
    (NullIndexedAnimation__clinit)
    return 0:i64
# jsig NullIndexedAnimationInner__initFields i64 -> i64
fn NullIndexedAnimationInner__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullIndexedAnimationInner__init_0 i64 -> i64
fn NullIndexedAnimationInner__init_0 (this)
    returning i64
    let this = (jI this)
    (NullIndexedAnimation__init_1 this (IndexedAnimationBehavior__new_2 1:i64 250:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullIndexedAnimationInner__initFields this)
    return 0:i64
# jsig NullIndexedAnimationInner__new_0 -> i64
fn NullIndexedAnimationInner__new_0 ()
    returning i64
    (NullIndexedAnimationInner__clinit)
    local this : i64 = (jnew (deref jcid_NullIndexedAnimationInner) (deref jsize_NullIndexedAnimationInner))
    (NullIndexedAnimationInner__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullIndexedAnimationInner__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn NullIndexedAnimationInner__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64

