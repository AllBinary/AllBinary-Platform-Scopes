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
# jfield ImageModifierUtil logUtil imageCopyUtil features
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
    (ImageModifierUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageModifierUtil__uset_imageCopyUtil this (ImageCopyUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageModifierUtil__uset_features this (Features__s_getInstance_0))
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
    local l_newBufferedImage : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_swtImage : i64 = (deref l_image)
        l_newBufferedImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_swtImage : i64 = (deref l_image)
        l_newBufferedImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_r : i64 = (jgetf_red (deref l_basicColor))
    local l_g : i64 = (jgetf_green (deref l_basicColor))
    local l_b : i64 = (jgetf_blue (deref l_basicColor))
    local l_width : i64 = (jm_getWidth_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageData : i64 = (jm_getImageData_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_depth (deref l_imageData)) == 24:i64)))
        local l_rx : i64 = 0:i64
        local l_gx : i64 = 0:i64
        local l_bx : i64 = 0:i64
        local l_index3 : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N75051 : bool = true
        loop ()
            if (not (deref jfirst_N75051))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75051 = false
            if (not (jt (jb ((deref l_index) < (deref l_width)))))
                break;
            local l_index2 : i64 = 0:i64
            local jfirst_N75059 : bool = true
            loop ()
                if (not (deref jfirst_N75059))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N75059 = false
                if (not (jt (jb ((deref l_index2) < (deref l_height)))))
                    break;
                l_index3 = (ji ((ji ((deref l_index2) * (jgetf_bytesPerLine (deref l_imageData)))) + (ji ((deref l_index) * 4:i64))))
                l_rx = (jishl ((jr_aget (jgetf_data (deref l_imageData)) (deref l_index3)) & 255:i64) 16:i64)
                if ((deref jexc) != 0:i64)
                    break;
                l_gx = (jishl ((jr_aget (jgetf_data (deref l_imageData)) (ji ((deref l_index3) + 1:i64))) & 255:i64) 8:i64)
                if ((deref jexc) != 0:i64)
                    break;
                l_bx = ((jr_aget (jgetf_data (deref l_imageData)) (ji ((deref l_index3) + 2:i64))) & 255:i64)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jt (jb ((jt (jb ((deref l_rx) != 0:i64))) or (jt (jb ((deref l_gx) != 0:i64)))))) or (jt (jb ((deref l_bx) != 0:i64))))))
                    (jr_aset (jgetf_data (deref l_imageData)) (deref l_index3) (jr_i8 (deref l_r)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (jgetf_data (deref l_imageData)) (ji ((deref l_index3) + 1:i64)) (jr_i8 (deref l_g)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (jgetf_data (deref l_imageData)) (ji ((deref l_index3) + 2:i64)) (jr_i8 (deref l_b)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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
    if (jt (jm_isFeature_1__hU (ImageModifierUtil__uget_features this) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        if (jt (jb ((jm_getType_0 (deref l_image)) >= (OpenGLESImage__sget_TYPE))))
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_imageProcessor (deref l_openGLESImage) (ModifierOpenGLESImageProcessor__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_redf (jgetf_openGLESImageProperties (deref l_openGLESImage)) (jm_getRedComponent_0 (deref l_basicColor)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_greenf (jgetf_openGLESImageProperties (deref l_openGLESImage)) (jm_getGreenComponent_0 (deref l_basicColor)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_bluef (jgetf_openGLESImageProperties (deref l_openGLESImage)) (jm_getBlueComponent_0 (deref l_basicColor)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return 0:i64
        _;
    local l_newBufferedImage : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_swtImage : i64 = (deref l_image)
        l_newBufferedImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_swtImage : i64 = (deref l_image)
        l_newBufferedImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_MAX : i64 = (jd 255.0:f64)
    local l_r : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_red (deref l_basicColor))))) / (jf (deref l_MAX)))))
    local l_g : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_green (deref l_basicColor))))) / (jf (deref l_MAX)))))
    local l_b : i64 = (jd2f (jd ((jf (jd2f (jl2d (jgetf_blue (deref l_basicColor))))) / (jf (deref l_MAX)))))
    local l_rx : i64 = 0:i64
    local l_gx : i64 = 0:i64
    local l_bx : i64 = 0:i64
    local l_imageData : i64 = (jm_getImageData_0 (deref l_newBufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_depth (deref l_imageData)) == 24:i64)))
        local l_size : i64 = (jr_alen (jgetf_data (deref l_imageData)))
        local l_index : i64 = 0:i64
        local jfirst_N77046 : bool = true
        loop ()
            if (not (deref jfirst_N77046))
                l_index = (ji ((deref l_index) + 4:i64))
                _;
            jfirst_N77046 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_rx = (jishl ((jr_aget (jgetf_data (deref l_imageData)) (deref l_index)) & 255:i64) 16:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_gx = (jishl ((jr_aget (jgetf_data (deref l_imageData)) (ji ((deref l_index) + 1:i64))) & 255:i64) 8:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_bx = ((jr_aget (jgetf_data (deref l_imageData)) (ji ((deref l_index) + 2:i64))) & 255:i64)
            if ((deref jexc) != 0:i64)
                break;
            l_rx = (jr_d2i (jd2f (jd ((jf (deref l_rx)) * (jf (deref l_r))))))
            l_gx = (jr_d2i (jd2f (jd ((jf (deref l_gx)) * (jf (deref l_g))))))
            l_bx = (jr_d2i (jd2f (jd ((jf (deref l_bx)) * (jf (deref l_b))))))
            (jr_aset (jgetf_data (deref l_imageData)) (deref l_index) (jr_i8 (deref l_rx)))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jgetf_data (deref l_imageData)) (ji ((deref l_index) + 1:i64)) (jr_i8 (deref l_gx)))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jgetf_data (deref l_imageData)) (ji ((deref l_index) + 2:i64)) (jr_i8 (deref l_bx)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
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
    if (jt (jm_isFeature_1__hU (ImageModifierUtil__uget_features this) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        if (jt (jb ((jm_getType_0 (deref l_image)) >= (OpenGLESImage__sget_TYPE))))
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_imageProcessor (deref l_openGLESImage) (ModifierOpenGLESImageProcessor__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_alphaf (jgetf_openGLESImageProperties (deref l_openGLESImage)) (jd2f (jd ((jf (jd2f (jl2d (deref l_alphaInt)))) / (jf (jd 255.0:f64))))))
            return 0:i64
        _;
    (jm_setAlphaSWT_2__hOI__xImage_int this (deref l_image) (deref l_alphaInt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageModifierUtil__m_setAlphaSWT_2__pOI__xImage_int i64 i64 i64 -> i64
fn ImageModifierUtil__m_setAlphaSWT_2__pOI__xImage_int (this p_image p_alphaInt)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_alphaInt = (jI p_alphaInt)
    local l_image : i64 = p_image
    local l_alphaInt : i64 = p_alphaInt
    local l_alpha : i64 = (jr_i8 (deref l_alphaInt))
    local l_newBufferedImage : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_swtImage : i64 = (deref l_image)
        l_newBufferedImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_swtImage : i64 = (deref l_image)
        l_newBufferedImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jsetf_alpha (jm_getImageData_0 (deref l_newBufferedImage)) (deref l_alpha))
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
        local jfirst_N78809 : bool = true
        loop ()
            if (not (deref jfirst_N78809))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N78809 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_originalImage = (jr_aget (deref l_originalImageArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_image : i64 = (jm_createImage_1__hO__xImage (ImageModifierUtil__uget_imageCopyUtil this) (deref l_originalImage))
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

