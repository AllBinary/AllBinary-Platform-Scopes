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
# jpackage org.allbinary.media.image.cache
# jclass BufferedImageCacheable extends Object implements CacheableInterface
# jfield BufferedImageCacheable key bufferedImage
global BufferedImageCacheable__sinit = 0:i64
# jsig BufferedImageCacheable__clinit -> i64
fn BufferedImageCacheable__clinit ()
    returning i64
    if ((deref BufferedImageCacheable__sinit) != 0:i64)
        return 0:i64
    BufferedImageCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BufferedImageCacheable__initFields i64 -> i64
fn BufferedImageCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedImageCacheable__init_1 i64 i64 -> i64
fn BufferedImageCacheable__init_1 (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedImageCacheable__initFields this)
    (BufferedImageCacheable__uset_key this (deref l_key))
    (jm_setBufferedImage_1__hO__xBufferedImage this (BufferedImage__new_3 (jm_getWidth_0 (deref l_key)) (jm_getHeight_0 (deref l_key)) (jm_getType_0 (deref l_key))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedImageCacheable__new_1 i64 -> i64
fn BufferedImageCacheable__new_1 (p_key)
    returning i64
    let p_key = (jI p_key)
    (BufferedImageCacheable__clinit)
    local this : i64 = (jnew (deref jcid_BufferedImageCacheable) (deref jsize_BufferedImageCacheable))
    (BufferedImageCacheable__init_1 (deref this) p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedImageCacheable__m_getKey_0 i64 -> i64
fn BufferedImageCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageCacheable__uget_key this)
# jsig BufferedImageCacheable__m_getBufferedImage_0 i64 -> i64
fn BufferedImageCacheable__m_getBufferedImage_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageCacheable__uget_bufferedImage this)
# jsig BufferedImageCacheable__m_setBufferedImage_1__pO__xBufferedImage i64 i64 -> i64
fn BufferedImageCacheable__m_setBufferedImage_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    (BufferedImageCacheable__uset_bufferedImage this (deref l_bufferedImage))
    return 0:i64
# jsig BufferedImageCacheable__m_toString_0 i64 -> i64
fn BufferedImageCacheable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getKey_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

