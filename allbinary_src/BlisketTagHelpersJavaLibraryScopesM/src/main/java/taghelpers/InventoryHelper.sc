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
# jclass InventoryHelper extends TagHelper
# jfield InventoryHelper logUtil basicItemData weblisketSession response request streetAddress id searchRequest
global InventoryHelper__sinit = 0:i64
# jsig InventoryHelper__clinit -> i64
fn InventoryHelper__clinit ()
    returning i64
    if ((deref InventoryHelper__sinit) != 0:i64)
        return 0:i64
    InventoryHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig InventoryHelper__initFields i64 -> i64
fn InventoryHelper__initFields (this)
    returning i64
    let this = (jI this)
    (InventoryHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryHelper__init_2 i64 i64 i64 -> i64
fn InventoryHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryHelper__initFields this)
    (InventoryHelper__uset_response this (jm_getResponse_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InventoryHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xslFile : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_TEMPLATEFILENAME (TransformInfoData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        local l_storeFrontInterface : i64 = (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_contentType : i64 = (jm_get_1__hO (AcceptableResponseGenerator__s_getInstance_0) (InventoryHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_searchParams : i64 = (SearchParams__new_1 (InventoryHelper__uget_request this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (InventoryHelper__uset_searchRequest this (SearchRequest__new_6 (deref l_storeFrontInterface) (deref l_searchParams) (deref l_xslFile) (deref l_contentType) (deref l_propertiesHashMap) (deref l_pageContext)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryHelper__new_2 i64 i64 -> i64
fn InventoryHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (InventoryHelper__clinit)
    local this : i64 = (jnew (deref jcid_InventoryHelper) (deref jsize_InventoryHelper))
    (InventoryHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InventoryHelper__m_getFormData_0 i64 -> i64
fn InventoryHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (InventoryHelper__uset_id this (jm_getParameter_1__hS (InventoryHelper__uget_request this) (jgetf_ID (InventoryHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryHelper__m_viewSummary_0 i64 -> i64
fn InventoryHelper__m_viewSummary_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_inventoryViewSearchInterface : i64 = (InventoryViewFactory__s_getInstance_1__hO (InventoryHelper__uget_searchRequest this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_getProduct_1__hS (deref l_inventoryViewSearchInterface) (InventoryHelper__uget_id this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryHelper__uget_logUtil this) (jr_str "Successfull Inventory View Summary") this (jr_str "viewSummary()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to View Summary")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryHelper__uget_logUtil this) (jgetf_EXCEPTION (InventoryHelper__uget_commonStrings this)) this (jr_str "viewSummary()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_concat (jr_concat (deref l_error) (jr_str "<br>")) (jr_str "Exception: ")) (jr_strOf (deref l_e))) (jr_str "<br>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InventoryHelper__m_search_0 i64 -> i64
fn InventoryHelper__m_search_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keywords : i64 = (jm_get_1__hS (jm_get_0 (jm_getParams_0 (InventoryHelper__uget_searchRequest this))) (jgetf_KEYWORDS (InventoryHelper__uget_basicItemData this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_keywords) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_keywords) (jgetf_EMPTY_STRING (deref l_stringUtil))) == 0:i64))))))
            return (jr_str "Please enter a keyword in the search field above the Search button.")
        local l_inventoryViewSearchInterface : i64 = (InventoryViewFactory__s_getInstance_1__hO (InventoryHelper__uget_searchRequest this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_searchSingleDynamicPage_0 (deref l_inventoryViewSearchInterface))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (InventoryHelper__uget_logUtil this) (jr_str "Successful Inventory Dynamic Search") this (jr_str "searchSingleDynamicPage()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to search Inventory by keyword")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (InventoryHelper__uget_logUtil this) (jgetf_EXCEPTION (InventoryHelper__uget_commonStrings this)) this (jr_str "searchSingleDynamicPage()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_concat (jr_concat (jr_concat (jr_concat (deref l_error) (jr_str "<br>")) (jr_str "Exception: ")) (jr_strOf (deref l_e))) (jr_str "<br>"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

