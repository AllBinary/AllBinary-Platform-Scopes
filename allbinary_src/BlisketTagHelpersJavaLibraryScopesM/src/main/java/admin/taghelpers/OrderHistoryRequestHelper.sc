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
# jclass OrderHistoryRequestHelper extends TagHelper
# jfield OrderHistoryRequestHelper logUtil abeClientInformation request id groupId status
global OrderHistoryRequestHelper__sinit = 0:i64
# jsig OrderHistoryRequestHelper__clinit -> i64
fn OrderHistoryRequestHelper__clinit ()
    returning i64
    if ((deref OrderHistoryRequestHelper__sinit) != 0:i64)
        return 0:i64
    OrderHistoryRequestHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig OrderHistoryRequestHelper__initFields i64 -> i64
fn OrderHistoryRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (OrderHistoryRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryRequestHelper__uset_abeClientInformation this (ServiceClientInformationInterfaceFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryRequestHelper__init_2 i64 i64 i64 -> i64
fn OrderHistoryRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryRequestHelper__initFields this)
    (OrderHistoryRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryRequestHelper__new_2 i64 i64 -> i64
fn OrderHistoryRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (OrderHistoryRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistoryRequestHelper) (deref jsize_OrderHistoryRequestHelper))
    (OrderHistoryRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistoryRequestHelper__m_getFormData_0 i64 -> i64
fn OrderHistoryRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (OrderHistoryRequestHelper__uset_id this (jm_getParameter_1__hS (OrderHistoryRequestHelper__uget_request this) (OrderData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryRequestHelper__uset_groupId this (jm_getParameter_1__hS (OrderHistoryRequestHelper__uget_request this) (ShippingMethodData__sget_GROUP)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryRequestHelper__uset_status this (jm_getParameter_1__hS (OrderHistoryRequestHelper__uget_request this) (OrderHistoryData__sget_STATUS)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryRequestHelper__m_setOrderStatus_0 i64 -> i64
fn OrderHistoryRequestHelper__m_setOrderStatus_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_compareTo_1__hS (OrderHistoryRequestHelper__uget_groupId this) (jgetf_ZERO (CommonPhoneStrings__s_getInstance_0))) != 0:i64)))
            if (jt (jm_isEverythingShipped_1__hS (OrderItemsEntityFactory__s_getInstance_0) (OrderHistoryRequestHelper__uget_id this)))
                (OrderHistoryRequestHelper__uset_status this (OrderHistoryData__sget_SHIPPED))
                _;
            else
                (OrderHistoryRequestHelper__uset_status this (OrderHistoryData__sget_PARTIALLYSHIPPED))
                _;
            _;
        local l_success : i64 = (jr_concat (jr_str "Status successfully set to: ") (OrderHistoryRequestHelper__uget_status this))
        (jm_setStatus_2__hSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryRequestHelper__uget_id this) (OrderHistoryRequestHelper__uget_status this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderHistoryRequestHelper__uget_logUtil this) (jr_str "Success") this (jr_str "setOrderStatus()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set order status")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderHistoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (OrderHistoryRequestHelper__uget_commonStrings this)) this (jr_str "setOrderStatus()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryRequestHelper__m_setOrderStatus_1__pS i64 i64 -> i64
fn OrderHistoryRequestHelper__m_setOrderStatus_1__pS (this p_newStatus)
    returning i64
    let this = (jI this)
    let p_newStatus = (jI p_newStatus)
    local l_newStatus : i64 = p_newStatus
    loop ()
        if (jt (jb ((deref l_newStatus) == 0:i64)))
            l_newStatus = (OrderHistoryRequestHelper__uget_status this)
            _;
        local l_success : i64 = (jr_concat (jr_str "Status successfully set to: ") (deref l_newStatus))
        (jm_setStatus_2__hSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryRequestHelper__uget_id this) (deref l_newStatus))
        if ((deref jexc) != 0:i64)
            break;
        local l_orderHistory : i64 = (jm_getOrder_1__hS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryRequestHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_0 (OrderStatusEmail__new_2 (OrderHistoryRequestHelper__uget_abeClientInformation this) (deref l_orderHistory)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderHistoryRequestHelper__uget_logUtil this) (jr_str "Success") this (jr_str "setOrderStatus()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view order table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderHistoryRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (OrderHistoryRequestHelper__uget_commonStrings this)) this (jr_str "setOrderStatus(newStatus)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

