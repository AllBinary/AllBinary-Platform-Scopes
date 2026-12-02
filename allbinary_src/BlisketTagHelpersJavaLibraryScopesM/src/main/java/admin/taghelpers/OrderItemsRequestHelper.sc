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
# jclass OrderItemsRequestHelper extends TagHelper
# jfield OrderItemsRequestHelper logUtil request id groupId status
global OrderItemsRequestHelper__sinit = 0:i64
# jsig OrderItemsRequestHelper__clinit -> i64
fn OrderItemsRequestHelper__clinit ()
    returning i64
    if ((deref OrderItemsRequestHelper__sinit) != 0:i64)
        return 0:i64
    OrderItemsRequestHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig OrderItemsRequestHelper__initFields i64 -> i64
fn OrderItemsRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (OrderItemsRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsRequestHelper__init_2 i64 i64 i64 -> i64
fn OrderItemsRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsRequestHelper__initFields this)
    (OrderItemsRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsRequestHelper__new_2 i64 i64 -> i64
fn OrderItemsRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (OrderItemsRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_OrderItemsRequestHelper) (deref jsize_OrderItemsRequestHelper))
    (OrderItemsRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderItemsRequestHelper__m_getFormData_0 i64 -> i64
fn OrderItemsRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (OrderItemsRequestHelper__uset_id this (jm_getParameter_1__hS (OrderItemsRequestHelper__uget_request this) (OrderData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsRequestHelper__uset_groupId this (jm_getParameter_1__hS (OrderItemsRequestHelper__uget_request this) (ShippingMethodData__sget_GROUP)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderItemsRequestHelper__uset_status this (jm_getParameter_1__hS (OrderItemsRequestHelper__uget_request this) (OrderHistoryData__sget_STATUS)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsRequestHelper__m_setOrderStatus_1__pS i64 i64 -> i64
fn OrderItemsRequestHelper__m_setOrderStatus_1__pS (this p_newStatus)
    returning i64
    let this = (jI this)
    let p_newStatus = (jI p_newStatus)
    local l_newStatus : i64 = p_newStatus
    loop ()
        if (jt (jb ((deref l_newStatus) == 0:i64)))
            l_newStatus = (OrderItemsRequestHelper__uget_status this)
            _;
        local l_success : i64 = (jr_concat (jr_str "Status successfully set to: ") (deref l_newStatus))
        (jm_setStatus_3__hSSS (OrderItemsEntityFactory__s_getInstance_0) (OrderItemsRequestHelper__uget_id this) (OrderItemsRequestHelper__uget_groupId this) (deref l_newStatus))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "setOrderStatus(newStatus)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view order table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (OrderItemsRequestHelper__uget_commonStrings this)) this (jr_str "setOrderStatus(newStatus)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderItemsRequestHelper__m_setOrderStatus_0 i64 -> i64
fn OrderItemsRequestHelper__m_setOrderStatus_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_concat (jr_str "Status successfully set to: ") (OrderItemsRequestHelper__uget_status this))
        (jm_setStatus_3__hSSS (OrderItemsEntityFactory__s_getInstance_0) (OrderItemsRequestHelper__uget_id this) (OrderItemsRequestHelper__uget_groupId this) (OrderItemsRequestHelper__uget_status this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderItemsRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "setOrderStatus(newStatus)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view order table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderItemsRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (OrderItemsRequestHelper__uget_commonStrings this)) this (jr_str "setOrderStatus(newStatus)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

