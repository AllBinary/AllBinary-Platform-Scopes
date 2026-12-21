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
# jpackage admin.taghelpers
# jclass DownloadItemsRequestHelper extends ModifyTable
# jfield DownloadItemsRequestHelper logUtil downloadableItem
global DownloadItemsRequestHelper__sinit = 0:i64
# jsig DownloadItemsRequestHelper__clinit -> i64
fn DownloadItemsRequestHelper__clinit ()
    returning i64
    if ((deref DownloadItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    DownloadItemsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig DownloadItemsRequestHelper__initFields i64 -> i64
fn DownloadItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (DownloadItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn DownloadItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsRequestHelper__initFields this)
    local l_inventoryTag : i64 = (jm_get_1__hS (deref l_hashMap) (AbTagData__sget_PARENT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inventoryItemViewParentTagHelper : i64 = (InventoryItemViewParentTagHelper__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_downloadableInventoryItemView : i64 = (jm_getDownloadableInventoryItemView_1__hO__xHelperTag (deref l_inventoryItemViewParentTagHelper) (deref l_inventoryTag))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownloadItemsRequestHelper__uset_downloadableItem this (jm_getDownloadableItem_0 (deref l_downloadableInventoryItemView)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsRequestHelper__new_2 i64 i64 -> i64
fn DownloadItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (DownloadItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_DownloadItemsRequestHelper) (deref jsize_DownloadItemsRequestHelper))
    (DownloadItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DownloadItemsRequestHelper__m_insert_0 i64 -> i64
fn DownloadItemsRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_vector : i64 = (jm_toVector_0 (DownloadItemsRequestHelper__uget_downloadableItem this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getDownloadItemsEntityInstance_0 (DownloadItemsEntityFactory__s_getInstance_0)) (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_str "Successfully inserted ") (jm_getId_0 (DownloadItemsRequestHelper__uget_downloadableItem this))) (jr_str " into downloaditems table"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (DownloadItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to insert ") (jm_getId_0 (DownloadItemsRequestHelper__uget_downloadableItem this))) (jr_str " into downloaditems table"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (DownloadItemsRequestHelper__uget_commonStrings this)) this (jr_str "inserts()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsRequestHelper__m_delete_0 i64 -> i64
fn DownloadItemsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_1__hS (jm_getDownloadItemsEntityInstance_0 (DownloadItemsEntityFactory__s_getInstance_0)) (jm_getId_0 (DownloadItemsRequestHelper__uget_downloadableItem this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully deleted")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (DownloadItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (DownloadItemsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DownloadItemsRequestHelper__m_update_0 i64 -> i64
fn DownloadItemsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Update Successful")
        local l_values : i64 = (jm_toHashMap_0 (DownloadItemsRequestHelper__uget_downloadableItem this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getDownloadItemsEntityInstance_0 (DownloadItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (DownloadItemsRequestHelper__uget_logUtil this) (jr_concat (jr_concat (jm_getId_0 (DownloadItemsRequestHelper__uget_downloadableItem this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_success)) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_str "Failed to update: ") (jm_getId_0 (DownloadItemsRequestHelper__uget_downloadableItem this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DownloadItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (DownloadItemsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

