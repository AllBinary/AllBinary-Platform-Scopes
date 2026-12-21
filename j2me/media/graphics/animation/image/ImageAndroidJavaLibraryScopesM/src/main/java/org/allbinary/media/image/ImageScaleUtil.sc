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
# jfield ImageScaleUtil logUtil commonStrings anchor imageBasicArrayList scaledImageBasicArrayList scaleXBasicArrayList scaleYBasicArrayList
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
    (ImageScaleUtil__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_imageBasicArrayList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_scaledImageBasicArrayList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_scaleXBasicArrayList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageScaleUtil__uset_scaleYBasicArrayList this (BasicArrayListD__new_0))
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
    local l_scaleX : i64 = (jd2f (jd ((jf (deref l_scaleNominatorX)) / (jf (deref l_scaleDenominatorX)))))
    local l_scaleY : i64 = (jd2f (jd ((jf (deref l_scaleNominatorY)) / (jf (deref l_scaleDenominatorY)))))
    return (jm_createImage_5__hOODDZ__xImageCache_Image_float_float_boolean this (deref l_imageCache) (deref l_originalImage) (deref l_scaleX) (deref l_scaleY) (deref l_cached))
# jsig ImageScaleUtil__m_createImage_5__pOODDZ__xImageCache_Image_float_float_boolean i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_createImage_5__pOODDZ__xImageCache_Image_float_float_boolean (this p_imageCache p_originalImage p_scaleX p_scaleY p_cached)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_originalImage = (jI p_originalImage)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_cached = (jI p_cached)
    local l_imageCache : i64 = p_imageCache
    local l_originalImage : i64 = p_originalImage
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_cached : i64 = p_cached
    local l_originalAndroidImage : i64 = (deref l_originalImage)
    local l_originalBitmap : i64 = (jm_getBitmap_0 (deref l_originalAndroidImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getWidth_0 (deref l_originalBitmap))))) * (jf (deref l_scaleX))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getHeight_0 (deref l_originalBitmap))))) * (jf (deref l_scaleY))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jm_indexOf_1__hO__xImage (ImageScaleUtil__uget_imageBasicArrayList this) (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_alreadyAvailable : i64 = 0:i64
    if (jt (jb ((deref l_index) >= 0:i64)))
        local l_scaleX2Float : i64 = (jm_get_1__hI (ImageScaleUtil__uget_scaleXBasicArrayList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_scaleX2 : i64 = (jm_floatValue_0 (deref l_scaleX2Float))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_scaleY2Float : i64 = (jm_get_1__hI (ImageScaleUtil__uget_scaleYBasicArrayList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_scaleY2 : i64 = (jm_floatValue_0 (deref l_scaleY2Float))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jt (jb ((jf (deref l_scaleX2)) == (jf (deref l_scaleX))))) and (jt (jb ((jf (deref l_scaleY2)) == (jf (deref l_scaleY))))))))
            l_alreadyAvailable = 1:i64
            _;
        _;
    if (jt (deref l_alreadyAvailable))
        return (jm_get_1__hI (ImageScaleUtil__uget_scaledImageBasicArrayList this) (deref l_index))
    else
        local l_scaledImage : i64 = (jm_getScaledImage_7__hOODDIIZ__xImageCache_Image_float_float_int_int_boolean this (deref l_imageCache) (deref l_originalImage) (deref l_scaleX) (deref l_scaleY) (deref l_width) (deref l_height) (deref l_cached))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xImage (ImageScaleUtil__uget_imageBasicArrayList this) (deref l_originalImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xImage (ImageScaleUtil__uget_scaledImageBasicArrayList this) (deref l_scaledImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hD (ImageScaleUtil__uget_scaleXBasicArrayList this) (deref l_scaleX))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hD (ImageScaleUtil__uget_scaleYBasicArrayList this) (deref l_scaleY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_scaledImage)
# jsig ImageScaleUtil__m_getScaledImage_7__pOODDIIZ__xImageCache_Image_float_float_int_int_boolean i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_getScaledImage_7__pOODDIIZ__xImageCache_Image_float_float_int_int_boolean (this p_imageCache p_originalImage p_scaleX p_scaleY p_width p_height p_cached)
    returning i64
    let this = (jI this)
    let p_imageCache = (jI p_imageCache)
    let p_originalImage = (jI p_originalImage)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_cached = (jI p_cached)
    local l_imageCache : i64 = p_imageCache
    local l_originalImage : i64 = p_originalImage
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_cached : i64 = p_cached
    local l_image : i64 = (NullImage__sget_NULL_IMAGE)
    if (jt (deref l_cached))
        l_image = (jm_get_3__hSII (deref l_imageCache) (jr_classNameOf this) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        l_image = (jm_get_3__hSII (deref l_imageCache) (jgetf_CREATE_IMAGE (ImageScaleUtil__uget_commonStrings this)) (deref l_width) (deref l_height))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_matrix : i64 = (Matrix__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_scale_4__hOODD__xImage_Matrix_float_float this (deref l_image) (deref l_matrix) (deref l_scaleX) (deref l_scaleY))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drawImage_4__hOIII__xImage_int_int_int (jm_getGraphics_0 (deref l_image)) (deref l_originalImage) 0:i64 0:i64 (ImageScaleUtil__uget_anchor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_image)
    else
        (jthrow (Exception__new_1 (jr_str "Not Mutable")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageScaleUtil__m_scale_4__pOODD__xImage_Matrix_float_float i64 i64 i64 i64 i64 -> i64
fn ImageScaleUtil__m_scale_4__pOODD__xImage_Matrix_float_float (this p_image p_matrix p_scaleX p_scaleY)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_matrix = (jI p_matrix)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    local l_image : i64 = p_image
    local l_matrix : i64 = p_matrix
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    (jm_setScale_2__hDD (deref l_matrix) (deref l_scaleX) (deref l_scaleY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (jm_getCanvas_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_concat_1__hO__xMatrix (deref l_canvas) (deref l_matrix))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

