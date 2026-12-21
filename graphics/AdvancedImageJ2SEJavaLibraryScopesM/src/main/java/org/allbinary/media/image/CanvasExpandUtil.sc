#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass CanvasExpandUtil extends Object
# jfield CanvasExpandUtil logUtil stringUtil
global CanvasExpandUtil__sinit = 0:i64
global CanvasExpandUtil__sv_instance = 0:i64
# jsig CanvasExpandUtil__sget_instance -> i64
fn CanvasExpandUtil__sget_instance ()
    returning i64
    (CanvasExpandUtil__clinit)
    return (deref CanvasExpandUtil__sv_instance)
# jsig CanvasExpandUtil__sset_instance i64 -> i64
fn CanvasExpandUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CanvasExpandUtil__clinit)
    CanvasExpandUtil__sv_instance = v
    return v
# jsig CanvasExpandUtil__clinit -> i64
fn CanvasExpandUtil__clinit ()
    returning i64
    if ((deref CanvasExpandUtil__sinit) != 0:i64)
        return 0:i64
    CanvasExpandUtil__sinit = 1:i64
    (Object__clinit)
    CanvasExpandUtil__sv_instance = (CanvasExpandUtil__new_0)
    return 0:i64
# jsig CanvasExpandUtil__initFields i64 -> i64
fn CanvasExpandUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasExpandUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasExpandUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasExpandUtil__init_0 i64 -> i64
fn CanvasExpandUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CanvasExpandUtil__initFields this)
# jsig CanvasExpandUtil__new_0 -> i64
fn CanvasExpandUtil__new_0 ()
    returning i64
    (CanvasExpandUtil__clinit)
    local this : i64 = (jnew (deref jcid_CanvasExpandUtil) (deref jsize_CanvasExpandUtil))
    (CanvasExpandUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasExpandUtil__s_getInstance_0 -> i64
fn CanvasExpandUtil__s_getInstance_0 ()
    returning i64
    (CanvasExpandUtil__clinit)
    return (CanvasExpandUtil__sget_instance)
# jsig CanvasExpandUtil__m_process_4__pOIIO__xImageProcessorInput_int_int_ImageProcessedVisitor i64 i64 i64 i64 i64 -> i64
fn CanvasExpandUtil__m_process_4__pOIIO__xImageProcessorInput_int_int_ImageProcessedVisitor (this p_imageProcessorInput p_increaseX p_increaseY p_visitor)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    let p_increaseX = (jI p_increaseX)
    let p_increaseY = (jI p_increaseY)
    let p_visitor = (jI p_visitor)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    local l_increaseX : i64 = p_increaseX
    local l_increaseY : i64 = p_increaseY
    local l_visitor : i64 = p_visitor
    local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_subBufferedImageArray : i64 = (jr_newArray (jr_alen (deref l_bufferedImageArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_bufferedImage : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69664 : bool = true
    loop ()
        if (not (deref jfirst_N69664))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69664 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_subBufferedImageArray) (deref l_index) (jm_createBufferedImage_4__hOIIZ__xBufferedImage_int_int_boolean (deref l_imageUtil) (deref l_bufferedImage) (ji ((jm_getWidth_0 (deref l_bufferedImage)) + (deref l_increaseX))) (ji ((jm_getHeight_0 (deref l_bufferedImage)) + (deref l_increaseY))) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_visit_3__hOSI (deref l_visitor) (jr_aget (deref l_subBufferedImageArray) (deref l_index)) (jgetf_EMPTY_STRING (CanvasExpandUtil__uget_stringUtil this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

