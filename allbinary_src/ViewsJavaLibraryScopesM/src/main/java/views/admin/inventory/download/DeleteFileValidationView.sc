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
# jclass DeleteFileValidationView extends DownloadableInventoryItemView implements ValidationComponentInterface
# jfield DeleteFileValidationView downloadItemId
global DeleteFileValidationView__sinit = 0:i64
# jsig DeleteFileValidationView__clinit -> i64
fn DeleteFileValidationView__clinit ()
    returning i64
    if ((deref DeleteFileValidationView__sinit) != 0:i64)
        return 0:i64
    DeleteFileValidationView__sinit = 1:i64
    (DownloadableInventoryItemView__clinit)
    return 0:i64
# jsig DeleteFileValidationView__initFields i64 -> i64
fn DeleteFileValidationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DeleteFileValidationView__init_1 i64 i64 -> i64
fn DeleteFileValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (DownloadableInventoryItemView__init_2 this (deref l_transformInfoInterface) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteFileValidationView__initFields this)
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteFileValidationView__new_1 i64 -> i64
fn DeleteFileValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (DeleteFileValidationView__clinit)
    local this : i64 = (jnew (deref jcid_DeleteFileValidationView) (deref jsize_DeleteFileValidationView))
    (DeleteFileValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DeleteFileValidationView__m_getFormData_0 i64 -> i64
fn DeleteFileValidationView__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (DeleteFileValidationView__uget_request this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_hashMap) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "No Request Params Found")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (DeleteFileValidationView__uset_id this (jm_get_1__hS (deref l_hashMap) (jgetf_ID (DeleteFileValidationView__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteFileValidationView__uset_downloadItemId this (jm_get_1__hS (deref l_hashMap) (DownloadItemData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteFileValidationView__m_isValid_0 i64 -> i64
fn DeleteFileValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jt (jb ((DeleteFileValidationView__uget_id this) == 0:i64))) or (jt (jnot (jm_isNumber_1__hU (StringValidationUtil__s_getInstance_0) (DeleteFileValidationView__uget_id this)))))))
            return 0:i64
        local l_inventoryEntity : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        (DeleteFileValidationView__uset_itemInterface this (jm_getItem_1__hU (deref l_inventoryEntity) (DeleteFileValidationView__uget_id this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((DeleteFileValidationView__uget_itemInterface this) == 0:i64)))
            return 0:i64
        local l_downloadItemsEntity : i64 = (jm_getDownloadItemsEntityInstance_0 (DownloadItemsEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_vector : i64 = (jm_getForItem_2__hUS (deref l_downloadItemsEntity) (DeleteFileValidationView__uget_id this) (DeleteFileValidationView__uget_downloadItemId this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_vector)) != 1:i64)))
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteFileValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn DeleteFileValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DeleteFileValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn DeleteFileValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig DeleteFileValidationView__m_validationInfo_0 i64 -> i64
fn DeleteFileValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((DeleteFileValidationView__uget_id this) == 0:i64))) or (jt (jnot (jm_isNumber_1__hU (StringValidationUtil__s_getInstance_0) (DeleteFileValidationView__uget_id this)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Id is not valid.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_getItem_1__hU (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (DeleteFileValidationView__uget_id this)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Item does not exist.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_downloadItemsEntity : i64 = (jm_getDownloadItemsEntityInstance_0 (DownloadItemsEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_vector : i64 = (jm_getForItem_2__hUS (deref l_downloadItemsEntity) (DeleteFileValidationView__uget_id this) (DeleteFileValidationView__uget_downloadItemId this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_vector)) == 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "DownloadItem does not exist.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_size_0 (deref l_vector)) > 1:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "To Many DownloadItems exist.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return (jr_str "Unkown Validation Error.<br />")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteFileValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn DeleteFileValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (DownloadableInventoryItemView__m_getTransformInfoInterface_0 this)

