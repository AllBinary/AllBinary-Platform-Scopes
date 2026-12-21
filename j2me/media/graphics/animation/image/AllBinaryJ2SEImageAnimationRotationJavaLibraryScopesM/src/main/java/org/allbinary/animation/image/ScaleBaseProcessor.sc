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
# jclass ScaleBaseProcessor extends Object
global ScaleBaseProcessor__sinit = 0:i64
global ScaleBaseProcessor__sv_instance = 0:i64
# jsig ScaleBaseProcessor__sget_instance -> i64
fn ScaleBaseProcessor__sget_instance ()
    returning i64
    (ScaleBaseProcessor__clinit)
    return (deref ScaleBaseProcessor__sv_instance)
# jsig ScaleBaseProcessor__sset_instance i64 -> i64
fn ScaleBaseProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScaleBaseProcessor__clinit)
    ScaleBaseProcessor__sv_instance = v
    return v
# jsig ScaleBaseProcessor__clinit -> i64
fn ScaleBaseProcessor__clinit ()
    returning i64
    if ((deref ScaleBaseProcessor__sinit) != 0:i64)
        return 0:i64
    ScaleBaseProcessor__sinit = 1:i64
    (Object__clinit)
    ScaleBaseProcessor__sv_instance = (ScaleBaseProcessor__new_0)
    return 0:i64
# jsig ScaleBaseProcessor__initFields i64 -> i64
fn ScaleBaseProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScaleBaseProcessor__init_0 i64 -> i64
fn ScaleBaseProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScaleBaseProcessor__initFields this)
# jsig ScaleBaseProcessor__new_0 -> i64
fn ScaleBaseProcessor__new_0 ()
    returning i64
    (ScaleBaseProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ScaleBaseProcessor) (deref jsize_ScaleBaseProcessor))
    (ScaleBaseProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScaleBaseProcessor__s_getInstance_0 -> i64
fn ScaleBaseProcessor__s_getInstance_0 ()
    returning i64
    (ScaleBaseProcessor__clinit)
    return (ScaleBaseProcessor__sget_instance)
# jsig ScaleBaseProcessor__m_update_8__pOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ScaleBaseProcessor__m_update_8__pOAAIDDDD__xImage_ImageA_ImageA_int_float_float_float_float (this p_originalImage p_originalImageArray p_imageToShowArray p_index p_scaleX p_scaleY p_maxScaleX p_maxScaleY)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_originalImageArray = (jI p_originalImageArray)
    let p_imageToShowArray = (jI p_imageToShowArray)
    let p_index = (jI p_index)
    let p_scaleX = (jI p_scaleX)
    let p_scaleY = (jI p_scaleY)
    let p_maxScaleX = (jI p_maxScaleX)
    let p_maxScaleY = (jI p_maxScaleY)
    local l_originalImage : i64 = p_originalImage
    local l_originalImageArray : i64 = p_originalImageArray
    local l_imageToShowArray : i64 = p_imageToShowArray
    local l_index : i64 = p_index
    local l_scaleX : i64 = p_scaleX
    local l_scaleY : i64 = p_scaleY
    local l_maxScaleX : i64 = p_maxScaleX
    local l_maxScaleY : i64 = p_maxScaleY
    return 0:i64

