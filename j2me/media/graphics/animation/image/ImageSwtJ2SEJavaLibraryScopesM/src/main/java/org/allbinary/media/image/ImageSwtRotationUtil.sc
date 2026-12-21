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
# jclass ImageSwtRotationUtil extends Object
# jfield ImageSwtRotationUtil logUtil commonStrings imageUtil gameFeatureFactory features NO_COPY
global ImageSwtRotationUtil__sinit = 0:i64
global ImageSwtRotationUtil__sv_instance = 0:i64
# jsig ImageSwtRotationUtil__sget_instance -> i64
fn ImageSwtRotationUtil__sget_instance ()
    returning i64
    (ImageSwtRotationUtil__clinit)
    return (deref ImageSwtRotationUtil__sv_instance)
# jsig ImageSwtRotationUtil__sset_instance i64 -> i64
fn ImageSwtRotationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageSwtRotationUtil__clinit)
    ImageSwtRotationUtil__sv_instance = v
    return v
# jsig ImageSwtRotationUtil__clinit -> i64
fn ImageSwtRotationUtil__clinit ()
    returning i64
    if ((deref ImageSwtRotationUtil__sinit) != 0:i64)
        return 0:i64
    ImageSwtRotationUtil__sinit = 1:i64
    (Object__clinit)
    ImageSwtRotationUtil__sv_instance = (ImageSwtRotationUtil__new_0)
    return 0:i64
# jsig ImageSwtRotationUtil__initFields i64 -> i64
fn ImageSwtRotationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageSwtRotationUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSwtRotationUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSwtRotationUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSwtRotationUtil__uset_gameFeatureFactory this (GameFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSwtRotationUtil__uset_features this (Features__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSwtRotationUtil__uset_NO_COPY this (jr_str "SWT should not copy images after initial loading as the alpha is not honored"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageSwtRotationUtil__s_getInstance_0 -> i64
fn ImageSwtRotationUtil__s_getInstance_0 ()
    returning i64
    (ImageSwtRotationUtil__clinit)
    return (ImageSwtRotationUtil__sget_instance)
# jsig ImageSwtRotationUtil__init_0 i64 -> i64
fn ImageSwtRotationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageSwtRotationUtil__initFields this)
    return 0:i64
# jsig ImageSwtRotationUtil__new_0 -> i64
fn ImageSwtRotationUtil__new_0 ()
    returning i64
    (ImageSwtRotationUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageSwtRotationUtil) (deref jsize_ImageSwtRotationUtil))
    (ImageSwtRotationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageSwtRotationUtil__m_getRotatedImage_2__pOI__xSwtGraphicsImage_int i64 i64 i64 -> i64
fn ImageSwtRotationUtil__m_getRotatedImage_2__pOI__xSwtGraphicsImage_int (this p_bufferedImage p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_totalAngle : i64 = p_totalAngle
    if (jt (jnot (jm_isFeature_1__hU (ImageSwtRotationUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageSwtRotationUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageSwtRotationUtil__uget_logUtil this) (ImageSwtRotationUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageSwtRotationUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_bufferedImage)
    return (deref l_bufferedImage)
# jsig ImageSwtRotationUtil__m_getRotatedImage2_4__pOOOD__xSwtGraphicsImage_SwtGraphicsImage_GC_float i64 i64 i64 i64 i64 -> i64
fn ImageSwtRotationUtil__m_getRotatedImage2_4__pOOOD__xSwtGraphicsImage_SwtGraphicsImage_GC_float (this p_bufferedImage p_newBufferedImage p_gc p_angle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newBufferedImage = (jI p_newBufferedImage)
    let p_gc = (jI p_gc)
    let p_angle = (jI p_angle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newBufferedImage : i64 = p_newBufferedImage
    local l_gc : i64 = p_gc
    local l_angle : i64 = p_angle
    if (jt (jnot (jm_isFeature_1__hU (ImageSwtRotationUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageSwtRotationUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageSwtRotationUtil__uget_logUtil this) (ImageSwtRotationUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageSwtRotationUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_bufferedImage)
    return (deref l_bufferedImage)
# jsig ImageSwtRotationUtil__m_rotateImage_4__pOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int i64 i64 i64 i64 i64 -> i64
fn ImageSwtRotationUtil__m_rotateImage_4__pOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int (this p_originalSwtImage p_newSwtImage p_gc p_totalAngle)
    returning i64
    let this = (jI this)
    let p_originalSwtImage = (jI p_originalSwtImage)
    let p_newSwtImage = (jI p_newSwtImage)
    let p_gc = (jI p_gc)
    let p_totalAngle = (jI p_totalAngle)
    local l_originalSwtImage : i64 = p_originalSwtImage
    local l_newSwtImage : i64 = p_newSwtImage
    local l_gc : i64 = p_gc
    local l_totalAngle : i64 = p_totalAngle
    return (jm_getRotatedImage2_4__hOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int this (deref l_originalSwtImage) (deref l_newSwtImage) (deref l_gc) (deref l_totalAngle))
# jsig ImageSwtRotationUtil__m_getRotatedImageSWT_4__pOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int i64 i64 i64 i64 i64 -> i64
fn ImageSwtRotationUtil__m_getRotatedImageSWT_4__pOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int (this p_bufferedImage p_newSwtImage p_gc p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newSwtImage = (jI p_newSwtImage)
    let p_gc = (jI p_gc)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newSwtImage : i64 = p_newSwtImage
    local l_gc : i64 = p_gc
    local l_totalAngle : i64 = p_totalAngle
    return (jm_getRotatedImage2_4__hOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int this (deref l_bufferedImage) (deref l_newSwtImage) (deref l_gc) (deref l_totalAngle))
# jsig ImageSwtRotationUtil__m_getRotatedImages_3__pOII__xSwtGraphicsImage_int_int i64 i64 i64 i64 -> i64
fn ImageSwtRotationUtil__m_getRotatedImages_3__pOII__xSwtGraphicsImage_int_int (this p_bufferedImage p_numberOfFrames p_totalAngle)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_numberOfFrames = (jI p_numberOfFrames)
    let p_totalAngle = (jI p_totalAngle)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_numberOfFrames : i64 = p_numberOfFrames
    local l_totalAngle : i64 = p_totalAngle
    local l_bufferedImageArray : i64 = (jr_newArray (deref l_numberOfFrames))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_angle : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_index : i64 = 0:i64
    local jfirst_N76648 : bool = true
    loop ()
        if (not (deref jfirst_N76648))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76648 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_angle = (ji ((jidiv (deref l_totalAngle) (deref l_size)) * (deref l_index)))
        (jr_aset (deref l_bufferedImageArray) (deref l_index) (jm_getRotatedImage_2__hOI__xSwtGraphicsImage_int this (deref l_bufferedImage) (deref l_angle)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImageArray)
# jsig ImageSwtRotationUtil__m_createSpriteImage_1__pA__xSwtGraphicsImageA i64 i64 -> i64
fn ImageSwtRotationUtil__m_createSpriteImage_1__pA__xSwtGraphicsImageA (this p_bufferedImageArray)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_columns : i64 = 9:i64
    local l_rows : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    if (jt (jb ((deref l_size) < (deref l_columns))))
        l_columns = (deref l_size)
        _;
    l_rows = (jidiv (deref l_size) (deref l_columns))
    if (jt (jb ((jirem (deref l_size) (deref l_columns)) != 0:i64)))
        l_rows = (ji ((deref l_rows) + 1:i64))
        _;
    local l_firstBufferedImage : i64 = (jr_aget (deref l_bufferedImageArray) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageData : i64 = (jm_getImageData_0 (deref l_firstBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImage : i64 = (jm_create_2__hII (ImageSwtRotationUtil__uget_imageUtil this) (ji ((jgetf_width (deref l_imageData)) * (deref l_columns))) (ji ((jgetf_height (deref l_imageData)) * (deref l_rows))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gc : i64 = (GC__new_1 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAntialias_1__hI (deref l_gc) (SWT__sget_ON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInterpolation_1__hI (deref l_gc) (SWT__sget_HIGH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnIndex : i64 = 0:i64
    local l_rowIndex : i64 = 0:i64
    local l_nextBufferedImage : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N77638 : bool = true
    loop ()
        if (not (deref jfirst_N77638))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77638 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jt (jb ((jidiv (deref l_index) 9:i64) != 0:i64))) and (jt (jb ((jirem (deref l_index) 9:i64) == 0:i64))))))
            l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
            l_columnIndex = 0:i64
            _;
        l_nextBufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_imageData = (jm_getImageData_0 (deref l_nextBufferedImage))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawImage_9__hOIIUIIIII (deref l_gc) (deref l_bufferedImage) 0:i64 0:i64 (jgetf_width (jm_getBounds_0 (deref l_bufferedImage))) (jgetf_height (jm_getBounds_0 (deref l_bufferedImage))) (ji ((jgetf_width (deref l_imageData)) * (deref l_columnIndex))) (ji ((jgetf_height (deref l_imageData)) * (deref l_rowIndex))) (jgetf_width (deref l_imageData)) (jgetf_height (deref l_imageData)))
        if ((deref jexc) != 0:i64)
            break;
        l_columnIndex = (ji ((deref l_columnIndex) + 1:i64))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_gc))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImage)

