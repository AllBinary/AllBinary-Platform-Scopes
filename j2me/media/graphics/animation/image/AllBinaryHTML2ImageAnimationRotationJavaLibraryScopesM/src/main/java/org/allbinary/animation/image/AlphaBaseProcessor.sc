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
# jclass AlphaBaseProcessor extends Object
global AlphaBaseProcessor__sinit = 0:i64
global AlphaBaseProcessor__sv_instance = 0:i64
# jsig AlphaBaseProcessor__sget_instance -> i64
fn AlphaBaseProcessor__sget_instance ()
    returning i64
    (AlphaBaseProcessor__clinit)
    return (deref AlphaBaseProcessor__sv_instance)
# jsig AlphaBaseProcessor__sset_instance i64 -> i64
fn AlphaBaseProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (AlphaBaseProcessor__clinit)
    AlphaBaseProcessor__sv_instance = v
    return v
# jsig AlphaBaseProcessor__clinit -> i64
fn AlphaBaseProcessor__clinit ()
    returning i64
    if ((deref AlphaBaseProcessor__sinit) != 0:i64)
        return 0:i64
    AlphaBaseProcessor__sinit = 1:i64
    (Object__clinit)
    AlphaBaseProcessor__sv_instance = (AlphaBaseProcessor__new_0)
    return 0:i64
# jsig AlphaBaseProcessor__initFields i64 -> i64
fn AlphaBaseProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AlphaBaseProcessor__init_0 i64 -> i64
fn AlphaBaseProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AlphaBaseProcessor__initFields this)
# jsig AlphaBaseProcessor__new_0 -> i64
fn AlphaBaseProcessor__new_0 ()
    returning i64
    (AlphaBaseProcessor__clinit)
    local this : i64 = (jnew (deref jcid_AlphaBaseProcessor) (deref jsize_AlphaBaseProcessor))
    (AlphaBaseProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlphaBaseProcessor__s_getInstance_0 -> i64
fn AlphaBaseProcessor__s_getInstance_0 ()
    returning i64
    (AlphaBaseProcessor__clinit)
    return (AlphaBaseProcessor__sget_instance)
# jsig AlphaBaseProcessor__m_setAlpha_4__pOOOI__xImageModifierUtil_Image_Image_int i64 i64 i64 i64 i64 -> i64
fn AlphaBaseProcessor__m_setAlpha_4__pOOOI__xImageModifierUtil_Image_Image_int (this p_imageModifierUtil p_originalImage p_imageToShow p_alpha)
    returning i64
    let this = (jI this)
    let p_imageModifierUtil = (jI p_imageModifierUtil)
    let p_originalImage = (jI p_originalImage)
    let p_imageToShow = (jI p_imageToShow)
    let p_alpha = (jI p_alpha)
    local l_imageModifierUtil : i64 = p_imageModifierUtil
    local l_originalImage : i64 = p_originalImage
    local l_imageToShow : i64 = p_imageToShow
    local l_alpha : i64 = p_alpha
    return 0:i64

