# Generated Code Do Not Modify
# jpackage org.allbinary.logic.visual.media
# jclass MediaUtil extends Object
# jfield MediaUtil logUtil
global MediaUtil__sinit = 0:i64
global MediaUtil__sv_instance = 0:i64
# jsig MediaUtil__sget_instance -> i64
fn MediaUtil__sget_instance ()
    returning i64
    (MediaUtil__clinit)
    return (deref MediaUtil__sv_instance)
# jsig MediaUtil__sset_instance i64 -> i64
fn MediaUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (MediaUtil__clinit)
    MediaUtil__sv_instance = v
    return v
# jsig MediaUtil__clinit -> i64
fn MediaUtil__clinit ()
    returning i64
    if ((deref MediaUtil__sinit) != 0:i64)
        return 0:i64
    MediaUtil__sinit = 1:i64
    (Object__clinit)
    MediaUtil__sv_instance = (MediaUtil__new_0)
    return 0:i64
# jsig MediaUtil__initFields i64 -> i64
fn MediaUtil__initFields (this)
    returning i64
    let this = (jI this)
    (MediaUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MediaUtil__s_getInstance_0 -> i64
fn MediaUtil__s_getInstance_0 ()
    returning i64
    (MediaUtil__clinit)
    return (MediaUtil__sget_instance)
# jsig MediaUtil__init_0 i64 -> i64
fn MediaUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MediaUtil__initFields this)
    return 0:i64
# jsig MediaUtil__new_0 -> i64
fn MediaUtil__new_0 ()
    returning i64
    (MediaUtil__clinit)
    local this : i64 = (jnew (deref jcid_MediaUtil) (deref jsize_MediaUtil))
    (MediaUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MediaUtil__m_saveImageFile_6__pOSSOII__xAbFile_String_String_MediaData_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn MediaUtil__m_saveImageFile_6__pOSSOII__xAbFile_String_String_MediaData_int_int (this p_originalImageFile p_newImageFileName p_category p_mediaData p_newWidth p_newHeight)
    returning i64
    let this = (jI this)
    let p_originalImageFile = (jI p_originalImageFile)
    let p_newImageFileName = (jI p_newImageFileName)
    let p_category = (jI p_category)
    let p_mediaData = (jI p_mediaData)
    let p_newWidth = (jI p_newWidth)
    let p_newHeight = (jI p_newHeight)
    local l_originalImageFile : i64 = p_originalImageFile
    local l_newImageFileName : i64 = p_newImageFileName
    local l_category : i64 = p_category
    local l_mediaData : i64 = p_mediaData
    local l_newWidth : i64 = p_newWidth
    local l_newHeight : i64 = p_newHeight
    if (jt (jb ((jt (jb ((deref l_originalImageFile) == 0:i64))) or (jt (jnot (jm_isFile_0 (deref l_originalImageFile)))))))
        (jthrow (Exception__new_1 (jr_str "Original Image File Does Not Exist.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_bufferedImage : i64 = (ImageIOUtil__s_read_1__hO__xAbFile (deref l_originalImageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_bufferedImage) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Unable to find ImageReader for this file.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_hashMap : i64 = (jm_getImageBufferPropertyHashMap_1__hO__xBufferedImage this (deref l_bufferedImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (MediaUtil__uget_logUtil this) (jr_concat (jr_str "Image Properties: ") (jm_toString_0 (deref l_hashMap))) this (jr_str "saveImageFile()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_imageFile : i64 = (AbFile__s_createAbFile_1__hS (jr_concat (deref l_category) (deref l_newImageFileName)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createNewFile_0 (deref l_imageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newBufferedImage : i64 = (jm_createBufferedImageForSave_3__hOII__xBufferedImage_int_int (deref l_imageUtil) (deref l_bufferedImage) (deref l_newWidth) (deref l_newHeight))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isWritten : i64 = (ImageIOUtil__s_write_3__hOSO__xRenderedImage_String_AbFile (deref l_newBufferedImage) (jm_getName_0 (deref l_mediaData)) (deref l_imageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (deref l_isWritten)))
        (jthrow (Exception__new_1 (jr_str "Unable to write.")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonLabels : i64 = (CommonLabels__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Get Path: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getPath_0 (deref l_originalImageFile)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANewImageFileName: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_newImageFileName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ACategory: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (deref l_category))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ASave File Type: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_mediaData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANew")) (jgetf_WIDTH_LABEL (deref l_commonLabels)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_newWidth))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANew")) (jgetf_HEIGHT_LABEL (deref l_commonLabels)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_newHeight))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AFile Length: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendlong_1__hI (deref l_stringBuffer) (jm_length_0 (deref l_originalImageFile)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ANew File Length: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendlong_1__hI (deref l_stringBuffer) (jm_length_0 (deref l_imageFile)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (MediaUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "saveImageFile()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MediaUtil__s_getImageBufferPropertyHashMap_1__pO i64 -> i64
fn MediaUtil__s_getImageBufferPropertyHashMap_1__pO (p_bufferedImage)
    returning i64
    let p_bufferedImage = (jI p_bufferedImage)
    (MediaUtil__clinit)
    local l_bufferedImage : i64 = p_bufferedImage
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_propertyStringArray : i64 = (jm_getPropertyNames_0 (deref l_bufferedImage))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_propertyStringArray) != 0:i64)))
        local l_index : i64 = 0:i64
        local jfirst_N73765 : bool = true
        loop ()
            if (not (deref jfirst_N73765))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73765 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_propertyStringArray))))))
                break;
            local l_propertyObject : i64 = (jm_getProperty_1__hS (deref l_bufferedImage) (jr_aget (deref l_propertyStringArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_2__hSS (deref l_hashMap) (jr_aget (deref l_propertyStringArray) (deref l_index)) (jm_toString_0 (deref l_propertyObject)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_hashMap)

