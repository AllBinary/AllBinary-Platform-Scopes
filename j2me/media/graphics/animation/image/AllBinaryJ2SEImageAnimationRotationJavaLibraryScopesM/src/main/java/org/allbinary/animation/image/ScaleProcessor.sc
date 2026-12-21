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
# jpackage org.allbinary.animation.image
# jclass ScaleProcessor extends ScaleBaseProcessor
# jfield ScaleProcessor logUtil commonStrings imageScaleUtil
global ScaleProcessor__sinit = 0:i64
global ScaleProcessor__sv_instanceC = 0:i64
# jsig ScaleProcessor__sget_instanceC -> i64
fn ScaleProcessor__sget_instanceC ()
    returning i64
    (ScaleProcessor__clinit)
    return (deref ScaleProcessor__sv_instanceC)
# jsig ScaleProcessor__sset_instanceC i64 -> i64
fn ScaleProcessor__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (ScaleProcessor__clinit)
    ScaleProcessor__sv_instanceC = v
    return v
# jsig ScaleProcessor__clinit -> i64
fn ScaleProcessor__clinit ()
    returning i64
    if ((deref ScaleProcessor__sinit) != 0:i64)
        return 0:i64
    ScaleProcessor__sinit = 1:i64
    (ScaleBaseProcessor__clinit)
    ScaleProcessor__sv_instanceC = (ScaleProcessor__new_0)
    return 0:i64
# jsig ScaleProcessor__initFields i64 -> i64
fn ScaleProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (ScaleProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScaleProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScaleProcessor__uset_imageScaleUtil this (ImageScaleUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScaleProcessor__init_0 i64 -> i64
fn ScaleProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ScaleBaseProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScaleProcessor__initFields this)
# jsig ScaleProcessor__new_0 -> i64
fn ScaleProcessor__new_0 ()
    returning i64
    (ScaleProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ScaleProcessor) (deref jsize_ScaleProcessor))
    (ScaleProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScaleProcessor__s_getInstance_0 -> i64
fn ScaleProcessor__s_getInstance_0 ()
    returning i64
    (ScaleProcessor__clinit)
    return (ScaleProcessor__sget_instanceC)
# jsig ScaleProcessor__m_update_8__pOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ScaleProcessor__m_update_8__pOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float (this p_originalImage p_originalImageArray p_ximageToShowArray p_unused p_scaleX p_scaleY p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_originalImageArray = (jI p_originalImageArray)
    let p_ximageToShowArray = (jI p_ximageToShowArray)
    let p_unused = (jI p_unused)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_originalImage : i64 = p_originalImage
    local l_originalImageArray : i64 = p_originalImageArray
    local l_ximageToShowArray : i64 = p_ximageToShowArray
    local l_unused : i64 = p_unused
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    loop ()
        (jm_scale2_8__hOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float (ScaleProcessor__uget_imageScaleUtil this) (deref l_originalImage) (deref l_originalImageArray) (deref l_ximageToShowArray) (deref l_unused) (deref l_scaleX) (deref l_scaleY) (deref l_maxScaleX) (deref l_maxScaleY))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ScaleProcessor__uget_logUtil this) (jgetf_EXCEPTION (ScaleProcessor__uget_commonStrings this)) this (jgetf_UPDATE (ScaleProcessor__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

