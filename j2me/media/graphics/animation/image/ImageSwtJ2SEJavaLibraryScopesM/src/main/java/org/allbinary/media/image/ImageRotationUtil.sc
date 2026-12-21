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
# jclass ImageRotationUtil extends Object
# jfield ImageRotationUtil imageSwtRotationUtil features
global ImageRotationUtil__sinit = 0:i64
global ImageRotationUtil__sv_instance = 0:i64
# jsig ImageRotationUtil__sget_instance -> i64
fn ImageRotationUtil__sget_instance ()
    returning i64
    (ImageRotationUtil__clinit)
    return (deref ImageRotationUtil__sv_instance)
# jsig ImageRotationUtil__sset_instance i64 -> i64
fn ImageRotationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ImageRotationUtil__clinit)
    ImageRotationUtil__sv_instance = v
    return v
# jsig ImageRotationUtil__clinit -> i64
fn ImageRotationUtil__clinit ()
    returning i64
    if ((deref ImageRotationUtil__sinit) != 0:i64)
        return 0:i64
    ImageRotationUtil__sinit = 1:i64
    (Object__clinit)
    ImageRotationUtil__sv_instance = (ImageRotationUtil__new_0)
    return 0:i64
# jsig ImageRotationUtil__initFields i64 -> i64
fn ImageRotationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (ImageRotationUtil__uset_imageSwtRotationUtil this (ImageSwtRotationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageRotationUtil__uset_features this (Features__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageRotationUtil__s_getInstance_0 -> i64
fn ImageRotationUtil__s_getInstance_0 ()
    returning i64
    (ImageRotationUtil__clinit)
    return (ImageRotationUtil__sget_instance)
# jsig ImageRotationUtil__init_0 i64 -> i64
fn ImageRotationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageRotationUtil__initFields this)
    return 0:i64
# jsig ImageRotationUtil__new_0 -> i64
fn ImageRotationUtil__new_0 ()
    returning i64
    (ImageRotationUtil__clinit)
    local this : i64 = (jnew (deref jcid_ImageRotationUtil) (deref jsize_ImageRotationUtil))
    (ImageRotationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageRotationUtil__m_rotateImage_3__pOOI__xImage_Image_int i64 i64 i64 i64 -> i64
fn ImageRotationUtil__m_rotateImage_3__pOOI__xImage_Image_int (this p_originalImage p_image p_totalAngle)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_image = (jI p_image)
    let p_totalAngle = (jI p_totalAngle)
    local l_originalImage : i64 = p_originalImage
    local l_image : i64 = p_image
    local l_totalAngle : i64 = p_totalAngle
    local l_originalImage2 : i64 = (deref l_originalImage)
    if (jt (jm_isFeature_1__hU (ImageRotationUtil__uget_features this) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        if (jt (jb ((jm_getType_0 (deref l_image)) >= (OpenGLESImage__sget_TYPE))))
            local l_openGLESImage : i64 = (SwtOpenGLESImageBridge__s_getOpenGLESImage_1__hO__xImage (deref l_image))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jsetf_angle (jgetf_openGLESImageProperties (deref l_openGLESImage)) (deref l_totalAngle))
            return 0:i64
        else
            (PreLogUtil__s_put_3__hSOS (jr_concat (jr_concat (jr_concat (jr_str "OpenGL but image is: ") (jr_strOf (deref l_image))) (jr_str " type: ")) (jr_strOfLong (jm_getType_0 (deref l_image)))) this (jr_str "rotateImage"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local l_originalSwtImage : i64 = (jm_getImage_0 (deref l_originalImage2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gc : i64 = 0:i64
    local l_copySwtImage : i64 = 0:i64
    if (jt (jm_isMutable_0 (deref l_image)))
        local l_swtImage : i64 = (deref l_image)
        l_copySwtImage = (jm_getImage_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_gc = (jm_getGc_0 (deref l_swtImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_rotateImage_4__hOOOI__xSwtGraphicsImage_SwtGraphicsImage_GC_int (ImageRotationUtil__uget_imageSwtRotationUtil this) (deref l_originalSwtImage) (deref l_copySwtImage) (deref l_gc) (deref l_totalAngle))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "No rotation for: ") (jm_toString_0 (deref l_image))) this (jr_str "rotateImage"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageRotationUtil__m_createRotatedImage_2__pOI__xImage_int i64 i64 i64 -> i64
fn ImageRotationUtil__m_createRotatedImage_2__pOI__xImage_int (this p_originalImage p_rotationInDegrees)
    returning i64
    let this = (jI this)
    let p_originalImage = (jI p_originalImage)
    let p_rotationInDegrees = (jI p_rotationInDegrees)
    local l_originalImage : i64 = p_originalImage
    local l_rotationInDegrees : i64 = p_rotationInDegrees
    return (deref l_originalImage)

