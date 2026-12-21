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
# jclass XmlOptionItemsRequestHelper extends ModifyTable
# jfield XmlOptionItemsRequestHelper logUtil basicItemData request id xmlFileStatus optionXmlFile timeEntered lastModified
global XmlOptionItemsRequestHelper__sinit = 0:i64
# jsig XmlOptionItemsRequestHelper__clinit -> i64
fn XmlOptionItemsRequestHelper__clinit ()
    returning i64
    if ((deref XmlOptionItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    XmlOptionItemsRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig XmlOptionItemsRequestHelper__initFields i64 -> i64
fn XmlOptionItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (XmlOptionItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlOptionItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn XmlOptionItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelper__initFields this)
    (XmlOptionItemsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlOptionItemsRequestHelper__new_2 i64 i64 -> i64
fn XmlOptionItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (XmlOptionItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_XmlOptionItemsRequestHelper) (deref jsize_XmlOptionItemsRequestHelper))
    (XmlOptionItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlOptionItemsRequestHelper__m_getFormData_0 i64 -> i64
fn XmlOptionItemsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (XmlOptionItemsRequestHelper__uset_id this (jm_getParameter_1__hS (XmlOptionItemsRequestHelper__uget_request this) (jgetf_ID (XmlOptionItemsRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelper__uset_xmlFileStatus this (jm_getParameter_1__hS (XmlOptionItemsRequestHelper__uget_request this) (XmlOptionItemData__sget_XML_FILE_STATUS)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelper__uset_optionXmlFile this (jm_getParameter_1__hS (XmlOptionItemsRequestHelper__uget_request this) (XmlOptionItemData__sget_OPTION_XML_FILE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelper__uset_timeEntered this (jm_getParameter_1__hS (XmlOptionItemsRequestHelper__uget_request this) (jgetf_TIMECREATED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlOptionItemsRequestHelper__uset_lastModified this (jm_getParameter_1__hS (XmlOptionItemsRequestHelper__uget_request this) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlOptionItemsRequestHelper__m_getHashMap_0 i64 -> i64
fn XmlOptionItemsRequestHelper__m_getHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_values : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (jgetf_ID (XmlOptionItemsRequestHelper__uget_basicItemData this)) (XmlOptionItemsRequestHelper__uget_id this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (XmlOptionItemData__sget_XML_FILE_STATUS) (XmlOptionItemsRequestHelper__uget_xmlFileStatus this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_values) (XmlOptionItemData__sget_OPTION_XML_FILE) (XmlOptionItemsRequestHelper__uget_optionXmlFile this))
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
# jsig XmlOptionItemsRequestHelper__m_insert_0 i64 -> i64
fn XmlOptionItemsRequestHelper__m_insert_0 (this)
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
        (jm_add_1__hS (deref l_values) (XmlOptionItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (XmlOptionItemsRequestHelper__uget_xmlFileStatus this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (XmlOptionItemsRequestHelper__uget_optionXmlFile this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (deref l_values) (deref l_time))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getXmlOptionItemsEntityInstance_0 (XmlOptionItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_concat (jr_concat (jr_str "Successfully inserted ") (XmlOptionItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (XmlOptionItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "insert()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_concat (jr_str "Failed to insert ") (XmlOptionItemsRequestHelper__uget_id this)) (jr_str " into items table"))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (XmlOptionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (XmlOptionItemsRequestHelper__uget_commonStrings this)) this (jr_str "inserts()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlOptionItemsRequestHelper__m_delete_0 i64 -> i64
fn XmlOptionItemsRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_delete_1__hS (jm_getXmlOptionItemsEntityInstance_0 (XmlOptionItemsEntityFactory__s_getInstance_0)) (XmlOptionItemsRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "Successfully deleted")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (XmlOptionItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "delete()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to delete")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (XmlOptionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (XmlOptionItemsRequestHelper__uget_commonStrings this)) this (jr_str "delete()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlOptionItemsRequestHelper__m_update_0 i64 -> i64
fn XmlOptionItemsRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Update Successful")
        local l_values : i64 = (jm_getHashMap_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_1__hO__xHashMap (jm_getXmlOptionItemsEntityInstance_0 (XmlOptionItemsEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (XmlOptionItemsRequestHelper__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (XmlOptionItemsRequestHelper__uget_id this)) (jgetf_SPACE (CommonSeps__s_getInstance_0))) (deref l_success))) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_concat (jr_str "Failed to update: ") (XmlOptionItemsRequestHelper__uget_id this))
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (XmlOptionItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (XmlOptionItemsRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

