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
# jfield ImageModifierUtil logUtil commonStrings resourceCallbackStrings playnUtil alphaArray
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
    (ImageModifierUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageModifierUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageModifierUtil__uset_resourceCallbackStrings this (ResourceCallbackStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageModifierUtil__uset_playnUtil this (HTMLPlaynUtil__s_getInstance_0))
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
    return 0:i64
# jsig ImageModifierUtil__m_setAlpha_4__pOOII__xImage_Image_int_int i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlpha_4__pOOII__xImage_Image_int_int (this p_originalImage p_image p_imageIndex p_alpha)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_alpha = (jI p_alpha)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_alpha : i64 = p_alpha
    local l_alphaF : i64 = (jd2f (jl2d (deref l_alpha)))
    local l_alphaFloat : i64 = (jd2f (jd ((jf (deref l_alphaF)) / (jf (jd 255.0:f64)))))
    (jm_setAlphaF_4__hOOID__xImage_Image_int_float this (deref l_originalImage) (deref l_image) (deref l_imageIndex) (deref l_alphaFloat))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_setAlphaF_4__pOOID__xImage_Image_int_float i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlphaF_4__pOOID__xImage_Image_int_float (this p_originalImage p_image p_imageIndex p_alpha)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_alpha = (jI p_alpha)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_alpha : i64 = p_alpha
    if (jt (jr_aget (ImageModifierUtil__uget_alphaArray this) (deref l_imageIndex)))
        (jr_aset (ImageModifierUtil__uget_alphaArray this) (deref l_imageIndex) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setAlpha2_4__hOOID__xImage_Image_int_float this (deref l_originalImage) (deref l_image) (deref l_imageIndex) (deref l_alpha))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageModifierUtil__m_setAlpha2_4__pOOID__xImage_Image_int_float i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlpha2_4__pOOID__xImage_Image_int_float (this p_originalImage p_image p_imageIndex p_alpha)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_alpha = (jI p_alpha)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_alpha : i64 = p_alpha
    local l_htmlImage : i64 = (deref l_image)
    local l_canvasImage : i64 = (jm_getImage_0 (deref l_htmlImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_originalPlaynImage : i64 = (jm_getImage_0 (deref l_originalImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (jm_getCanvas_1__hO__xImageImpl (ImageModifierUtil__uget_playnUtil this) (deref l_canvasImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_canvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_1__hD (deref l_canvas) (deref l_alpha))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_draw_3__hOII__xCoreImage_int_int (deref l_canvas) (deref l_originalPlaynImage) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_setAlpha3_2__pOD__xImage_float i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlpha3_2__pOD__xImage_float (this p_image p_alpha)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_alpha = (jI p_alpha)
    local l_image : i64 = p_image
    local l_alpha : i64 = p_alpha
    local l_alphaF : i64 = (deref l_alpha)
    local l_alphaFloat : i64 = (jd2f (jd ((jf (deref l_alphaF)) / (jf (jd 255.0:f64)))))
    local l_htmlImage : i64 = (deref l_image)
    local l_canvasImage : i64 = (jm_getImage_0 (deref l_htmlImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_canvas : i64 = (jm_getCanvas_1__hO__xImageImpl (ImageModifierUtil__uget_playnUtil this) (deref l_canvasImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAlpha_1__hD (deref l_canvas) (deref l_alphaFloat))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_getImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageModifierUtil__m_getImageArray_1__pA__xImageA (this p_originalImageArray)
    returning i64
    let this = (jI this)
    let p_originalImageArray = (jI p_originalImageArray)
    local l_originalImageArray : i64 = p_originalImageArray
    local l_size : i64 = (jr_alen (deref l_originalImageArray))
    (ImageModifierUtil__uset_alphaArray this (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N79977 : bool = true
    loop ()
        if (not (deref jfirst_N79977))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N79977 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_imageArray) (deref l_index) (jr_aget (deref l_originalImageArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_handleImage_3__hAIO this (deref l_imageArray) (deref l_index) (jr_aget (deref l_originalImageArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageArray)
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
    local l_image3 : i64 = (jm_getImage_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_image3) != 0:i64)))
        if (jt (jb ((jt (jb ((jt (jm_isReady_0 (deref l_image3))) or (jt (jb ((jladd (jm_width_0 (deref l_image3)) (jm_height_0 (deref l_image3))) <= 0:i64)))))) or (jt (jb ((jm_getName_0 (deref l_image)) == (jgetf_FROM_DATA (ImageModifierUtil__uget_resourceCallbackStrings this))))))))
            (jm_copy_4__hAIOO__xImageA_int_Image_CoreImage this (deref l_imageArray) (deref l_index) (deref l_image) (deref l_image3))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            local l_callback : i64 = (ImageCopyCallback__new_6 this this (deref l_imageArray) (deref l_index) (deref l_image) (deref l_image3))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_addCallback_1__hO__xCallback (deref l_image3) (deref l_callback))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_putF_3__hSOS (ImageModifierUtil__uget_logUtil this) (jr_concat (jgetf_NULL (ImageModifierUtil__uget_resourceCallbackStrings this)) (jr_strOfBool (jm_isMutable_0 (deref l_image)))) this (jgetf_HANDLE_IMAGE (ImageModifierUtil__uget_resourceCallbackStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageModifierUtil__m_copy_4__pAIOO__xImageA_int_Image_CoreImage i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_copy_4__pAIOO__xImageA_int_Image_CoreImage (this p_imageArray p_index p_image p_image3)
    returning i64
    let this = (jI this)
    let p_imageArray = (jI p_imageArray)
    let p_index = (jI p_index)
    let p_image = (jI p_image)
    let p_image3 = (jI p_image3)
    local l_imageArray : i64 = p_imageArray
    local l_index : i64 = p_index
    local l_image : i64 = p_image
    local l_image3 : i64 = p_image3
    loop ()
        local l_image2 : i64 = (Image__s_createImageWH_2__hII (ji (jm_width_0 (deref l_image3))) (ji (jm_height_0 (deref l_image3))))
        if ((deref jexc) != 0:i64)
            break;
        local l_graphics : i64 = (jm_getGraphics_0 (deref l_image2))
        if ((deref jexc) != 0:i64)
            break;
        (jm_drawImage_4__hOIII__xImage_int_int_int (deref l_graphics) (deref l_image) 0:i64 0:i64 (Anchor__sget_TOP_LEFT))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_imageArray) (deref l_index) (deref l_image2))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_putF_3__hSOS (ImageModifierUtil__uget_logUtil this) (jr_concat (jgetf_EXCEPTION_LABEL (ImageModifierUtil__uget_commonStrings this)) (jgetf_DONE (ImageModifierUtil__uget_resourceCallbackStrings this))) this (jgetf_HANDLE_IMAGE (ImageModifierUtil__uget_resourceCallbackStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_reset_0 i64 -> i64
fn ImageModifierUtil__m_reset_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jr_alen (ImageModifierUtil__uget_alphaArray this))
    local l_index : i64 = 0:i64
    local jfirst_N82489 : bool = true
    loop ()
        if (not (deref jfirst_N82489))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N82489 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (ImageModifierUtil__uget_alphaArray this) (deref l_index) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageCopyCallback extends Object implements Callback
# jfield ImageCopyCallback jouter imageModifierUtil imageArray index image image3
# jouter ImageCopyCallback ImageModifierUtil
global ImageCopyCallback__sinit = 0:i64
# jsig ImageCopyCallback__clinit -> i64
fn ImageCopyCallback__clinit ()
    returning i64
    if ((deref ImageCopyCallback__sinit) != 0:i64)
        return 0:i64
    ImageCopyCallback__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ImageCopyCallback__initFields i64 -> i64
fn ImageCopyCallback__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageCopyCallback__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageCopyCallback__init_6 (this p_jouter p_imageModifierUtil p_imageArray p_index p_image p_image3)
    returning i64
    let this = (jI this)
    let p_jouter = (jI p_jouter)
    let p_imageModifierUtil = (jI p_imageModifierUtil)
    let p_imageArray = (jI p_imageArray)
    let p_index = (jI p_index)
    let p_image = (jI p_image)
    let p_image3 = (jI p_image3)
    (ImageCopyCallback__uset_jouter this p_jouter)
    local l_imageModifierUtil : i64 = p_imageModifierUtil
    local l_imageArray : i64 = p_imageArray
    local l_index : i64 = p_index
    local l_image : i64 = p_image
    local l_image3 : i64 = p_image3
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyCallback__initFields this)
    (ImageCopyCallback__uset_imageModifierUtil this (deref l_imageModifierUtil))
    (ImageCopyCallback__uset_imageArray this (deref l_imageArray))
    (ImageCopyCallback__uset_index this (deref l_index))
    (ImageCopyCallback__uset_image this (deref l_image))
    (ImageCopyCallback__uset_image3 this (deref l_image3))
    return 0:i64
# jsig ImageCopyCallback__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn ImageCopyCallback__new_6 (p_jouter p_imageModifierUtil p_imageArray p_index p_image p_image3)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_imageModifierUtil = (jI p_imageModifierUtil)
    let p_imageArray = (jI p_imageArray)
    let p_index = (jI p_index)
    let p_image = (jI p_image)
    let p_image3 = (jI p_image3)
    (ImageCopyCallback__clinit)
    local this : i64 = (jnew (deref jcid_ImageCopyCallback) (deref jsize_ImageCopyCallback))
    (ImageCopyCallback__init_6 (deref this) p_jouter p_imageModifierUtil p_imageArray p_index p_image p_image3)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCopyCallback__m_onSuccess_1__pO__xAny i64 i64 -> i64
fn ImageCopyCallback__m_onSuccess_1__pO__xAny (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceCallbackStrings : i64 = (jgetf_resourceCallbackStrings (ImageCopyCallback__uget_imageModifierUtil this))
    (jm_putF_3__hSOS (deref l_logUtil) (jr_concat (jgetf_DONE (deref l_resourceCallbackStrings)) (jm_getName_0 (ImageCopyCallback__uget_image this))) this (jgetf_HANDLE_IMAGE (deref l_resourceCallbackStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_copy_4__hAIOO (ImageCopyCallback__uget_imageModifierUtil this) (ImageCopyCallback__uget_imageArray this) (ImageCopyCallback__uget_index this) (ImageCopyCallback__uget_image this) (ImageCopyCallback__uget_image3 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCopyCallback__m_onFailure_1__pO__xThrowable i64 i64 -> i64
fn ImageCopyCallback__m_onFailure_1__pO__xThrowable (this p_e)
    returning i64
    let this = (jI this)
    let p_e = (jI p_e)
    local l_e : i64 = p_e
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_resourceCallbackStrings : i64 = (jgetf_resourceCallbackStrings (ImageCopyCallback__uget_imageModifierUtil this))
    (jm_put_4__hSOSO (deref l_logUtil) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_EXCEPTION_LABEL (jgetf_commonStrings (ImageCopyCallback__uget_imageModifierUtil this)))) (jgetf_ERROR (deref l_resourceCallbackStrings))) (jm_getName_0 (ImageCopyCallback__uget_image this)))) this (jgetf_HANDLE_IMAGE (deref l_resourceCallbackStrings)) (deref l_e))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

