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
# jpackage org.allbinary.graphics.paint
# jclass AnimationCompositePaintable extends InitUpdatePaintable
# jfield AnimationCompositePaintable animationInterface
global AnimationCompositePaintable__sinit = 0:i64
# jsig AnimationCompositePaintable__clinit -> i64
fn AnimationCompositePaintable__clinit ()
    returning i64
    if ((deref AnimationCompositePaintable__sinit) != 0:i64)
        return 0:i64
    AnimationCompositePaintable__sinit = 1:i64
    (InitUpdatePaintable__clinit)
    return 0:i64
# jsig AnimationCompositePaintable__initFields i64 -> i64
fn AnimationCompositePaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationCompositePaintable__init_1 i64 i64 -> i64
fn AnimationCompositePaintable__init_1 (this p_animationInterface)
    returning i64
    let this = (jI this)
    let p_animationInterface = (jI p_animationInterface)
    local l_animationInterface : i64 = p_animationInterface
    (InitUpdatePaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationCompositePaintable__initFields this)
    (AnimationCompositePaintable__uset_animationInterface this (deref l_animationInterface))
    return 0:i64
# jsig AnimationCompositePaintable__new_1 i64 -> i64
fn AnimationCompositePaintable__new_1 (p_animationInterface)
    returning i64
    let p_animationInterface = (jI p_animationInterface)
    (AnimationCompositePaintable__clinit)
    local this : i64 = (jnew (deref jcid_AnimationCompositePaintable) (deref jsize_AnimationCompositePaintable))
    (AnimationCompositePaintable__init_1 (deref this) p_animationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationCompositePaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AnimationCompositePaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintXY_3__hOII__xGraphics_int_int (AnimationCompositePaintable__uget_animationInterface this) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AnimationCompositePaintable__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn AnimationCompositePaintable__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (AnimationCompositePaintable__uget_animationInterface this) (deref l_graphics) 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

