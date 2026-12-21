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
# jpackage org.allbinary.media.image.io
# jclass IIOImageCacheable extends Object implements CacheableInterface
# jfield IIOImageCacheable key iioImage
global IIOImageCacheable__sinit = 0:i64
# jsig IIOImageCacheable__clinit -> i64
fn IIOImageCacheable__clinit ()
    returning i64
    if ((deref IIOImageCacheable__sinit) != 0:i64)
        return 0:i64
    IIOImageCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig IIOImageCacheable__initFields i64 -> i64
fn IIOImageCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig IIOImageCacheable__init_1 i64 i64 -> i64
fn IIOImageCacheable__init_1 (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (IIOImageCacheable__initFields this)
    (IIOImageCacheable__uset_key this (deref l_key))
    return 0:i64
# jsig IIOImageCacheable__new_1 i64 -> i64
fn IIOImageCacheable__new_1 (p_key)
    returning i64
    let p_key = (jI p_key)
    (IIOImageCacheable__clinit)
    local this : i64 = (jnew (deref jcid_IIOImageCacheable) (deref jsize_IIOImageCacheable))
    (IIOImageCacheable__init_1 (deref this) p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig IIOImageCacheable__m_getKey_0 i64 -> i64
fn IIOImageCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (IIOImageCacheable__uget_key this)
# jsig IIOImageCacheable__m_setBufferedImage_1__pO__xBufferedImage i64 i64 -> i64
fn IIOImageCacheable__m_setBufferedImage_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    (jm_setIioImage_1__hO__xIIOImage this (IIOImage__new_3 (deref l_bufferedImage) 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig IIOImageCacheable__m_getIioImage_0 i64 -> i64
fn IIOImageCacheable__m_getIioImage_0 (this)
    returning i64
    let this = (jI this)
    return (IIOImageCacheable__uget_iioImage this)
# jsig IIOImageCacheable__m_setIioImage_1__pO__xIIOImage i64 i64 -> i64
fn IIOImageCacheable__m_setIioImage_1__pO__xIIOImage (this p_iioImage)
    returning i64
    let this = (jI this)
    let p_iioImage = (jI p_iioImage)
    local l_iioImage : i64 = p_iioImage
    (IIOImageCacheable__uset_iioImage this (deref l_iioImage))
    return 0:i64
# jsig IIOImageCacheable__m_toString_0 i64 -> i64
fn IIOImageCacheable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Reusable IIOImage"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

