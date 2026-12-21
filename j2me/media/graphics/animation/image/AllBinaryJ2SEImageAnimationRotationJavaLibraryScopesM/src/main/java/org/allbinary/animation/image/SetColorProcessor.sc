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
# jclass SetColorProcessor extends ModifierBaseProcessor
global SetColorProcessor__sinit = 0:i64
global SetColorProcessor__sv_instanceC = 0:i64
# jsig SetColorProcessor__sget_instanceC -> i64
fn SetColorProcessor__sget_instanceC ()
    returning i64
    (SetColorProcessor__clinit)
    return (deref SetColorProcessor__sv_instanceC)
# jsig SetColorProcessor__sset_instanceC i64 -> i64
fn SetColorProcessor__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (SetColorProcessor__clinit)
    SetColorProcessor__sv_instanceC = v
    return v
# jsig SetColorProcessor__clinit -> i64
fn SetColorProcessor__clinit ()
    returning i64
    if ((deref SetColorProcessor__sinit) != 0:i64)
        return 0:i64
    SetColorProcessor__sinit = 1:i64
    (ModifierBaseProcessor__clinit)
    SetColorProcessor__sv_instanceC = (SetColorProcessor__new_0)
    return 0:i64
# jsig SetColorProcessor__initFields i64 -> i64
fn SetColorProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SetColorProcessor__init_0 i64 -> i64
fn SetColorProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ModifierBaseProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SetColorProcessor__initFields this)
# jsig SetColorProcessor__new_0 -> i64
fn SetColorProcessor__new_0 ()
    returning i64
    (SetColorProcessor__clinit)
    local this : i64 = (jnew (deref jcid_SetColorProcessor) (deref jsize_SetColorProcessor))
    (SetColorProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SetColorProcessor__s_getInstance_0 -> i64
fn SetColorProcessor__s_getInstance_0 ()
    returning i64
    (SetColorProcessor__clinit)
    return (SetColorProcessor__sget_instanceC)
# jsig SetColorProcessor__m_updateColor_5__pOOOIO__xImageModifierUtil_Image_Image_int_BasicColor i64 i64 i64 i64 i64 i64 -> i64
fn SetColorProcessor__m_updateColor_5__pOOOIO__xImageModifierUtil_Image_Image_int_BasicColor (this p_imageModifierUtil p_originalImage p_imageToShow p_index p_basicColor)
    returning i64
    let this = (jI this)
    let p_imageModifierUtil = (jI p_imageModifierUtil)
    let p_originalImage = (jI p_originalImage)
    let p_imageToShow = (jI p_imageToShow)
    let p_index = (jI p_index)
    let p_basicColor = (jI p_basicColor)
    local l_imageModifierUtil : i64 = p_imageModifierUtil
    local l_originalImage : i64 = p_originalImage
    local l_imageToShow : i64 = p_imageToShow
    local l_index : i64 = p_index
    local l_basicColor : i64 = p_basicColor
    (jm_setColor_4__hOOIO__xImage_Image_int_BasicColor (deref l_imageModifierUtil) (deref l_originalImage) (deref l_imageToShow) (deref l_index) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

