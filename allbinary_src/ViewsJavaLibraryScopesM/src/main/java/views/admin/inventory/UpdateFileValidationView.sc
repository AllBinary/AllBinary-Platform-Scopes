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
# jclass UpdateFileValidationView extends InventoryItemView implements ValidationComponentInterface
# jfield UpdateFileValidationView logUtil
global UpdateFileValidationView__sinit = 0:i64
global UpdateFileValidationView__sv_UPDATEPRODUCT = 0:i64
# jsig UpdateFileValidationView__sget_UPDATEPRODUCT -> i64
fn UpdateFileValidationView__sget_UPDATEPRODUCT ()
    returning i64
    (UpdateFileValidationView__clinit)
    return (deref UpdateFileValidationView__sv_UPDATEPRODUCT)
# jsig UpdateFileValidationView__sset_UPDATEPRODUCT i64 -> i64
fn UpdateFileValidationView__sset_UPDATEPRODUCT (v)
    returning i64
    let v = (jI v)
    (UpdateFileValidationView__clinit)
    UpdateFileValidationView__sv_UPDATEPRODUCT = v
    return v
# jsig UpdateFileValidationView__clinit -> i64
fn UpdateFileValidationView__clinit ()
    returning i64
    if ((deref UpdateFileValidationView__sinit) != 0:i64)
        return 0:i64
    UpdateFileValidationView__sinit = 1:i64
    (InventoryItemView__clinit)
    UpdateFileValidationView__sv_UPDATEPRODUCT = (jgetf_UPDATE (CommonStrings__s_getInstance_0))
    return 0:i64
# jsig UpdateFileValidationView__initFields i64 -> i64
fn UpdateFileValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (UpdateFileValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateFileValidationView__init_1 i64 i64 -> i64
fn UpdateFileValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (InventoryItemView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateFileValidationView__initFields this)
    return 0:i64
# jsig UpdateFileValidationView__new_1 i64 -> i64
fn UpdateFileValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (UpdateFileValidationView__clinit)
    local this : i64 = (jnew (deref jcid_UpdateFileValidationView) (deref jsize_UpdateFileValidationView))
    (UpdateFileValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpdateFileValidationView__m_isValid_0 i64 -> i64
fn UpdateFileValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_command : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (GLOBALS2__sget_ADMINCOMMAND))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_command) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_command) (UpdateFileValidationView__sget_UPDATEPRODUCT)) != 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UpdateFileValidationView__uget_logUtil this) (jr_concat (jr_str "Invalid AdminCommand=") (deref l_command)) this (jgetf_IS_VALID (UpdateFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (jb ((jm_isValid_0 (BasicItemValidation__new_1 (UpdateFileValidationView__uget_itemInterface this))) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UpdateFileValidationView__uget_logUtil this) (jr_str "BasicItem is not valid") this (jgetf_IS_VALID (UpdateFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getCategory_0 (UpdateFileValidationView__uget_itemInterface this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fullCategory : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_categoryFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_fullCategory))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isDirectory_0 (deref l_categoryFile))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UpdateFileValidationView__uget_logUtil this) (jr_concat (jr_str "Category Does Not Exist: ") (deref l_fullCategory)) this (jgetf_IS_VALID (UpdateFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        local l_inventoryEntity : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getItem_1__hS (deref l_inventoryEntity) (jm_getId_0 (UpdateFileValidationView__uget_itemInterface this))) == 0:i64)))
            return 0:i64
        local l_anyType : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_IMAGE (UpdateFileValidationView__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_anyType)))
            local l_fileItem : i64 = (deref l_anyType)
            local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
            if ((deref jexc) != 0:i64)
                break;
            local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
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
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UpdateFileValidationView__uget_logUtil this) (jr_str "Exception in validation") this (jgetf_IS_VALID (UpdateFileValidationView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateFileValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn UpdateFileValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UpdateFileValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn UpdateFileValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig UpdateFileValidationView__m_validationInfo_0 i64 -> i64
fn UpdateFileValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_command : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (GLOBALS2__sget_ADMINCOMMAND))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_command) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_command) (UpdateFileValidationView__sget_UPDATEPRODUCT)) != 0:i64))))))
        return (jgetf_SPACE (CommonSeps__s_getInstance_0))
    (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (BasicItemValidation__new_1 (UpdateFileValidationView__uget_itemInterface this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fullCategory : i64 = (jr_concat (jr_concat (jr_strOf (URLGLOBALS__s_getWebappPath_0)) (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface))) (jm_getCategory_0 (UpdateFileValidationView__uget_itemInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (UpdateFileValidationView__uget_logUtil this) (jr_concat (jr_str "Category: ") (deref l_fullCategory)) this (jr_str "validationInfo()"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    loop ()
        if (jt (jb ((jm_getItem_1__hS (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (jm_getId_0 (UpdateFileValidationView__uget_itemInterface this))) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Item does not exist.<br>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_MoneyException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (UpdateFileValidationView__uget_logUtil this) (jr_str "Existing Item With MoneyException") this (jr_str "validationInfo()"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_anyType : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_IMAGE (UpdateFileValidationView__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_anyType)))
        local l_fileItem : i64 = (deref l_anyType)
        local l_size : i64 = (jm_getSize_0 (deref l_fileItem))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_fileItemFieldName : i64 = (jm_getFieldName_0 (deref l_fileItem))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_validationInfo_4__hOSSL__xStringMaker_String_String_long this (deref l_stringBuffer) (deref l_fileName) (deref l_fileItemFieldName) (deref l_size))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toString_0 (deref l_stringBuffer))
# jsig UpdateFileValidationView__m_isValid_2__pSL i64 i64 i64 -> i64
fn UpdateFileValidationView__m_isValid_2__pSL (this p_fileName p_size)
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
                (jm_putF_3__hSOS (UpdateFileValidationView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (UpdateFileValidationView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            return 0:i64
        (jm_processImageFiles_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 1:i64
# jsig UpdateFileValidationView__m_validationInfo_4__pOSSL__xStringMaker_String_String_long i64 i64 i64 i64 i64 -> i64
fn UpdateFileValidationView__m_validationInfo_4__pOSSL__xStringMaker_String_String_long (this p_stringBuffer p_fileName p_fileItemFieldName p_size)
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
        if (jt (jb ((jm_compareTo_1__hS (deref l_fileItemFieldName) (jgetf_IMAGE (UpdateFileValidationView__uget_basicItemData this))) == 0:i64)))
            if (jt (jb ((deref l_size) < (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))))
                if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (deref l_fileName) (jgetf_MINLEN (deref l_fileData)) (jgetf_MAXLEN (deref l_fileData)))))
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "FileName must be >"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINLEN (deref l_fileData)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "and <"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXLEN (deref l_fileData)))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Image File Is Not The Right Size. "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MINIMAGEFILESIZE (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "< > "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_appendint_1__hI (deref l_stringBuffer) (jgetf_MAXIMAGEFILESIZE (deref l_fileData)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "<br />"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig UpdateFileValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn UpdateFileValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryItemView__m_getTransformInfoInterface_0 this)

