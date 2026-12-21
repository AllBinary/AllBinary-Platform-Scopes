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
# jpackage org.allbinary.input.media.image.capture
# jclass CapturedImageWorkerResultsEvent extends AllBinaryEventObject
# jfield CapturedImageWorkerResultsEvent frame bufferedImage
global CapturedImageWorkerResultsEvent__sinit = 0:i64
# jsig CapturedImageWorkerResultsEvent__clinit -> i64
fn CapturedImageWorkerResultsEvent__clinit ()
    returning i64
    if ((deref CapturedImageWorkerResultsEvent__sinit) != 0:i64)
        return 0:i64
    CapturedImageWorkerResultsEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig CapturedImageWorkerResultsEvent__initFields i64 -> i64
fn CapturedImageWorkerResultsEvent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CapturedImageWorkerResultsEvent__init_3 i64 i64 i64 i64 -> i64
fn CapturedImageWorkerResultsEvent__init_3 (this p_anyType p_frame p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_frame = (jI p_frame)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_anyType : i64 = p_anyType
    local l_frame : i64 = p_frame
    local l_bufferedImage : i64 = p_bufferedImage
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CapturedImageWorkerResultsEvent__initFields this)
    (CapturedImageWorkerResultsEvent__uset_frame this (deref l_frame))
    (jm_setBufferedImage_1__hO__xBufferedImage this (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CapturedImageWorkerResultsEvent__new_3 i64 i64 i64 -> i64
fn CapturedImageWorkerResultsEvent__new_3 (p_anyType p_frame p_bufferedImage)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_frame = (jI p_frame)
    let p_bufferedImage = (jI p_bufferedImage)
    (CapturedImageWorkerResultsEvent__clinit)
    local this : i64 = (jnew (deref jcid_CapturedImageWorkerResultsEvent) (deref jsize_CapturedImageWorkerResultsEvent))
    (CapturedImageWorkerResultsEvent__init_3 (deref this) p_anyType p_frame p_bufferedImage)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CapturedImageWorkerResultsEvent__m_getBufferedImage_0 i64 -> i64
fn CapturedImageWorkerResultsEvent__m_getBufferedImage_0 (this)
    returning i64
    let this = (jI this)
    return (CapturedImageWorkerResultsEvent__uget_bufferedImage this)
# jsig CapturedImageWorkerResultsEvent__m_setBufferedImage_1__pO__xBufferedImage i64 i64 -> i64
fn CapturedImageWorkerResultsEvent__m_setBufferedImage_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    (CapturedImageWorkerResultsEvent__uset_bufferedImage this (deref l_bufferedImage))
    return 0:i64
# jsig CapturedImageWorkerResultsEvent__m_getFrame_0 i64 -> i64
fn CapturedImageWorkerResultsEvent__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (CapturedImageWorkerResultsEvent__uget_frame this)

