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
# jpackage views.admin.inventory.download
# jclass AddFileValidationView extends DownloadableInventoryItemView implements ValidationComponentInterface
# jfield AddFileValidationView logUtil basicItemData
global AddFileValidationView__sinit = 0:i64
global AddFileValidationView__sv_ADDPRODUCT = 0:i64
# jsig AddFileValidationView__sget_ADDPRODUCT -> i64
fn AddFileValidationView__sget_ADDPRODUCT ()
    returning i64
    (AddFileValidationView__clinit)
    return (deref AddFileValidationView__sv_ADDPRODUCT)
# jsig AddFileValidationView__sset_ADDPRODUCT i64 -> i64
fn AddFileValidationView__sset_ADDPRODUCT (v)
    returning i64
    let v = (jI v)
    (AddFileValidationView__clinit)
    AddFileValidationView__sv_ADDPRODUCT = v
    return v
global AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE = 0:i64
# jsig AddFileValidationView__sget_ADDANOTHERDOWNLOADABLE -> i64
fn AddFileValidationView__sget_ADDANOTHERDOWNLOADABLE ()
    returning i64
    (AddFileValidationView__clinit)
    return (deref AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE)
# jsig AddFileValidationView__sset_ADDANOTHERDOWNLOADABLE i64 -> i64
fn AddFileValidationView__sset_ADDANOTHERDOWNLOADABLE (v)
    returning i64
    let v = (jI v)
    (AddFileValidationView__clinit)
    AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE = v
    return v
# jsig AddFileValidationView__clinit -> i64
fn AddFileValidationView__clinit ()
    returning i64
    if ((deref AddFileValidationView__sinit) != 0:i64)
        return 0:i64
    AddFileValidationView__sinit = 1:i64
    (DownloadableInventoryItemView__clinit)
    AddFileValidationView__sv_ADDPRODUCT = (jr_str "Finish")
    AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE = (jr_str "Add Another")
    return 0:i64
# jsig AddFileValidationView__initFields i64 -> i64
fn AddFileValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (AddFileValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AddFileValidationView__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddFileValidationView__init_1 i64 i64 -> i64
fn AddFileValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (DownloadableInventoryItemView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AddFileValidationView__initFields this)
    return 0:i64
# jsig AddFileValidationView__new_1 i64 -> i64
fn AddFileValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AddFileValidationView__clinit)
    local this : i64 = (jnew (deref jcid_AddFileValidationView) (deref jsize_AddFileValidationView))
    (AddFileValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AddFileValidationView__m_isValid_0 i64 -> i64
fn AddFileValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_command : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (GLOBALS2__sget_ADMINCOMMAND))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_command))) or (jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__sget_ADDPRODUCT)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__uget_ADDANOTHERDOWNLOADABLE this)) != 0:i64)))))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_concat (jr_str "Invalid AdminCommand=") (deref l_command)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        loop ()
            local l_inventoryEntity : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            (AddFileValidationView__uset_itemInterface this (jm_getItem_1__hU (deref l_inventoryEntity) (AddFileValidationView__uget_id this)))
            if ((deref jexc) != 0:i64)
                break;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_MoneyException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_put_4__hSOSU (AddFileValidationView__uget_logUtil this) (jr_str "Existing Item With MoneyException") this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((AddFileValidationView__uget_itemInterface this) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_str "Item Does Not Exist") this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (jb ((jm_isValid_0 (BasicItemValidation__new_1 (AddFileValidationView__uget_itemInterface this))) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_str "BasicItem is not valid") this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fullCategory : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (URLGLOBALS__s_getWebappPath_0)) (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface))) (jm_getCategory_0 (AddFileValidationView__uget_itemInterface this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_fullCategory))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isDirectory_0 (deref l_categoryFile))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_concat (jr_str "Category Does Not Exist: ") (deref l_fullCategory)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_downloadableFileObject : i64 = (jm_get_1__hU (jm_getRequestHashMap_0 this) (DownloadItemData__sget_FILE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_downloadableFileObject)))
            local l_fileItem : i64 = (deref l_downloadableFileObject)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (HttpFileUploadUtil__s_log_1__hO__xFileItem (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_isValid_2__hSL this (deref l_fileName) (deref l_size)) == 0:i64)))
                return 0:i64
            else
                (jm_processFile_1__hO__xFileItem this (deref l_fileItem))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_SIZE) (jr_strOfLong (deref l_size)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_remove_1__hU (jm_getRequestHashMap_0 this) (DownloadItemData__sget_FILE))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_licenseFileObject : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_LICENSE_FILE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_licenseFileObject)))
            local l_fileItem : i64 = (deref l_licenseFileObject)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (HttpFileUploadUtil__s_log_1__hO__xFileItem (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_isValid_2__hSL this (deref l_fileName) (deref l_size)) == 0:i64)))
                _;
            else
                (jm_processFile_1__hO__xFileItem this (deref l_fileItem))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_remove_1__hS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_LICENSE_FILE))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_extraFilesObject : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_EXTRA_FILES))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_extraFilesObject)))
            local l_fileItem : i64 = (deref l_extraFilesObject)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (HttpFileUploadUtil__s_log_1__hO__xFileItem (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_isValid_2__hSL this (deref l_fileName) (deref l_size)) == 0:i64)))
                _;
            else
                (jm_processFile_1__hO__xFileItem this (deref l_fileItem))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_unzip_1__hO__xFileItem this (deref l_fileItem))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_remove_1__hS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_EXTRA_FILES))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_hashMap : i64 = (jm_getRequestHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_put_2__hSS (deref l_hashMap) (jgetf_ID (AddFileValidationView__uget_basicItemData this)) (jm_getId_0 (AddFileValidationView__uget_itemInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_licenseObject : i64 = (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_LICENSE_FILE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_licenseObject) != 0:i64)))
            (jm_put_2__hSS (deref l_hashMap) (DownloadItemData__sget_LICENSE_FILE) (jm_getName_0 (deref l_licenseObject)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_put_2__hSS (deref l_hashMap) (DownloadItemData__sget_LICENSE_FILE) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_fileObject : i64 = (jm_get_1__hU (deref l_hashMap) (DownloadItemData__sget_FILE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_fileObject) != 0:i64)))
            (jm_put_2__hUS (deref l_hashMap) (DownloadItemData__sget_FILE) (jm_getName_0 (deref l_fileObject)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_put_2__hUS (deref l_hashMap) (DownloadItemData__sget_FILE) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (AddFileValidationView__uset_downloadableItem this (DownloadableItem__new_1 (deref l_hashMap)))
        if ((deref jexc) != 0:i64)
            break;
        local l_downloadableItemValidation : i64 = (DownloadableItemValidation__new_1 (AddFileValidationView__uget_downloadableItem this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_0 (deref l_downloadableItemValidation)) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_str "DownloadableItem is not valid") this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddFileValidationView__uget_logUtil this) (jr_str "Exception in validation") this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddFileValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn AddFileValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AddFileValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AddFileValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AddFileValidationView__m_validationInfo_0 i64 -> i64
fn AddFileValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_command : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (GLOBALS2__sget_ADMINCOMMAND))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_command))) or (jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__sget_ADDPRODUCT)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__uget_ADDANOTHERDOWNLOADABLE this)) != 0:i64)))))))))
            return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if (jt (jb ((AddFileValidationView__uget_itemInterface this) == 0:i64)))
            local l_ITEM_NOT_FOUND : i64 = (jr_str "Item Does Not Exist")
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (deref l_ITEM_NOT_FOUND) this (jr_str "validationInfo()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return (deref l_ITEM_NOT_FOUND)
        local l_basicItemValidation : i64 = (BasicItemValidation__new_1 (AddFileValidationView__uget_itemInterface this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_0 (deref l_basicItemValidation)) == 0:i64)))
            (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (deref l_basicItemValidation)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fullCategory : i64 = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (URLGLOBALS__s_getWebappPath_0)) (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface))) (jm_getCategory_0 (AddFileValidationView__uget_itemInterface this))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_concat (jr_str "Category: ") (deref l_fullCategory)) this (jr_str "validationInfo()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_categoryFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_fullCategory))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isDirectory_0 (deref l_categoryFile))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Category "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getCategory_0 (AddFileValidationView__uget_itemInterface this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " does not exist."))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_downloadableFileObject : i64 = (jm_get_1__hU (jm_getRequestHashMap_0 this) (DownloadItemData__sget_FILE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_downloadableFileObject)))
            local l_fileItem : i64 = (deref l_downloadableFileObject)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (jm_validationInfo_3__hOSL__xStringMaker_String_long this (deref l_stringBuffer) (deref l_fileName) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Download File Missing"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_licenseFileObject : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_LICENSE_FILE))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_licenseFileObject)))
            local l_fileItem : i64 = (deref l_licenseFileObject)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (jm_validationInfo_3__hOSL__xStringMaker_String_long this (deref l_stringBuffer) (deref l_fileName) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            _;
        local l_extraFilesObject : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (DownloadItemData__sget_EXTRA_FILES))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_extraFilesObject)))
            local l_fileItem : i64 = (deref l_extraFilesObject)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (jm_validationInfo_3__hOSL__xStringMaker_String_long this (deref l_stringBuffer) (deref l_fileName) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            _;
        if (jt (jb ((AddFileValidationView__uget_downloadableItem this) != 0:i64)))
            local l_downloadableItemValidation : i64 = (DownloadableItemValidation__new_1 (AddFileValidationView__uget_downloadableItem this))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_isValid_0 (deref l_downloadableItemValidation)) == 0:i64)))
                local l_log : i64 = (jm_validationInfo_0 (deref l_downloadableItemValidation))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (deref l_log) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_log))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddFileValidationView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddFileValidationView__m_isValid_2__pSL i64 i64 i64 -> i64
fn AddFileValidationView__m_isValid_2__pSL (this p_fileName p_size)
    returning i64
    let this = (jI this)
    let p_fileName = (jI p_fileName)
    let p_size = (jI p_size)
    local l_fileName : i64 = p_fileName
    local l_size : i64 = p_size
    local l_fileData : i64 = (FileData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > (jgetf_MINDOWNLOADABLEFILESIZE (deref l_fileData)))))
        if (jt (jb ((deref l_size) < (jgetf_MAXDOWNLOADABLEFILESIZE (deref l_fileData)))))
            if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_fileName) (jgetf_MINLEN (deref l_fileData)) (jgetf_MAXLEN (deref l_fileData)))))
                if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                    local l_stringBuffer : i64 = (StringMaker__new_0)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "File name is not valid: "))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                return 0:i64
            else
                _;
            _;
        else
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Size To Large: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_size))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str ">"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXDOWNLOADABLEFILESIZE (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        _;
    else
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Size To Small: "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_size))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ">"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINDOWNLOADABLEFILESIZE (deref l_fileData)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    return 1:i64
# jsig AddFileValidationView__m_validationInfo_3__pOSL__xStringMaker_String_long i64 i64 i64 i64 -> i64
fn AddFileValidationView__m_validationInfo_3__pOSL__xStringMaker_String_long (this p_stringBuffer p_fileName p_size)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    let p_fileName = (jI p_fileName)
    let p_size = (jI p_size)
    local l_stringBuffer : i64 = p_stringBuffer
    local l_fileName : i64 = p_fileName
    local l_size : i64 = p_size
    local l_fileData : i64 = (FileData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > (jgetf_MINDOWNLOADABLEFILESIZE (deref l_fileData)))))
        if (jt (jb ((deref l_size) < (jgetf_MAXDOWNLOADABLEFILESIZE (deref l_fileData)))))
            if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_fileName) (jgetf_MINLEN (deref l_fileData)) (jgetf_MAXLEN (deref l_fileData)))))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Name must be more than "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINLEN (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " and less than "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXLEN (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " characters in length: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                _;
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "File Is Not The Right Size. "))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINDOWNLOADABLEFILESIZE (deref l_fileData)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "< >"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXDOWNLOADABLEFILESIZE (deref l_fileData)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig AddFileValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn AddFileValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableInventoryItemView__m_getTransformInfoInterface_0 this)

