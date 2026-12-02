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
# jclass BasketRequestHelper extends TagHelper
# jfield BasketRequestHelper logUtil basicItemData weblisketSession storeFrontInterface propertiesHashMap pageContext request id num MAX
global BasketRequestHelper__sinit = 0:i64
# jsig BasketRequestHelper__clinit -> i64
fn BasketRequestHelper__clinit ()
    returning i64
    if ((deref BasketRequestHelper__sinit) != 0:i64)
        return 0:i64
    BasketRequestHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig BasketRequestHelper__initFields i64 -> i64
fn BasketRequestHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BasketRequestHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketRequestHelper__uset_basicItemData this (BasicItemData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketRequestHelper__uset_MAX this 200:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketRequestHelper__init_2 i64 i64 i64 -> i64
fn BasketRequestHelper__init_2 (this p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketRequestHelper__initFields this)
    (BasketRequestHelper__uset_propertiesHashMap this (deref l_propertiesHashMap))
    (BasketRequestHelper__uset_pageContext this (deref l_pageContext))
    (BasketRequestHelper__uset_request this (jm_getRequest_0 (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeName : i64 = (jm_get_1__hS (deref l_propertiesHashMap) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (BasketRequestHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (BasketRequestHelper__uset_storeFrontInterface this (StoreFront__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasketRequestHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_propertiesHashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getFormData_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketRequestHelper__new_2 i64 i64 -> i64
fn BasketRequestHelper__new_2 (p_propertiesHashMap p_pageContext)
    returning i64
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    (BasketRequestHelper__clinit)
    local this : i64 = (jnew (deref jcid_BasketRequestHelper) (deref jsize_BasketRequestHelper))
    (BasketRequestHelper__init_2 (deref this) p_propertiesHashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasketRequestHelper__m_getFormData_0 i64 -> i64
fn BasketRequestHelper__m_getFormData_0 (this)
    returning i64
    let this = (jI this)
    (BasketRequestHelper__uset_id this (jm_getParameter_1__hS (BasketRequestHelper__uget_request this) (jgetf_ID (BasketRequestHelper__uget_basicItemData this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketRequestHelper__uset_num this (jm_getParameter_1__hS (BasketRequestHelper__uget_request this) (BasketData__sget_ITEMTOTALINBASKET)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketRequestHelper__m_addItemToBasket_0 i64 -> i64
fn BasketRequestHelper__m_addItemToBasket_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jt (jb ((BasketRequestHelper__uget_id this) != 0:i64))) and (jt (jb ((BasketRequestHelper__uget_num this) != 0:i64))))))
            local l_basket : i64 = (jm_getBasket_0 (jm_getOrder_0 (BasketRequestHelper__uget_weblisketSession this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getItem_1__hS (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0)) (BasketRequestHelper__uget_id this)) == 0:i64)))
                return 0:i64
            (jm_addItem_2__hSS (deref l_basket) (BasketRequestHelper__uget_id this) (BasketRequestHelper__uget_num this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasketRequestHelper__uget_logUtil this) (jr_str "Successfully added item to Basket") this (jr_str "addItemToBasket()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasketRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasketRequestHelper__uget_commonStrings this)) this (jr_str "addItemToBasket()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketRequestHelper__m_removeItemFromBasket_0 i64 -> i64
fn BasketRequestHelper__m_removeItemFromBasket_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((BasketRequestHelper__uget_id this) != 0:i64)))
            local l_basket : i64 = (jm_getBasket_0 (jm_getOrder_0 (BasketRequestHelper__uget_weblisketSession this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_removeItem_1__hS (deref l_basket) (BasketRequestHelper__uget_id this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasketRequestHelper__uget_logUtil this) (jr_str "Successfully removed item from Basket") this (jr_str "removeItemFromBasket()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasketRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasketRequestHelper__uget_commonStrings this)) this (jr_str "removeItemFromBasket()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketRequestHelper__m_adjustBasket_0 i64 -> i64
fn BasketRequestHelper__m_adjustBasket_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_basket : i64 = (jm_getBasket_0 (jm_getOrder_0 (BasketRequestHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((BasketRequestHelper__uget_id this) != 0:i64))) and (jt (jb ((BasketRequestHelper__uget_num this) != 0:i64))))))
            (jm_adjustItem_2__hSS (deref l_basket) (BasketRequestHelper__uget_id this) (BasketRequestHelper__uget_num this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGS (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (BasketRequestHelper__uget_logUtil this) (jr_str "Successfull Adjusted Basket") this (jr_str "adjustBasket()"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasketRequestHelper__uget_logUtil this) (jgetf_EXCEPTION (BasketRequestHelper__uget_commonStrings this)) this (jr_str "adjustBasket()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

