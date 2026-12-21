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
# jclass AlphaProcessor extends ModifierBaseProcessor
global AlphaProcessor__sinit = 0:i64
global AlphaProcessor__sv_instanceC = 0:i64
# jsig AlphaProcessor__sget_instanceC -> i64
fn AlphaProcessor__sget_instanceC ()
    returning i64
    (AlphaProcessor__clinit)
    return (deref AlphaProcessor__sv_instanceC)
# jsig AlphaProcessor__sset_instanceC i64 -> i64
fn AlphaProcessor__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (AlphaProcessor__clinit)
    AlphaProcessor__sv_instanceC = v
    return v
# jsig AlphaProcessor__clinit -> i64
fn AlphaProcessor__clinit ()
    returning i64
    if ((deref AlphaProcessor__sinit) != 0:i64)
        return 0:i64
    AlphaProcessor__sinit = 1:i64
    (ModifierBaseProcessor__clinit)
    AlphaProcessor__sv_instanceC = (AlphaProcessor__new_0)
    return 0:i64
# jsig AlphaProcessor__initFields i64 -> i64
fn AlphaProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AlphaProcessor__init_0 i64 -> i64
fn AlphaProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ModifierBaseProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AlphaProcessor__initFields this)
# jsig AlphaProcessor__new_0 -> i64
fn AlphaProcessor__new_0 ()
    returning i64
    (AlphaProcessor__clinit)
    local this : i64 = (jnew (deref jcid_AlphaProcessor) (deref jsize_AlphaProcessor))
    (AlphaProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlphaProcessor__s_getInstance_0 -> i64
fn AlphaProcessor__s_getInstance_0 ()
    returning i64
    (AlphaProcessor__clinit)
    return (AlphaProcessor__sget_instanceC)
# jsig AlphaProcessor__m_updateAlpha_5__pOOOII__xImageModifierUtil_Image_Image_int_int i64 i64 i64 i64 i64 i64 -> i64
fn AlphaProcessor__m_updateAlpha_5__pOOOII__xImageModifierUtil_Image_Image_int_int (this p_imageModifierUtil p_originalImage p_imageToShow p_index p_alpha)
    returning i64
    let this = (jI this)
    let p_imageModifierUtil = (jI p_imageModifierUtil)
    let p_originalImage = (jI p_originalImage)
    let p_imageToShow = (jI p_imageToShow)
    let p_index = (jI p_index)
    let p_alpha = (jI p_alpha)
    local l_imageModifierUtil : i64 = p_imageModifierUtil
    local l_originalImage : i64 = p_originalImage
    local l_imageToShow : i64 = p_imageToShow
    local l_index : i64 = p_index
    local l_alpha : i64 = p_alpha
    (jm_setAlpha_4__hOOII__xImage_Image_int_int (deref l_imageModifierUtil) (deref l_originalImage) (deref l_imageToShow) (deref l_index) (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

