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
# jclass ImageArrayRotationAnimationInfo extends Object
# jfield ImageArrayRotationAnimationInfo imageArray angleIncrement totalAngle dx dy
global ImageArrayRotationAnimationInfo__sinit = 0:i64
# jsig ImageArrayRotationAnimationInfo__clinit -> i64
fn ImageArrayRotationAnimationInfo__clinit ()
    returning i64
    if ((deref ImageArrayRotationAnimationInfo__sinit) != 0:i64)
        return 0:i64
    ImageArrayRotationAnimationInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__initFields i64 -> i64
fn ImageArrayRotationAnimationInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn ImageArrayRotationAnimationInfo__init_5 (this p_imageArray p_angleIncrement p_totalAngle p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_imageArray : i64 = p_imageArray
    local l_angleIncrement : i64 = p_angleIncrement
    local l_totalAngle : i64 = p_totalAngle
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayRotationAnimationInfo__initFields this)
    (ImageArrayRotationAnimationInfo__uset_imageArray this (deref l_imageArray))
    (ImageArrayRotationAnimationInfo__uset_angleIncrement this (deref l_angleIncrement))
    (ImageArrayRotationAnimationInfo__uset_totalAngle this (deref l_totalAngle))
    (ImageArrayRotationAnimationInfo__uset_dx this (deref l_dx))
    (ImageArrayRotationAnimationInfo__uset_dy this (deref l_dy))
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__new_5 i64 i64 i64 i64 i64 -> i64
fn ImageArrayRotationAnimationInfo__new_5 (p_imageArray p_angleIncrement p_totalAngle p_dx p_dy)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_angleIncrement = (jI p_angleIncrement)
    let p_totalAngle = (jI p_totalAngle)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    (ImageArrayRotationAnimationInfo__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayRotationAnimationInfo) (deref jsize_ImageArrayRotationAnimationInfo))
    (ImageArrayRotationAnimationInfo__init_5 (deref this) p_imageArray p_angleIncrement p_totalAngle p_dx p_dy)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayRotationAnimationInfo__m_setImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_setImageArray_1__pA__xImageA (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (ImageArrayRotationAnimationInfo__uset_imageArray this (deref l_imageArray))
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__m_getImageArray_0 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_getImageArray_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArrayRotationAnimationInfo__uget_imageArray this)
# jsig ImageArrayRotationAnimationInfo__m_getAngleInfoP_0 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_getAngleInfoP_0 (this)
    returning i64
    let this = (jI this)
    return (AngleInfo__s_getInstance_1__hI (jr_i16 (ImageArrayRotationAnimationInfo__uget_angleIncrement this)))
# jsig ImageArrayRotationAnimationInfo__m_setTotalAngle_1__pI i64 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_setTotalAngle_1__pI (this p_totalAngle)
    returning i64
    let this = (jI this)
    let p_totalAngle = (jI p_totalAngle)
    local l_totalAngle : i64 = p_totalAngle
    (ImageArrayRotationAnimationInfo__uset_totalAngle this (deref l_totalAngle))
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__m_getTotalAngle_0 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_getTotalAngle_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArrayRotationAnimationInfo__uget_totalAngle this)
# jsig ImageArrayRotationAnimationInfo__m_setDx_1__pI i64 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_setDx_1__pI (this p_dx)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    local l_dx : i64 = p_dx
    (ImageArrayRotationAnimationInfo__uset_dx this (deref l_dx))
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__m_getDx_0 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_getDx_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArrayRotationAnimationInfo__uget_dx this)
# jsig ImageArrayRotationAnimationInfo__m_setDy_1__pI i64 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_setDy_1__pI (this p_dy)
    returning i64
    let this = (jI this)
    let p_dy = (jI p_dy)
    local l_dy : i64 = p_dy
    (ImageArrayRotationAnimationInfo__uset_dy this (deref l_dy))
    return 0:i64
# jsig ImageArrayRotationAnimationInfo__m_getDy_0 i64 -> i64
fn ImageArrayRotationAnimationInfo__m_getDy_0 (this)
    returning i64
    let this = (jI this)
    return (ImageArrayRotationAnimationInfo__uget_dy this)

