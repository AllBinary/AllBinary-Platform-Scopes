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
# jpackage taghelpers
# jclass OrderHistoryHelper extends TagHelper
# jfield OrderHistoryHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext request streetAddress id groupId status newStatus
global OrderHistoryHelper__sinit = 0:i64
# jsig OrderHistoryHelper__clinit -> i64
fn OrderHistoryHelper__clinit ()
    returning i64
    if ((deref OrderHistoryHelper__sinit) != 0:i64)
        return 0:i64
    OrderHistoryHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig OrderHistoryHelper__initFields i64 -> i64
fn OrderHistoryHelper__initFields (this)
    returning i64
    let this = (jI this)
    (OrderHistoryHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryHelper__init_2 i64 i64 i64 -> i64
fn OrderHistoryHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryHelper__initFields this)
    (OrderHistoryHelper__uset_propertiesHashMap this (deref l_propertiesHashMap))
    (OrderHistoryHelper__uset_pageContext this (deref l_pageContext))
    (OrderHistoryHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryHelper__uset_newStatus this (jm_get_1__hS (deref l_propertiesHashMap) (OrderHistoryData__sget_STATUS)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (OrderHistoryHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrderHistoryHelper__new_2 i64 i64 -> i64
fn OrderHistoryHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (OrderHistoryHelper__clinit)
    local this : i64 = (jnew (deref jcid_OrderHistoryHelper) (deref jsize_OrderHistoryHelper))
    (OrderHistoryHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderHistoryHelper__m_getFormData_0 i64 -> i64
fn OrderHistoryHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (OrderHistoryHelper__uset_id this (jm_getParameter_1__hS (OrderHistoryHelper__uget_request this) (OrderData__sget_ID)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderHistoryHelper__uset_groupId this (jm_getParameter_1__hS (OrderHistoryHelper__uget_request this) (ShippingMethodData__sget_GROUP)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((OrderHistoryHelper__uget_newStatus this) == 0:i64)))
        (OrderHistoryHelper__uset_newStatus this (jm_getParameter_1__hS (OrderHistoryHelper__uget_request this) (OrderHistoryData__sget_STATUS)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OrderHistoryHelper__m_setOrderStatus_0 i64 -> i64
fn OrderHistoryHelper__m_setOrderStatus_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_concat (jr_str "Status successfully set to: ") (OrderHistoryHelper__uget_status this))
        local l_orderReviewInterface : i64 = (OrderHistoryFactory__s_getInstance_1__hS (OrderHistoryHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        local l_status : i64 = (jm_getStatus_0 (deref l_orderReviewInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_CANCELLED)) == 0:i64)))
            return (jr_concat (jr_concat (jr_str "Order ") (OrderHistoryHelper__uget_id this)) (jr_str " Already Cancelled<br/>"))
        else
            if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_SHIPPED)) == 0:i64)))
                return (jr_concat (jr_concat (jr_str "Order ") (OrderHistoryHelper__uget_id this)) (jr_str " Already Shipped. You can't cancel a shipped order.<br/>"))
            else
                if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_PREPROCESSING)) == 0:i64)))
                    return (jr_concat (jr_concat (jr_str "Order ") (OrderHistoryHelper__uget_id this)) (jr_str " has been cancelled.<br/>"))
                else
                    if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_PARTIALLYSHIPPED)) == 0:i64)))
                        return (jr_concat (jr_concat (jr_str "Order ") (OrderHistoryHelper__uget_id this)) (jr_str " Partially Shipped. You can cancel unshipped items, but not the whole order.<br/>"))
                    else
                        if (jt (jb ((jm_compareTo_1__hS (deref l_status) (OrderHistoryData__sget_PROCESSING)) == 0:i64)))
                            local l_orderHistoryEntityInterface : i64 = (OrderHistoryEntityFactory__s_getInstance_0)
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_setStatus_2__hSS (deref l_orderHistoryEntityInterface) (OrderHistoryHelper__uget_id this) (OrderHistoryHelper__uget_newStatus this))
                            if ((deref jexc) != 0:i64)
                                break;
                            return (jr_concat (jr_concat (jr_str "Order ") (OrderHistoryHelper__uget_id this)) (jr_str " has been cancelled.<br/>"))
                        _;
                    _;
                _;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (OrderHistoryHelper__uget_logUtil this) (deref l_success) this (jr_str "setOrderStatus()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jr_str "Error Setting Order Status")
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to set order status")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (OrderHistoryHelper__uget_logUtil this) (jgetf_EXCEPTION (OrderHistoryHelper__uget_commonStrings this)) this (jr_str "setOrderStatus()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_concat (jr_concat (deref l_error) (jr_str "<br/>")) (jr_str "Exception: ")) (jr_strOf (deref l_e))) (jr_str "<br/>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

