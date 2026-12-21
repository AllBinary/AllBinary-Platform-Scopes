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
# jpackage org.allbinary.media.image.comparison
# jclass ImageComparisonResultFrameCacheable extends Object implements CacheableInterface
# jfield ImageComparisonResultFrameCacheable frame imageComparisonResult
global ImageComparisonResultFrameCacheable__sinit = 0:i64
# jsig ImageComparisonResultFrameCacheable__clinit -> i64
fn ImageComparisonResultFrameCacheable__clinit ()
    returning i64
    if ((deref ImageComparisonResultFrameCacheable__sinit) != 0:i64)
        return 0:i64
    ImageComparisonResultFrameCacheable__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageComparisonResultFrameCacheable__initFields i64 -> i64
fn ImageComparisonResultFrameCacheable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageComparisonResultFrameCacheable__init_2 i64 i64 i64 -> i64
fn ImageComparisonResultFrameCacheable__init_2 (this p_imageComparisonResult p_frame)
    returning i64
    let this = (jI this)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    let p_frame = (jI p_frame)
    local l_imageComparisonResult : i64 = p_imageComparisonResult
    local l_frame : i64 = p_frame
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResultFrameCacheable__initFields this)
    (jm_setImageComparisonResult_1__hO__xImageComparisonResult this (deref l_imageComparisonResult))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageComparisonResultFrameCacheable__uset_frame this (deref l_frame))
    return 0:i64
# jsig ImageComparisonResultFrameCacheable__new_2 i64 i64 -> i64
fn ImageComparisonResultFrameCacheable__new_2 (p_imageComparisonResult p_frame)
    returning i64
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    let p_frame = (jI p_frame)
    (ImageComparisonResultFrameCacheable__clinit)
    local this : i64 = (jnew (deref jcid_ImageComparisonResultFrameCacheable) (deref jsize_ImageComparisonResultFrameCacheable))
    (ImageComparisonResultFrameCacheable__init_2 (deref this) p_imageComparisonResult p_frame)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageComparisonResultFrameCacheable__m_getKey_0 i64 -> i64
fn ImageComparisonResultFrameCacheable__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResultFrameCacheable__uget_frame this)
# jsig ImageComparisonResultFrameCacheable__m_getFrame_0 i64 -> i64
fn ImageComparisonResultFrameCacheable__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResultFrameCacheable__uget_frame this)
# jsig ImageComparisonResultFrameCacheable__m_setFrame_1__pO__xLong i64 i64 -> i64
fn ImageComparisonResultFrameCacheable__m_setFrame_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    (ImageComparisonResultFrameCacheable__uset_frame this (deref l_frame))
    return 0:i64
# jsig ImageComparisonResultFrameCacheable__m_getImageComparisonResult_0 i64 -> i64
fn ImageComparisonResultFrameCacheable__m_getImageComparisonResult_0 (this)
    returning i64
    let this = (jI this)
    return (ImageComparisonResultFrameCacheable__uget_imageComparisonResult this)
# jsig ImageComparisonResultFrameCacheable__m_setImageComparisonResult_1__pO__xImageComparisonResult i64 i64 -> i64
fn ImageComparisonResultFrameCacheable__m_setImageComparisonResult_1__pO__xImageComparisonResult (this p_imageComparisonResult)
    returning i64
    let this = (jI this)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    local l_imageComparisonResult : i64 = p_imageComparisonResult
    (ImageComparisonResultFrameCacheable__uset_imageComparisonResult this (deref l_imageComparisonResult))
    return 0:i64
# jsig ImageComparisonResultFrameCacheable__m_toString_0 i64 -> i64
fn ImageComparisonResultFrameCacheable__m_toString_0 (this)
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

