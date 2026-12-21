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
# jclass BufferedImageFrameCacheable extends Object implements CacheableInterface
# jfield BufferedImageFrameCacheable frame bufferedImage
global BufferedImageFrameCacheable__sinit = 0:i64
# jsig BufferedImageFrameCacheable__clinit -> i64
fn BufferedImageFrameCacheable__clinit ()
    returning i64
    if ((deref BufferedImageFrameCacheable__sinit) != 0:i64)
        return 0:i64
    BufferedImageFrameCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BufferedImageFrameCacheable__initFields i64 -> i64
fn BufferedImageFrameCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BufferedImageFrameCacheable__init_2 i64 i64 i64 -> i64
fn BufferedImageFrameCacheable__init_2 (this p_bufferedImage p_frame)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_frame = (jI p_frame)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_frame : i64 = p_frame
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BufferedImageFrameCacheable__initFields this)
    (BufferedImageFrameCacheable__uset_frame this (deref l_frame))
    (jm_setBufferedImage_1__hO__xBufferedImage this (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BufferedImageFrameCacheable__new_2 i64 i64 -> i64
fn BufferedImageFrameCacheable__new_2 (p_bufferedImage p_frame)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    let p_frame = (jI p_frame)
    (BufferedImageFrameCacheable__clinit)
    local this : i64 = (jnew (deref jcid_BufferedImageFrameCacheable) (deref jsize_BufferedImageFrameCacheable))
    (BufferedImageFrameCacheable__init_2 (deref this) p_bufferedImage p_frame)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BufferedImageFrameCacheable__m_getKey_0 i64 -> i64
fn BufferedImageFrameCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageFrameCacheable__uget_frame this)
# jsig BufferedImageFrameCacheable__m_getBufferedImage_0 i64 -> i64
fn BufferedImageFrameCacheable__m_getBufferedImage_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageFrameCacheable__uget_bufferedImage this)
# jsig BufferedImageFrameCacheable__m_setBufferedImage_1__pO__xBufferedImage i64 i64 -> i64
fn BufferedImageFrameCacheable__m_setBufferedImage_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    (BufferedImageFrameCacheable__uset_bufferedImage this (deref l_bufferedImage))
    return 0:i64
# jsig BufferedImageFrameCacheable__m_getFrame_0 i64 -> i64
fn BufferedImageFrameCacheable__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (BufferedImageFrameCacheable__uget_frame this)
# jsig BufferedImageFrameCacheable__m_setFrame_1__pO__xLong i64 i64 -> i64
fn BufferedImageFrameCacheable__m_setFrame_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (BufferedImageFrameCacheable__uset_frame this (deref l_frame))
    return 0:i64
# jsig BufferedImageFrameCacheable__m_toString_0 i64 -> i64
fn BufferedImageFrameCacheable__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_classNameOf this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Frame: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendlong_1__hO (deref l_stringBuffer) (jm_getFrame_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

