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
# jpackage org.allbinary.media.image.comparison.motion
# jclass MotionRectanglesImageInputOutput extends Object implements ImageIOInterface
# jfield MotionRectanglesImageInputOutput logUtil NUMBER_OF_IMAGES
global MotionRectanglesImageInputOutput__sinit = 0:i64
# jsig MotionRectanglesImageInputOutput__clinit -> i64
fn MotionRectanglesImageInputOutput__clinit ()
    returning i64
    if ((deref MotionRectanglesImageInputOutput__sinit) != 0:i64)
        return 0:i64
    MotionRectanglesImageInputOutput__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionRectanglesImageInputOutput__initFields i64 -> i64
fn MotionRectanglesImageInputOutput__initFields (this)
    returning i64
    let this = (jI this)
    (MotionRectanglesImageInputOutput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesImageInputOutput__uset_NUMBER_OF_IMAGES this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionRectanglesImageInputOutput__init_0 i64 -> i64
fn MotionRectanglesImageInputOutput__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionRectanglesImageInputOutput__initFields this)
    return 0:i64
# jsig MotionRectanglesImageInputOutput__new_0 -> i64
fn MotionRectanglesImageInputOutput__new_0 ()
    returning i64
    (MotionRectanglesImageInputOutput__clinit)
    local this : i64 = (jnew (deref jcid_MotionRectanglesImageInputOutput) (deref jsize_MotionRectanglesImageInputOutput))
    (MotionRectanglesImageInputOutput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionRectanglesImageInputOutput__m_save_1__pO__xLong i64 i64 -> i64
fn MotionRectanglesImageInputOutput__m_save_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_motionRectanglesResultsFrameCacheable : i64 = (jm_get_1__hO__xLong (AllMotionRectanglesResultsCacheSingleton__s_getInstance_0) (deref l_frame))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_motionRectanglesResultsFrameCacheable) != 0:i64)))
        local l_motionRectangles : i64 = (jm_getMotionRectangles_0 (deref l_motionRectanglesResultsFrameCacheable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_save_2__hOO__xMotionRectangles_Long this (deref l_motionRectangles) (deref l_frame))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_motionRectanglesResultsFrameCacheable = (jm_get_1__hO__xLong (ConsolidatedMotionRectanglesResultsCacheSingleton__s_getInstance_0) (deref l_frame))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_motionRectangles = (jm_getMotionRectangles_0 (deref l_motionRectanglesResultsFrameCacheable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_save_2__hOO__xMotionRectangles_Long this (deref l_motionRectangles) (deref l_frame))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_motionRectanglesResultsFrameCacheable = (jm_get_1__hO__xLong (ConstrainedMotionRectanglesResultsCacheSingleton__s_getInstance_0) (deref l_frame))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_motionRectangles = (jm_getMotionRectangles_0 (deref l_motionRectanglesResultsFrameCacheable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_save_2__hOO__xMotionRectangles_Long this (deref l_motionRectangles) (deref l_frame))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (MotionRectanglesImageInputOutput__uget_logUtil this) (jr_concat (jr_str "No Motion Rectangle Results for Frame: ") (jr_strOf (deref l_frame))) this (jgetf_SAVE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MotionRectanglesImageInputOutput__m_save_2__pOO__xMotionRectangles_Long i64 i64 i64 -> i64
fn MotionRectanglesImageInputOutput__m_save_2__pOO__xMotionRectangles_Long (this p_motionRectangles p_frame)
    returning i64
    let this = (jI this)
    let p_motionRectangles = (jI p_motionRectangles)
    let p_frame = (jI p_frame)
    local l_motionRectangles : i64 = p_motionRectangles
    local l_frame : i64 = p_frame
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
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
    (jm_append_1__hS (deref l_filePathStringBuffer) (jr_str "_"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer) (jm_getName_0 (deref l_motionRectangles)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePathStringBuffer1 : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer1) (jm_toString_0 (deref l_filePathStringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer1) (jr_str "_1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer1) (jm_getExtension_0 (jgetf_JPG (MediaDataFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePathStringBuffer2 : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer2) (jm_toString_0 (deref l_filePathStringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer2) (jr_str "_2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer2) (jm_getExtension_0 (jgetf_JPG (MediaDataFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePathStringBuffer3 : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer3) (jm_toString_0 (deref l_filePathStringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_filePathStringBuffer3) (jm_getExtension_0 (jgetf_JPG (MediaDataFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (MotionRectanglesImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Motion Image File Path 1: ") (jm_toString_0 (deref l_filePathStringBuffer1))) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (MotionRectanglesImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Motion Image File Path 2: ") (jm_toString_0 (deref l_filePathStringBuffer2))) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (MotionRectanglesImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Motion Image File Path 2: ") (jm_toString_0 (deref l_filePathStringBuffer3))) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageCacheables : i64 = (jr_newArray (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageComparisonInfo : i64 = (jm_getImageComparisonResult_0 (deref l_motionRectangles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_originalBufferedImage : i64 = (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageInfo : i64 = (BufferedImageInfoFactory__s_getInstance_3__hIIU (jgetf_imageWidth (deref l_imageComparisonInfo)) (jgetf_imageHeight (deref l_imageComparisonInfo)) (jm_getType_0 (deref l_originalBufferedImage)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_poolInterface : i64 = (BufferedImagePoolSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72842 : bool = true
    loop ()
        if (not (deref jfirst_N72842))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72842 = false
        if (not (jt (jb ((deref l_index) < (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this)))))
            break;
        (jr_aset (deref l_bufferedImageCacheables) (deref l_index) (jm_remove_1__hO__xBufferedImageInfo (deref l_poolInterface) (deref l_bufferedImageInfo)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setData_1__hU (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 0:i64)) (jm_getData_0 (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this) > 1:i64)))
        (jm_setData_1__hU (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 1:i64)) (jm_getData_0 (jr_aget (jm_getBufferedImages_0 (deref l_imageComparisonInfo)) 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_bufferedImageGraphicsArray : i64 = 0:i64
    l_bufferedImageGraphicsArray = (jr_newArray (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73243 : bool = true
    loop ()
        if (not (deref jfirst_N73243))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73243 = false
        if (not (jt (jb ((deref l_index) < (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this)))))
            break;
        (jr_aset (deref l_bufferedImageGraphicsArray) (deref l_index) (jm_getGraphics_0 (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) (deref l_index)))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rectangelList : i64 = (jm_getVector_0 (deref l_motionRectangles))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_rectangelList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index2 : i64 = 0:i64
    local jfirst_N73481 : bool = true
    loop ()
        if (not (deref jfirst_N73481))
            l_index2 = (ji ((deref l_index2) + 1:i64))
            _;
        jfirst_N73481 = false
        if (not (jt (jb ((deref l_index2) < (deref l_size)))))
            break;
        local l_motionRectangle : i64 = (jm_get_1__hI (deref l_rectangelList) (deref l_index2))
        if ((deref jexc) != 0:i64)
            break;
        local l_rectangle : i64 = (jm_getRectangle_0 (deref l_motionRectangle))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N73598 : bool = true
        loop ()
            if (not (deref jfirst_N73598))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73598 = false
            if (not (jt (jb ((deref l_index) < (MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this)))))
                break;
            (jm_setColor_1__hU (jr_aget (deref l_bufferedImageGraphicsArray) (deref l_index)) (Color__sget_ORANGE))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawRect_4__hIIII (jr_aget (deref l_bufferedImageGraphicsArray) (deref l_index)) (jgetf_x (deref l_rectangle)) (jgetf_y (deref l_rectangle)) (jgetf_width (deref l_rectangle)) (jgetf_height (deref l_rectangle)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imagePersistanceUtil : i64 = (ImagePersistanceUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this) > 1:i64)))
        (jm_saveWithImageIO_2__hSU (deref l_imagePersistanceUtil) (jm_toString_0 (deref l_filePathStringBuffer1)) (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_saveWithImageIO_2__hSU (deref l_imagePersistanceUtil) (jm_toString_0 (deref l_filePathStringBuffer2)) (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((MotionRectanglesImageInputOutput__uget_NUMBER_OF_IMAGES this) > 2:i64)))
        (jm_saveWithImageIO_2__hSU (deref l_imagePersistanceUtil) (jm_toString_0 (deref l_filePathStringBuffer3)) (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 2:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

