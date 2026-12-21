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
# jpackage org.allbinary.animation.image
# jclass AdjustedImageArrayRotationAnimation extends ImageArrayRotationAnimation
# jfield AdjustedImageArrayRotationAnimation dx dy
global AdjustedImageArrayRotationAnimation__sinit = 0:i64
# jsig AdjustedImageArrayRotationAnimation__clinit -> i64
fn AdjustedImageArrayRotationAnimation__clinit ()
    returning i64
    if ((deref AdjustedImageArrayRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AdjustedImageArrayRotationAnimation__sinit = 1:i64
    (ImageArrayRotationAnimation__clinit)
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__initFields i64 -> i64
fn AdjustedImageArrayRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__s_createAdjustedImageArrayRotationAnimationInfo_2__pOO i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__s_createAdjustedImageArrayRotationAnimationInfo_2__pOO (p_anyType p_animationBehavior)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedImageArrayRotationAnimation__clinit)
    local l_anyType : i64 = p_anyType
    local l_animationBehavior : i64 = p_animationBehavior
    local l_imageRotationAnimationInfo : i64 = (deref l_anyType)
    return (AdjustedImageArrayRotationAnimation__new_6 (jm_getImageArray_0 (deref l_imageRotationAnimationInfo)) (jm_getAngleInfoP_0 (deref l_imageRotationAnimationInfo)) (jm_getTotalAngle_0 (deref l_imageRotationAnimationInfo)) (jm_getDx_0 (deref l_imageRotationAnimationInfo)) (jm_getDy_0 (deref l_imageRotationAnimationInfo)) (deref l_animationBehavior))
# jsig AdjustedImageArrayRotationAnimation__s_createAnimation_4__pAOIO i64 i64 i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__s_createAnimation_4__pAOIO (p_imageArray p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedImageArrayRotationAnimation__clinit)
    local l_imageArray : i64 = p_imageArray
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_animationBehavior : i64 = p_animationBehavior
    return (AdjustedImageArrayRotationAnimation__new_6 (deref l_imageArray) (deref l_angleInfo) (deref l_totalAngle) (ji (0:i64 - (jishr (jm_getWidth_0 (jr_aget (deref l_imageArray) 0:i64)) 2:i64))) (ji (0:i64 - (jishr (jm_getHeight_0 (jr_aget (deref l_imageArray) 0:i64)) 2:i64))) (deref l_animationBehavior))
# jsig AdjustedImageArrayRotationAnimation__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__init_6 (this p_imageArray p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_imageArray : i64 = p_imageArray
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageArrayRotationAnimation__init_4 this (deref l_imageArray) (deref l_angleInfo) (deref l_totalAngle) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdjustedImageArrayRotationAnimation__initFields this)
    (jm_init_2__hII this (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__new_6 (p_imageArray p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_animationBehavior = (jI p_animationBehavior)
    (AdjustedImageArrayRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AdjustedImageArrayRotationAnimation) (deref jsize_AdjustedImageArrayRotationAnimation))
    (AdjustedImageArrayRotationAnimation__init_6 (deref this) p_imageArray p_angleInfo p_totalAngle p_dx p_dy p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdjustedImageArrayRotationAnimation__m_init_2__pII i64 i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__m_init_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jm_setDx_1__hI this (deref l_dx))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDy_1__hI this (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (ImageArrayRotationAnimation__m_paintXY_3__hOII__xGraphics_int_int this (deref l_graphics) (ji ((deref l_x) + (AdjustedImageArrayRotationAnimation__uget_dx this))) (ji ((deref l_y) + (AdjustedImageArrayRotationAnimation__uget_dy this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__m_setDx_1__pI i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (AdjustedImageArrayRotationAnimation__uset_dx this (deref l_dx))
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__m_getDx_0 i64 -> i64
fn AdjustedImageArrayRotationAnimation__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustedImageArrayRotationAnimation__uget_dx this)
# jsig AdjustedImageArrayRotationAnimation__m_setDy_1__pI i64 i64 -> i64
fn AdjustedImageArrayRotationAnimation__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (AdjustedImageArrayRotationAnimation__uset_dy this (deref l_dy))
    return 0:i64
# jsig AdjustedImageArrayRotationAnimation__m_getDy_0 i64 -> i64
fn AdjustedImageArrayRotationAnimation__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (AdjustedImageArrayRotationAnimation__uget_dy this)

