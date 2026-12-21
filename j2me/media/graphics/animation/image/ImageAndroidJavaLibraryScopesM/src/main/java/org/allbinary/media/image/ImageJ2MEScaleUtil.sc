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
    local l_index : i64 = 0:i64
    local jfirst_N71861 : bool = true
    loop ()
        if (not (deref jfirst_N71861))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71861 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_images))))))
            break;
        local l_image : i64 = (jr_aget (deref l_images) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_images) (deref l_index) (jm_createImage2_7__hUODDDDZ (ImageScaleUtil__s_getInstance_0) (GameFeatureImageCacheFactory__s_getInstance_0) (deref l_image) (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) / (jf (jd 2.0:f64))))) (jd2f (jl2d (jm_getWidth_0 (deref l_image)))) (jd2f (jl2d (deref l_height))) (jd2f (jl2d (jm_getHeight_0 (deref l_image)))) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_images)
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
    return (jm_createImage2_7__hUODDDDZ (ImageScaleUtil__s_getInstance_0) (GameFeatureImageCacheFactory__s_getInstance_0) (deref l_image) (jd2f (jl2d (deref l_width))) (jd2f (jl2d (jm_getWidth_0 (deref l_image)))) (jd2f (jl2d (deref l_height))) (jd2f (jl2d (jm_getHeight_0 (deref l_image)))) 0:i64)

