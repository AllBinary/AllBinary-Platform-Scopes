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
# jclass CustomItemsRequestHelper extends ModifyTable
# jfield CustomItemsRequestHelper logUtil basicItemData request id className packageName timeEntered lastModified
global CustomItemsRequestHelper__sinit = 0:i64
# jsig CustomItemsRequestHelper__clinit -> i64
fn CustomItemsRequestHelper__clinit ()
    returning i64
    if ((deref CustomItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    CustomItemsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig CustomItemsRequestHelper__initFields i64 -> i64
fn CustomItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (CustomItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn CustomItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsRequestHelper__initFields this)
    (CustomItemsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemsRequestHelper__new_2 i64 i64 -> i64
fn CustomItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (CustomItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_CustomItemsRequestHelper) (deref jsize_CustomItemsRequestHelper))
    (CustomItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomItemsRequestHelper__m_getFormData_0 i64 -> i64
fn CustomItemsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (CustomItemsRequestHelper__uset_id this (jm_getParameter_1__hS (CustomItemsRequestHelper__uget_request this) (jgetf_ID (CustomItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsRequestHelper__uset_className this (jm_getParameter_1__hS (CustomItemsRequestHelper__uget_request this) (DynamicObjectData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsRequestHelper__uset_packageName this (jm_getParameter_1__hS (CustomItemsRequestHelper__uget_request this) (CustomItemData__sget_PACKAGE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsRequestHelper__uset_timeEntered this (jm_getParameter_1__hS (CustomItemsRequestHelper__uget_request this) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomItemsRequestHelper__uset_lastModified this (jm_getParameter_1__hS (CustomItemsRequestHelper__uget_request this) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemsRequestHelper__m_getHashMap_0 i64 -> i64
fn CustomItemsRequestHelper__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ID (CustomItemsRequestHelper__uget_basicItemData this)) (CustomItemsRequestHelper__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (DynamicObjectData__sget_NAME) (CustomItemsRequestHelper__uget_className this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (CustomItemData__sget_PACKAGE) (CustomItemsRequestHelper__uget_packageName this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_calendar : i64 = (Calendar__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)) (deref l_time))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_values)
# jsig CustomItemsRequestHelper__m_insert_0 i64 -> i64
fn CustomItemsRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_calendar : i64 = (Calendar__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
        if ((deref jexc) != 0:i64)
            break;
        local l_values : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (CustomItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (CustomItemsRequestHelper__uget_className this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (CustomItemsRequestHelper__uget_packageName this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getCustomItemsEntityInstance_0 (CustomItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_str "Successfully inserted ") (CustomItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CustomItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to insert ") (CustomItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CustomItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CustomItemsRequestHelper__uget_commonStrings this)) this (jr_str "inserts()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemsRequestHelper__m_delete_0 i64 -> i64
fn CustomItemsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_1__hS (jm_getCustomItemsEntityInstance_0 (CustomItemsEntityFactory__s_getInstance_0)) (CustomItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully deleted")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CustomItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CustomItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CustomItemsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomItemsRequestHelper__m_update_0 i64 -> i64
fn CustomItemsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Update Pricing Successful")
        local l_values : i64 = (jm_getHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getCustomItemsEntityInstance_0 (CustomItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (CustomItemsRequestHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (CustomItemsRequestHelper__uget_id this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_success))) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_str "Failed to update: ") (CustomItemsRequestHelper__uget_id this))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (CustomItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (CustomItemsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

