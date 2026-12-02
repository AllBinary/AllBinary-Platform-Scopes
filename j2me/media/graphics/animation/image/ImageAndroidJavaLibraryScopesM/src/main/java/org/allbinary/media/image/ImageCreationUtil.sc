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
# jclass ImageCreationUtil extends Object
global ImageCreationUtil__sinit = 0:i64
global ImageCreationUtil__sv_instance = 0:i64
# jsig ImageCreationUtil__sget_instance -> i64
fn ImageCreationUtil__sget_instance ()
    returning i64
    (ImageCreationUtil__clinit)
    return (deref ImageCreationUtil__sv_instance)
# jsig ImageCreationUtil__sset_instance i64 -> i64
fn ImageCreationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageCreationUtil__clinit)
    ImageCreationUtil__sv_instance = v
    return v
# jsig ImageCreationUtil__clinit -> i64
fn ImageCreationUtil__clinit ()
    returning i64
    if ((deref ImageCreationUtil__sinit) != 0:i64)
        return 0:i64
    ImageCreationUtil__sinit = 1:i64
    (Object__clinit)
    ImageCreationUtil__sv_instance = (ImageCreationUtil__new_0)
    return 0:i64
# jsig ImageCreationUtil__initFields i64 -> i64
fn ImageCreationUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCreationUtil__s_getInstance_0 -> i64
fn ImageCreationUtil__s_getInstance_0 ()
    returning i64
    (ImageCreationUtil__clinit)
    return (ImageCreationUtil__sget_instance)
# jsig ImageCreationUtil__init_0 i64 -> i64
fn ImageCreationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCreationUtil__initFields this)
    return 0:i64
# jsig ImageCreationUtil__new_0 -> i64
fn ImageCreationUtil__new_0 ()
    returning i64
    (ImageCreationUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageCreationUtil) (deref jsize_ImageCreationUtil))
    (ImageCreationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCreationUtil__m_createImageWH_2__pII i64 i64 i64 -> i64
fn ImageCreationUtil__m_createImageWH_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_image : i64 = (jm_get_3__hSII (GameFeatureImageCacheFactory__s_getInstance_0) (jr_classNameOf this) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig ImageCreationUtil__m_createImage_4__pIIDD i64 i64 i64 i64 i64 -> i64
fn ImageCreationUtil__m_createImage_4__pIIDD (this p_width p_height p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    local l_image : i64 = (jm_get_3__hSII (GameFeatureImageCacheFactory__s_getInstance_0) (jr_classNameOf this) (ji ((jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) * (jf (deref l_maxScaleX)))))) + 1:i64)) (ji ((jr_d2i (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) * (jf (deref l_maxScaleY)))))) + 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)

