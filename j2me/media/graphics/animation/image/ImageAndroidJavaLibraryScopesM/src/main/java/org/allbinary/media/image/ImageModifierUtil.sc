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
# jclass ImageModifierUtil extends Object
# jfield ImageModifierUtil paint
global ImageModifierUtil__sinit = 0:i64
# jsig ImageModifierUtil__clinit -> i64
fn ImageModifierUtil__clinit ()
    returning i64
    if ((deref ImageModifierUtil__sinit) != 0:i64)
        return 0:i64
    ImageModifierUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageModifierUtil__initFields i64 -> i64
fn ImageModifierUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageModifierUtil__uset_paint this (Paint__new_1 (Paint__sget_ANTI_ALIAS_FLAG)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__init_0 i64 -> i64
fn ImageModifierUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ImageModifierUtil__initFields this)
# jsig ImageModifierUtil__new_0 -> i64
fn ImageModifierUtil__new_0 ()
    returning i64
    (ImageModifierUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageModifierUtil) (deref jsize_ImageModifierUtil))
    (ImageModifierUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageModifierUtil__s_getInstanceOrCreate_0 -> i64
fn ImageModifierUtil__s_getInstanceOrCreate_0 ()
    returning i64
    (ImageModifierUtil__clinit)
    return (ImageModifierUtil__new_0)
# jsig ImageModifierUtil__m_setColor_4__pOOIO__xImage_Image_int_BasicColor i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_setColor_4__pOOIO__xImage_Image_int_BasicColor (this p_unusedOriginalImage p_image p_imageIndex p_basicColor)
    returning i64
    let this = (jI this)
    let p_unusedOriginalImage = (jI p_unusedOriginalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_basicColor = (jI p_basicColor)
    local l_unusedOriginalImage : i64 = p_unusedOriginalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_basicColor : i64 = p_basicColor
    (jm_setColorFilter_1__hO__xPorterDuffColorFilter (ImageModifierUtil__uget_paint this) (PorterDuffColorFilter__new_2 (jm_intValue_0 (deref l_basicColor)) (jgetf_SRC_IN (PorterDuff__sget_Mode))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_changeColor_4__pOOIO__xImage_Image_int_BasicColor i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_changeColor_4__pOOIO__xImage_Image_int_BasicColor (this p_unusedOriginalImage p_image p_imageIndex p_basicColor)
    returning i64
    let this = (jI this)
    let p_unusedOriginalImage = (jI p_unusedOriginalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_basicColor = (jI p_basicColor)
    local l_unusedOriginalImage : i64 = p_unusedOriginalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_basicColor : i64 = p_basicColor
    (jm_setColorFilter_1__hO__xPorterDuffColorFilter (ImageModifierUtil__uget_paint this) (PorterDuffColorFilter__new_2 (jm_intValue_0 (deref l_basicColor)) (jgetf_SRC_IN (PorterDuff__sget_Mode))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_setAlpha_4__pOOII__xImage_Image_int_int i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlpha_4__pOOII__xImage_Image_int_int (this p_originalImage p_image p_imageIndex p_alphaInt)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_alphaInt = (jI p_alphaInt)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_alphaInt : i64 = p_alphaInt
    if (jt (jb ((deref l_alphaInt) != (jm_getAlpha_0 (ImageModifierUtil__uget_paint this)))))
        (jm_setAlpha_1__hI (ImageModifierUtil__uget_paint this) (deref l_alphaInt))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageModifierUtil__m_getImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageModifierUtil__m_getImageArray_1__pA__xImageA (this p_originalImageArray)
    returning i64
    let this = (jI this)
    let p_originalImageArray = (jI p_originalImageArray)
    local l_originalImageArray : i64 = p_originalImageArray
    return (deref l_originalImageArray)
# jsig ImageModifierUtil__m_handleImage_3__pAIO__xImageA_int_Image i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_handleImage_3__pAIO__xImageA_int_Image (this p_imageArray p_index p_image)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_index = (jI p_index)
    let p_image = (jI p_image)
    local l_imageArray : i64 = p_imageArray
    local l_index : i64 = p_index
    local l_image : i64 = p_image
    return 0:i64
# jsig ImageModifierUtil__m_reset_0 i64 -> i64
fn ImageModifierUtil__m_reset_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

