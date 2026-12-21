#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2023 AllBinary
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
# jclass ImageJ2MEScaleUtil extends Object
# jfield ImageJ2MEScaleUtil logUtil
global ImageJ2MEScaleUtil__sinit = 0:i64
global ImageJ2MEScaleUtil__sv_instance = 0:i64
# jsig ImageJ2MEScaleUtil__sget_instance -> i64
fn ImageJ2MEScaleUtil__sget_instance ()
    returning i64
    (ImageJ2MEScaleUtil__clinit)
    return (deref ImageJ2MEScaleUtil__sv_instance)
# jsig ImageJ2MEScaleUtil__sset_instance i64 -> i64
fn ImageJ2MEScaleUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageJ2MEScaleUtil__clinit)
    ImageJ2MEScaleUtil__sv_instance = v
    return v
# jsig ImageJ2MEScaleUtil__clinit -> i64
fn ImageJ2MEScaleUtil__clinit ()
    returning i64
    if ((deref ImageJ2MEScaleUtil__sinit) != 0:i64)
        return 0:i64
    ImageJ2MEScaleUtil__sinit = 1:i64
    (Object__clinit)
    ImageJ2MEScaleUtil__sv_instance = (ImageJ2MEScaleUtil__new_0)
    return 0:i64
# jsig ImageJ2MEScaleUtil__initFields i64 -> i64
fn ImageJ2MEScaleUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageJ2MEScaleUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageJ2MEScaleUtil__s_getInstance_0 -> i64
fn ImageJ2MEScaleUtil__s_getInstance_0 ()
    returning i64
    (ImageJ2MEScaleUtil__clinit)
    return (ImageJ2MEScaleUtil__sget_instance)
# jsig ImageJ2MEScaleUtil__init_0 i64 -> i64
fn ImageJ2MEScaleUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageJ2MEScaleUtil__initFields this)
    return 0:i64
# jsig ImageJ2MEScaleUtil__new_0 -> i64
fn ImageJ2MEScaleUtil__new_0 ()
    returning i64
    (ImageJ2MEScaleUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageJ2MEScaleUtil) (deref jsize_ImageJ2MEScaleUtil))
    (ImageJ2MEScaleUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageJ2MEScaleUtil__m_scaleArray_3__pAII__xImageA_int_int i64 i64 i64 i64 -> i64
fn ImageJ2MEScaleUtil__m_scaleArray_3__pAII__xImageA_int_int (this p_images p_width p_height)
    returning i64
    let this = (jI this)
    let p_images = (jI p_images)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_images : i64 = p_images
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_scaledImages : i64 = (jr_newArray (jr_alen (deref l_images)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (jr_alen (deref l_images))
    local jfirst_N77188 : bool = true
    loop ()
        jfirst_N77188 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jr_aset (deref l_scaledImages) (deref l_index) (jm_scale_3__hOII this (jr_aget (deref l_images) (deref l_index)) (deref l_width) (deref l_height)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledImages)
# jsig ImageJ2MEScaleUtil__m_scale_3__pOII__xImage_int_int i64 i64 i64 i64 -> i64
fn ImageJ2MEScaleUtil__m_scale_3__pOII__xImage_int_int (this p_image p_width p_height)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_originalPlayNImage : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_originalHTMLImage : i64 = (deref l_image)
        l_originalPlayNImage = (jm_getImage_0 (deref l_originalHTMLImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_originalHTMLImage : i64 = (deref l_image)
        l_originalPlayNImage = (jm_getImage_0 (deref l_originalHTMLImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_scaledImage : i64 = (Image__s_createImageWH_2__hII (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_htmlImage : i64 = (deref l_scaledImage)
    local l_scaledPlayNImage : i64 = (jm_getImage_0 (deref l_htmlImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (jm_get_1__hO__xHtmlImage (jm_graphics_0 (PlayN__s_getInstance_0)) (deref l_scaledPlayNImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawScale_9__hOIIIIIIII__xCoreImage_int_int_int_int_int_int_int_int (deref l_canvas) (deref l_originalPlayNImage) 0:i64 0:i64 (jm_getWidth_0 (deref l_scaledImage)) (jm_getHeight_0 (deref l_scaledImage)) 0:i64 0:i64 (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledImage)

