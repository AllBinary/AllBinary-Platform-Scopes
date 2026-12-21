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
    local jfirst_N70342 : bool = true
    loop ()
        jfirst_N70342 = false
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
    local l_sourceWidth : i64 = (jm_getWidth_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sourceHeight : i64 = (jm_getHeight_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_originalData : i64 = (jr_newArray (ji ((jm_getWidth_0 (deref l_image)) * (jm_getHeight_0 (deref l_image)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getRGB_7__hAIIIIII__xintA_int_int_int_int_int_int (deref l_image) (deref l_originalData) 0:i64 (jm_getWidth_0 (deref l_image)) 0:i64 0:i64 (jm_getWidth_0 (deref l_image)) (jm_getHeight_0 (deref l_image)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaledData : i64 = (jr_newArray (ji ((deref l_width) * (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_heightRatioFactor : i64 = (jidiv (ji (8:i64 * (deref l_sourceHeight))) (deref l_height))
    local l_widthRatioFactor : i64 = (jidiv (ji (8:i64 * (deref l_sourceWidth))) (deref l_width))
    local l_scaledIndex : i64 = (ji ((jr_alen (deref l_scaledData)) - 1:i64))
    local l_dx : i64 = 0:i64
    local l_dy : i64 = 0:i64
    local l_index : i64 = (deref l_height)
    local jfirst_N71185 : bool = true
    loop ()
        jfirst_N71185 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_dy = (jishr (ji ((deref l_index) * (deref l_heightRatioFactor))) 3:i64)
        local l_index2 : i64 = (deref l_width)
        local jfirst_N71244 : bool = true
        loop ()
            jfirst_N71244 = false
            if (not (jt (jb ((do (l_index2 = (ji ((deref l_index2) - 1:i64))) (deref l_index2)) >= 0:i64))))
                break;
            l_dx = (jishr (ji ((deref l_index2) * (deref l_widthRatioFactor))) 3:i64)
            (jr_aset (deref l_scaledData) (do (let jo1 = (deref l_scaledIndex)) (l_scaledIndex = (ji (jo1 - 1:i64))) jo1) (jr_aget (deref l_originalData) (ji ((ji ((deref l_sourceWidth) * (deref l_dy))) + (deref l_dx)))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scaledImage : i64 = (Image__s_createRGBImage_4__hAIIZ__xintA_int_int_boolean (deref l_scaledData) (deref l_width) (deref l_height) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledImage)

