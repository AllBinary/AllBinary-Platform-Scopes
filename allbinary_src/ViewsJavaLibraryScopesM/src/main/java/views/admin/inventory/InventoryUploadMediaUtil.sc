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
# jpackage views.admin.inventory
# jclass InventoryUploadMediaUtil extends Object
# jfield InventoryUploadMediaUtil logUtil mediaUtil LARGEWIDTH LARGEHEIGHT MEDIUMWIDTH MEDIUMHEIGHT SMALLWIDTH SMALLHEIGHT SMALL MEDIUM LARGE storeFrontInterface itemInterface
global InventoryUploadMediaUtil__sinit = 0:i64
# jsig InventoryUploadMediaUtil__clinit -> i64
fn InventoryUploadMediaUtil__clinit ()
    returning i64
    if ((deref InventoryUploadMediaUtil__sinit) != 0:i64)
        return 0:i64
    InventoryUploadMediaUtil__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig InventoryUploadMediaUtil__initFields i64 -> i64
fn InventoryUploadMediaUtil__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryUploadMediaUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_mediaUtil this (MediaUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_LARGEWIDTH this 1024:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_LARGEHEIGHT this 1024:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_MEDIUMWIDTH this 256:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_MEDIUMHEIGHT this 256:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_SMALLWIDTH this 128:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_SMALLHEIGHT this 128:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_SMALL this (jr_str "Small"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_MEDIUM this (jr_str "Medium"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__uset_LARGE this (jr_str "Large"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryUploadMediaUtil__init_2 i64 i64 i64 -> i64
fn InventoryUploadMediaUtil__init_2 (this p_storeFrontInterface p_itemInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_itemInterface = (jI p_itemInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_itemInterface : i64 = p_itemInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryUploadMediaUtil__initFields this)
    (InventoryUploadMediaUtil__uset_storeFrontInterface this (deref l_storeFrontInterface))
    (InventoryUploadMediaUtil__uset_itemInterface this (deref l_itemInterface))
    return 0:i64
# jsig InventoryUploadMediaUtil__new_2 i64 i64 -> i64
fn InventoryUploadMediaUtil__new_2 (p_storeFrontInterface p_itemInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_itemInterface = (jI p_itemInterface)
    (InventoryUploadMediaUtil__clinit)
    local this : i64 = (jnew (deref jcid_InventoryUploadMediaUtil) (deref jsize_InventoryUploadMediaUtil))
    (InventoryUploadMediaUtil__init_2 (deref this) p_storeFrontInterface p_itemInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryUploadMediaUtil__m_saveFiles_3__pASO__xbyteA_String_MediaData i64 i64 i64 i64 -> i64
fn InventoryUploadMediaUtil__m_saveFiles_3__pASO__xbyteA_String_MediaData (this p_byteArray p_fileName p_mediaData)
    returning i64
    let this = (jI this)
    let p_byteArray = (jI p_byteArray)
    let p_fileName = (jI p_fileName)
    let p_mediaData = (jI p_mediaData)
    local l_byteArray : i64 = p_byteArray
    local l_fileName : i64 = p_fileName
    local l_mediaData : i64 = p_mediaData
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jr_concat (jr_str "Start FileName: ") (deref l_fileName)) this (jr_str "saveFiles()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_fileName)))
        (jthrow (Exception__new_1 (jr_str "Image File Name Was Null")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_fileUtil : i64 = (FileUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHostNamePath_0 (InventoryUploadMediaUtil__uget_storeFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCategory_0 (InventoryUploadMediaUtil__uget_itemInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fullPath : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageDirectoryFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_fullPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isDirectory_0 (deref l_imageDirectoryFile))))
        (jthrow (Exception__new_1 (jr_str "Unable to save file to non existant directory")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fullPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_mediaData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_originalImageFile : i64 = (AbFile__s_createAbFile_1__hS (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jr_concat (jr_str "Saving Original Image: ") (jr_strOf (deref l_originalImageFile))) this (jr_str "saveFiles()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_createNewFile_0 (deref l_originalImageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_2__hOO__xByteArrayInputStream_AbFile (deref l_fileUtil) (ByteArrayInputStream__new_1 (deref l_byteArray)) (deref l_originalImageFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_uploadMedia : i64 = (UploadMediaSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isMediaSupported : i64 = (jb ((jt (jm_isWriterSupported_1__hS (deref l_uploadMedia) (jm_getName_0 (deref l_mediaData)))) or (jt (jm_isReaderSupported_1__hS (deref l_uploadMedia) (jm_getName_0 (deref l_mediaData))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Is Image Type: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_mediaData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " supported: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isMediaSupported))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "saveFiles()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_defaultMediaData : i64 = (MediaData__s_getDefault_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFileNames_1__hS this (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isMediaSupported))
        local l_isMediaResizable : i64 = (jm_isWriterMedia_2__hSS (deref l_uploadMedia) (jm_getName_0 (deref l_mediaData)) (jgetf_RESIZABLE_MEDIA (MediaTypeData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Is "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_mediaData)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " Image Resize Supported:"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isSupported_1__hS (deref l_uploadMedia) (jm_getName_0 (deref l_mediaData))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " WriterMedia: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isMediaResizable))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "saveFiles()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (deref l_isMediaResizable))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jr_concat (jr_str "Saving Small Image: ") (jm_getSmallImage_0 (InventoryUploadMediaUtil__uget_itemInterface this))) this (jr_str "saveFiles()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jm_saveImageFile_6__hOSSOII__xAbFile_String_String_MediaData_int_int (InventoryUploadMediaUtil__uget_mediaUtil this) (deref l_originalImageFile) (jm_getSmallImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)) (deref l_fullPath) (deref l_mediaData) (InventoryUploadMediaUtil__uget_SMALLWIDTH this) (InventoryUploadMediaUtil__uget_SMALLHEIGHT this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_saveImageFile_6__hOSSOII__xAbFile_String_String_MediaData_int_int (InventoryUploadMediaUtil__uget_mediaUtil this) (deref l_originalImageFile) (jm_getMediumImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)) (deref l_fullPath) (deref l_mediaData) (InventoryUploadMediaUtil__uget_MEDIUMWIDTH this) (InventoryUploadMediaUtil__uget_MEDIUMHEIGHT this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_saveImageFile_6__hOSSOII__xAbFile_String_String_MediaData_int_int (InventoryUploadMediaUtil__uget_mediaUtil this) (deref l_originalImageFile) (jm_getLargeImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)) (deref l_fullPath) (deref l_mediaData) (InventoryUploadMediaUtil__uget_LARGEWIDTH this) (InventoryUploadMediaUtil__uget_LARGEHEIGHT this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            local l_isConvertable : i64 = (jm_isConvertableTo_1__hO__xMediaData (deref l_mediaData) (deref l_defaultMediaData))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Converting: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_defaultMediaData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " into "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_mediaData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " if Convertable is it: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendboolean_1__hZ (deref l_stringBuffer) (deref l_isConvertable))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "saveFiles()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            if (jt (deref l_isConvertable))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jr_concat (jr_str "Saving Small Image: ") (jm_getSmallImage_0 (InventoryUploadMediaUtil__uget_itemInterface this))) this (jr_str "saveFiles()"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                (jm_saveImageFile_6__hOSSOII__xAbFile_String_String_MediaData_int_int (InventoryUploadMediaUtil__uget_mediaUtil this) (deref l_originalImageFile) (jm_getSmallImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)) (deref l_fullPath) (deref l_defaultMediaData) (InventoryUploadMediaUtil__uget_SMALLWIDTH this) (InventoryUploadMediaUtil__uget_SMALLHEIGHT this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_saveImageFile_6__hOSSOII__xAbFile_String_String_MediaData_int_int (InventoryUploadMediaUtil__uget_mediaUtil this) (deref l_originalImageFile) (jm_getMediumImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)) (deref l_fullPath) (deref l_defaultMediaData) (InventoryUploadMediaUtil__uget_MEDIUMWIDTH this) (InventoryUploadMediaUtil__uget_MEDIUMHEIGHT this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_saveImageFile_6__hOSSOII__xAbFile_String_String_MediaData_int_int (InventoryUploadMediaUtil__uget_mediaUtil this) (deref l_originalImageFile) (jm_getLargeImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)) (deref l_fullPath) (deref l_defaultMediaData) (InventoryUploadMediaUtil__uget_LARGEWIDTH this) (InventoryUploadMediaUtil__uget_LARGEHEIGHT this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                local l_smallImageFile : i64 = (AbFile__s_createAbFile_1__hS (jm_getSmallImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_createNewFile_0 (deref l_smallImageFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_write_2__hOO__xByteArrayInputStream_AbFile (deref l_fileUtil) (ByteArrayInputStream__new_1 (deref l_byteArray)) (deref l_smallImageFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_mediumImageFile : i64 = (AbFile__s_createAbFile_1__hS (jm_getMediumImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_createNewFile_0 (deref l_smallImageFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_write_2__hOO__xByteArrayInputStream_AbFile (deref l_fileUtil) (ByteArrayInputStream__new_1 (deref l_byteArray)) (deref l_mediumImageFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_largeImageFile : i64 = (AbFile__s_createAbFile_1__hS (jm_getSmallImage_0 (InventoryUploadMediaUtil__uget_itemInterface this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_createNewFile_0 (deref l_largeImageFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_write_2__hOO__xByteArrayInputStream_AbFile (deref l_fileUtil) (ByteArrayInputStream__new_1 (deref l_byteArray)) (deref l_largeImageFile))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_CATEGORY (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (InventoryUploadMediaUtil__uget_logUtil this) (jgetf_END (deref l_commonStrings)) this (jr_str "saveFiles()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (InventoryUploadMediaUtil__uget_itemInterface this)
# jsig InventoryUploadMediaUtil__m_setFileNames_1__pS i64 i64 -> i64
fn InventoryUploadMediaUtil__m_setFileNames_1__pS (this p_fileName)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    local l_fileName : i64 = p_fileName
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (InventoryUploadMediaUtil__uget_itemInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (MediaData__s_getDefault_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_END : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventoryUploadMediaUtil__uget_SMALL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_END))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newImageFileName : i64 = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setSmallImage_1__hS (InventoryUploadMediaUtil__uget_itemInterface this) (deref l_newImageFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventoryUploadMediaUtil__uget_MEDIUM this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_END))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_newImageFileName = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMediumImage_1__hS (InventoryUploadMediaUtil__uget_itemInterface this) (deref l_newImageFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (InventoryUploadMediaUtil__uget_LARGE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_END))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_newImageFileName = (jm_toString_0 (deref l_stringBuffer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLargeImage_1__hS (InventoryUploadMediaUtil__uget_itemInterface this) (deref l_newImageFileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

