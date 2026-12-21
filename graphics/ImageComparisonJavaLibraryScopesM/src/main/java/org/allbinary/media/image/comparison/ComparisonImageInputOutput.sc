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
# jpackage org.allbinary.media.image.comparison
# jclass ComparisonImageInputOutput extends Object implements ImageIOInterface
# jfield ComparisonImageInputOutput logUtil
global ComparisonImageInputOutput__sinit = 0:i64
global ComparisonImageInputOutput__sv_ROOT_NAME = 0:i64
# jsig ComparisonImageInputOutput__sget_ROOT_NAME -> i64
fn ComparisonImageInputOutput__sget_ROOT_NAME ()
    returning i64
    (ComparisonImageInputOutput__clinit)
    return (deref ComparisonImageInputOutput__sv_ROOT_NAME)
# jsig ComparisonImageInputOutput__sset_ROOT_NAME i64 -> i64
fn ComparisonImageInputOutput__sset_ROOT_NAME (v)
    returning i64
    let v = (jI v)
    (ComparisonImageInputOutput__clinit)
    ComparisonImageInputOutput__sv_ROOT_NAME = v
    return v
# jsig ComparisonImageInputOutput__clinit -> i64
fn ComparisonImageInputOutput__clinit ()
    returning i64
    if ((deref ComparisonImageInputOutput__sinit) != 0:i64)
        return 0:i64
    ComparisonImageInputOutput__sinit = 1:i64
    (Object__clinit)
    ComparisonImageInputOutput__sv_ROOT_NAME = (jr_str "_Changed_")
    return 0:i64
# jsig ComparisonImageInputOutput__initFields i64 -> i64
fn ComparisonImageInputOutput__initFields (this)
    returning i64
    let this = (jI this)
    (ComparisonImageInputOutput__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ComparisonImageInputOutput__init_0 i64 -> i64
fn ComparisonImageInputOutput__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ComparisonImageInputOutput__initFields this)
    return 0:i64
# jsig ComparisonImageInputOutput__new_0 -> i64
fn ComparisonImageInputOutput__new_0 ()
    returning i64
    (ComparisonImageInputOutput__clinit)
    local this : i64 = (jnew (deref jcid_ComparisonImageInputOutput) (deref jsize_ComparisonImageInputOutput))
    (ComparisonImageInputOutput__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ComparisonImageInputOutput__m_save_1__pO__xLong i64 i64 -> i64
fn ComparisonImageInputOutput__m_save_1__pO__xLong (this p_frame)
    returning i64
    let this = (jI this)
    let p_frame = (jI p_frame)
    local l_frame : i64 = p_frame
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_frame) > 0:i64)))
        local l_imageComparisonResultFrameCacheable : i64 = (jm_get_1__hO__xLong (ImageComparisonResultCacheSingleton__s_getInstance_0) (deref l_frame))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_imageComparisonResultFrameCacheable) != 0:i64)))
            local l_imageComparisonResult : i64 = (jm_getImageComparisonResult_0 (deref l_imageComparisonResultFrameCacheable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_save_2__hOU this (deref l_imageComparisonResult) (jm_getFrame_0 (deref l_imageComparisonResultFrameCacheable)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_putF_3__hSOS (ComparisonImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Comparison Results Not Available for Output: ") (jr_strOf (deref l_frame))) this (jgetf_SAVE (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    else
        (jm_putF_3__hSOS (ComparisonImageInputOutput__uget_logUtil this) (jr_concat (jr_str "No Comparison Results: for first frame: ") (jr_strOf (deref l_frame))) this (jgetf_SAVE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ComparisonImageInputOutput__m_save_2__pOO__xImageComparisonResult_Long i64 i64 i64 -> i64
fn ComparisonImageInputOutput__m_save_2__pOO__xImageComparisonResult_Long (this p_imageComparisonResult p_frame)
    returning i64
    let this = (jI this)
    let p_imageComparisonResult = (jI p_imageComparisonResult)
    let p_frame = (jI p_frame)
    local l_imageComparisonResult : i64 = p_imageComparisonResult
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
    (jm_append_1__hS (deref l_filePathStringBuffer) (ComparisonImageInputOutput__sget_ROOT_NAME))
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
    local l_filePath1 : i64 = (jm_toString_0 (deref l_filePathStringBuffer1))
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
    local l_filePath2 : i64 = (jm_toString_0 (deref l_filePathStringBuffer2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageCacheables : i64 = (ChangedPixelsUtil__s_generateBufferedImageChacheables_1__hO__xImageComparisonResult (deref l_imageComparisonResult))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ComparisonImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Comparison Image File Path 1: ") (deref l_filePath1)) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (ComparisonImageInputOutput__uget_logUtil this) (jr_concat (jr_str "Comparison Image File Path 2: ") (deref l_filePath2)) this (jgetf_SAVE (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bufferedImageArray : i64 = (jr_newArray 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_bufferedImageArray) 0:i64 (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_bufferedImageArray) 1:i64 (jm_getBufferedImage_0 (jr_aget (deref l_bufferedImageCacheables) 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imagePersistanceUtil : i64 = (ImagePersistanceUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_saveWithImageIO_2__hSO (deref l_imagePersistanceUtil) (deref l_filePath1) (jr_aget (deref l_bufferedImageArray) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_saveWithImageIO_2__hSO (deref l_imagePersistanceUtil) (deref l_filePath2) (jr_aget (deref l_bufferedImageArray) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

