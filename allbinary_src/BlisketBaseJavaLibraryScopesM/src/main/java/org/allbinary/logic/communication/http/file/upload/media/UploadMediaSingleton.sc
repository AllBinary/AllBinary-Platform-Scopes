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
# jpackage org.allbinary.logic.communication.http.file.upload.media
# jclass UploadMediaSingleton extends Object
# jfield UploadMediaSingleton logUtil commonStrings readerFileTypesHashMap writerFileTypesHashMap
global UploadMediaSingleton__sinit = 0:i64
global UploadMediaSingleton__sv_uploadMedia = 0:i64
# jsig UploadMediaSingleton__sget_uploadMedia -> i64
fn UploadMediaSingleton__sget_uploadMedia ()
    returning i64
    (UploadMediaSingleton__clinit)
    return (deref UploadMediaSingleton__sv_uploadMedia)
# jsig UploadMediaSingleton__sset_uploadMedia i64 -> i64
fn UploadMediaSingleton__sset_uploadMedia (v)
    returning i64
    let v = (jI v)
    (UploadMediaSingleton__clinit)
    UploadMediaSingleton__sv_uploadMedia = v
    return v
# jsig UploadMediaSingleton__clinit -> i64
fn UploadMediaSingleton__clinit ()
    returning i64
    if ((deref UploadMediaSingleton__sinit) != 0:i64)
        return 0:i64
    UploadMediaSingleton__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UploadMediaSingleton__initFields i64 -> i64
fn UploadMediaSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (UploadMediaSingleton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UploadMediaSingleton__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UploadMediaSingleton__init_0 i64 -> i64
fn UploadMediaSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UploadMediaSingleton__initFields this)
    (UploadMediaSingleton__uset_readerFileTypesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UploadMediaSingleton__uset_writerFileTypesHashMap this (jm_createHashMap_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (MediaData__s_toHashMap_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mediaDataNameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_mediaDataNameArray))
    local l_index : i64 = 0:i64
    local jfirst_N70017 : bool = true
    loop ()
        if (not (deref jfirst_N70017))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70017 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_mediaDataName : i64 = (jr_aget (deref l_mediaDataNameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_mediaData : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_mediaDataName))
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (UploadMediaSingleton__uget_readerFileTypesHashMap this) (jm_getName_0 (deref l_mediaData)) (jm_getType_0 (deref l_mediaData)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mediaIOUtil : i64 = (MediaIOUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_RESIZABLE_MEDIA : i64 = (jgetf_RESIZABLE_MEDIA (MediaTypeData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_readerFileTypes : i64 = (jm_getReaderFormatNames_0 (deref l_mediaIOUtil))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70423 : bool = true
    loop ()
        if (not (deref jfirst_N70423))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70423 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_readerFileTypes))))))
            break;
        (jm_put_2__hSS (UploadMediaSingleton__uget_readerFileTypesHashMap this) (jr_aget (deref l_readerFileTypes) (deref l_index)) (deref l_RESIZABLE_MEDIA))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_writerFileTypes : i64 = (jm_getWriterFormatNames_0 (deref l_mediaIOUtil))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70611 : bool = true
    loop ()
        if (not (deref jfirst_N70611))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70611 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_writerFileTypes))))))
            break;
        (jm_put_2__hSS (UploadMediaSingleton__uget_writerFileTypesHashMap this) (jr_aget (deref l_writerFileTypes) (deref l_index)) (deref l_RESIZABLE_MEDIA))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_HTTPREQUEST (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Supported Media Readers: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (UploadMediaSingleton__uget_readerFileTypesHashMap this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " Writers: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (UploadMediaSingleton__uget_writerFileTypesHashMap this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (UploadMediaSingleton__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_CONSTRUCTOR (UploadMediaSingleton__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig UploadMediaSingleton__new_0 -> i64
fn UploadMediaSingleton__new_0 ()
    returning i64
    (UploadMediaSingleton__clinit)
    local this : i64 = (jnew (deref jcid_UploadMediaSingleton) (deref jsize_UploadMediaSingleton))
    (UploadMediaSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UploadMediaSingleton__s_getInstance_0 -> i64
fn UploadMediaSingleton__s_getInstance_0 ()
    returning i64
    (UploadMediaSingleton__clinit)
    if (jt (jb ((UploadMediaSingleton__sget_uploadMedia) == 0:i64)))
        (UploadMediaSingleton__sset_uploadMedia (UploadMediaSingleton__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (UploadMediaSingleton__sget_uploadMedia)
# jsig UploadMediaSingleton__m_isReaderSupported_1__pS i64 i64 -> i64
fn UploadMediaSingleton__m_isReaderSupported_1__pS (this p_mediaFileType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    local l_mediaFileType : i64 = p_mediaFileType
    return (jm_containsKey_1__hS (UploadMediaSingleton__uget_readerFileTypesHashMap this) (deref l_mediaFileType))
# jsig UploadMediaSingleton__m_isWriterSupported_1__pS i64 i64 -> i64
fn UploadMediaSingleton__m_isWriterSupported_1__pS (this p_mediaFileType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    local l_mediaFileType : i64 = p_mediaFileType
    return (jm_containsKey_1__hS (UploadMediaSingleton__uget_readerFileTypesHashMap this) (deref l_mediaFileType))
# jsig UploadMediaSingleton__m_isSupported_1__pS i64 i64 -> i64
fn UploadMediaSingleton__m_isSupported_1__pS (this p_mediaFileType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    local l_mediaFileType : i64 = p_mediaFileType
    return (jb ((jt (jm_isReaderSupported_1__hS this (deref l_mediaFileType))) and (jt (jm_isWriterSupported_1__hS this (deref l_mediaFileType)))))
# jsig UploadMediaSingleton__m_isMedia_2__pSS i64 i64 i64 -> i64
fn UploadMediaSingleton__m_isMedia_2__pSS (this p_mediaFileType p_aMediaType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    let p_aMediaType = (jI p_aMediaType)
    local l_mediaFileType : i64 = p_mediaFileType
    local l_aMediaType : i64 = p_aMediaType
    return (jb ((jt (jm_isReaderMedia_2__hSS this (deref l_mediaFileType) (deref l_aMediaType))) and (jt (jm_isWriterMedia_2__hSS this (deref l_mediaFileType) (deref l_aMediaType)))))
# jsig UploadMediaSingleton__m_isReaderMedia_2__pSS i64 i64 i64 -> i64
fn UploadMediaSingleton__m_isReaderMedia_2__pSS (this p_mediaFileType p_aMediaType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    let p_aMediaType = (jI p_aMediaType)
    local l_mediaFileType : i64 = p_mediaFileType
    local l_aMediaType : i64 = p_aMediaType
    return (jm_isMedia_3__hSSO this (deref l_mediaFileType) (deref l_aMediaType) (UploadMediaSingleton__uget_readerFileTypesHashMap this))
# jsig UploadMediaSingleton__m_isWriterMedia_2__pSS i64 i64 i64 -> i64
fn UploadMediaSingleton__m_isWriterMedia_2__pSS (this p_mediaFileType p_aMediaType)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    let p_aMediaType = (jI p_aMediaType)
    local l_mediaFileType : i64 = p_mediaFileType
    local l_aMediaType : i64 = p_aMediaType
    return (jm_isMedia_3__hSSO this (deref l_mediaFileType) (deref l_aMediaType) (UploadMediaSingleton__uget_writerFileTypesHashMap this))
# jsig UploadMediaSingleton__m_isMedia_3__pSSO__xString_String_HashMap i64 i64 i64 i64 -> i64
fn UploadMediaSingleton__m_isMedia_3__pSSO__xString_String_HashMap (this p_mediaFileType p_aMediaType p_hashMap)
    returning i64
    let this = (jI this)
    let p_mediaFileType = (jI p_mediaFileType)
    let p_aMediaType = (jI p_aMediaType)
    let p_hashMap = (jI p_hashMap)
    local l_mediaFileType : i64 = p_mediaFileType
    local l_aMediaType : i64 = p_aMediaType
    local l_hashMap : i64 = p_hashMap
    if (jt (jm_containsKey_1__hS (deref l_hashMap) (deref l_mediaFileType)))
        local l_mediaType : i64 = (jm_get_1__hS (deref l_hashMap) (deref l_mediaFileType))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_compareTo_1__hS (deref l_mediaType) (deref l_aMediaType)) == 0:i64)))
            return 1:i64
        else
            return 0:i64
    else
        return 0:i64

