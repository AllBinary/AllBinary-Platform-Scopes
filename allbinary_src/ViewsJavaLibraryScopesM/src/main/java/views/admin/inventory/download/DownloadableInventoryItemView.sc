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
# jclass DownloadableInventoryItemView extends HttpStoreComponentView implements RequestMapInterface
# jfield DownloadableInventoryItemView logUtil basicItemData request id itemInterface downloadableItem requestHashMap
global DownloadableInventoryItemView__sinit = 0:i64
global DownloadableInventoryItemView__sv_TYPE_ID = 0:i64
# jsig DownloadableInventoryItemView__sget_TYPE_ID -> i64
fn DownloadableInventoryItemView__sget_TYPE_ID ()
    returning i64
    (DownloadableInventoryItemView__clinit)
    return (deref DownloadableInventoryItemView__sv_TYPE_ID)
# jsig DownloadableInventoryItemView__sset_TYPE_ID i64 -> i64
fn DownloadableInventoryItemView__sset_TYPE_ID (v)
    returning i64
    let v = (jI v)
    (DownloadableInventoryItemView__clinit)
    DownloadableInventoryItemView__sv_TYPE_ID = v
    return v
# jsig DownloadableInventoryItemView__clinit -> i64
fn DownloadableInventoryItemView__clinit ()
    returning i64
    if ((deref DownloadableInventoryItemView__sinit) != 0:i64)
        return 0:i64
    DownloadableInventoryItemView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    DownloadableInventoryItemView__sv_TYPE_ID = 11:i64
    return 0:i64
# jsig DownloadableInventoryItemView__initFields i64 -> i64
fn DownloadableInventoryItemView__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadableInventoryItemView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableInventoryItemView__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__init_1 i64 i64 -> i64
fn DownloadableInventoryItemView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableInventoryItemView__initFields this)
    (DownloadableInventoryItemView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__new_1 i64 -> i64
fn DownloadableInventoryItemView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (DownloadableInventoryItemView__clinit)
    local this : i64 = (jnew (deref jcid_DownloadableInventoryItemView) (deref jsize_DownloadableInventoryItemView))
    (DownloadableInventoryItemView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadableInventoryItemView__init_2 i64 i64 i64 -> i64
fn DownloadableInventoryItemView__init_2 (this p_transformInfoInterface p_empty)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_empty = (jI p_empty)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_empty : i64 = p_empty
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableInventoryItemView__initFields this)
    (DownloadableInventoryItemView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__new_2 i64 i64 -> i64
fn DownloadableInventoryItemView__new_2 (p_transformInfoInterface p_empty)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_empty = (jI p_empty)
    (DownloadableInventoryItemView__clinit)
    local this : i64 = (jnew (deref jcid_DownloadableInventoryItemView) (deref jsize_DownloadableInventoryItemView))
    (DownloadableInventoryItemView__init_2 (deref this) p_transformInfoInterface p_empty)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadableInventoryItemView__m_getTypeId_0 i64 -> i64
fn DownloadableInventoryItemView__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableInventoryItemView__sget_TYPE_ID)
# jsig DownloadableInventoryItemView__m_getFormData_0 i64 -> i64
fn DownloadableInventoryItemView__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (jm_setRequestHashMap_1__hU this (jm_toHashMap_0 (MultipartRequestParams__new_1 (DownloadableInventoryItemView__uget_request this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadableInventoryItemView__uset_id this (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_ID (DownloadableInventoryItemView__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__m_addDomNodeInterfaces_0 i64 -> i64
fn DownloadableInventoryItemView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((DownloadableInventoryItemView__uget_downloadableItem this) != 0:i64)))
        (jm_add_1__hO__xDownloadableItemView (deref l_vector) (DownloadableItemView__new_1 (DownloadableInventoryItemView__uget_downloadableItem this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_addDomNodeInterface_1__hO__xBasicItemView this (BasicItemView__new_2 (DownloadableInventoryItemView__uget_itemInterface this) (deref l_vector)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__m_view_0 i64 -> i64
fn DownloadableInventoryItemView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_addDomNodeInterfaces_0 this)
        if ((deref jexc) != 0:i64)
            break;
        return (HttpStoreComponentView__m_view_0 this)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadableInventoryItemView__uget_logUtil this) (jgetf_EXCEPTION (DownloadableInventoryItemView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__m_processFile_1__pO__xFileItem i64 i64 -> i64
fn DownloadableInventoryItemView__m_processFile_1__pO__xFileItem (this p_fileItem)
    returning i64
    let this = (jI this)
    let p_fileItem = (jI p_fileItem)
    local l_fileItem : i64 = p_fileItem
    local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fullPath : i64 = (jm_getItemFilePath_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemResourceFile : i64 = (AbFile__s_createAbFile_1__hS (deref l_fullPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_mkdir_0 (deref l_itemResourceFile))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fullPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DownloadableInventoryItemView__uget_logUtil this) (jr_concat (jr_str "FileName: ") (deref l_fileName)) this (jr_str "processFile()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFile_1__hS (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DownloadableInventoryItemView__uget_logUtil this) (jm_getPath_0 (deref l_file)) this (jr_str "processFiles()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_createNewFile_0 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_byteArray : i64 = (jm_get_0 (deref l_fileItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_write_2__hOO__xByteArrayInputStream_AbFile (FileUtil__s_getInstance_0) (ByteArrayInputStream__new_1 (deref l_byteArray)) (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__m_unzip_1__pO__xFileItem i64 i64 -> i64
fn DownloadableInventoryItemView__m_unzip_1__pO__xFileItem (this p_fileItem)
    returning i64
    let this = (jI this)
    let p_fileItem = (jI p_fileItem)
    local l_fileItem : i64 = p_fileItem
    local l_fileName : i64 = (jm_getName_0 (deref l_fileItem))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fullPath : i64 = (jm_getItemFilePath_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fullPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DownloadableInventoryItemView__uget_logUtil this) (jr_concat (jr_str "FileName: ") (deref l_fileName)) this (jr_str "unzip()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFile_1__hS (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (DownloadableInventoryItemView__uget_logUtil this) (jm_getPath_0 (deref l_file)) this (jr_str "unzip()"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_unzip_3__hSOS__xString_AbFile_String (ZipFileUtil__s_getInstance_0) (deref l_fullPath) (deref l_file) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadableInventoryItemView__m_getItemFilePath_0 i64 -> i64
fn DownloadableInventoryItemView__m_getItemFilePath_0 (this)
    returning i64
    let this = (jI this)
    local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePathData : i64 = (FilePathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getCategory_0 (DownloadableInventoryItemView__uget_itemInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendchar_1__hC (deref l_stringBuffer) (jgetf_SEPARATORCHAR (deref l_filePathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (DownloadableInventoryItemView__uget_itemInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendchar_1__hC (deref l_stringBuffer) (jgetf_SEPARATORCHAR (deref l_filePathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getId_0 (DownloadableInventoryItemView__uget_downloadableItem this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendchar_1__hC (deref l_stringBuffer) (jgetf_SEPARATORCHAR (deref l_filePathData)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig DownloadableInventoryItemView__m_setRequestHashMap_1__pO__xHashMap i64 i64 -> i64
fn DownloadableInventoryItemView__m_setRequestHashMap_1__pO__xHashMap (this p_requestHashMap)
    returning i64
    let this = (jI this)
    let p_requestHashMap = (jI p_requestHashMap)
    local l_requestHashMap : i64 = p_requestHashMap
    (DownloadableInventoryItemView__uset_requestHashMap this (deref l_requestHashMap))
    return 0:i64
# jsig DownloadableInventoryItemView__m_getRequestHashMap_0 i64 -> i64
fn DownloadableInventoryItemView__m_getRequestHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableInventoryItemView__uget_requestHashMap this)
# jsig DownloadableInventoryItemView__m_getDownloadableItem_0 i64 -> i64
fn DownloadableInventoryItemView__m_getDownloadableItem_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableInventoryItemView__uget_downloadableItem this)

