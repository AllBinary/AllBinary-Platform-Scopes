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
# jclass CanvasTrimUtil extends Object
# jfield CanvasTrimUtil logUtil stringUtil
global CanvasTrimUtil__sinit = 0:i64
global CanvasTrimUtil__sv_instance = 0:i64
# jsig CanvasTrimUtil__sget_instance -> i64
fn CanvasTrimUtil__sget_instance ()
    returning i64
    (CanvasTrimUtil__clinit)
    return (deref CanvasTrimUtil__sv_instance)
# jsig CanvasTrimUtil__sset_instance i64 -> i64
fn CanvasTrimUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CanvasTrimUtil__clinit)
    CanvasTrimUtil__sv_instance = v
    return v
# jsig CanvasTrimUtil__clinit -> i64
fn CanvasTrimUtil__clinit ()
    returning i64
    if ((deref CanvasTrimUtil__sinit) != 0:i64)
        return 0:i64
    CanvasTrimUtil__sinit = 1:i64
    (Object__clinit)
    CanvasTrimUtil__sv_instance = (CanvasTrimUtil__new_0)
    return 0:i64
# jsig CanvasTrimUtil__initFields i64 -> i64
fn CanvasTrimUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CanvasTrimUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasTrimUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CanvasTrimUtil__init_0 i64 -> i64
fn CanvasTrimUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CanvasTrimUtil__initFields this)
# jsig CanvasTrimUtil__new_0 -> i64
fn CanvasTrimUtil__new_0 ()
    returning i64
    (CanvasTrimUtil__clinit)
    local this : i64 = (jnew (deref jcid_CanvasTrimUtil) (deref jsize_CanvasTrimUtil))
    (CanvasTrimUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasTrimUtil__s_getInstance_0 -> i64
fn CanvasTrimUtil__s_getInstance_0 ()
    returning i64
    (CanvasTrimUtil__clinit)
    return (CanvasTrimUtil__sget_instance)
# jsig CanvasTrimUtil__m_process_6__pOIIIIO__xImageProcessorInput_int_int_int_int_ImageProcessedVisitor i64 i64 i64 i64 i64 i64 i64 -> i64
fn CanvasTrimUtil__m_process_6__pOIIIIO__xImageProcessorInput_int_int_int_int_ImageProcessedVisitor (this p_imageProcessorInput p_cutCanvasFromLeftReduction p_cutCanvasFromTopReduction p_cutCanvasFromRightReduction p_cutCanvasFromBottomReduction p_visitor)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    let p_cutCanvasFromLeftReduction = (jI p_cutCanvasFromLeftReduction)
    let p_cutCanvasFromTopReduction = (jI p_cutCanvasFromTopReduction)
    let p_cutCanvasFromRightReduction = (jI p_cutCanvasFromRightReduction)
    let p_cutCanvasFromBottomReduction = (jI p_cutCanvasFromBottomReduction)
    let p_visitor = (jI p_visitor)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    local l_cutCanvasFromLeftReduction : i64 = p_cutCanvasFromLeftReduction
    local l_cutCanvasFromTopReduction : i64 = p_cutCanvasFromTopReduction
    local l_cutCanvasFromRightReduction : i64 = p_cutCanvasFromRightReduction
    local l_cutCanvasFromBottomReduction : i64 = p_cutCanvasFromBottomReduction
    local l_visitor : i64 = p_visitor
    local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_subBufferedImageArray : i64 = (jr_newArray (jr_alen (deref l_bufferedImageArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_bufferedImage : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67711 : bool = true
    loop ()
        if (not (deref jfirst_N67711))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67711 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_subBufferedImageArray) (deref l_index) (jm_getSubimage_4__hIIUU (deref l_bufferedImage) (deref l_cutCanvasFromLeftReduction) (deref l_cutCanvasFromTopReduction) (ji ((ji ((jm_getWidth_0 (deref l_bufferedImage)) - (deref l_cutCanvasFromLeftReduction))) - (deref l_cutCanvasFromRightReduction))) (ji ((ji ((jm_getHeight_0 (deref l_bufferedImage)) - (deref l_cutCanvasFromTopReduction))) - (deref l_cutCanvasFromBottomReduction)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_visit_3__hOSI (deref l_visitor) (jr_aget (deref l_subBufferedImageArray) (deref l_index)) (jgetf_EMPTY_STRING (CanvasTrimUtil__uget_stringUtil this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

