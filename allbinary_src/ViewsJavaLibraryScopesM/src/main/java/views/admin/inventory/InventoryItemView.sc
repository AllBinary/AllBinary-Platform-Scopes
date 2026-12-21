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
# jclass InventoryItemView extends HttpStoreComponentView implements RequestMapInterface
# jfield InventoryItemView logUtil basicItemData request imageFileName mediaData itemInterface downloadableItemVector requestHashMap
global InventoryItemView__sinit = 0:i64
global InventoryItemView__sv_TYPE_ID = 0:i64
# jsig InventoryItemView__sget_TYPE_ID -> i64
fn InventoryItemView__sget_TYPE_ID ()
    returning i64
    (InventoryItemView__clinit)
    return (deref InventoryItemView__sv_TYPE_ID)
# jsig InventoryItemView__sset_TYPE_ID i64 -> i64
fn InventoryItemView__sset_TYPE_ID (v)
    returning i64
    let v = (jI v)
    (InventoryItemView__clinit)
    InventoryItemView__sv_TYPE_ID = v
    return v
# jsig InventoryItemView__clinit -> i64
fn InventoryItemView__clinit ()
    returning i64
    if ((deref InventoryItemView__sinit) != 0:i64)
        return 0:i64
    InventoryItemView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    InventoryItemView__sv_TYPE_ID = 10:i64
    return 0:i64
# jsig InventoryItemView__initFields i64 -> i64
fn InventoryItemView__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryItemView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryItemView__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryItemView__init_1 i64 i64 -> i64
fn InventoryItemView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryItemView__initFields this)
    (InventoryItemView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryItemView__new_1 i64 -> i64
fn InventoryItemView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (InventoryItemView__clinit)
    local this : i64 = (jnew (deref jcid_InventoryItemView) (deref jsize_InventoryItemView))
    (InventoryItemView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryItemView__init_2 i64 i64 i64 -> i64
fn InventoryItemView__init_2 (this p_transformInfoInterface p_empty)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_empty = (jI p_empty)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_empty : i64 = p_empty
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryItemView__initFields this)
    (InventoryItemView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryItemView__new_2 i64 i64 -> i64
fn InventoryItemView__new_2 (p_transformInfoInterface p_empty)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_empty = (jI p_empty)
    (InventoryItemView__clinit)
    local this : i64 = (jnew (deref jcid_InventoryItemView) (deref jsize_InventoryItemView))
    (InventoryItemView__init_2 (deref this) p_transformInfoInterface p_empty)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryItemView__m_getTypeId_0 i64 -> i64
fn InventoryItemView__m_getTypeId_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryItemView__sget_TYPE_ID)
# jsig InventoryItemView__m_getFormData_0 i64 -> i64
fn InventoryItemView__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (jm_setRequestHashMap_1__hU this (jm_toHashMap_0 (MultipartRequestParams__new_1 (InventoryItemView__uget_request this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageFileItemObject : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_IMAGE (InventoryItemView__uget_basicItemData this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isValid_1__hO__xAny (HttpFileUploadUtil__s_getInstance_0) (deref l_imageFileItemObject)))
        local l_fileItem : i64 = (deref l_imageFileItemObject)
        if (jt (jb ((jt (jb ((deref l_fileItem) != 0:i64))) and (jt (jb ((jm_getSize_0 (deref l_fileItem)) > 1:i64))))))
            (InventoryItemView__uset_imageFileName this (jm_generateFileName_1__hS (HttpRequestUtil__s_getInstance_0) (jm_getName_0 (deref l_fileItem))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_pathData : i64 = (AbPathData__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_pathUtil : i64 = (PathUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (InventoryItemView__uset_mediaData this (MediaData__s_get_1__hS (jm_getExtension_1__hS (deref l_pathData) (InventoryItemView__uget_imageFileName this))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (InventoryItemView__uset_imageFileName this (jm_getWithoutExtension_1__hS (deref l_pathUtil) (InventoryItemView__uget_imageFileName this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
                local l_stringBuffer : i64 = (StringMaker__new_0)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "Uploaded File Data: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (InventoryItemView__uget_imageFileName this))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " Extension: "))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (InventoryItemView__uget_mediaData this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_putF_3__hSOS (InventoryItemView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "getFormData()"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    (InventoryItemView__uset_itemInterface this (BasicItem__new_1 (jm_getRequestHashMap_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryItemView__m_addDomNodeInterfaces_0 i64 -> i64
fn InventoryItemView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_downloadableItem : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (InventoryItemView__uget_downloadableItemVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76619 : bool = true
    loop ()
        if (not (deref jfirst_N76619))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76619 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_downloadableItem = (jm_get_1__hI (InventoryItemView__uget_downloadableItemVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hO__xDownloadableItemView (deref l_vector) (DownloadableItemView__new_1 (deref l_downloadableItem)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addDomNodeInterface_1__hO__xBasicItemView this (BasicItemView__new_2 (InventoryItemView__uget_itemInterface this) (deref l_vector)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryItemView__m_getItemInterface_0 i64 -> i64
fn InventoryItemView__m_getItemInterface_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryItemView__uget_itemInterface this)
# jsig InventoryItemView__m_view_0 i64 -> i64
fn InventoryItemView__m_view_0 (this)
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
            (jm_put_4__hSOSU (InventoryItemView__uget_logUtil this) (jgetf_EXCEPTION (InventoryItemView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig InventoryItemView__m_processImageFiles_0 i64 -> i64
fn InventoryItemView__m_processImageFiles_0 (this)
    returning i64
    let this = (jI this)
    local l_set : i64 = (jm_keySet_0 (jm_getRequestHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fieldNameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_fieldNameArray))
    local l_index : i64 = 0:i64
    local jfirst_N77318 : bool = true
    loop ()
        if (not (deref jfirst_N77318))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N77318 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_fieldName : i64 = (jr_aget (deref l_fieldNameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_fieldName) (jgetf_IMAGE (InventoryItemView__uget_basicItemData this))) == 0:i64)))
            local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_inventoryUploadMediaUtil : i64 = (InventoryUploadMediaUtil__new_2 (deref l_storeFrontInterface) (InventoryItemView__uget_itemInterface this))
            if ((deref jexc) != 0:i64)
                break;
            local l_fileItem : i64 = (jm_get_1__hS (jm_getRequestHashMap_0 this) (jgetf_IMAGE (InventoryItemView__uget_basicItemData this)))
            if ((deref jexc) != 0:i64)
                break;
            (InventoryItemView__uset_itemInterface this (jm_saveFiles_3__hUSO (deref l_inventoryUploadMediaUtil) (jm_get_0 (deref l_fileItem)) (InventoryItemView__uget_imageFileName this) (InventoryItemView__uget_mediaData this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryItemView__m_setRequestHashMap_1__pO__xHashMap i64 i64 -> i64
fn InventoryItemView__m_setRequestHashMap_1__pO__xHashMap (this p_requestHashMap)
    returning i64
    let this = (jI this)
    let p_requestHashMap = (jI p_requestHashMap)
    local l_requestHashMap : i64 = p_requestHashMap
    (InventoryItemView__uset_requestHashMap this (deref l_requestHashMap))
    return 0:i64
# jsig InventoryItemView__m_getRequestHashMap_0 i64 -> i64
fn InventoryItemView__m_getRequestHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (InventoryItemView__uget_requestHashMap this)

