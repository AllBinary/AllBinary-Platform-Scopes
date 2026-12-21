#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jclass ImageUtil extends Object
# jfield ImageUtil commonStrings commonSeps IIOIMAGE_POOL_NAME CREATE_BUFFERED_IMAGE
global ImageUtil__sinit = 0:i64
global ImageUtil__sv_instance = 0:i64
# jsig ImageUtil__sget_instance -> i64
fn ImageUtil__sget_instance ()
    returning i64
    (ImageUtil__clinit)
    return (deref ImageUtil__sv_instance)
# jsig ImageUtil__sset_instance i64 -> i64
fn ImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageUtil__clinit)
    ImageUtil__sv_instance = v
    return v
# jsig ImageUtil__clinit -> i64
fn ImageUtil__clinit ()
    returning i64
    if ((deref ImageUtil__sinit) != 0:i64)
        return 0:i64
    ImageUtil__sinit = 1:i64
    (Object__clinit)
    ImageUtil__sv_instance = (ImageUtil__new_0)
    return 0:i64
# jsig ImageUtil__initFields i64 -> i64
fn ImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUtil__uset_IIOIMAGE_POOL_NAME this (jr_str "IIOIMAGE_POOL_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUtil__uset_CREATE_BUFFERED_IMAGE this (jr_str "createBufferedImage"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUtil__s_getInstance_0 -> i64
fn ImageUtil__s_getInstance_0 ()
    returning i64
    (ImageUtil__clinit)
    return (ImageUtil__sget_instance)
# jsig ImageUtil__init_0 i64 -> i64
fn ImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUtil__initFields this)
    return 0:i64
# jsig ImageUtil__new_0 -> i64
fn ImageUtil__new_0 ()
    returning i64
    (ImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageUtil) (deref jsize_ImageUtil))
    (ImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUtil__m_getDefaultConfiguration_0 i64 -> i64
fn ImageUtil__m_getDefaultConfiguration_0 (this)
    returning i64
    let this = (jI this)
    local l_ge : i64 = (GraphicsEnvironment__s_getLocalGraphicsEnvironment_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gd : i64 = (jm_getDefaultScreenDevice_0 (deref l_ge))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getDefaultConfiguration_0 (deref l_gd))
# jsig ImageUtil__m_create_2__pII i64 i64 i64 -> i64
fn ImageUtil__m_create_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_graphicsConfiguration : i64 = (jm_getDefaultConfiguration_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_createCompatibleImage_3__hIIU (deref l_graphicsConfiguration) (deref l_width) (deref l_height) (Transparency__sget_TRANSLUCENT))
# jsig ImageUtil__m_createBufferedImageForResize_3__pAIZ__xBufferedImageA_int_boolean i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImageForResize_3__pAIZ__xBufferedImageA_int_boolean (this p_bufferedImageArray p_percent p_scale)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_percent = (jI p_percent)
    let p_scale = (jI p_scale)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_percent : i64 = p_percent
    local l_scale : i64 = p_scale
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_scaledBufferedImageArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImage : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72266 : bool = true
    loop ()
        if (not (deref jfirst_N72266))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72266 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_newWidth : i64 = (jidiv (ji ((jm_getWidth_0 (deref l_bufferedImage)) * (deref l_percent))) 100:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_newHeight : i64 = (jidiv (ji ((jm_getHeight_0 (deref l_bufferedImage)) * (deref l_percent))) 100:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_scaledBufferedImageArray) (deref l_index) (jm_createBufferedImage_4__hOIIZ__xBufferedImage_int_int_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) (deref l_scale)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledBufferedImageArray)
# jsig ImageUtil__m_createBufferedImage2_3__pADZ__xBufferedImageA_float_boolean i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage2_3__pADZ__xBufferedImageA_float_boolean (this p_bufferedImageArray p_percent p_scale)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_percent = (jI p_percent)
    let p_scale = (jI p_scale)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_percent : i64 = p_percent
    local l_scale : i64 = p_scale
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_scaledBufferedImageArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImage : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72881 : bool = true
    loop ()
        if (not (deref jfirst_N72881))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72881 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_newWidth : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getWidth_0 (deref l_bufferedImage))))) * (jf (deref l_percent))))))
        if ((deref jexc) != 0:i64)
            break;
        local l_newHeight : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getHeight_0 (deref l_bufferedImage))))) * (jf (deref l_percent))))))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_scaledBufferedImageArray) (deref l_index) (jm_createBufferedImage_4__hOIIZ__xBufferedImage_int_int_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) (deref l_scale)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledBufferedImageArray)
# jsig ImageUtil__m_createBufferedImage3_4__pAIIZ__xBufferedImageA_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage3_4__pAIIZ__xBufferedImageA_int_int_boolean (this p_bufferedImageArray p_width p_height p_scale)
    returning i64
    let this = (jI this)
    let p_bufferedImageArray = (jI p_bufferedImageArray)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_scale = (jI p_scale)
    local l_bufferedImageArray : i64 = p_bufferedImageArray
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_scale : i64 = p_scale
    local l_size : i64 = (jr_alen (deref l_bufferedImageArray))
    local l_scaledBufferedImageArray : i64 = (jr_newArray (deref l_size))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73451 : bool = true
    loop ()
        if (not (deref jfirst_N73451))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73451 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_scaledBufferedImageArray) (deref l_index) (jm_createBufferedImage_4__hOIIZ this (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_width) (deref l_height) (deref l_scale)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledBufferedImageArray)
# jsig ImageUtil__m_createBufferedImageForSave_3__pOII__xBufferedImage_int_int i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImageForSave_3__pOII__xBufferedImage_int_int (this p_bufferedImage p_newWidth p_newHeight)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newWidth = (jI p_newWidth)
    let p_newHeight = (jI p_newHeight)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newWidth : i64 = p_newWidth
    local l_newHeight : i64 = p_newHeight
    return (jm_createBufferedImage_4__hOIIZ__xBufferedImage_int_int_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) 1:i64)
# jsig ImageUtil__m_createBufferedImage_4__pOIIZ__xBufferedImage_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage_4__pOIIZ__xBufferedImage_int_int_boolean (this p_bufferedImage p_newWidth p_newHeight p_scale)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newWidth = (jI p_newWidth)
    let p_newHeight = (jI p_newHeight)
    let p_scale = (jI p_scale)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newWidth : i64 = p_newWidth
    local l_newHeight : i64 = p_newHeight
    local l_scale : i64 = p_scale
    return (jm_createBufferedImageAllowTranslate_5__hOIIZZ__xBufferedImage_int_int_boolean_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) (deref l_scale) 0:i64)
# jsig ImageUtil__m_createBufferedImageAllowTranslate_5__pOIIZZ__xBufferedImage_int_int_boolean_boolean i64 i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImageAllowTranslate_5__pOIIZZ__xBufferedImage_int_int_boolean_boolean (this p_bufferedImage p_newWidth p_newHeight p_scale p_allowTranslate)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newWidth = (jI p_newWidth)
    let p_newHeight = (jI p_newHeight)
    let p_scale = (jI p_scale)
    let p_allowTranslate = (jI p_allowTranslate)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newWidth : i64 = p_newWidth
    local l_newHeight : i64 = p_newHeight
    local l_scale : i64 = p_scale
    local l_allowTranslate : i64 = p_allowTranslate
    local l_width : i64 = (jl2d (jm_getWidth_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jl2d (jm_getHeight_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_d_newWidth : i64 = (jl2d (deref l_newWidth))
    local l_d_newHeight : i64 = (jl2d (deref l_newHeight))
    local l_widthRatio : i64 = (jd ((jf (deref l_d_newWidth)) / (jf (deref l_width))))
    local l_heightRatio : i64 = (jd ((jf (deref l_d_newHeight)) / (jf (deref l_height))))
    local l_ratioX : i64 = (jd 1.0:f64)
    local l_ratioY : i64 = (jd 1.0:f64)
    if (jt (deref l_scale))
        l_ratioX = (deref l_widthRatio)
        l_ratioY = (deref l_heightRatio)
        _;
    local l_affineTransform : i64 = (AffineTransform__s_getScaleInstance_2__hDD (deref l_ratioX) (deref l_ratioY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jnot (deref l_scale))) and (jt (deref l_allowTranslate)))))
        local l_dx : i64 = (jd ((jf (jd ((jf (jl2d (deref l_newWidth))) - (jf (deref l_width))))) / (jf (jd 2.0:f64))))
        local l_dy : i64 = (jd ((jf (jd ((jf (jl2d (deref l_newHeight))) - (jf (deref l_height))))) / (jf (jd 2.0:f64))))
        (jm_translate_2__hDD (deref l_affineTransform) (deref l_dx) (deref l_dy))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_newBufferedImage : i64 = (BufferedImage__new_3 (deref l_newWidth) (deref l_newHeight) (BufferedImage__sget_TYPE_INT_ARGB_PRE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphics : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawRenderedImage_2__hOO__xBufferedImage_AffineTransform (deref l_graphics) (deref l_bufferedImage) (deref l_affineTransform))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)
# jsig ImageUtil__m_createBufferedImageWithLargerCanvas_3__pOII__xBufferedImage_int_int i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImageWithLargerCanvas_3__pOII__xBufferedImage_int_int (this p_bufferedImage p_newWidth p_newHeight)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newWidth = (jI p_newWidth)
    let p_newHeight = (jI p_newHeight)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newWidth : i64 = p_newWidth
    local l_newHeight : i64 = p_newHeight
    local l_width : i64 = (jl2d (jm_getWidth_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jl2d (jm_getHeight_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_d_newWidth : i64 = (jl2d (deref l_newWidth))
    local l_d_newHeight : i64 = (jl2d (deref l_newHeight))
    local l_widthRatio : i64 = (jd ((jf (deref l_d_newWidth)) / (jf (deref l_width))))
    local l_heightRatio : i64 = (jd ((jf (deref l_d_newHeight)) / (jf (deref l_height))))
    local l_dx2 : i64 = (jr_d2i (jd ((jf (jl2d (deref l_newWidth))) - (jf (deref l_width)))))
    local l_dy2 : i64 = (jr_d2i (jd ((jf (jl2d (deref l_newHeight))) - (jf (deref l_height)))))
    local l_dx : i64 = (jidiv (deref l_dx2) 2:i64)
    local l_dy : i64 = (jidiv (deref l_dy2) 2:i64)
    local l_dx4 : i64 = (jidiv (deref l_dx2) 4:i64)
    local l_dy4 : i64 = (jidiv (deref l_dy2) 4:i64)
    local l_newBufferedImage : i64 = (BufferedImage__new_3 (deref l_newWidth) (deref l_newHeight) (BufferedImage__sget_TYPE_INT_ARGB_PRE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_graphics : i64 = (jm_createGraphics_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawImage_4__hOIIN (deref l_graphics) (deref l_bufferedImage) (deref l_dx4) (deref l_dy4) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)
# jsig ImageUtil__m_convertToBufferedImage_1__pO__xjava_awt_Image i64 i64 -> i64
fn ImageUtil__m_convertToBufferedImage_1__pO__xjava_awt_Image (this p_toolkitImage)
    returning i64
    let this = (jI this)
    let p_toolkitImage = (jI p_toolkitImage)
    local l_toolkitImage : i64 = p_toolkitImage
    if (jt (jb ((deref l_toolkitImage) == 0:i64)))
        return 0:i64
    local l_bufferedImage : i64 = (BufferedImage__new_3 (jm_getWidth_1__hN (deref l_toolkitImage) 0:i64) (jm_getHeight_1__hN (deref l_toolkitImage) 0:i64) (BufferedImage__sget_TYPE_INT_ARGB))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_g2d : i64 = (jm_createGraphics_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawImage_4__hOIIN (deref l_g2d) (deref l_toolkitImage) 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_g2d))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bufferedImage)
# jsig ImageUtil__m_getBufferedImage_1__pO__xImage i64 i64 -> i64
fn ImageUtil__m_getBufferedImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    local l_bufferedImage : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_j2seImage : i64 = (deref l_image)
        l_bufferedImage = (jm_getImage_0 (deref l_j2seImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_j2seImage : i64 = (deref l_image)
        l_bufferedImage = (jm_getImage_0 (deref l_j2seImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_bufferedImage)
# jsig ImageUtil__m_toString_1__pO__xBufferedImage i64 i64 -> i64
fn ImageUtil__m_toString_1__pO__xBufferedImage (this p_bufferedImage)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " BufferedImage -"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getWidth_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getHeight_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Type: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getType_0 (deref l_bufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

