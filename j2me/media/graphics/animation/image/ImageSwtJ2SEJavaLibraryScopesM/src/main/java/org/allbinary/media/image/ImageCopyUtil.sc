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
# jclass ImageCopyUtil extends Object
# jfield ImageCopyUtil logUtil commonStrings gameFeatureFactory features openGLFeatureFactory openGLUtil openGLESImageExclusionUtil NO_COPY UNABLE INFORMATION LEADERBOARD
global ImageCopyUtil__sinit = 0:i64
global ImageCopyUtil__sv_instance = 0:i64
# jsig ImageCopyUtil__sget_instance -> i64
fn ImageCopyUtil__sget_instance ()
    returning i64
    (ImageCopyUtil__clinit)
    return (deref ImageCopyUtil__sv_instance)
# jsig ImageCopyUtil__sset_instance i64 -> i64
fn ImageCopyUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageCopyUtil__clinit)
    ImageCopyUtil__sv_instance = v
    return v
# jsig ImageCopyUtil__clinit -> i64
fn ImageCopyUtil__clinit ()
    returning i64
    if ((deref ImageCopyUtil__sinit) != 0:i64)
        return 0:i64
    ImageCopyUtil__sinit = 1:i64
    (Object__clinit)
    ImageCopyUtil__sv_instance = (ImageCopyUtil__new_0)
    return 0:i64
# jsig ImageCopyUtil__initFields i64 -> i64
fn ImageCopyUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageCopyUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_gameFeatureFactory this (GameFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_features this (Features__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_openGLFeatureFactory this (OpenGLFeatureFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_openGLUtil this (OpenGLUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_openGLESImageExclusionUtil this (OpenGLESImageExclusionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_NO_COPY this (jr_str "SWT should not copy images after initial loading as the alpha is not honored"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_UNABLE this (jr_str "Unable to scale image without dimensions"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_INFORMATION this (jr_str "about_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__uset_LEADERBOARD this (jr_str "leaderboard"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageCopyUtil__s_getInstance_0 -> i64
fn ImageCopyUtil__s_getInstance_0 ()
    returning i64
    (ImageCopyUtil__clinit)
    return (ImageCopyUtil__sget_instance)
# jsig ImageCopyUtil__init_0 i64 -> i64
fn ImageCopyUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageCopyUtil__initFields this)
    return 0:i64
# jsig ImageCopyUtil__new_0 -> i64
fn ImageCopyUtil__new_0 ()
    returning i64
    (ImageCopyUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageCopyUtil) (deref jsize_ImageCopyUtil))
    (ImageCopyUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageCopyUtil__m_createImageForRotation_1__pO__xImage i64 i64 -> i64
fn ImageCopyUtil__m_createImageForRotation_1__pO__xImage (this p_originalImage)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    local l_originalImage : i64 = p_originalImage
    if (jt (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_OPENGL (ImageCopyUtil__uget_openGLFeatureFactory this))))
        local l_image : i64 = (deref l_originalImage)
        l_image = (SwtOpenGLESImageBridge__s_addImage_2__hOO (ImageCopyUtil__uget_openGLUtil this) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_image)
    else
        return (jm_createImage_1__hO__xImage this (deref l_originalImage))
# jsig ImageCopyUtil__m_createImage_1__pO__xImage i64 i64 -> i64
fn ImageCopyUtil__m_createImage_1__pO__xImage (this p_originalImage)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    local l_originalImage : i64 = p_originalImage
    if (jt (jnot (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageCopyUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    local l_originalImage2 : i64 = (deref l_originalImage)
    if (jt (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_OPENGL (ImageCopyUtil__uget_openGLFeatureFactory this))))
        if (jt (jb ((jm_getType_0 (deref l_originalImage)) >= (OpenGLESImage__sget_TYPE))))
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage (deref l_originalImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_originalImage2 = (SwtOpenGLESImageBridge__s_getBitmapImage_1__hO__xOpenGLESImage (deref l_openGLESImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_image : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_originalImage2)))
        local l_originalMutableImage : i64 = (deref l_originalImage2)
        l_image = (SwtMutableImage__new_1 (SwtDeviceComponent__s_createImage_1__hU (jm_getImageData_0 (jgetf_image (deref l_originalMutableImage)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_originalImmutableImage : i64 = (deref l_originalImage2)
        l_image = (SwtMutableImage__new_1 (SwtDeviceComponent__s_createImage_1__hU (jm_getImageData_0 (jgetf_image (deref l_originalImmutableImage)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_image = (SwtOpenGLESImageBridge__s_addImage_2__hOO (ImageCopyUtil__uget_openGLUtil this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig ImageCopyUtil__m_createImageWH_4__pOIIZ__xImage_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn ImageCopyUtil__m_createImageWH_4__pOIIZ__xImage_int_int_boolean (this p_originalImage p_width p_height p_mutable)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_mutable = (jI p_mutable)
    local l_originalImage : i64 = p_originalImage
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_mutable : i64 = p_mutable
    local l_originalImage2 : i64 = (deref l_originalImage)
    if (jt (jnot (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageCopyUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    if (jt (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_OPENGL (ImageCopyUtil__uget_openGLFeatureFactory this))))
        if (jt (SwtOpenGLESImageBridge__s_isCustomScaling_2__hOO (ImageCopyUtil__uget_openGLESImageExclusionUtil this) (deref l_originalImage)))
            return (jm_createImage2_4__hOIIZ__xImage_int_int_boolean this (deref l_originalImage) (deref l_width) (deref l_height) (deref l_mutable))
        if (jt (jb ((jm_getType_0 (deref l_originalImage)) >= (OpenGLESImage__sget_TYPE))))
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage (deref l_originalImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_originalImage2 = (SwtOpenGLESImageBridge__s_getBitmapImage_1__hO__xOpenGLESImage (deref l_openGLESImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_image : i64 = 0:i64
    if (jt (jb ((jt (jm_isMutable_0 (deref l_originalImage2))) and (jt (deref l_mutable)))))
        local l_originalMutableImage : i64 = (deref l_originalImage2)
        if (jt (jb ((jm_getImage_0 (deref l_originalMutableImage)) != 0:i64)))
            local l_imageData2 : i64 = (jm_getImageData_0 (jgetf_image (deref l_originalMutableImage)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_imageData : i64 = (jm_scaledTo_2__hII (deref l_imageData2) (deref l_width) (deref l_height))
            if ((deref jexc) != 0:i64)
                return 0:i64
            l_image = (SwtMutableImage__new_1 (SwtDeviceComponent__s_createImage_1__hO__xImageData (deref l_imageData)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_image = (SwtMutableImage__new_2 (jm_getName_0 (deref l_originalMutableImage)) (PostLoadSwtMutableImageProcessor__new_1 (deref l_originalMutableImage)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        local l_originalImmutableImage : i64 = (deref l_originalImage2)
        if (jt (jb ((jm_getImage_0 (deref l_originalImmutableImage)) != 0:i64)))
            local l_imageData2 : i64 = (jm_getImageData_0 (jgetf_image (deref l_originalImmutableImage)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((jt (jb ((deref l_width) > 0:i64))) and (jt (jb ((deref l_height) > 0:i64))))))
                local l_imageData : i64 = (jm_scaledTo_2__hII (deref l_imageData2) (deref l_width) (deref l_height))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_image = (SwtImmutableImage__new_2 (jm_getName_0 (deref l_originalImage)) (SwtDeviceComponent__s_createImage_1__hO__xImageData (deref l_imageData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jm_putF_3__hSOS (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_UNABLE this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_image = (SwtImmutableImage__new_2 (jm_getName_0 (deref l_originalImmutableImage)) (PostLoadSwtImmutableImageProcessor__new_1 (deref l_originalImmutableImage)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            l_image = (SwtImmutableImage__new_2 (jm_getName_0 (deref l_originalImmutableImage)) (PostLoadSwtImmutableImageProcessor__new_1 (deref l_originalImmutableImage)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    l_image = (SwtOpenGLESImageBridge__s_addImage_2__hOO (ImageCopyUtil__uget_openGLUtil this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_image)
# jsig ImageCopyUtil__m_createImage2_4__pOIIZ__xImage_int_int_boolean i64 i64 i64 i64 i64 -> i64
fn ImageCopyUtil__m_createImage2_4__pOIIZ__xImage_int_int_boolean (this p_originalImage p_width p_height p_mutable)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_mutable = (jI p_mutable)
    local l_originalImage : i64 = p_originalImage
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_mutable : i64 = p_mutable
    local l_originalImage2 : i64 = (deref l_originalImage)
    if (jt (jnot (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageCopyUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    local l_image : i64 = 0:i64
    if (jt (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_OPENGL (ImageCopyUtil__uget_openGLFeatureFactory this))))
        local l_displayInfoSingleton : i64 = (DisplayInfoSingleton__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_getType_0 (deref l_originalImage)) >= (OpenGLESImage__sget_TYPE))))
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage (deref l_originalImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_openGLESImageProperties : i64 = (jgetf_openGLESImageProperties (deref l_openGLESImage))
            local l_openGLWidth : i64 = (jm_getWidth_0 (jgetf_openGLBitmap (deref l_openGLESImage)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_openGLHeight : i64 = (jm_getHeight_0 (jgetf_openGLBitmap (deref l_openGLESImage)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_scaleX2 (deref l_openGLESImageProperties) (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) / (jf (jd2f (jl2d (deref l_openGLWidth))))))))
            (jsetf_scaleX (deref l_openGLESImageProperties) (jgetf_scaleX2 (deref l_openGLESImageProperties)))
            (jsetf_scaleY2 (deref l_openGLESImageProperties) (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) / (jf (jd2f (jl2d (deref l_openGLHeight))))))))
            (jsetf_scaleY (deref l_openGLESImageProperties) (jgetf_scaleY2 (deref l_openGLESImageProperties)))
            (jsetf_scaleX (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleX (deref l_openGLESImageProperties))) * (jf (jd (bitcast 4604930618986332160:i64 f64)))))))
            (jsetf_scaleY (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleY (deref l_openGLESImageProperties))) * (jf (jd (bitcast 4604930618986332160:i64 f64)))))))
            if (jt (jb ((jirem (jm_getHeight_0 (deref l_originalImage)) 2:i64) != 0:i64)))
                (jsetf_scaleX2 (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleX2 (deref l_openGLESImageProperties))) + (jf (jd2f (jd ((jf (jd 1.0:f64)) / (jf (jd2f (jl2d (deref l_openGLWidth))))))))))))
                (jsetf_scaleY2 (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleY2 (deref l_openGLESImageProperties))) + (jf (jd2f (jd ((jf (jd 1.0:f64)) / (jf (jd2f (jl2d (deref l_openGLHeight))))))))))))
                _;
            l_image = (SwtOpenGLESImageBridge__s_asImage_1__hO__xOpenGLESImage (deref l_openGLESImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            l_image = (deref l_originalImage)
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hU (SwtOpenGLESImageBridge__s_addImage_2__hOO (ImageCopyUtil__uget_openGLUtil this) (deref l_image)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_openGLESImageProperties : i64 = (jgetf_openGLESImageProperties (deref l_openGLESImage))
            (jsetf_scaleX2 (deref l_openGLESImageProperties) (jd2f (jd ((jf (jd2f (jl2d (deref l_width)))) / (jf (jd2f (jl2d (jm_getWidth_0 (deref l_openGLESImage)))))))))
            (jsetf_scaleX (deref l_openGLESImageProperties) (jgetf_scaleX2 (deref l_openGLESImageProperties)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_scaleY2 (deref l_openGLESImageProperties) (jd2f (jd ((jf (jd2f (jl2d (deref l_height)))) / (jf (jd2f (jl2d (jm_getHeight_0 (deref l_openGLESImage)))))))))
            (jsetf_scaleY (deref l_openGLESImageProperties) (jgetf_scaleY2 (deref l_openGLESImageProperties)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_startsWith_1__hS (jm_getName_0 (deref l_image)) (ImageCopyUtil__uget_INFORMATION this)))
                (jsetf_openGLESImageTranslate (deref l_openGLESImage) (OpenGLESDeviceImageTranslate__new_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_openGLESDeviceImageTranslate : i64 = (jgetf_openGLESImageTranslate (deref l_openGLESImage))
                (jsetf_translateX (deref l_openGLESDeviceImageTranslate) (jd2f (jd ((jf (jd2f (jd ((jf (jd2f (jl2d (jm_getLastWidth_0 (deref l_displayInfoSingleton))))) / (jf (jd (bitcast 4608983858650965606:i64 f64))))))) / (jf (jgetf_scaleX (deref l_openGLESImageProperties)))))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jsetf_translateY (deref l_openGLESDeviceImageTranslate) (jd2f (jd ((jf (jd2f (jl2d (jidiv (jm_getLastHeight_0 (deref l_displayInfoSingleton)) 4:i64)))) / (jf (jgetf_scaleY (deref l_openGLESImageProperties)))))))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jsetf_scaleX (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleX (deref l_openGLESImageProperties))) * (jf (jd (bitcast 4598175219545276416:i64 f64)))))))
                (jsetf_scaleY (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleY (deref l_openGLESImageProperties))) * (jf (jd (bitcast 4598175219545276416:i64 f64)))))))
                _;
            else
                (jsetf_scaleX (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleX (deref l_openGLESImageProperties))) * (jf (jd (bitcast 4604930618986332160:i64 f64)))))))
                (jsetf_scaleY (deref l_openGLESImageProperties) (jd2f (jd ((jf (jgetf_scaleY (deref l_openGLESImageProperties))) * (jf (jd (bitcast 4604930618986332160:i64 f64)))))))
                if (jt (jm_startsWith_1__hS (jm_getName_0 (deref l_image)) (ImageCopyUtil__uget_LEADERBOARD this)))
                    (jsetf_openGLESImageTranslate (deref l_openGLESImage) (OpenGLESDeviceImageTranslate__new_0))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    local l_openGLESDeviceImageTranslate : i64 = (jgetf_openGLESImageTranslate (deref l_openGLESImage))
                    (jsetf_translateX (deref l_openGLESDeviceImageTranslate) (jd2f (jd ((jf (jd2f (jl2d (jidiv (ji (0:i64 - (jm_getLastWidth_0 (deref l_displayInfoSingleton)))) 40:i64)))) / (jf (jgetf_scaleX (deref l_openGLESImageProperties)))))))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                if (jt (jm_startsWith_1__hS (jm_getName_0 (deref l_image)) (ImageCopyUtil__uget_LEADERBOARD this)))
                    _;
                else
                    (jsetf_scaleX (deref l_openGLESImageProperties) (jd 1.0:f64))
                    (jsetf_scaleY (deref l_openGLESImageProperties) (jd 1.0:f64))
                    _;
                _;
            l_image = (SwtOpenGLESImageBridge__s_asImage_1__hO__xOpenGLESImage (deref l_openGLESImage))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        if (jt (jb ((jt (jm_isMutable_0 (deref l_originalImage2))) and (jt (deref l_mutable)))))
            local l_originalMutableImage : i64 = (deref l_originalImage2)
            if (jt (jb ((jm_getImage_0 (deref l_originalMutableImage)) != 0:i64)))
                local l_imageData2 : i64 = (jm_getImageData_0 (jgetf_image (deref l_originalMutableImage)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_imageData : i64 = (jm_scaledTo_2__hII (deref l_imageData2) (deref l_width) (deref l_height))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_image = (SwtMutableImage__new_1 (SwtDeviceComponent__s_createImage_1__hO__xImageData (deref l_imageData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                l_image = (SwtMutableImage__new_2 (jm_getName_0 (deref l_originalMutableImage)) (PostLoadSwtMutableImageProcessor__new_1 (deref l_originalMutableImage)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        else
            local l_originalImmutableImage : i64 = (deref l_originalImage2)
            if (jt (jb ((jm_getImage_0 (deref l_originalImmutableImage)) != 0:i64)))
                local l_imageData2 : i64 = (jm_getImageData_0 (jgetf_image (deref l_originalImmutableImage)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_imageData : i64 = (jm_scaledTo_2__hII (deref l_imageData2) (deref l_width) (deref l_height))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                l_image = (SwtImmutableImage__new_2 (jm_getName_0 (deref l_originalImage)) (SwtDeviceComponent__s_createImage_1__hO__xImageData (deref l_imageData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                l_image = (SwtImmutableImage__new_2 (jm_getName_0 (deref l_originalImmutableImage)) (PostLoadSwtImmutableImageProcessor__new_1 (deref l_originalImmutableImage)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        l_image = (SwtOpenGLESImageBridge__s_addImage_2__hOO (ImageCopyUtil__uget_openGLUtil this) (deref l_image))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_image)
# jsig ImageCopyUtil__m_createImageScale_3__pODZ__xImage_float_boolean i64 i64 i64 i64 -> i64
fn ImageCopyUtil__m_createImageScale_3__pODZ__xImage_float_boolean (this p_originalImage p_canvasScale p_resize)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_canvasScale = (jI p_canvasScale)
    let p_resize = (jI p_resize)
    local l_originalImage : i64 = p_originalImage
    local l_canvasScale : i64 = p_canvasScale
    local l_resize : i64 = p_resize
    if (jt (jnot (jm_isFeature_1__hU (ImageCopyUtil__uget_features this) (jgetf_POST_IMAGE_LOADING_MODIFICATION (ImageCopyUtil__uget_gameFeatureFactory this)))))
        (jm_putF_3__hSOS (ImageCopyUtil__uget_logUtil this) (ImageCopyUtil__uget_NO_COPY this) this (jgetf_CONSTRUCTOR (ImageCopyUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_originalImage)
    local l_newWidth : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getWidth_0 (deref l_originalImage))))) * (jf (deref l_canvasScale))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newHeight : i64 = (jr_d2i (jd2f (jd ((jf (jd2f (jl2d (jm_getHeight_0 (deref l_originalImage))))) * (jf (deref l_canvasScale))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_resize))
        if (jt (jb ((deref l_newWidth) < (deref l_newHeight))))
            l_newWidth = (deref l_newHeight)
            _;
        if (jt (jb ((deref l_newHeight) < (deref l_newWidth))))
            l_newHeight = (deref l_newWidth)
            _;
        _;
    local l_image : i64 = (jm_createImageWH_4__hOIIZ__xImage_int_int_boolean this (deref l_originalImage) (deref l_newWidth) (deref l_newHeight) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_originalImageData : i64 = (jm_getImageData_0 (jm_getImage_0 (deref l_originalImage)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_mutableImage2 : i64 = (deref l_image)
        local l_halfWidthDelta : i64 = (jidiv (ji ((deref l_newWidth) - (jm_getWidth_0 (deref l_originalImage)))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_halfHeightDelta : i64 = (jidiv (ji ((deref l_newHeight) - (jm_getHeight_0 (deref l_originalImage)))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_originalPixelArray : i64 = (jr_newArray (ji ((jm_getWidth_0 (deref l_originalImage)) * (jm_getHeight_0 (deref l_originalImage)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_newPixelArray : i64 = (jr_newArray (ji ((jm_getWidth_0 (deref l_image)) * (jm_getHeight_0 (deref l_image)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_width : i64 = (jm_getWidth_0 (deref l_originalImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_height : i64 = (jm_getHeight_0 (deref l_originalImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N91888 : bool = true
        loop ()
            if (not (deref jfirst_N91888))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N91888 = false
            if (not (jt (jb ((deref l_i) < (deref l_height)))))
                break;
            (jm_getPixels_5__hIIIAI__xint_int_int_intA_int (deref l_originalImageData) 0:i64 (deref l_i) (deref l_width) (deref l_originalPixelArray) (ji ((deref l_i) * (deref l_width))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (deref l_halfWidthDelta)
        local jfirst_N92038 : bool = true
        loop ()
            if (not (deref jfirst_N92038))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N92038 = false
            if (not (jt (jb ((deref l_index) < (deref l_width)))))
                break;
            local l_index2 : i64 = (deref l_halfHeightDelta)
            local jfirst_N92046 : bool = true
            loop ()
                if (not (deref jfirst_N92046))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N92046 = false
                if (not (jt (jb ((deref l_index2) < (deref l_height)))))
                    break;
                (jr_aset (deref l_newPixelArray) (ji ((deref l_index) + (ji ((deref l_index2) * (deref l_width))))) (jr_aget (deref l_originalPixelArray) (ji ((ji ((deref l_index) - (deref l_halfWidthDelta))) + (ji ((ji ((deref l_index2) - (deref l_halfHeightDelta))) * (deref l_width)))))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPixels_5__hIIIAI__xint_int_int_intA_int (jm_getImageData_0 (jm_getImage_0 (deref l_mutableImage2))) 0:i64 0:i64 (jm_getWidth_0 (deref l_image)) (deref l_newPixelArray) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_image)
    else
        local l_originalImmutableImage : i64 = (deref l_image)
        local l_originalImageData : i64 = (jm_getImageData_0 (jm_getImage_0 (deref l_originalImage)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_halfWidthDelta : i64 = (jidiv (ji ((deref l_newWidth) - (jm_getWidth_0 (deref l_originalImage)))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_halfHeightDelta : i64 = (jidiv (ji ((deref l_newHeight) - (jm_getHeight_0 (deref l_originalImage)))) 2:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_originalPixelArray : i64 = (jr_newArray (ji ((jm_getWidth_0 (deref l_originalImage)) * (jm_getHeight_0 (deref l_originalImage)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_newPixelArray : i64 = (jr_newArray (ji ((jm_getWidth_0 (deref l_image)) * (jm_getHeight_0 (deref l_image)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_width : i64 = (jm_getWidth_0 (deref l_originalImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_height : i64 = (jm_getHeight_0 (deref l_originalImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N90734 : bool = true
        loop ()
            if (not (deref jfirst_N90734))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N90734 = false
            if (not (jt (jb ((deref l_i) < (deref l_height)))))
                break;
            (jm_getPixels_5__hIIIAI__xint_int_int_intA_int (deref l_originalImageData) 0:i64 (deref l_i) (deref l_width) (deref l_originalPixelArray) (ji ((deref l_i) * (deref l_width))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = (deref l_halfWidthDelta)
        local jfirst_N90884 : bool = true
        loop ()
            if (not (deref jfirst_N90884))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N90884 = false
            if (not (jt (jb ((deref l_index) < (deref l_width)))))
                break;
            local l_index2 : i64 = (deref l_halfHeightDelta)
            local jfirst_N90892 : bool = true
            loop ()
                if (not (deref jfirst_N90892))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N90892 = false
                if (not (jt (jb ((deref l_index2) < (deref l_height)))))
                    break;
                (jr_aset (deref l_newPixelArray) (ji ((deref l_index) + (ji ((deref l_index2) * (deref l_width))))) (jr_aget (deref l_originalPixelArray) (ji ((ji ((deref l_index) - (deref l_halfWidthDelta))) + (ji ((ji ((deref l_index2) - (deref l_halfHeightDelta))) * (deref l_width)))))))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPixels_5__hIIIAI__xint_int_int_intA_int (jm_getImageData_0 (jm_getImage_0 (deref l_originalImmutableImage))) 0:i64 0:i64 (jm_getWidth_0 (deref l_image)) (deref l_newPixelArray) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_image)

