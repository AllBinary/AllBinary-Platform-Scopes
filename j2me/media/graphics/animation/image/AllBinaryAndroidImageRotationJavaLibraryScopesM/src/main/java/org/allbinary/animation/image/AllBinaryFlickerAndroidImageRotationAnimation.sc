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
# jclass AllBinaryFlickerAndroidImageRotationAnimation extends ImageBaseRotationAnimation
# jfield AllBinaryFlickerAndroidImageRotationAnimation imageModifierUtil androidImageUtil matrix halfWidth halfHeight increment originalImage
global AllBinaryFlickerAndroidImageRotationAnimation__sinit = 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__clinit -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__clinit ()
    returning i64
    if ((deref AllBinaryFlickerAndroidImageRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AllBinaryFlickerAndroidImageRotationAnimation__sinit = 1:i64
    (ImageBaseRotationAnimation__clinit)
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__initFields i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_imageModifierUtil this (ImageModifierUtil__s_getInstanceOrCreate_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_androidImageUtil this (AndroidImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_matrix this (Matrix__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__init_5 (this p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_angleInfo : i64 = p_angleInfo
    local l_totalAngle : i64 = p_totalAngle
    local l_animationBehavior : i64 = p_animationBehavior
    (ImageBaseRotationAnimation__init_4 this (deref l_image) (deref l_angleInfo) (deref l_totalAngle) (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimation__initFields this)
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_originalImage this (deref l_originalImage))
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_halfWidth this (jishr (jm_getWidth_0 (deref l_image)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_halfHeight this (jishr (jm_getHeight_0 (deref l_image)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryFlickerAndroidImageRotationAnimation__uset_increment this (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (AllBinaryFlickerAndroidImageRotationAnimation__uget_angleInfo this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__new_5 (p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (AllBinaryFlickerAndroidImageRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryFlickerAndroidImageRotationAnimation) (deref jsize_AllBinaryFlickerAndroidImageRotationAnimation))
    (AllBinaryFlickerAndroidImageRotationAnimation__init_5 (deref this) p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getBasicColorP_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getBasicColorP_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        (jm_setColor_4__hOUIO (AllBinaryFlickerAndroidImageRotationAnimation__uget_imageModifierUtil this) (AllBinaryFlickerAndroidImageRotationAnimation__uget_originalImage this) (jm_getImage_0 this) 0:i64 (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_setRotate_3__hDDD (AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix this) (jd 0.0:f64) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    local l_changed : i64 = 0:i64
    if (jt (jb ((AllBinaryFlickerAndroidImageRotationAnimation__uget_alphaP this) != (deref l_alpha))))
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_setAlpha_1__hI this (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_4__hOUIU (AllBinaryFlickerAndroidImageRotationAnimation__uget_imageModifierUtil this) (AllBinaryFlickerAndroidImageRotationAnimation__uget_originalImage this) (jm_getImage_0 this) 0:i64 (AllBinaryFlickerAndroidImageRotationAnimation__uget_alphaP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_setRotate_3__hDDD (AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix this) (jd 0.0:f64) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_nextRotation_0 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_nextRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRotate_3__hDDD (AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix this) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_increment this))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_previousRotation_0 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_previousRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRotate_3__hDDD (AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix this) (jd2f (jl2d (ji (0:i64 - (AllBinaryFlickerAndroidImageRotationAnimation__uget_increment this))))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_updateImage_0 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_updateImage_0 (this)
    returning i64
    let this = (jI this)
    (jm_rotate_4__hUOOU (AllBinaryFlickerAndroidImageRotationAnimation__uget_androidImageUtil this) (jm_getImage_0 this) (AllBinaryFlickerAndroidImageRotationAnimation__uget_originalImage this) (AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix this) (jgetf_paint (AllBinaryFlickerAndroidImageRotationAnimation__uget_imageModifierUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryFlickerAndroidImageRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn AllBinaryFlickerAndroidImageRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_currentFrame : i64 = (jm_getIndex_0 (AllBinaryFlickerAndroidImageRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setIndex_1__hI (AllBinaryFlickerAndroidImageRotationAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newFrame : i64 = (jm_getIndex_0 (AllBinaryFlickerAndroidImageRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (AllBinaryFlickerAndroidImageRotationAnimation__uget_angleInfo this) (deref l_newFrame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRotate_3__hDDD (AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix this) (jd2f (jd ((jf (jd2f (jl2d (ji ((deref l_newFrame) - (deref l_currentFrame)))))) * (jf (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_increment this))))))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

