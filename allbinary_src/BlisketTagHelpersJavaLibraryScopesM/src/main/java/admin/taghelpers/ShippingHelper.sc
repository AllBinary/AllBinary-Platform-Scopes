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
# jclass ShippingHelper extends TagHelper
# jfield ShippingHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext request shippingType
global ShippingHelper__sinit = 0:i64
# jsig ShippingHelper__clinit -> i64
fn ShippingHelper__clinit ()
    returning i64
    if ((deref ShippingHelper__sinit) != 0:i64)
        return 0:i64
    ShippingHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig ShippingHelper__initFields i64 -> i64
fn ShippingHelper__initFields (this)
    returning i64
    let this = (jI this)
    (ShippingHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingHelper__init_2 i64 i64 i64 -> i64
fn ShippingHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingHelper__initFields this)
    (ShippingHelper__uset_pageContext this (deref l_pageContext))
    (ShippingHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_get_1__hS (deref l_hashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (ShippingHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (ShippingHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingHelper__new_2 i64 i64 -> i64
fn ShippingHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (ShippingHelper__clinit)
    local this : i64 = (jnew (deref jcid_ShippingHelper) (deref jsize_ShippingHelper))
    (ShippingHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingHelper__m_getFormData_0 i64 -> i64
fn ShippingHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (ShippingHelper__uset_shippingType this (jm_getParameter_1__hS (ShippingHelper__uget_request this) (ShippingMethodData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingHelper__m_setShippingType_0 i64 -> i64
fn ShippingHelper__m_setShippingType_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (jr_str "Successfully Set Shipping Type")
        local l_order : i64 = (jm_getOrder_0 (ShippingHelper__uget_weblisketSession this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setShippingMethod_1__hS (deref l_order) (ShippingHelper__uget_shippingType this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ShippingHelper__uget_logUtil this) (deref l_success) this (jr_str "setShippingType()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_success)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_error : i64 = (jr_str "Failed to view Shipping Type")
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ShippingHelper__uget_logUtil this) (jgetf_EXCEPTION (ShippingHelper__uget_commonStrings this)) this (jr_str "setShippingType()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (deref l_error)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

