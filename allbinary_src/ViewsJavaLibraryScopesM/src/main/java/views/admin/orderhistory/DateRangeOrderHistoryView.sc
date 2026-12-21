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
# jpackage views.admin.orderhistory
# jclass DateRangeOrderHistoryView extends HttpStoreComponentView implements ValidationComponentInterface DomNodeInterface
# jfield DateRangeOrderHistoryView logUtil VIEWALLORDERS VIEWORDERSINLASTHOUR VIEWORDERSINLASTDAY VIEWORDERSINLASTWEEK VIEWORDERSINLAST30DAYS request shipped partiallyShipped processing preprocessing cancelled dateType toDate fromDate fromYear fromMonth fromDay fromHour toYear toMonth toDay toHour command ON MAXLEN
global DateRangeOrderHistoryView__sinit = 0:i64
# jsig DateRangeOrderHistoryView__clinit -> i64
fn DateRangeOrderHistoryView__clinit ()
    returning i64
    if ((deref DateRangeOrderHistoryView__sinit) != 0:i64)
        return 0:i64
    DateRangeOrderHistoryView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig DateRangeOrderHistoryView__initFields i64 -> i64
fn DateRangeOrderHistoryView__initFields (this)
    returning i64
    let this = (jI this)
    (DateRangeOrderHistoryView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_VIEWALLORDERS this (jr_str "View All"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_VIEWORDERSINLASTHOUR this (jr_str "Last Hour"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_VIEWORDERSINLASTDAY this (jr_str "Last Day"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_VIEWORDERSINLASTWEEK this (jr_str "Last Week"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_VIEWORDERSINLAST30DAYS this (jr_str "30 Days"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_ON this (jr_str "on"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_MAXLEN this 15:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__init_1 i64 i64 -> i64
fn DateRangeOrderHistoryView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__initFields this)
    (DateRangeOrderHistoryView__uset_request this (jm_getRequest_0 (jm_getPageContext_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__new_1 i64 -> i64
fn DateRangeOrderHistoryView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (DateRangeOrderHistoryView__clinit)
    local this : i64 = (jnew (deref jcid_DateRangeOrderHistoryView) (deref jsize_DateRangeOrderHistoryView))
    (DateRangeOrderHistoryView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DateRangeOrderHistoryView__m_getFormData_0 i64 -> i64
fn DateRangeOrderHistoryView__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (DateRangeOrderHistoryView__uset_dateType this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_DATETYPE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_preprocessing this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_PREPROCESSINGNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_shipped this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_SHIPPEDNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_partiallyShipped this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_PARTIALLYSHIPPEDNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_processing this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_PROCESSINGNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_cancelled this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_CANCELLEDNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_fromYear this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_FROMYEAR)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_fromMonth this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_FROMMONTH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_fromDay this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_FROMDAY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_fromHour this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_FROMHOUR)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_toYear this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_TOYEAR)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_toMonth this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_TOMONTH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_toDay this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_TODAY)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_toHour this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (OrderHistoryData__sget_TOHOUR)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DateRangeOrderHistoryView__uset_command this (jm_getParameter_1__hS (DateRangeOrderHistoryView__uget_request this) (GLOBALS2__sget_ADMINCOMMAND)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__m_addDomNodeInterfaces_0 i64 -> i64
fn DateRangeOrderHistoryView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__m_view_0 i64 -> i64
fn DateRangeOrderHistoryView__m_view_0 (this)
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
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DateRangeOrderHistoryView__uget_logUtil this) (jgetf_EXCEPTION (DateRangeOrderHistoryView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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
# jsig DateRangeOrderHistoryView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn DateRangeOrderHistoryView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Attempt to View orders in (fromDate="))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (DateRangeOrderHistoryView__uget_fromDate this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ",toDate="))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ") and status"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "view"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_node : i64 = (jm_createElement_1__hS (deref l_document) (OrderData__sget_ORDERS))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_preprocessing this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_preprocessing this) (DateRangeOrderHistoryView__uget_ON this)) == 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Adding Preprocessing Orders") this (jr_str "toXmlNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_orderHistoryVector : i64 = (jm_getOrders_3__hSSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryData__sget_PREPROCESSING) (DateRangeOrderHistoryView__uget_fromDate this) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_orderHistoryVector))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N78527 : bool = true
            loop ()
                if (not (deref jfirst_N78527))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N78527 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_orderHistory : i64 = (jm_get_1__hI (deref l_orderHistoryVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_shipped this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_shipped this) (DateRangeOrderHistoryView__uget_ON this)) == 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Adding Shipped Orders") this (jr_str "toXmlNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_orderHistoryVector : i64 = (jm_getOrders_3__hSSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryData__sget_SHIPPED) (DateRangeOrderHistoryView__uget_fromDate this) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_orderHistoryVector))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N79029 : bool = true
            loop ()
                if (not (deref jfirst_N79029))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N79029 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_orderHistory : i64 = (jm_get_1__hI (deref l_orderHistoryVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_partiallyShipped this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_partiallyShipped this) (DateRangeOrderHistoryView__uget_ON this)) == 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Adding Partially Shipped Orders") this (jr_str "toDomNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_orderHistoryVector : i64 = (jm_getOrders_3__hSSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryData__sget_PARTIALLYSHIPPED) (DateRangeOrderHistoryView__uget_fromDate this) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_orderHistoryVector))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N79527 : bool = true
            loop ()
                if (not (deref jfirst_N79527))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N79527 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_orderHistory : i64 = (jm_get_1__hI (deref l_orderHistoryVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_processing this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_processing this) (DateRangeOrderHistoryView__uget_ON this)) == 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Adding Processing Orders") this (jr_str "toXmlNode"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_orderHistoryVector : i64 = (jm_getOrders_3__hSSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryData__sget_PROCESSING) (DateRangeOrderHistoryView__uget_fromDate this) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_orderHistoryVector))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N80025 : bool = true
            loop ()
                if (not (deref jfirst_N80025))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N80025 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_orderHistory : i64 = (jm_get_1__hI (deref l_orderHistoryVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_cancelled this) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_cancelled this) (DateRangeOrderHistoryView__uget_ON this)) == 0:i64))))))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Adding Cancelled Orders") this (jr_str "view"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            local l_orderHistoryVector : i64 = (jm_getOrders_3__hSSS (OrderHistoryEntityFactory__s_getInstance_0) (OrderHistoryData__sget_CANCELLED) (DateRangeOrderHistoryView__uget_fromDate this) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_orderHistoryVector))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N80523 : bool = true
            loop ()
                if (not (deref jfirst_N80523))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N80523 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_orderHistory : i64 = (jm_get_1__hI (deref l_orderHistoryVector) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_orderHistory) (deref l_document)))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_PREPROCESSINGNAME) (OrderHistoryData__sget_PREPROCESSING)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_PROCESSINGNAME) (OrderHistoryData__sget_PROCESSING)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_CANCELLEDNAME) (OrderHistoryData__sget_CANCELLED)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_PARTIALLYSHIPPEDNAME) (OrderHistoryData__sget_PARTIALLYSHIPPED)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (OrderHistoryData__sget_SHIPPEDNAME) (OrderHistoryData__sget_SHIPPED)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (deref l_node) (ModDomHelper__s_createNameValueNodes_3__hOSU (deref l_document) (GLOBALS2__sget_VIEWNAME) (GLOBALS2__sget_VIEW)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_node)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DateRangeOrderHistoryView__uget_logUtil this) (jgetf_FAILURE (DateRangeOrderHistoryView__uget_commonStrings this)) this (jr_str "toXmlNode") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__m_isValid_0 i64 -> i64
fn DateRangeOrderHistoryView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_dateType this) == 0:i64))) or (jt (jb ((jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_dateType this) (OrderHistoryData__sget_TYPELONG)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_dateType this) (OrderHistoryData__sget_TYPECAESAR)) != 0:i64)))))))))
            l_isValid = 0:i64
            _;
        if (jt (jb ((DateRangeOrderHistoryView__uget_dateType this) != 0:i64)))
            if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_dateType this) (OrderHistoryData__sget_TYPELONG)) == 0:i64)))
                local l_calendar : i64 = (Calendar__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                local l_currentTime : i64 = (jm_getTimeInMillis_0 (deref l_calendar))
                if ((deref jexc) != 0:i64)
                    break;
                local l_rangeDate : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_command this) (DateRangeOrderHistoryView__uget_VIEWORDERSINLASTHOUR this)) == 0:i64)))
                    local l_oneHour : i64 = (jlmul (jlmul 60:i64 60:i64) 1000:i64)
                    l_rangeDate = (jm_toString_0 (Long__new_1 (deref l_oneHour)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_command this) (DateRangeOrderHistoryView__uget_VIEWORDERSINLASTDAY this)) == 0:i64)))
                        local l_oneDay : i64 = (jlmul (jlmul (jlmul 24:i64 60:i64) 60:i64) 1000:i64)
                        l_rangeDate = (jm_toString_0 (Long__new_1 (deref l_oneDay)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_command this) (DateRangeOrderHistoryView__uget_VIEWORDERSINLASTWEEK this)) == 0:i64)))
                            local l_oneWeek : i64 = (jlmul (jlmul (jlmul (jlmul 7:i64 24:i64) 60:i64) 60:i64) 1000:i64)
                            l_rangeDate = (jm_toString_0 (Long__new_1 (deref l_oneWeek)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_command this) (DateRangeOrderHistoryView__uget_VIEWORDERSINLAST30DAYS this)) == 0:i64)))
                                local l_thirtyDays : i64 = (jlmul (jlmul (jlmul (jlmul 30:i64 24:i64) 60:i64) 60:i64) 1000:i64)
                                l_rangeDate = (jm_toString_0 (Long__new_1 (deref l_thirtyDays)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_command this) (DateRangeOrderHistoryView__uget_VIEWALLORDERS this)) == 0:i64)))
                                    l_rangeDate = (jm_toString_0 (Long__new_1 (deref l_currentTime)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            _;
                        _;
                    _;
                local l_rangeDateLong : i64 = (jm_longValue_0 (Long__new_1 (deref l_rangeDate)))
                if ((deref jexc) != 0:i64)
                    break;
                (DateRangeOrderHistoryView__uset_fromDate this (jm_toString_0 (Long__new_1 (jlsub (deref l_currentTime) (deref l_rangeDateLong)))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_time : i64 = (jr_newString1 (jm_toString_0 (Long__new_1 (deref l_currentTime))))
                if ((deref jexc) != 0:i64)
                    break;
                (DateRangeOrderHistoryView__uset_toDate this (deref l_time))
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_dateType this) (OrderHistoryData__sget_TYPECAESAR)) == 0:i64)))
                    local l_calendar : i64 = (Calendar__s_getInstance_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setCalendar_5__hOSSSS__xCalendar_String_String_String_String (TimeUtil__s_getInstance_0) (deref l_calendar) (DateRangeOrderHistoryView__uget_fromYear this) (DateRangeOrderHistoryView__uget_fromMonth this) (DateRangeOrderHistoryView__uget_fromDay this) (DateRangeOrderHistoryView__uget_fromHour this))
                    if ((deref jexc) != 0:i64)
                        break;
                    (DateRangeOrderHistoryView__uset_fromDate this (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setCalendar_5__hOSSSS__xCalendar_String_String_String_String (TimeUtil__s_getInstance_0) (deref l_calendar) (DateRangeOrderHistoryView__uget_toYear this) (DateRangeOrderHistoryView__uget_toMonth this) (DateRangeOrderHistoryView__uget_toDay this) (DateRangeOrderHistoryView__uget_toHour this))
                    if ((deref jexc) != 0:i64)
                        break;
                    (DateRangeOrderHistoryView__uset_toDate this (jm_toString_0 (Long__new_1 (jm_getTimeInMillis_0 (deref l_calendar)))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (DateRangeOrderHistoryView__uget_toDate this))) or (jt (jb ((jm_length_0 (DateRangeOrderHistoryView__uget_toDate this)) > (DateRangeOrderHistoryView__uget_MAXLEN this)))))))
                l_isValid = 0:i64
                _;
            if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (DateRangeOrderHistoryView__uget_fromDate this))) or (jt (jb ((jm_length_0 (DateRangeOrderHistoryView__uget_fromDate this)) > (DateRangeOrderHistoryView__uget_MAXLEN this)))))))
                l_isValid = 0:i64
                _;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            local l_stringBuffer : i64 = (StringMaker__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Attempt to View orders in (fromDate="))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (DateRangeOrderHistoryView__uget_fromDate this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ",toDate="))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (DateRangeOrderHistoryView__uget_toDate this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str ")"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (DateRangeOrderHistoryView__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_IS_VALID (DateRangeOrderHistoryView__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Exception in validation") this (jgetf_IS_VALID (DateRangeOrderHistoryView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__m_toValidationInfoDoc_0 i64 -> i64
fn DateRangeOrderHistoryView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DateRangeOrderHistoryView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn DateRangeOrderHistoryView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig DateRangeOrderHistoryView__m_validationInfo_0 i64 -> i64
fn DateRangeOrderHistoryView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_result : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((DateRangeOrderHistoryView__uget_dateType this) == 0:i64))) or (jt (jb ((jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_dateType this) (OrderHistoryData__sget_TYPELONG)) != 0:i64))) and (jt (jb ((jm_compareTo_1__hS (DateRangeOrderHistoryView__uget_dateType this) (OrderHistoryData__sget_TYPECAESAR)) != 0:i64)))))))))
            (jm_append_1__hS (deref l_result) (jr_str "DATETYPE not recognized"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (DateRangeOrderHistoryView__uget_toDate this))) or (jt (jb ((jm_length_0 (DateRangeOrderHistoryView__uget_toDate this)) > (DateRangeOrderHistoryView__uget_MAXLEN this)))))))
            (jm_append_1__hS (deref l_result) (jr_str "Invalid To Date"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (DateRangeOrderHistoryView__uget_fromDate this))) or (jt (jb ((jm_length_0 (DateRangeOrderHistoryView__uget_fromDate this)) > (DateRangeOrderHistoryView__uget_MAXLEN this)))))))
            (jm_append_1__hS (deref l_result) (jr_str "Invalid From Date"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DateRangeOrderHistoryView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DateRangeOrderHistoryView__m_getTransformInfoInterface_0 i64 -> i64
fn DateRangeOrderHistoryView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpStoreComponentView__m_getTransformInfoInterface_0 this)

