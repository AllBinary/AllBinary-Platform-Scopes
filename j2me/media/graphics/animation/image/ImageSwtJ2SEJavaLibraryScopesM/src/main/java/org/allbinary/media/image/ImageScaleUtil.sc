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
# jpackage org.allbinary.media.image
# jclass ImageScaleUtil extends Object
# jfield ImageScaleUtil logUtil commonStrings imageCopyUtil gameFeatureFactory features NO_COPY
global ImageScaleUtil__sinit = 0:i64
global ImageScaleUtil__sv_instance = 0:i64
# jsig ImageScaleUtil__sget_instance -> i64
fn ImageScaleUtil__sget_instance ()
    returning i64
    (ImageScaleUtil__clinit)
    return (deref ImageScaleUtil__sv_instance)
# jsig ImageScaleUtil__sset_instance i64 -> i64
fn ImageScaleUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageScaleUtil__clinit)
    ImageScaleUtil__sv_instance = v
    return v
# jsig ImageScaleUtil__clinit -> i64
fn ImageScaleUtil__clinit ()
    returning i64
    if ((deref ImageScaleUtil__sinit) != 0:i64)
        return 0:i64
    ImageScaleUtil__sinit = 1:i64
    (Object__clinit)
    ImageScaleUtil__sv_instance = (ImageScaleUtil__new_0)
    return 0:i64
# jsig ImageScaleUtil__initFields i64 -> i64
fn ImageScaleUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageScaleUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_imageCopyUtil this (ImageCopyUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_gameFeatureFactory this (GameFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_features this (Features__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_NO_COPY this (jr_str "SWT should not copy images after initial loading as the alpha is not honored"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageScaleUtil__s_getInstance_0 -> i64
fn ImageScaleUtil__s_getInstance_0 ()
    returning i64
    (ImageScaleUtil__clinit)
    return (ImageScaleUtil__sget_instance)
# jsig ImageScaleUtil__init_0 i64 -> i64
fn ImageScaleUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__initFields this)
    return 0:i64
# jsig ImageScaleUtil__new_0 -> i64
fn ImageScaleUtil__new_0 ()
    returning i64
    (ImageScaleUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageScaleUtil) (deref jsize_ImageScaleUtil))
    (ImageScaleUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageScaleUtil__m_createImage2_7__pOODDDDZ__xImageCache_Image_float_float_float_float_boolean i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_createImage2_7__pOODDDDZ__xImageCache_Image_float_float_float_float_boolean (this p_imageCache p_originalImage p_scaleNominatorX p_scaleDenominatorX p_scaleNominatorY p_scaleDenominatorY p_cached)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_originalImage = (jI p_originalImage)
    let p_scaleNominatorX = (jI p_scaleNominatorX)
    let p_scaleDenominatorX = (jI p_scaleDenominatorX)
    let p_scaleNominatorY = (jI p_scaleNominatorY)
    let p_scaleDenominatorY = (jI p_scaleDenominatorY)
    let p_cached = (jI p_cached)
    local l_imageCache : i64 = p_imageCache
    local l_originalImage : i64 = p_originalImage
    local l_scaleNominatorX : i64 = p_scaleNominatorX
    local l_scaleDenominatorX : i64 = p_scaleDenominatorX
    local l_scaleNominatorY : i64 = p_scaleNominatorY
    local l_scaleDenominatorY : i64 = p_scaleDenominatorY
    local l_cached : i64 = p_cached
    return (jm_createImage3_8__hOODDDDZZ__xImageCache_Image_float_float_float_float_boolean_boolean this (deref l_imageCache) (deref l_originalImage) (deref l_scaleNominatorX) (deref l_scaleDenominatorX) (deref l_scaleNominatorY) (deref l_scaleDenominatorY) (deref l_cached) 1:i64)
# jsig ImageScaleUtil__m_createImage3_8__pOODDDDZZ__xImageCache_Image_float_float_float_float_boolean_boolean i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_createImage3_8__pOODDDDZZ__xImageCache_Image_float_float_float_float_boolean_boolean (this p_imageCache p_originalImage p_scaleNominatorX p_scaleDenominatorX p_scaleNominatorY p_scaleDenominatorY p_cached p_mutable)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_originalImage = (jI p_originalImage)
    let p_scaleNominatorX = (jI p_scaleNominatorX)
    let p_scaleDenominatorX = (jI p_scaleDenominatorX)
    let p_scaleNominatorY = (jI p_scaleNominatorY)
    let p_scaleDenominatorY = (jI p_scaleDenominatorY)
    let p_cached = (jI p_cached)
    let p_mutable = (jI p_mutable)
    local l_imageCache : i64 = p_imageCache
    local l_originalImage : i64 = p_originalImage
    local l_scaleNominatorX : i64 = p_scaleNominatorX
    local l_scaleDenominatorX : i64 = p_scaleDenominatorX
    local l_scaleNominatorY : i64 = p_scaleNominatorY
    local l_scaleDenominatorY : i64 = p_scaleDenominatorY
    local l_cached : i64 = p_cached
    local l_mutable : i64 = p_mutable
    if (jt (jnot (jm_isFeature_1__hU (ImageScaleUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageScaleUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageScaleUtil__uget_logUtil this) (ImageScaleUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageScaleUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    local l_width : i64 = (jm_getWidth_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaleX : i64 = (jd2f (jd ((jf (deref l_scaleNominatorX)) / (jf (deref l_scaleDenominatorX)))))
    local l_scaleY : i64 = (jd2f (jd ((jf (deref l_scaleNominatorY)) / (jf (deref l_scaleDenominatorY)))))
    local l_scaledImage : i64 = (jm_createImageWH_4__hOIIZ__xImage_int_int_boolean (ImageScaleUtil__uget_imageCopyUtil this) (deref l_originalImage) (jr_d2i (jd2f (jd ((jf (deref l_scaleX)) * (jf (jd2f (jl2d (deref l_width)))))))) (jr_d2i (jd2f (jd ((jf (deref l_scaleY)) * (jf (jd2f (jl2d (deref l_height)))))))) (deref l_mutable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledImage)
# jsig ImageScaleUtil__m_scale2_8__pOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_scale2_8__pOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float (this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_originalImageArray = (jI p_originalImageArray)
    let p_ximageToShowArray = (jI p_ximageToShowArray)
    let p_unused = (jI p_unused)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_originalImage : i64 = p_originalImage
    local l_originalImageArray : i64 = p_originalImageArray
    local l_ximageToShowArray : i64 = p_ximageToShowArray
    local l_unused : i64 = p_unused
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    (jm_scale_9__hOAAIDDDDZ__xImage_ImageA_ImageA_int_float_float_float_float_boolean this (deref l_originalImage) (deref l_originalImageArray) (deref l_ximageToShowArray) (deref l_unused) (deref l_scaleX) (deref l_scaleY) (deref l_maxScaleX) (deref l_maxScaleY) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageScaleUtil__m_scale_9__pOAAIDDDDZ__xImage_ImageA_ImageA_int_float_float_float_float_boolean i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_scale_9__pOAAIDDDDZ__xImage_ImageA_ImageA_int_float_float_float_float_boolean (this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY p_mutable)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_originalImageArray = (jI p_originalImageArray)
    let p_ximageToShowArray = (jI p_ximageToShowArray)
    let p_unused = (jI p_unused)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    let p_mutable = (jI p_mutable)
    local l_originalImage : i64 = p_originalImage
    local l_originalImageArray : i64 = p_originalImageArray
    local l_ximageToShowArray : i64 = p_ximageToShowArray
    local l_unused : i64 = p_unused
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    local l_mutable : i64 = p_mutable
    local l_width : i64 = (jm_getWidth_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaledImage : i64 = (jm_createImageWH_4__hOIIZ__xImage_int_int_boolean (ImageScaleUtil__uget_imageCopyUtil this) (deref l_originalImage) (jr_d2i (jd2f (jd ((jf (deref l_scaleX)) * (jf (jd2f (jl2d (deref l_width)))))))) (jr_d2i (jd2f (jd ((jf (deref l_scaleY)) * (jf (jd2f (jl2d (deref l_height)))))))) (deref l_mutable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_originalImageArray) 0:i64 (deref l_scaledImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

