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
# jclass AllBinaryJ2SEImageRotationAnimation extends ImageBaseRotationAnimation
# jfield AllBinaryJ2SEImageRotationAnimation imageRotationUtil imageModifierUtil realOriginalImage originalImageArray twoImages imageToShow bufferedImageIndex lastScaleX lastScaleY scaleX scaleY maxScaleX maxScaleY alphaProcessor setColorProcessor changeColorProcessor scaleProcessor
global AllBinaryJ2SEImageRotationAnimation__sinit = 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__clinit -> i64
fn AllBinaryJ2SEImageRotationAnimation__clinit ()
    returning i64
    if ((deref AllBinaryJ2SEImageRotationAnimation__sinit) != 0:i64)
        return 0:i64
    AllBinaryJ2SEImageRotationAnimation__sinit = 1:i64
    (ImageBaseRotationAnimation__clinit)
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__initFields i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryJ2SEImageRotationAnimation__uset_imageRotationUtil this (ImageRotationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_imageModifierUtil this (ImageModifierUtil__s_getInstanceOrCreate_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_originalImageArray this (jr_newArray 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_twoImages this (jr_newArray 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_lastScaleX this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_lastScaleY this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_scaleX this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_scaleY this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_alphaProcessor this (ModifierBaseProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_setColorProcessor this (ModifierBaseProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_changeColorProcessor this (ModifierBaseProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_scaleProcessor this (ScaleProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__init_5 (this p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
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
    (AllBinaryJ2SEImageRotationAnimation__initFields this)
    (AllBinaryJ2SEImageRotationAnimation__uset_realOriginalImage this (deref l_originalImage))
    (jr_aset (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this) 0:i64 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2SEImageRotationAnimation__uset_imageToShow this (deref l_image))
    (jr_aset (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) 0:i64 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) 1:i64 (jm_createImageForRotation_1__hO__xImage (ImageCopyUtil__s_getInstance_0) (deref l_image)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__new_5 (p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    returning i64
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_angleInfo = (jI p_angleInfo)
    let p_totalAngle = (jI p_totalAngle)
    let p_animationBehavior = (jI p_animationBehavior)
    (AllBinaryJ2SEImageRotationAnimation__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryJ2SEImageRotationAnimation) (deref jsize_AllBinaryJ2SEImageRotationAnimation))
    (AllBinaryJ2SEImageRotationAnimation__init_5 (deref this) p_originalImage p_image p_angleInfo p_totalAngle p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryJ2SEImageRotationAnimation__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getBasicColorP_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getBasicColorP_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (AllBinaryJ2SEImageRotationAnimation__uset_setColorProcessor this (SetColorProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_changeBasicColor_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    local l_changed : i64 = 0:i64
    if (jt (jb ((jt (jb ((jm_getChangeBasicColor_0 this) == 0:i64))) or (jt (jb ((jm_intValue_0 (jm_getChangeBasicColor_0 this)) != (jm_intValue_0 (deref l_basicColor))))))))
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_changeBasicColor_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (AllBinaryJ2SEImageRotationAnimation__uset_changeColorProcessor this (ChangeColorProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_setAlpha_1__pI i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_setAlpha_1__pI (this p_alpha)
    returning i64
    let this = (jI this)
    let p_alpha = (jI p_alpha)
    local l_alpha : i64 = p_alpha
    local l_changed : i64 = 0:i64
    if (jt (jb ((AllBinaryJ2SEImageRotationAnimation__uget_alphaP this) != (deref l_alpha))))
        l_changed = 1:i64
        _;
    (ImageBaseRotationAnimation__m_setAlpha_1__hI this (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_changed))
        (AllBinaryJ2SEImageRotationAnimation__uset_alphaProcessor this (AlphaProcessor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_setScale_2__pDD i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_setScale_2__pDD (this p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    (AllBinaryJ2SEImageRotationAnimation__uset_scaleX this (deref l_scaleX))
    (AllBinaryJ2SEImageRotationAnimation__uset_scaleY this (deref l_scaleY))
    if (jt (jb ((jt (jb ((jf (AllBinaryJ2SEImageRotationAnimation__uget_scaleX this)) != (jf (AllBinaryJ2SEImageRotationAnimation__uget_lastScaleX this))))) or (jt (jb ((jf (AllBinaryJ2SEImageRotationAnimation__uget_scaleY this)) != (jf (AllBinaryJ2SEImageRotationAnimation__uget_lastScaleY this))))))))
        (jm_update_8__hOAAIDDDD (AllBinaryJ2SEImageRotationAnimation__uget_scaleProcessor this) (AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage this) (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this) (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this) (AllBinaryJ2SEImageRotationAnimation__uget_scaleX this) (AllBinaryJ2SEImageRotationAnimation__uget_scaleY this) (AllBinaryJ2SEImageRotationAnimation__uget_maxScaleX this) (AllBinaryJ2SEImageRotationAnimation__uget_maxScaleY this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (AllBinaryJ2SEImageRotationAnimation__uset_lastScaleX this (AllBinaryJ2SEImageRotationAnimation__uget_scaleX this))
    (AllBinaryJ2SEImageRotationAnimation__uset_lastScaleY this (AllBinaryJ2SEImageRotationAnimation__uget_scaleY this))
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_setMaxScale_2__pDD i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_setMaxScale_2__pDD (this p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    (AllBinaryJ2SEImageRotationAnimation__uset_maxScaleX this (deref l_maxScaleX))
    (AllBinaryJ2SEImageRotationAnimation__uset_maxScaleY this (deref l_maxScaleY))
    (jm_update_8__hOAAIDDDD (AllBinaryJ2SEImageRotationAnimation__uget_scaleProcessor this) (AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage this) (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this) (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this) (AllBinaryJ2SEImageRotationAnimation__uget_scaleX this) (AllBinaryJ2SEImageRotationAnimation__uget_scaleY this) (AllBinaryJ2SEImageRotationAnimation__uget_maxScaleX this) (AllBinaryJ2SEImageRotationAnimation__uget_maxScaleY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_nextRotation_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_nextRotation_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_nextRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_previousRotation_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_previousRotation_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_previousRotation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_updateImage_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_updateImage_0 (this)
    returning i64
    let this = (jI this)
    (jm_rotateImage_3__hOOI (AllBinaryJ2SEImageRotationAnimation__uget_imageRotationUtil this) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this) 0:i64) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this)) (ji ((jm_getAngle_0 (AllBinaryJ2SEImageRotationAnimation__uget_angleInfo this)) + 90:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateAlpha_5__hOUOIU (AllBinaryJ2SEImageRotationAnimation__uget_alphaProcessor this) (AllBinaryJ2SEImageRotationAnimation__uget_imageModifierUtil this) (NullImage__sget_NULL_IMAGE) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this)) 0:i64 (AllBinaryJ2SEImageRotationAnimation__uget_alphaP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateColor_5__hOUOIU (AllBinaryJ2SEImageRotationAnimation__uget_setColorProcessor this) (AllBinaryJ2SEImageRotationAnimation__uget_imageModifierUtil this) (NullImage__sget_NULL_IMAGE) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this)) 0:i64 (AllBinaryJ2SEImageRotationAnimation__uget_basicColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateColor_5__hOUOIU (AllBinaryJ2SEImageRotationAnimation__uget_changeColorProcessor this) (AllBinaryJ2SEImageRotationAnimation__uget_imageModifierUtil this) (NullImage__sget_NULL_IMAGE) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this)) 0:i64 (AllBinaryJ2SEImageRotationAnimation__uget_changeBasicColorP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_swap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_setFrame_1__pI i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_setFrame_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    (ImageBaseRotationAnimation__m_setFrame_1__hI this (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateImage_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_swap_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_swap_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryJ2SEImageRotationAnimation__uset_imageToShow this (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex this) == 0:i64)))
        (AllBinaryJ2SEImageRotationAnimation__uset_bufferedImageIndex this 1:i64)
        _;
    else
        (AllBinaryJ2SEImageRotationAnimation__uset_bufferedImageIndex this 0:i64)
        _;
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_drawImage_4__hOIIU (deref l_graphics) (AllBinaryJ2SEImageRotationAnimation__uget_imageToShow this) (deref l_x) (deref l_y) (AllBinaryJ2SEImageRotationAnimation__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_close_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_close_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_disposalUtil : i64 = (DisposalUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this))
    local l_index : i64 = 0:i64
    local jfirst_N77895 : bool = true
    loop ()
        if (not (deref jfirst_N77895))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77895 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this))
    local l_index : i64 = 0:i64
    local jfirst_N78064 : bool = true
    loop ()
        if (not (deref jfirst_N78064))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78064 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_disposeImage_1__hO (deref l_disposalUtil) (AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_disposeImage_1__hO (deref l_disposalUtil) (AllBinaryJ2SEImageRotationAnimation__uget_imageToShow this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2SEImageRotationAnimation__m_finalize_0 i64 -> i64
fn AllBinaryJ2SEImageRotationAnimation__m_finalize_0 (this)
    returning i64
    let this = (jI this)
    (ImageBaseRotationAnimation__m_finalize_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_disposalUtil : i64 = (DisposalUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jr_alen (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this))
    local l_index : i64 = 0:i64
    local jfirst_N78413 : bool = true
    loop ()
        if (not (deref jfirst_N78413))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78413 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_twoImages this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this))
    local l_index : i64 = 0:i64
    local jfirst_N78582 : bool = true
    loop ()
        if (not (deref jfirst_N78582))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78582 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_disposeImage_1__hO (deref l_disposalUtil) (jr_aget (AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_disposeImage_1__hO (deref l_disposalUtil) (AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_disposeImage_1__hO (deref l_disposalUtil) (AllBinaryJ2SEImageRotationAnimation__uget_imageToShow this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

