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
    return (deref l_originalImage)

