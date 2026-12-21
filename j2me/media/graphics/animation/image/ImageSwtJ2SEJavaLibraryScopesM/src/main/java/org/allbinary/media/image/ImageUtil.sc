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
# jfield ImageUtil logUtil commonStrings commonSeps IIOIMAGE_POOL_NAME CREATE_BUFFERED_IMAGE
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
    (ImageUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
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
    loop ()
        (jm_putF_3__hSOS (ImageUtil__uget_logUtil this) (jgetf_START (ImageUtil__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ImageUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageUtil__uget_logUtil this) (jgetf_EXCEPTION (ImageUtil__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ImageUtil__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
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
# jsig ImageUtil__m_create_2__pII i64 i64 i64 -> i64
fn ImageUtil__m_create_2__pII (this p_width p_height)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_display : i64 = (jm_getDisplay_0 (BareMain__sget_shell))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SwtGraphicsImage__new_3 (deref l_display) (deref l_width) (deref l_height))
# jsig ImageUtil__m_createBufferedImage_3__pAIZ__xSwtGraphicsImageA_int_boolean i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage_3__pAIZ__xSwtGraphicsImageA_int_boolean (this p_bufferedImageArray p_percent p_scale)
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
    local l_imageData : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N96644 : bool = true
    loop ()
        if (not (deref jfirst_N96644))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N96644 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_imageData = (jm_getImageData_0 (deref l_bufferedImage))
        if ((deref jexc) != 0:i64)
            break;
        local l_newWidth : i64 = (jidiv (ji ((jgetf_width (deref l_imageData)) * (deref l_percent))) 100:i64)
        local l_newHeight : i64 = (jidiv (ji ((jgetf_height (deref l_imageData)) * (deref l_percent))) 100:i64)
        (jr_aset (deref l_scaledBufferedImageArray) (deref l_index) (jm_createBufferedImage5_4__hOIIZ__xSwtGraphicsImage_int_int_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) (deref l_scale)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledBufferedImageArray)
# jsig ImageUtil__m_createBufferedImage2_3__pADZ__xSwtGraphicsImageA_float_boolean i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage2_3__pADZ__xSwtGraphicsImageA_float_boolean (this p_bufferedImageArray p_percent p_scale)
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
    local l_imageData : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N97319 : bool = true
    loop ()
        if (not (deref jfirst_N97319))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N97319 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_imageData = (jm_getImageData_0 (deref l_bufferedImage))
        if ((deref jexc) != 0:i64)
            break;
        local l_newWidth : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jgetf_width (deref l_imageData))))) * (jf (deref l_percent))))))
        local l_newHeight : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jgetf_height (deref l_imageData))))) * (jf (deref l_percent))))))
        (jr_aset (deref l_scaledBufferedImageArray) (deref l_index) (jm_createBufferedImage5_4__hOIIZ__xSwtGraphicsImage_int_int_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) (deref l_scale)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledBufferedImageArray)
# jsig ImageUtil__m_createBufferedImage3_4__pAIIZ__xSwtGraphicsImageA_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage3_4__pAIIZ__xSwtGraphicsImageA_int_int_boolean (this p_bufferedImageArray p_width p_height p_scale)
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
    local jfirst_N97922 : bool = true
    loop ()
        if (not (deref jfirst_N97922))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N97922 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_scaledBufferedImageArray) (deref l_index) (jm_createBufferedImage5_4__hOIIZ this (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_width) (deref l_height) (deref l_scale)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_scaledBufferedImageArray)
# jsig ImageUtil__m_createBufferedImage4_3__pOII__xSwtGraphicsImage_int_int i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage4_3__pOII__xSwtGraphicsImage_int_int (this p_bufferedImage p_newWidth p_newHeight)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_newWidth = (jI p_newWidth)
    let p_newHeight = (jI p_newHeight)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_newWidth : i64 = p_newWidth
    local l_newHeight : i64 = p_newHeight
    return (jm_createBufferedImage5_4__hOIIZ__xSwtGraphicsImage_int_int_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) 1:i64)
# jsig ImageUtil__m_createBufferedImage5_4__pOIIZ__xSwtGraphicsImage_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage5_4__pOIIZ__xSwtGraphicsImage_int_int_boolean (this p_bufferedImage p_newWidth p_newHeight p_scale)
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
    return (jm_createBufferedImage6_5__hOIIZZ__xSwtGraphicsImage_int_int_boolean_boolean this (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight) (deref l_scale) 0:i64)
# jsig ImageUtil__m_createBufferedImage6_5__pOIIZZ__xSwtGraphicsImage_int_int_boolean_boolean i64 i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_createBufferedImage6_5__pOIIZZ__xSwtGraphicsImage_int_int_boolean_boolean (this p_bufferedImage p_newWidth p_newHeight p_scale p_allowTranslate)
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
    local l_imageData : i64 = (jm_getImageData_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jd2f (jl2d (jgetf_width (deref l_imageData))))
    local l_height : i64 = (jd2f (jl2d (jgetf_height (deref l_imageData))))
    local l_d_newWidth : i64 = (jd2f (jl2d (deref l_newWidth)))
    local l_d_newHeight : i64 = (jd2f (jl2d (deref l_newHeight)))
    local l_widthRatio : i64 = (jd2f (jd ((jf (deref l_d_newWidth)) / (jf (deref l_width)))))
    local l_heightRatio : i64 = (jd2f (jd ((jf (deref l_d_newHeight)) / (jf (deref l_height)))))
    local l_ratioX : i64 = (jd 1.0:f64)
    local l_ratioY : i64 = (jd 1.0:f64)
    if (jt (deref l_scale))
        l_ratioX = (deref l_widthRatio)
        l_ratioY = (deref l_heightRatio)
        _;
    (jm_putF_3__hSOS (ImageUtil__uget_logUtil this) (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendfloat_1__hD (StringMaker__new_0) (deref l_width)) (jgetf_FORWARD_SLASH (ImageUtil__uget_commonSeps this))) (deref l_height)) (jgetf_COLON (ImageUtil__uget_commonSeps this))) (deref l_newWidth)) (jgetf_FORWARD_SLASH (ImageUtil__uget_commonSeps this))) (deref l_newHeight)) (jgetf_COLON (ImageUtil__uget_commonSeps this))) (deref l_widthRatio)) (jgetf_FORWARD_SLASH (ImageUtil__uget_commonSeps this))) (deref l_heightRatio))) this (ImageUtil__uget_CREATE_BUFFERED_IMAGE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_dx : i64 = (jd 0.0:f64)
    local l_dy : i64 = (jd 0.0:f64)
    if (jt (jb ((jt (jnot (deref l_scale))) and (jt (deref l_allowTranslate)))))
        l_dx = (jd2f (jd ((jf (jd2f (jd ((jf (jd2f (jl2d (deref l_newWidth)))) - (jf (deref l_width)))))) / (jf (jd 2.0:f64)))))
        l_dy = (jd2f (jd ((jf (jd2f (jd ((jf (jd2f (jl2d (deref l_newHeight)))) - (jf (deref l_height)))))) / (jf (jd 2.0:f64)))))
        (jm_putF_3__hSOS (ImageUtil__uget_logUtil this) (jm_toString_0 (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendfloat_1__hD (jm_append_1__hS (StringMaker__new_0) (jr_str "Translate dx: ")) (deref l_dx)) (jr_str " dy: ")) (deref l_dy))) this (ImageUtil__uget_CREATE_BUFFERED_IMAGE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_newBufferedImage : i64 = (SwtGraphicsImage__new_3 (jm_getDisplay_0 (BareMain__sget_shell)) (deref l_newWidth) (deref l_newHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gc : i64 = (GC__new_1 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_affineTransform : i64 = (Transform__new_1 (jm_getDevice_0 (deref l_gc)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_scale_2__hDD (deref l_affineTransform) (deref l_ratioX) (deref l_ratioY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hDD (deref l_affineTransform) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setTransform_1__hO__xTransform (deref l_gc) (deref l_affineTransform))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAntialias_1__hI (deref l_gc) (SWT__sget_ON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInterpolation_1__hI (deref l_gc) (SWT__sget_HIGH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawImage_9__hOIIUUIIII (deref l_gc) (deref l_bufferedImage) 0:i64 0:i64 (jgetf_width (jm_getBounds_0 (deref l_bufferedImage))) (jgetf_height (jm_getBounds_0 (deref l_bufferedImage))) 0:i64 0:i64 (deref l_newWidth) (deref l_newHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_dispose_0 (deref l_gc))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_newBufferedImage)
# jsig ImageUtil__m_drawTransformedImage_6__pOOIIII__xSwtGraphicsImage_Composite_int_int_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn ImageUtil__m_drawTransformedImage_6__pOOIIII__xSwtGraphicsImage_Composite_int_int_int_int (this p_image p_parent p_dx p_dy p_width p_height)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_parent = (jI p_parent)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_image : i64 = p_image
    local l_parent : i64 = p_parent
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_imageCanvas : i64 = (SwtWidgetsCanvas__new_2 (deref l_parent) (SWT__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPaintListener_1__hO__xPaintListener (deref l_imageCanvas) (ImageUtil_1__new_6 this (deref l_dx) (deref l_dy) (deref l_image) (deref l_width) (deref l_height)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_imageCanvas)
# jsig ImageUtil__m_toString_1__pO__xSwtGraphicsImage i64 i64 -> i64
fn ImageUtil__m_toString_1__pO__xSwtGraphicsImage (this p_bufferedImage)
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
    local l_imageData : i64 = (jm_getImageData_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " org.eclipse.swt.graphics.Image: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_WIDTH_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_width (deref l_imageData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_height (deref l_imageData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Type: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_type (deref l_imageData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jclass ImageUtil_1 extends PaintListener
# jfield ImageUtil_1 jouter c_dx c_dy c_image c_width c_height
# jouter ImageUtil_1 ImageUtil
# jsig ImageUtil_1__clinit -> i64
fn ImageUtil_1__clinit ()
    returning i64
    return 0:i64
# jsig ImageUtil_1__initFields i64 -> i64
fn ImageUtil_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUtil_1__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn ImageUtil_1__new_6 (p_jouter p_c_dx p_c_dy p_c_image p_c_width p_c_height)
    returning i64
    let p_jouter = (jI p_jouter)
    let p_c_dx = (jI p_c_dx)
    let p_c_dy = (jI p_c_dy)
    let p_c_image = (jI p_c_image)
    let p_c_width = (jI p_c_width)
    let p_c_height = (jI p_c_height)
    local this : i64 = (jnew (deref jcid_ImageUtil_1) (deref jsize_ImageUtil_1))
    (ImageUtil_1__uset_jouter (deref this) p_jouter)
    (ImageUtil_1__uset_c_dx (deref this) p_c_dx)
    (ImageUtil_1__uset_c_dy (deref this) p_c_dy)
    (ImageUtil_1__uset_c_image (deref this) p_c_image)
    (ImageUtil_1__uset_c_width (deref this) p_c_width)
    (ImageUtil_1__uset_c_height (deref this) p_c_height)
    (PaintListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUtil_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUtil_1__m_paintControl_1__pO__xPaintEvent i64 i64 -> i64
fn ImageUtil_1__m_paintControl_1__pO__xPaintEvent (this p_event)
    returning i64
    let this = (jI this)
    let p_event = (jI p_event)
    local l_event : i64 = p_event
    local l_gc : i64 = (jgetf_gc (deref l_event))
    local l_affineTransform : i64 = (Transform__new_1 (jm_getDevice_0 (deref l_gc)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_2__hII (deref l_affineTransform) (ImageUtil_1__uget_c_dx this) (ImageUtil_1__uget_c_dy this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setAntialias_1__hI (deref l_gc) (SWT__sget_ON))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInterpolation_1__hI (deref l_gc) (SWT__sget_HIGH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawImage_9__hOIIUUIIII (deref l_gc) (ImageUtil_1__uget_c_image this) 0:i64 0:i64 (jgetf_width (jm_getBounds_0 (ImageUtil_1__uget_c_image this))) (jgetf_height (jm_getBounds_0 (ImageUtil_1__uget_c_image this))) 0:i64 0:i64 (ImageUtil_1__uget_c_width this) (ImageUtil_1__uget_c_height this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

