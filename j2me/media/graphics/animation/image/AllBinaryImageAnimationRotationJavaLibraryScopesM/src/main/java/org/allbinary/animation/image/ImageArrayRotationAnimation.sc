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
# jclass ImageArrayRotationAnimation extends ImageArrayBaseRotationAnimation
# jfield ImageArrayRotationAnimation expectedTotalFrames
global ImageArrayRotationAnimation__sinit = 0:i64
# jsig ImageArrayRotationAnimation__clinit -> i64
fn ImageArrayRotationAnimation__clinit ()
    returning i64
    if ((deref ImageArrayRotationAnimation__sinit) != 0:i64)
        return 0:i64
    ImageArrayRotationAnimation__sinit = 1:i64
    (ImageArrayBaseRotationAnimation__clinit)
    return 0:i64
# jsig ImageArrayRotationAnimation__initFields i64 -> i64
fn ImageArrayRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageArrayRotationAnimation__s_createAnimation_2__pOO i64 i64 -> i64
fn ImageArrayRotationAnimation__s_createAnimation_2__pOO (p_anyType p_animationBehavior)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageArrayRotationAnimation__clinit)
    local l_anyType : i64 = p_anyType
    local l_animationBehavior : i64 = p_animationBehavior
    local l_imageRotationAnimationInfo : i64 = (deref l_anyType)
    return (ImageArrayRotationAnimation__new_4 (jm_getImageArray_0 (deref l_imageRotationAnimationInfo)) (jm_getAngleInfoP_0 (deref l_imageRotationAnimationInfo)) (jm_getTotalAngle_0 (deref l_imageRotationAnimationInfo)) (deref l_animationBehavior))
# jsig ImageArrayRotationAnimation__init_4 i64 i64 i64 i64 i64 -> i64
fn ImageArrayRotationAnimation__init_4 (this p_imageArray p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_imageArray : i64 = p_imageArray
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageArrayBaseRotationAnimation__init_3 this (deref l_imageArray) (deref l_angleInfo) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageArrayRotationAnimation__initFields this)
    (jm_initImageArray_3__hAOI__xImageA_AngleInfo_int this (deref l_imageArray) (deref l_angleInfo) (deref l_totalAngle))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageArrayRotationAnimation__new_4 i64 i64 i64 i64 -> i64
fn ImageArrayRotationAnimation__new_4 (p_imageArray p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_imageArray = (jI p_imageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (ImageArrayRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_ImageArrayRotationAnimation) (deref jsize_ImageArrayRotationAnimation))
    (ImageArrayRotationAnimation__init_4 (deref this) p_imageArray p_angleInfo p_totalAngle p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageArrayRotationAnimation__m_initImageArray_3__pAOI__xImageA_AngleInfo_int i64 i64 i64 i64 -> i64
fn ImageArrayRotationAnimation__m_initImageArray_3__pAOI__xImageA_AngleInfo_int (this p_imageArray p_angleInfo p_totalAngle)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    local l_imageArray : i64 = p_imageArray
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    (ImageArrayRotationAnimation__uset_expectedTotalFrames this (jidiv (deref l_totalAngle) (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (ImageArrayRotationAnimation__uget_angleInfo this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (ImageArrayRotationAnimation__uget_angleInfo this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((ImageArrayRotationAnimation__uget_expectedTotalFrames this) != (jm_getSize_0 this))))
        (jthrow (Exception__new_1 (jr_str "Wrong Number of Frames")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageArrayRotationAnimation__m_setImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageArrayRotationAnimation__m_setImageArray_1__pA__xImageA (this p_imageArray)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    local l_imageArray : i64 = p_imageArray
    (ImageArrayBaseRotationAnimation__m_setImageArray_1__hA__xImageA this (deref l_imageArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (ImageArrayRotationAnimation__uget_angleInfo this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

