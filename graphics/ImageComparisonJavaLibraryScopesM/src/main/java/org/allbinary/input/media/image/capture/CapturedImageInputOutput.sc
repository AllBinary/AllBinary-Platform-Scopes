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
# jpackage org.allbinary.input.media.image.capture
# jclass CapturedImageInputOutput extends Object implements ImageIOInterface
# jfield CapturedImageInputOutput logUtil
global CapturedImageInputOutput__sinit = 0:i64
# jsig CapturedImageInputOutput__clinit -> i64
fn CapturedImageInputOutput__clinit ()
    returning i64
    if ((deref CapturedImageInputOutput__sinit) != 0:i64)
        return 0:i64
    CapturedImageInputOutput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CapturedImageInputOutput__initFields i64 -> i64
fn CapturedImageInputOutput__initFields (this)
    returning i64
    let this = (jI this)
    (CapturedImageInputOutput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CapturedImageInputOutput__init_0 i64 -> i64
fn CapturedImageInputOutput__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CapturedImageInputOutput__initFields this)
# jsig CapturedImageInputOutput__new_0 -> i64
fn CapturedImageInputOutput__new_0 ()
    returning i64
    (CapturedImageInputOutput__clinit)
    local this : i64 = (jnew (deref jcid_CapturedImageInputOutput) (deref jsize_CapturedImageInputOutput))
    (CapturedImageInputOutput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CapturedImageInputOutput__m_save_1__pO__xLong i64 i64 -> i64
fn CapturedImageInputOutput__m_save_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_capturedBufferedImageCacheable : i64 = (jm_get_1__hO__xLong (CapturedBufferedImagesCacheSingleton__s_getInstance_0) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CapturedImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Saving: ") (jm_toString_0 (deref l_capturedBufferedImageCacheable))) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_2__hUO this (jm_getBufferedImage_0 (deref l_capturedBufferedImageCacheable)) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CapturedImageInputOutput__m_save_2__pOO__xBufferedImage_Long i64 i64 i64 -> i64
fn CapturedImageInputOutput__m_save_2__pOO__xBufferedImage_Long (this p_bufferedImage p_frame)
    returning i64
    let this = (jI this)
    let p_bufferedImage = (jI p_bufferedImage)
    let p_frame = (jI p_frame)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_frame : i64 = p_frame
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePathStringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (ImageOutputData__sget_SAVE_PATH))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (LongUtil__s_fillIn_1__hS (jm_toString_0 (deref l_frame))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (jm_getExtension_0 (jgetf_JPG (MediaDataFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePath : i64 = (jm_toString_0 (deref l_filePathStringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CapturedImageInputOutput__uget_logUtil this) (jr_concat (jr_concat (jr_str "Image File Path: ") (deref l_filePath)) (jm_toString_1__hO__xBufferedImage (deref l_imageUtil) (deref l_bufferedImage))) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imagePersistanceUtil : i64 = (ImagePersistanceUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_saveWithImageIO_2__hSO__xString_BufferedImage (deref l_imagePersistanceUtil) (deref l_filePath) (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

