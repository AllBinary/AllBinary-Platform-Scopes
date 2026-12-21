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
# jpackage org.allbinary.business.user.commerce.shipping
# jclass ShippingMethods extends Object implements ShippingMethodsInterface
# jfield ShippingMethods logUtil commonStrings shippingVector defaultShippingMethodInterface
global ShippingMethods__sinit = 0:i64
# jsig ShippingMethods__clinit -> i64
fn ShippingMethods__clinit ()
    returning i64
    if ((deref ShippingMethods__sinit) != 0:i64)
        return 0:i64
    ShippingMethods__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ShippingMethods__initFields i64 -> i64
fn ShippingMethods__initFields (this)
    returning i64
    let this = (jI this)
    (ShippingMethods__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethods__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingMethods__init_2 i64 i64 i64 -> i64
fn ShippingMethods__init_2 (this p_abeClientInformation p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethods__initFields this)
    (ShippingMethods__uset_defaultShippingMethodInterface this (jm_getDefaultInstance_0 (ShippingMethodsFactory__new_2 (deref l_abeClientInformation) (deref l_storeFrontInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingMethods__uset_shippingVector this (jm_getInstance_0 (ShippingMethodsFactory__new_2 (deref l_abeClientInformation) (deref l_storeFrontInterface))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingMethods__new_2 i64 i64 -> i64
fn ShippingMethods__new_2 (p_abeClientInformation p_storeFrontInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (ShippingMethods__clinit)
    local this : i64 = (jnew (deref jcid_ShippingMethods) (deref jsize_ShippingMethods))
    (ShippingMethods__init_2 (deref this) p_abeClientInformation p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingMethods__m_get_0 i64 -> i64
fn ShippingMethods__m_get_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingMethods__uget_shippingVector this)
# jsig ShippingMethods__m_getShippingInterface_1__pS i64 i64 -> i64
fn ShippingMethods__m_getShippingInterface_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_shipping : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (ShippingMethods__uget_shippingVector this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70486 : bool = true
    loop ()
        if (not (deref jfirst_N70486))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70486 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_shipping = (jm_get_1__hI (ShippingMethods__uget_shippingVector this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_name) (jm_getName_0 (deref l_shipping))) == 0:i64)))
            return (deref l_shipping)
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_error : i64 = (jr_concat (jr_str "Error Finding Shipping: ") (deref l_name))
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SHIPPINGERROR (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (ShippingMethods__uget_logUtil this) (jgetf_EXCEPTION (ShippingMethods__uget_commonStrings this)) this (jr_str "getShippingInterface(String name)"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jthrow (Exception__new_1 (deref l_error)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingMethods__m_getDefault_0 i64 -> i64
fn ShippingMethods__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (ShippingMethods__uget_defaultShippingMethodInterface this)

