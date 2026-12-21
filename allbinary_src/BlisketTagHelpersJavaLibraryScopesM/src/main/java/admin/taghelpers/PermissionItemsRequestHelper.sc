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
# jclass PermissionItemsRequestHelper extends ModifyTable
# jfield PermissionItemsRequestHelper logUtil basicItemData request id enabled number who what type remoteAddr startTime endTime price timeEntered lastModified
global PermissionItemsRequestHelper__sinit = 0:i64
# jsig PermissionItemsRequestHelper__clinit -> i64
fn PermissionItemsRequestHelper__clinit ()
    returning i64
    if ((deref PermissionItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    PermissionItemsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig PermissionItemsRequestHelper__initFields i64 -> i64
fn PermissionItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (PermissionItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PermissionItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn PermissionItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__initFields this)
    (PermissionItemsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PermissionItemsRequestHelper__new_2 i64 i64 -> i64
fn PermissionItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (PermissionItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_PermissionItemsRequestHelper) (deref jsize_PermissionItemsRequestHelper))
    (PermissionItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PermissionItemsRequestHelper__m_getFormData_0 i64 -> i64
fn PermissionItemsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (PermissionItemsRequestHelper__uset_id this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (jgetf_ID (PermissionItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_number this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (jgetf_NUMBER (PermissionItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_enabled this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (jgetf_ENABLE (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_who this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (PermissionItemData__sget_WHO)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_what this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (PermissionItemData__sget_WHAT)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_type this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (PermissionItemData__sget_TYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_remoteAddr this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (PermissionItemData__sget_REMOTE_ADDR)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_startTime this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (PermissionItemData__sget_START_TIME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_endTime this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (PermissionItemData__sget_END_TIME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_price this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (jgetf_PRICE (PermissionItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_timeEntered this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PermissionItemsRequestHelper__uset_lastModified this (jm_getParameter_1__hS (PermissionItemsRequestHelper__uget_request this) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PermissionItemsRequestHelper__m_getHashMap_0 i64 -> i64
fn PermissionItemsRequestHelper__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ID (PermissionItemsRequestHelper__uget_basicItemData this)) (PermissionItemsRequestHelper__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_NUMBER (PermissionItemsRequestHelper__uget_basicItemData this)) (PermissionItemsRequestHelper__uget_number this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ENABLE (EntryData__s_getInstance_0)) (PermissionItemsRequestHelper__uget_enabled this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (PermissionItemData__sget_WHO) (PermissionItemsRequestHelper__uget_who this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (PermissionItemData__sget_WHAT) (PermissionItemsRequestHelper__uget_what this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (PermissionItemData__sget_TYPE) (PermissionItemsRequestHelper__uget_type this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (PermissionItemData__sget_REMOTE_ADDR) (PermissionItemsRequestHelper__uget_remoteAddr this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (PermissionItemData__sget_START_TIME) (PermissionItemsRequestHelper__uget_startTime this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (PermissionItemData__sget_END_TIME) (PermissionItemsRequestHelper__uget_endTime this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_PRICE (PermissionItemsRequestHelper__uget_basicItemData this)) (PermissionItemsRequestHelper__uget_price this))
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
# jsig PermissionItemsRequestHelper__m_insert_0 i64 -> i64
fn PermissionItemsRequestHelper__m_insert_0 (this)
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
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_number this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_enabled this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_who this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_what this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_type this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_remoteAddr this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_startTime this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_endTime this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (PermissionItemsRequestHelper__uget_price this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getPermissionItemsEntityInstance_0 (PermissionItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_str "Successfully inserted ") (PermissionItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PermissionItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to insert ") (PermissionItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PermissionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (PermissionItemsRequestHelper__uget_commonStrings this)) this (jr_str "inserts()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PermissionItemsRequestHelper__m_delete_0 i64 -> i64
fn PermissionItemsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_1__hS (jm_getPermissionItemsEntityInstance_0 (PermissionItemsEntityFactory__s_getInstance_0)) (PermissionItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully deleted")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PermissionItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PermissionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (PermissionItemsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PermissionItemsRequestHelper__m_update_0 i64 -> i64
fn PermissionItemsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Update Pricing Successful")
        local l_values : i64 = (jm_getHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getPermissionItemsEntityInstance_0 (PermissionItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (PermissionItemsRequestHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (PermissionItemsRequestHelper__uget_id this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_success))) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_str "Failed to update: ") (PermissionItemsRequestHelper__uget_id this))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (PermissionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (PermissionItemsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

