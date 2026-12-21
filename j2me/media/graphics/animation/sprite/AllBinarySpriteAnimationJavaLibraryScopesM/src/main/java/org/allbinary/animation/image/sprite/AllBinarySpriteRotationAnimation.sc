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
# jclass AllBinarySpriteRotationAnimation extends HackRotationSpriteIndexedAnimation
global AllBinarySpriteRotationAnimation__sinit = 0:i64
# jsig AllBinarySpriteRotationAnimation__clinit -> i64
fn AllBinarySpriteRotationAnimation__clinit ()
    returning i64
    if ((deref AllBinarySpriteRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AllBinarySpriteRotationAnimation__sinit = 1:i64
    (HackRotationSpriteIndexedAnimation__clinit)
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__initFields i64 -> i64
fn AllBinarySpriteRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__init_3 i64 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__init_3 (this p_sprite p_image p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_sprite : i64 = p_sprite
    local l_image : i64 = p_image
    local l_animationBehavior : i64 = p_animationBehavior
    (HackRotationSpriteIndexedAnimation__init_4 this (deref l_sprite) (deref l_image) (AngleInfo__s_getInstance_1__hI (jr_i16 (jidiv (jgetf_TOTAL_ANGLE (AngleFactory__s_getInstance_0)) (jm_getRawFrameCount_0 (deref l_sprite))))) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinarySpriteRotationAnimation__initFields this)
    (jm_adjustAngle_1__hU (AllBinarySpriteRotationAnimation__uget_angleInfo this) (jm_getFrame_0 (AllBinarySpriteRotationAnimation__uget_sprite this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__new_3 i64 i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__new_3 (p_sprite p_image p_animationBehavior)
    returning i64
    let p_sprite = (jI p_sprite)
    let p_image = (jI p_image)
    let p_animationBehavior = (jI p_animationBehavior)
    (AllBinarySpriteRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AllBinarySpriteRotationAnimation) (deref jsize_AllBinarySpriteRotationAnimation))
    (AllBinarySpriteRotationAnimation__init_3 (deref this) p_sprite p_image p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinarySpriteRotationAnimation__m_nextRotation_0 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_nextFrame_0 (AllBinarySpriteRotationAnimation__uget_sprite this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hU (AllBinarySpriteRotationAnimation__uget_angleInfo this) (jm_getFrame_0 (AllBinarySpriteRotationAnimation__uget_sprite this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__m_previousRotation_0 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (jm_prevFrame_0 (AllBinarySpriteRotationAnimation__uget_sprite this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hU (AllBinarySpriteRotationAnimation__uget_angleInfo this) (jm_getFrame_0 (AllBinarySpriteRotationAnimation__uget_sprite this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__m_setFrameByDirection_1__pO__xDirection i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_setFrameByDirection_1__pO__xDirection (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    local l_angle : i64 = (jm_getFrameAngle_1__hO__xDirection (AllBinarySpriteRotationAnimation__uget_directionUtil this) (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustFrameToAngle_1__hO__xAngle this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__m_setFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_setFrameToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_adjustFrameToAngle_1__hO__xAngle this (deref l_angle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (jm_setFrame_1__hI (AllBinarySpriteRotationAnimation__uget_sprite this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (AllBinarySpriteRotationAnimation__uget_angleInfo this) (jm_getFrame_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__m_adjustFrameToAngle_1__pO__xAngle i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_adjustFrameToAngle_1__pO__xAngle (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_adjustFrame_1__hI this (jm_getValue_0 (deref l_angle)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinarySpriteRotationAnimation__m_adjustFrame_1__pI i64 i64 -> i64
fn AllBinarySpriteRotationAnimation__m_adjustFrame_1__pI (this p_angle)
    returning i64
    let this = (jI this)
    let p_angle = (jI p_angle)
    local l_angle : i64 = p_angle
    (jm_setFrame_1__hI this (jm_getFrameForAngle_2__hII (AllBinarySpriteRotationAnimation__uget_frameUtil this) (deref l_angle) (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (AllBinarySpriteRotationAnimation__uget_angleInfo this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

