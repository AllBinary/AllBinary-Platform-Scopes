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
# jclass QuoteRequestHelper extends ModifyTable
# jfield QuoteRequestHelper logUtil weblisketSession storeFrontInterface quoteRequest
global QuoteRequestHelper__sinit = 0:i64
# jsig QuoteRequestHelper__clinit -> i64
fn QuoteRequestHelper__clinit ()
    returning i64
    if ((deref QuoteRequestHelper__sinit) != 0:i64)
        return 0:i64
    QuoteRequestHelper__sinit = 1:i64
    (ModifyTable__clinit)
    return 0:i64
# jsig QuoteRequestHelper__initFields i64 -> i64
fn QuoteRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (QuoteRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestHelper__init_2 i64 i64 i64 -> i64
fn QuoteRequestHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ModifyTable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestHelper__initFields this)
    local l_request : i64 = (jm_getRequest_0 (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (QuoteRequestHelper__uset_quoteRequest this (QuoteRequest__new_2 (jm_getUserName_0 (QuoteRequestHelper__uget_weblisketSession this)) (deref l_request)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (QuoteRequestHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig QuoteRequestHelper__new_2 i64 i64 -> i64
fn QuoteRequestHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (QuoteRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_QuoteRequestHelper) (deref jsize_QuoteRequestHelper))
    (QuoteRequestHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig QuoteRequestHelper__m_isValid_0 i64 -> i64
fn QuoteRequestHelper__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    return (jm_isValid_0 (QuoteRequestHelper__uget_quoteRequest this))
# jsig QuoteRequestHelper__m_validationInfo_0 i64 -> i64
fn QuoteRequestHelper__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jm_validationInfo_0 (QuoteRequestHelper__uget_quoteRequest this))
# jsig QuoteRequestHelper__m_insert_0 i64 -> i64
fn QuoteRequestHelper__m_insert_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_values : i64 = (jm_toVector_0 (QuoteRequestHelper__uget_quoteRequest this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insert_1__hO__xBasicArrayList (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "New QuoteRequest Successfully added to the QuoteRequest Table")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "add()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to add QuoteRequest")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (QuoteRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (QuoteRequestHelper__uget_commonStrings this)) this (jr_str "add()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestHelper__m_update_0 i64 -> i64
fn QuoteRequestHelper__m_update_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_values : i64 = (jm_toHashMap_0 (QuoteRequestHelper__uget_quoteRequest this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_update_2__hSO__xString_HashMap (jm_getQuoteRequestEntityInstance_0 (QuoteRequestEntityFactory__s_getInstance_0)) (jm_getUserName_0 (QuoteRequestHelper__uget_quoteRequest this)) (deref l_values))
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (jr_str "New QuoteRequest Successfully updated")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (QuoteRequestHelper__uget_logUtil this) (deref l_success) this (jr_str "update()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to update QuoteRequest")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (QuoteRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (QuoteRequestHelper__uget_commonStrings this)) this (jr_str "update()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig QuoteRequestHelper__m_delete_0 i64 -> i64
fn QuoteRequestHelper__m_delete_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_NOT_IMPLEMENTED (QuoteRequestHelper__uget_commonStrings this))

