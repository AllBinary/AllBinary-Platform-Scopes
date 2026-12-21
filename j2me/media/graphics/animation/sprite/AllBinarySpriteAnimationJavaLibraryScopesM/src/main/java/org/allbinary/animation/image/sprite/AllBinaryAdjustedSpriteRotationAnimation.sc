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
# jclass AllBinaryAdjustedSpriteRotationAnimation extends AllBinarySpriteRotationAnimation
# jfield AllBinaryAdjustedSpriteRotationAnimation dx dy
global AllBinaryAdjustedSpriteRotationAnimation__sinit = 0:i64
# jsig AllBinaryAdjustedSpriteRotationAnimation__clinit -> i64
fn AllBinaryAdjustedSpriteRotationAnimation__clinit ()
    returning i64
    if ((deref AllBinaryAdjustedSpriteRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AllBinaryAdjustedSpriteRotationAnimation__sinit = 1:i64
    (AllBinarySpriteRotationAnimation__clinit)
    return 0:i64
# jsig AllBinaryAdjustedSpriteRotationAnimation__initFields i64 -> i64
fn AllBinaryAdjustedSpriteRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryAdjustedSpriteRotationAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAdjustedSpriteRotationAnimation__init_5 (this p_sprite p_image p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_sprite : i64 = p_sprite
    local l_image : i64 = p_image
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (AllBinarySpriteRotationAnimation__init_3 this (deref l_sprite) (deref l_image) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryAdjustedSpriteRotationAnimation__initFields this)
    (AllBinaryAdjustedSpriteRotationAnimation__uset_dx this (deref l_dx))
    (AllBinaryAdjustedSpriteRotationAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AllBinaryAdjustedSpriteRotationAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryAdjustedSpriteRotationAnimation__new_5 (p_sprite p_image p_dx p_dy p_animationBehavior)
    returning i64
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AllBinaryAdjustedSpriteRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryAdjustedSpriteRotationAnimation) (deref jsize_AllBinaryAdjustedSpriteRotationAnimation))
    (AllBinaryAdjustedSpriteRotationAnimation__init_5 (deref this) p_sprite p_image p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryAdjustedSpriteRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AllBinaryAdjustedSpriteRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_g p_x p_y)
    returning i64
    let this = (jI this)
    let p_g = (jI p_g)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_g : i64 = p_g
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_setPosition_2__hII (AllBinaryAdjustedSpriteRotationAnimation__uget_sprite this) (ji ((deref l_x) + (AllBinaryAdjustedSpriteRotationAnimation__uget_dx this))) (ji ((deref l_y) + (AllBinaryAdjustedSpriteRotationAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics this (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

