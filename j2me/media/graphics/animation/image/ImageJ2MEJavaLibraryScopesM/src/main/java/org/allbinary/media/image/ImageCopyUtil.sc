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
# jclass ImageCopyUtil extends Object
# jfield ImageCopyUtil logUtil commonStrings imageCreationUtil anchor gameFeatureFactory features NO_COPY
global ImageCopyUtil__sinit = 0:i64
global ImageCopyUtil__sv_instance = 0:i64
# jsig ImageCopyUtil__sget_instance -> i64
fn ImageCopyUtil__sget_instance ()
    returning i64
    (ImageCopyUtil__clinit)
    return (deref ImageCopyUtil__sv_instance)
# jsig ImageCopyUtil__sset_instance i64 -> i64
fn ImageCopyUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageCopyUtil__clinit)
    ImageCopyUtil__sv_instance = v
    return v
# jsig ImageCopyUtil__clinit -> i64
fn ImageCopyUtil__clinit ()
    returning i64
    if ((deref ImageCopyUtil__sinit) != 0:i64)
        return 0:i64
    ImageCopyUtil__sinit = 1:i64
    (Object__clinit)
    ImageCopyUtil__sv_instance = (ImageCopyUtil__new_0)
    return 0:i64
# jsig ImageCopyUtil__initFields i64 -> i64
fn ImageCopyUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCopyUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_imageCreationUtil this (ImageCreationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_gameFeatureFactory this (GameFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_features this (Features__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_NO_COPY this (jr_str "J2ME does not need to copy images after initial loading"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCopyUtil__s_getInstance_0 -> i64
fn ImageCopyUtil__s_getInstance_0 ()
    returning i64
    (ImageCopyUtil__clinit)
    return (ImageCopyUtil__sget_instance)
# jsig ImageCopyUtil__init_0 i64 -> i64
fn ImageCopyUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__initFields this)
    return 0:i64
# jsig ImageCopyUtil__new_0 -> i64
fn ImageCopyUtil__new_0 ()
    returning i64
    (ImageCopyUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageCopyUtil) (deref jsize_ImageCopyUtil))
    (ImageCopyUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCopyUtil__m_createImageForRotation_1__pO__xImage i64 i64 -> i64
fn ImageCopyUtil__m_createImageForRotation_1__pO__xImage (this p_originalImage)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    local l_originalImage : i64 = p_originalImage
    return (jm_createImage_1__hO__xImage this (deref l_originalImage))
# jsig ImageCopyUtil__m_createImage_1__pO__xImage i64 i64 -> i64
fn ImageCopyUtil__m_createImage_1__pO__xImage (this p_originalImage)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    local l_originalImage : i64 = p_originalImage
    if (jt (jnot (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageCopyUtil__uget_gameFeatureFactory this)))))
        (jm_put_4__hSOSO (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)) (Exception__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    local l_image : i64 = (jm_createImageWH_2__hII (ImageCopyUtil__uget_imageCreationUtil this) (jm_getWidth_0 (deref l_originalImage)) (jm_getHeight_0 (deref l_originalImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        (jm_drawImage_4__hOIII__xImage_int_int_int (jm_getGraphics_0 (deref l_image)) (deref l_originalImage) 0:i64 0:i64 (ImageCopyUtil__uget_anchor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_image)
    else
        (jthrow (Exception__new_1 (jr_str "Not Mutable")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageCopyUtil__m_createImageScale_3__pODZ__xImage_float_boolean i64 i64 i64 i64 -> i64
fn ImageCopyUtil__m_createImageScale_3__pODZ__xImage_float_boolean (this p_originalImage p_canvasScale p_resize)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_canvasScale = (jI p_canvasScale)
    let p_resize = (jI p_resize)
    local l_originalImage : i64 = p_originalImage
    local l_canvasScale : i64 = p_canvasScale
    local l_resize : i64 = p_resize
    if (jt (jnot (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageCopyUtil__uget_gameFeatureFactory this)))))
        (jm_put_4__hSOSO (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)) (Exception__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    local l_newWidth : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getWidth_0 (deref l_originalImage))))) * (jf (deref l_canvasScale))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newHeight : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getHeight_0 (deref l_originalImage))))) * (jf (deref l_canvasScale))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_resize))
        if (jt (jb ((deref l_newWidth) < (deref l_newHeight))))
            l_newWidth = (deref l_newHeight)
            _;
        if (jt (jb ((deref l_newHeight) < (deref l_newWidth))))
            l_newHeight = (deref l_newWidth)
            _;
        _;
    local l_image : i64 = (jm_createImageWH_2__hII (ImageCopyUtil__uget_imageCreationUtil this) (deref l_newWidth) (deref l_newHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_halfWidthDelta : i64 = (jidiv (ji ((deref l_newWidth) - (jm_getWidth_0 (deref l_originalImage)))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_halfHeightDelta : i64 = (jidiv (ji ((deref l_newHeight) - (jm_getHeight_0 (deref l_originalImage)))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_graphics : i64 = (jm_getGraphics_0 (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_drawImage_4__hOIII__xImage_int_int_int (deref l_graphics) (deref l_originalImage) (deref l_halfWidthDelta) (deref l_halfHeightDelta) (ImageCopyUtil__uget_anchor this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_image)
    else
        (jthrow (Exception__new_1 (jr_str "Not Mutable")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

