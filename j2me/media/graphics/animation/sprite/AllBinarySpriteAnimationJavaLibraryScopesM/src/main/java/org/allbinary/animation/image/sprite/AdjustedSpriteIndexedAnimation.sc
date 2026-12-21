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
# jpackage org.allbinary.animation.image.sprite
# jclass AdjustedSpriteIndexedAnimation extends SpriteIndexedAnimation
# jfield AdjustedSpriteIndexedAnimation dx dy
global AdjustedSpriteIndexedAnimation__sinit = 0:i64
# jsig AdjustedSpriteIndexedAnimation__clinit -> i64
fn AdjustedSpriteIndexedAnimation__clinit ()
    returning i64
    if ((deref AdjustedSpriteIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedSpriteIndexedAnimation__sinit = 1:i64
    (SpriteIndexedAnimation__clinit)
    return 0:i64
# jsig AdjustedSpriteIndexedAnimation__initFields i64 -> i64
fn AdjustedSpriteIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedSpriteIndexedAnimation__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedSpriteIndexedAnimation__init_6 (this p_sprite p_image p_basicColorArray p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_sprite : i64 = p_sprite
    local l_image : i64 = p_image
    local l_basicColorArray : i64 = p_basicColorArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (SpriteIndexedAnimation__init_4 this (deref l_sprite) (deref l_image) (deref l_basicColorArray) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedSpriteIndexedAnimation__initFields this)
    (AdjustedSpriteIndexedAnimation__uset_dx this (deref l_dx))
    (AdjustedSpriteIndexedAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedSpriteIndexedAnimation__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedSpriteIndexedAnimation__new_6 (p_sprite p_image p_basicColorArray p_dx p_dy p_animationBehavior)
    returning i64
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_basicColorArray = (jI p_basicColorArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedSpriteIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedSpriteIndexedAnimation) (deref jsize_AdjustedSpriteIndexedAnimation))
    (AdjustedSpriteIndexedAnimation__init_6 (deref this) p_sprite p_image p_basicColorArray p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedSpriteIndexedAnimation__m_paintFrame_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn AdjustedSpriteIndexedAnimation__m_paintFrame_4__pOIII__xGraphics_int_int_int (this p_graphics p_frame p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_frame = (jI p_frame)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_frame : i64 = p_frame
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setFrame_1__hI this (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPosition_2__hII (AdjustedSpriteIndexedAnimation__uget_sprite this) (ji ((deref l_x) + (AdjustedSpriteIndexedAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedSpriteIndexedAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteIndexedAnimation__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedSpriteIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedSpriteIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_g p_x p_y)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_g : i64 = p_g
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setPosition_2__hII (AdjustedSpriteIndexedAnimation__uget_sprite this) (ji ((deref l_x) + (AdjustedSpriteIndexedAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedSpriteIndexedAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteIndexedAnimation__m_paint_1__hO__xGraphics this (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedSpriteIndexedAnimation__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AdjustedSpriteIndexedAnimation__m_paint_1__pO__xGraphics (this p_g)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    local l_g : i64 = p_g
    (jm_setPosition_2__hII (AdjustedSpriteIndexedAnimation__uget_sprite this) (AdjustedSpriteIndexedAnimation__uget_dx this) (AdjustedSpriteIndexedAnimation__uget_dy this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteIndexedAnimation__m_paint_1__hO__xGraphics this (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

