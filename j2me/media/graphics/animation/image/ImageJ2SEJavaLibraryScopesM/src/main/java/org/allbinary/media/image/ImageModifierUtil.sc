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
# jfield ImageModifierUtil imageUtil colorArray
global ImageModifierUtil__sinit = 0:i64
global ImageModifierUtil__sv_instance = 0:i64
# jsig ImageModifierUtil__sget_instance -> i64
fn ImageModifierUtil__sget_instance ()
    returning i64
    (ImageModifierUtil__clinit)
    return (deref ImageModifierUtil__sv_instance)
# jsig ImageModifierUtil__sset_instance i64 -> i64
fn ImageModifierUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageModifierUtil__clinit)
    ImageModifierUtil__sv_instance = v
    return v
# jsig ImageModifierUtil__clinit -> i64
fn ImageModifierUtil__clinit ()
    returning i64
    if ((deref ImageModifierUtil__sinit) != 0:i64)
        return 0:i64
    ImageModifierUtil__sinit = 1:i64
    (Object__clinit)
    ImageModifierUtil__sv_instance = (ImageModifierUtil__new_0)
    return 0:i64
# jsig ImageModifierUtil__initFields i64 -> i64
fn ImageModifierUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageModifierUtil__uset_imageUtil this (ImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageModifierUtil__uset_colorArray this (jr_newArray 1:i64))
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
    return (ImageModifierUtil__sget_instance)
# jsig ImageModifierUtil__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn ImageModifierUtil__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    return 0:i64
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
    local l_newBufferedImage : i64 = (jm_getBufferedImage_1__hO__xImage (ImageModifierUtil__uget_imageUtil this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_r : i64 = (jgetf_red (deref l_basicColor))
    local l_g : i64 = (jgetf_green (deref l_basicColor))
    local l_b : i64 = (jgetf_blue (deref l_basicColor))
    local l_width : i64 = (jm_getWidth_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorModel : i64 = 0:i64
    local l_dataElements : i64 = 0:i64
    local l_ax : i64 = 0:i64
    local l_rx : i64 = 0:i64
    local l_gx : i64 = 0:i64
    local l_bx : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72309 : bool = true
    loop ()
        if (not (deref jfirst_N72309))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72309 = false
        if (not (jt (jb ((deref l_index) < (deref l_width)))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N72317 : bool = true
        loop ()
            if (not (deref jfirst_N72317))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N72317 = false
            if (not (jt (jb ((deref l_index2) < (deref l_height)))))
                break;
            l_colorModel = (jm_getColorModel_0 (deref l_newBufferedImage))
            if ((deref jexc) != 0:i64)
                break;
            l_dataElements = (jm_getDataElements_3__hIIN (jm_getRaster_0 (deref l_newBufferedImage)) (deref l_index) (deref l_index2) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_ax = (jm_getAlpha_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_rx = (jm_getRed_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_gx = (jm_getGreen_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_bx = (jm_getBlue_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jt (jb ((deref l_rx) != 0:i64))) or (jt (jb ((deref l_gx) != 0:i64)))))) or (jt (jb ((deref l_bx) != 0:i64))))))
                (jm_setRGB_3__hIII (deref l_newBufferedImage) (deref l_index) (deref l_index2) ((((jishl (deref l_ax) 24:i64) | (jishl (deref l_r) 16:i64)) | (jishl (deref l_g) 8:i64)) | (deref l_b)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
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
    local l_newBufferedImage : i64 = (jm_getBufferedImage_1__hO__xImage (ImageModifierUtil__uget_imageUtil this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_MAX : i64 = (jd 255.0:f64)
    local l_r : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_red (deref l_basicColor))))) / (jf (deref l_MAX)))))
    local l_g : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_green (deref l_basicColor))))) / (jf (deref l_MAX)))))
    local l_b : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_blue (deref l_basicColor))))) / (jf (deref l_MAX)))))
    local l_width : i64 = (jm_getWidth_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_colorModel : i64 = 0:i64
    local l_dataElements : i64 = 0:i64
    local l_ax : i64 = 0:i64
    local l_rx : i64 = 0:i64
    local l_gx : i64 = 0:i64
    local l_bx : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73603 : bool = true
    loop ()
        if (not (deref jfirst_N73603))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73603 = false
        if (not (jt (jb ((deref l_index) < (deref l_width)))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N73611 : bool = true
        loop ()
            if (not (deref jfirst_N73611))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N73611 = false
            if (not (jt (jb ((deref l_index2) < (deref l_height)))))
                break;
            l_colorModel = (jm_getColorModel_0 (deref l_newBufferedImage))
            if ((deref jexc) != 0:i64)
                break;
            l_dataElements = (jm_getDataElements_3__hIIN (jm_getRaster_0 (deref l_newBufferedImage)) (deref l_index) (deref l_index2) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_ax = (jm_getAlpha_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_rx = (jm_getRed_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_gx = (jm_getGreen_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_bx = (jm_getBlue_1__hO__xAny (deref l_colorModel) (deref l_dataElements))
            if ((deref jexc) != 0:i64)
                break;
            l_rx = (jr_d2i (jd2f (jd ((jf (deref l_rx)) * (jf (deref l_r))))))
            l_gx = (jr_d2i (jd2f (jd ((jf (deref l_gx)) * (jf (deref l_g))))))
            l_bx = (jr_d2i (jd2f (jd ((jf (deref l_bx)) * (jf (deref l_b))))))
            (jm_setRGB_3__hIII (deref l_newBufferedImage) (deref l_index) (deref l_index2) ((((jishl (deref l_ax) 24:i64) | (jishl (deref l_rx) 16:i64)) | (jishl (deref l_gx) 8:i64)) | (deref l_bx)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_setAlpha_4__pOOII__xImage_Image_int_int i64 i64 i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlpha_4__pOOII__xImage_Image_int_int (this p_unusedOriginalImage p_image p_imageIndex p_alphaInt)
    returning i64
    let this = (jI this)
    let p_unusedOriginalImage = (jI p_unusedOriginalImage)
    let p_image = (jI p_image)
    let p_imageIndex = (jI p_imageIndex)
    let p_alphaInt = (jI p_alphaInt)
    local l_unusedOriginalImage : i64 = p_unusedOriginalImage
    local l_image : i64 = p_image
    local l_imageIndex : i64 = p_imageIndex
    local l_alphaInt : i64 = p_alphaInt
    local l_alpha : i64 = (jr_i8 (deref l_alphaInt))
    local l_newBufferedImage : i64 = (jm_getBufferedImage_1__hO__xImage (ImageModifierUtil__uget_imageUtil this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getWidth_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_raster : i64 = (jm_getAlphaRaster_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74600 : bool = true
    loop ()
        if (not (deref jfirst_N74600))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74600 = false
        if (not (jt (jb ((deref l_index) < (deref l_width)))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N74608 : bool = true
        loop ()
            if (not (deref jfirst_N74608))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N74608 = false
            if (not (jt (jb ((deref l_index2) < (deref l_height)))))
                break;
            (jm_getPixel_3__hIIA (deref l_raster) (deref l_index) (deref l_index2) (ImageModifierUtil__uget_colorArray this))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (ImageModifierUtil__uget_colorArray this) 0:i64 ((deref l_alpha) & (jr_aget (ImageModifierUtil__uget_colorArray this) 0:i64)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setPixel_3__hIIA (deref l_raster) (deref l_index) (deref l_index2) (ImageModifierUtil__uget_colorArray this))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_getImageArray_1__pA__xImageA i64 i64 -> i64
fn ImageModifierUtil__m_getImageArray_1__pA__xImageA (this p_originalImageArray)
    returning i64
    let this = (jI this)
    let p_originalImageArray = (jI p_originalImageArray)
    local l_originalImageArray : i64 = p_originalImageArray
    loop ()
        local l_newImageArray : i64 = (jr_newArray (jr_alen (deref l_originalImageArray)))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_newImageArray))
        local l_originalImage : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N75183 : bool = true
        loop ()
            if (not (deref jfirst_N75183))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75183 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_originalImage = (jr_aget (deref l_originalImageArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_image : i64 = (jm_createImageWH_2__hII (ImageCreationUtil__s_getInstance_0) (jm_getWidth_0 (deref l_originalImage)) (jm_getHeight_0 (deref l_originalImage)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawImage_4__hOIII__xImage_int_int_int (jm_getGraphics_0 (deref l_image)) (deref l_originalImage) 0:i64 0:i64 (Anchor__sget_TOP_LEFT))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_newImageArray) (deref l_index) (deref l_image))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_newImageArray)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "getImageArray") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImageArray)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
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

