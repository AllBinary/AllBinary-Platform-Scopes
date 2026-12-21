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
# jclass AllBinaryNoFlickerAndroidImageRotationAnimation extends ImageBaseRotationAnimation
# jfield AllBinaryNoFlickerAndroidImageRotationAnimation imageModifierUtil androidImageUtil matrix halfWidth halfHeight increment originalImage twoImages imageToShow bufferedImageIndex
global AllBinaryNoFlickerAndroidImageRotationAnimation__sinit = 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__clinit -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__clinit ()
    returning i64
    if ((deref AllBinaryNoFlickerAndroidImageRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AllBinaryNoFlickerAndroidImageRotationAnimation__sinit = 1:i64
    (ImageBaseRotationAnimation__clinit)
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__initFields i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_imageModifierUtil this (ImageModifierUtil__s_getInstanceOrCreate_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_androidImageUtil this (AndroidImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_matrix this (Matrix__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_twoImages this (jr_newArray 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__init_5 (this p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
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
    (AllBinaryNoFlickerAndroidImageRotationAnimation__initFields this)
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_originalImage this (deref l_originalImage))
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_halfWidth this (jishr (jm_getWidth_0 (deref l_image)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_halfHeight this (jishr (jm_getHeight_0 (deref l_image)) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_increment this (jm_getAngleIncrement_0 (jm_getAngleIncrementInfo_0 (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_angleInfo this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_imageToShow this (deref l_image))
    (jr_aset (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages this) 0:i64 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages this) 1:i64 (jm_createImage_1__hO__xImage (ImageCopyUtil__s_getInstance_0) (deref l_image)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__new_5 (p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (AllBinaryNoFlickerAndroidImageRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryNoFlickerAndroidImageRotationAnimation) (deref jsize_AllBinaryNoFlickerAndroidImageRotationAnimation))
    (AllBinaryNoFlickerAndroidImageRotationAnimation__init_5 (deref this) p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getBasicColorP_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getBasicColorP_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        (jm_setColor_4__hOOIO (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageModifierUtil this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_originalImage this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageToShow this) 0:i64 (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_setRotate_3__hDDD (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix this) (jd 0.0:f64) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    local l_changed : i64 = 0:i64
    if (jt (jb ((AllBinaryNoFlickerAndroidImageRotationAnimation__uget_alphaP this) != (deref l_alpha))))
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_setAlpha_1__hI this (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_4__hOOIU (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageModifierUtil this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_originalImage this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageToShow this) 0:i64 (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_alphaP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (jm_setRotate_3__hDDD (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix this) (jd 0.0:f64) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_nextRotation_0 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_nextRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRotate_3__hDDD (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix this) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_increment this))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_previousRotation_0 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_previousRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRotate_3__hDDD (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix this) (jd2f (jl2d (ji (0:i64 - (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_increment this))))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_updateImage_0 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_updateImage_0 (this)
    returning i64
    let this = (jI this)
    (jm_rotate_4__hOOOU (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_androidImageUtil this) (jr_aget (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_bufferedImageIndex this)) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_originalImage this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix this) (jgetf_paint (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageModifierUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_swap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_currentFrame : i64 = (jm_getIndex_0 (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setIndex_1__hI (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_circularIndexUtil this) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newFrame : i64 = (jm_getIndex_0 (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_adjustAngle_1__hI (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_angleInfo this) (deref l_newFrame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setRotate_3__hDDD (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix this) (jd2f (jd ((jf (jd2f (jl2d (ji ((deref l_newFrame) - (deref l_currentFrame)))))) * (jf (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_increment this))))))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth this))) (jd2f (jl2d (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_swap_0 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_swap_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_imageToShow this (jr_aget (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages this) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_bufferedImageIndex this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((AllBinaryNoFlickerAndroidImageRotationAnimation__uget_bufferedImageIndex this) == 0:i64)))
        (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_bufferedImageIndex this 1:i64)
        _;
    else
        (AllBinaryNoFlickerAndroidImageRotationAnimation__uset_bufferedImageIndex this 0:i64)
        _;
    return 0:i64
# jsig AllBinaryNoFlickerAndroidImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AllBinaryNoFlickerAndroidImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawImage_4__hOIIU (deref l_graphics) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageToShow this) (deref l_x) (deref l_y) (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

