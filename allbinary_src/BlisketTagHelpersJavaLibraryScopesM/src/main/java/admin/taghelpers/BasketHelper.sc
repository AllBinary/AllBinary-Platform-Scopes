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
# jclass BasketHelper extends TagHelper
# jfield BasketHelper logUtil weblisketSession storeFrontInterface propertiesHashMap pageContext MAX
global BasketHelper__sinit = 0:i64
# jsig BasketHelper__clinit -> i64
fn BasketHelper__clinit ()
    returning i64
    if ((deref BasketHelper__sinit) != 0:i64)
        return 0:i64
    BasketHelper__sinit = 1:i64
    (TagHelper__clinit)
    return 0:i64
# jsig BasketHelper__initFields i64 -> i64
fn BasketHelper__initFields (this)
    returning i64
    let this = (jI this)
    (BasketHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketHelper__uset_MAX this 200:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketHelper__init_2 i64 i64 i64 -> i64
fn BasketHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (TagHelper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasketHelper__initFields this)
    (BasketHelper__uset_propertiesHashMap this (deref l_hashMap))
    (BasketHelper__uset_pageContext this (deref l_pageContext))
    local l_storeName : i64 = (jm_get_1__hS (BasketHelper__uget_propertiesHashMap this) (jgetf_NAME (StoreFrontData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_storeName) != 0:i64)))
        (BasketHelper__uset_storeFrontInterface this (StoreFrontFactory__s_getInstance_1__hS (deref l_storeName)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasketHelper__uset_weblisketSession this (WeblisketSession__new_2 (deref l_hashMap) (deref l_pageContext)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasketHelper__new_2 i64 i64 -> i64
fn BasketHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (BasketHelper__clinit)
    local this : i64 = (jnew (deref jcid_BasketHelper) (deref jsize_BasketHelper))
    (BasketHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasketHelper__m_isBasketEmpty_0 i64 -> i64
fn BasketHelper__m_isBasketEmpty_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_basket : i64 = (jm_getBasket_0 (jm_getOrder_0 (BasketHelper__uget_weblisketSession this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_intValue_0 (jm_getNumberOfItems_0 (deref l_basket))) <= 0:i64)))
            return 1:i64
        else
            return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasketHelper__uget_logUtil this) (jgetf_EXCEPTION (BasketHelper__uget_commonStrings this)) this (jr_str "isBasketEmpty()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 1:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

