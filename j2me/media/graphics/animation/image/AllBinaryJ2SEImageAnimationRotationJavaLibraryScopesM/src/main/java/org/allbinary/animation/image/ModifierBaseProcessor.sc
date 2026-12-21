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
# jclass ModifierBaseProcessor extends Object
global ModifierBaseProcessor__sinit = 0:i64
global ModifierBaseProcessor__sv_instance = 0:i64
# jsig ModifierBaseProcessor__sget_instance -> i64
fn ModifierBaseProcessor__sget_instance ()
    returning i64
    (ModifierBaseProcessor__clinit)
    return (deref ModifierBaseProcessor__sv_instance)
# jsig ModifierBaseProcessor__sset_instance i64 -> i64
fn ModifierBaseProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (ModifierBaseProcessor__clinit)
    ModifierBaseProcessor__sv_instance = v
    return v
# jsig ModifierBaseProcessor__clinit -> i64
fn ModifierBaseProcessor__clinit ()
    returning i64
    if ((deref ModifierBaseProcessor__sinit) != 0:i64)
        return 0:i64
    ModifierBaseProcessor__sinit = 1:i64
    (Object__clinit)
    ModifierBaseProcessor__sv_instance = (ModifierBaseProcessor__new_0)
    return 0:i64
# jsig ModifierBaseProcessor__initFields i64 -> i64
fn ModifierBaseProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ModifierBaseProcessor__init_0 i64 -> i64
fn ModifierBaseProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ModifierBaseProcessor__initFields this)
# jsig ModifierBaseProcessor__new_0 -> i64
fn ModifierBaseProcessor__new_0 ()
    returning i64
    (ModifierBaseProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ModifierBaseProcessor) (deref jsize_ModifierBaseProcessor))
    (ModifierBaseProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ModifierBaseProcessor__s_getInstance_0 -> i64
fn ModifierBaseProcessor__s_getInstance_0 ()
    returning i64
    (ModifierBaseProcessor__clinit)
    return (ModifierBaseProcessor__sget_instance)
# jsig ModifierBaseProcessor__m_updateColor_5__pOOOIO__xImageModifierUtil_Image_Image_int_BasicColor i64 i64 i64 i64 i64 i64 -> i64
fn ModifierBaseProcessor__m_updateColor_5__pOOOIO__xImageModifierUtil_Image_Image_int_BasicColor (this p_imageModifierUtil p_originalImage p_imageToShow p_index p_basicColor)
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
    return 0:i64
# jsig ModifierBaseProcessor__m_updateAlpha_5__pOOOII__xImageModifierUtil_Image_Image_int_int i64 i64 i64 i64 i64 i64 -> i64
fn ModifierBaseProcessor__m_updateAlpha_5__pOOOII__xImageModifierUtil_Image_Image_int_int (this p_imageModifierUtil p_originalImage p_imageToShow p_index p_alpha)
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
    return 0:i64

