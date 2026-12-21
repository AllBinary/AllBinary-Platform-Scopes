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
# jclass AddFileValidationView extends InventoryItemView implements ValidationComponentInterface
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
global AddFileValidationView__sv_NEXTSTEP = 0:i64
# jsig AddFileValidationView__sget_NEXTSTEP -> i64
fn AddFileValidationView__sget_NEXTSTEP ()
    returning i64
    (AddFileValidationView__clinit)
    return (deref AddFileValidationView__sv_NEXTSTEP)
# jsig AddFileValidationView__sset_NEXTSTEP i64 -> i64
fn AddFileValidationView__sset_NEXTSTEP (v)
    returning i64
    let v = (jI v)
    (AddFileValidationView__clinit)
    AddFileValidationView__sv_NEXTSTEP = v
    return v
# jsig AddFileValidationView__clinit -> i64
fn AddFileValidationView__clinit ()
    returning i64
    if ((deref AddFileValidationView__sinit) != 0:i64)
        return 0:i64
    AddFileValidationView__sinit = 1:i64
    (InventoryItemView__clinit)
    AddFileValidationView__sv_ADDPRODUCT = (jr_str "Add Product")
    AddFileValidationView__sv_NEXTSTEP = (jr_concat (jgetf_NEXT (CommonLabels__s_getInstance_0)) (jr_str " Step"))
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
    (InventoryItemView__init_1 this (deref l_transformInfoInterface))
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
        if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_command))) or (jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__sget_ADDPRODUCT)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__uget_NEXTSTEP this)) != 0:i64)))))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Invalid AdminCommand: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (deref l_command))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " must be: "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (AddFileValidationView__sget_ADDPRODUCT))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " or "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (AddFileValidationView__sget_NEXTSTEP))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_basicItemValidation : i64 = (BasicItemValidation__new_1 (AddFileValidationView__uget_itemInterface this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_0 (deref l_basicItemValidation)) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hUOS (AddFileValidationView__uget_logUtil this) (jm_validationInfo_0 (deref l_basicItemValidation)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setCategory_1__hS (AddFileValidationView__uget_itemInterface this) (jr_concat (jm_getCategoryPath_0 (deref l_storeFrontInterface)) (jm_getCategory_0 (AddFileValidationView__uget_itemInterface this))))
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
        if (jt (jb ((jm_getItem_1__hS (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (jm_getId_0 (AddFileValidationView__uget_itemInterface this))) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_str "Item Already Exists") this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_imageFileItemObject : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_IMAGE (AddFileValidationView__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_imageFileItemObject)))
            local l_fileItem : i64 = (deref l_imageFileItemObject)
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
            _;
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
        if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_command))) or (jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__sget_ADDPRODUCT)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (deref l_command) (AddFileValidationView__uget_NEXTSTEP this)) != 0:i64)))))))))
            return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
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
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " does not exist.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        loop ()
            if (jt (jb ((jm_getItem_1__hS (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (jm_getId_0 (AddFileValidationView__uget_itemInterface this))) != 0:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Id is already in use. Refresh the page for a valid id.<br/>"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_MoneyException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jr_str "Existing Item With MoneyException") this (jr_str "validationInfo()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_IMAGE (AddFileValidationView__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_anyType)))
            local l_fileItem : i64 = (deref l_anyType)
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_fileItemFieldName : i64 = (jm_getFieldName_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            (jm_validationInfo_4__hOSSL__xStringMaker_String_String_long this (deref l_stringBuffer) (deref l_fileName) (deref l_fileItemFieldName) (deref l_size))
            if ((deref jexc) != 0:i64)
                break;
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
    if (jt (jb ((deref l_size) > (jgetf_MINIMAGEFILESIZE (deref l_fileData)))))
        if (jt (jb ((deref l_size) < (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))))
            if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_fileName) (jgetf_MINLEN (deref l_fileData)) (jgetf_MAXLEN (deref l_fileData)))))
                return 0:i64
            else
                local l_pathData : i64 = (AbPathData__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_extension : i64 = (jm_getExtension_1__hS (deref l_pathData) (deref l_fileName))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_uploadMedia : i64 = (UploadMediaSingleton__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((jt (jnot (jm_isWriterSupported_1__hS (deref l_uploadMedia) (deref l_extension)))) and (jt (jnot (jm_isReaderSupported_1__hS (deref l_uploadMedia) (deref l_extension)))))))
                    return 0:i64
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
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        (jm_processImageFiles_0 this)
        if ((deref jexc) != 0:i64)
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
            (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINIMAGEFILESIZE (deref l_fileData)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_putF_3__hSOS (AddFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (AddFileValidationView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    return 1:i64
# jsig AddFileValidationView__m_validationInfo_4__pOSSL__xStringMaker_String_String_long i64 i64 i64 i64 i64 -> i64
fn AddFileValidationView__m_validationInfo_4__pOSSL__xStringMaker_String_String_long (this p_stringBuffer p_fileName p_fileItemFieldName p_size)
    returning i64
    let this = (jI this)
    let p_stringBuffer = (jI p_stringBuffer)
    let p_fileName = (jI p_fileName)
    let p_fileItemFieldName = (jI p_fileItemFieldName)
    let p_size = (jI p_size)
    local l_stringBuffer : i64 = p_stringBuffer
    local l_fileName : i64 = p_fileName
    local l_fileItemFieldName : i64 = p_fileItemFieldName
    local l_size : i64 = p_size
    local l_fileData : i64 = (FileData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > (jgetf_MINIMAGEFILESIZE (deref l_fileData)))))
        if (jt (jb ((jm_compareTo_1__hS (deref l_fileItemFieldName) (jgetf_IMAGE (AddFileValidationView__uget_basicItemData this))) == 0:i64)))
            if (jt (jb ((deref l_size) < (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))))
                if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_fileName) (jgetf_MINLEN (deref l_fileData)) (jgetf_MAXLEN (deref l_fileData)))))
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "FileName must be >"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINLEN (deref l_fileData)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str " and <"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXLEN (deref l_fileData)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                else
                    local l_pathData : i64 = (AbPathData__s_getInstance_0)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    local l_extension : i64 = (jm_getExtension_1__hS (deref l_pathData) (deref l_fileName))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    local l_uploadMedia : i64 = (UploadMediaSingleton__s_getInstance_0)
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    if (jt (jb ((jt (jnot (jm_isWriterSupported_1__hS (deref l_uploadMedia) (deref l_extension)))) and (jt (jnot (jm_isReaderSupported_1__hS (deref l_uploadMedia) (deref l_extension)))))))
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Image type: "))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_append_1__hS (deref l_stringBuffer) (deref l_extension))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        (jm_append_1__hS (deref l_stringBuffer) (jr_str " not supported.<br />"))
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                _;
            else
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Image File Is To Large. "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINIMAGEFILESIZE (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " < > "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    else
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Image File Is To Small. "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINIMAGEFILESIZE (deref l_fileData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " < > "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br/>"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AddFileValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn AddFileValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryItemView__m_getTransformInfoInterface_0 this)

