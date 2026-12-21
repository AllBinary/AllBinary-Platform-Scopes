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
# jfield ImageScaleUtil imageUtil imageJ2SEUtil imageCreationUtil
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
    (ImageScaleUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_imageJ2SEUtil this (ImageJ2SEUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_imageCreationUtil this (ImageCreationUtil__s_getInstance_0))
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
    local l_width : i64 = (jm_getWidth_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaleX : i64 = (jd2f (jd ((jf (deref l_scaleNominatorX)) / (jf (deref l_scaleDenominatorX)))))
    local l_scaleY : i64 = (jd2f (jd ((jf (deref l_scaleNominatorY)) / (jf (deref l_scaleDenominatorY)))))
    local l_image : i64 = 0:i64
    if (jt (deref l_cached))
        l_image = (jm_get_3__hSII (deref l_imageCache) (jr_classNameOf this) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) * (jf (deref l_scaleX)))))) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) * (jf (deref l_scaleY)))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_image = (jm_get_3__hSII (deref l_imageCache) (jr_str "createImage") (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) * (jf (deref l_scaleX)))))) (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) * (jf (deref l_scaleY)))))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_scale_5__hOODDZ__xImage_Image_float_float_boolean this (deref l_originalImage) (deref l_image) (deref l_scaleX) (deref l_scaleY) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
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
    if (jt (jb ((jt (jb ((jf (jd2f (jd ((jf (deref l_maxScaleX)) * (jf (jd2f (jl2d (jm_getWidth_0 (deref l_originalImage))))))))) > (jf (jd2f (jl2d (jm_getWidth_0 (jr_aget (deref l_originalImageArray) 0:i64)))))))) or (jt (jb ((jf (jd2f (jd ((jf (deref l_maxScaleY)) * (jf (jd2f (jl2d (jm_getHeight_0 (deref l_originalImage))))))))) > (jf (jd2f (jl2d (jm_getHeight_0 (jr_aget (deref l_originalImageArray) 0:i64)))))))))))
        (jr_aset (deref l_originalImageArray) 0:i64 (jm_createImage_4__hIIDD (ImageScaleUtil__uget_imageCreationUtil this) (jm_getWidth_0 (deref l_originalImage)) (jm_getHeight_0 (deref l_originalImage)) (deref l_maxScaleX) (deref l_maxScaleY)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_scale_5__hOODDZ this (deref l_originalImage) (jr_aget (deref l_originalImageArray) 0:i64) (deref l_scaleX) (deref l_scaleY) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageScaleUtil__m_scale_5__pOODDZ__xImage_Image_float_float_boolean i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_scale_5__pOODDZ__xImage_Image_float_float_boolean (this p_originalImage p_newMaxSizeImage p_scaleX p_scaleY p_clear)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_newMaxSizeImage = (jI p_newMaxSizeImage)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_clear = (jI p_clear)
    local l_originalImage : i64 = p_originalImage
    local l_newMaxSizeImage : i64 = p_newMaxSizeImage
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_clear : i64 = p_clear
    local l_bufferedImage : i64 = (jm_getBufferedImage_1__hO__xImage (ImageScaleUtil__uget_imageUtil this) (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newBufferedImage : i64 = (jm_getBufferedImage_1__hO__xImage (ImageScaleUtil__uget_imageUtil this) (deref l_newMaxSizeImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_at : i64 = (AffineTransform__s_getScaleInstance_2__hDD (deref l_scaleX) (deref l_scaleY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_clear))
        (jm_setBackground_1__hU (deref l_g) (jgetf_TRANSPARENT_COLOR (ImageScaleUtil__uget_imageJ2SEUtil this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_clearRect_4__hIIII (deref l_g) 0:i64 0:i64 (jm_getWidth_0 (deref l_newBufferedImage)) (jm_getHeight_0 (deref l_newBufferedImage)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_drawRenderedImage_2__hOO__xBufferedImage_AffineTransform (deref l_g) (deref l_bufferedImage) (deref l_at))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

