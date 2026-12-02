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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway
# jclass PaymentGatewayPrimaryKey extends Object implements Serializable
# jfield PaymentGatewayPrimaryKey storeName name
global PaymentGatewayPrimaryKey__sinit = 0:i64
# jsig PaymentGatewayPrimaryKey__clinit -> i64
fn PaymentGatewayPrimaryKey__clinit ()
    returning i64
    if ((deref PaymentGatewayPrimaryKey__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayPrimaryKey__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentGatewayPrimaryKey__initFields i64 -> i64
fn PaymentGatewayPrimaryKey__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentGatewayPrimaryKey__init_2 i64 i64 i64 -> i64
fn PaymentGatewayPrimaryKey__init_2 (this p_storeName p_gatewayName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    let p_gatewayName = (jI p_gatewayName)
    local l_storeName : i64 = p_storeName
    local l_gatewayName : i64 = p_gatewayName
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayPrimaryKey__initFields this)
    (jm_setStoreName_1__hS this (deref l_storeName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS this (deref l_gatewayName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentGatewayPrimaryKey__new_2 i64 i64 -> i64
fn PaymentGatewayPrimaryKey__new_2 (p_storeName p_gatewayName)
    returning i64
    let p_storeName = (jI p_storeName)
    let p_gatewayName = (jI p_gatewayName)
    (PaymentGatewayPrimaryKey__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayPrimaryKey) (deref jsize_PaymentGatewayPrimaryKey))
    (PaymentGatewayPrimaryKey__init_2 (deref this) p_storeName p_gatewayName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayPrimaryKey__m_getStoreName_0 i64 -> i64
fn PaymentGatewayPrimaryKey__m_getStoreName_0 (this)
    returning i64
    let this = (jI this)
    return (PaymentGatewayPrimaryKey__uget_storeName this)
# jsig PaymentGatewayPrimaryKey__m_setStoreName_1__pS i64 i64 -> i64
fn PaymentGatewayPrimaryKey__m_setStoreName_1__pS (this p_storeName)
    returning i64
    let this = (jI this)
    let p_storeName = (jI p_storeName)
    local l_storeName : i64 = p_storeName
    (PaymentGatewayPrimaryKey__uset_storeName this (deref l_storeName))
    return 0:i64
# jsig PaymentGatewayPrimaryKey__m_getName_0 i64 -> i64
fn PaymentGatewayPrimaryKey__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (PaymentGatewayPrimaryKey__uget_name this)
# jsig PaymentGatewayPrimaryKey__m_setName_1__pS i64 i64 -> i64
fn PaymentGatewayPrimaryKey__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (PaymentGatewayPrimaryKey__uset_name this (deref l_name))
    return 0:i64
# jsig PaymentGatewayPrimaryKey__m_toString_0 i64 -> i64
fn PaymentGatewayPrimaryKey__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_str "PaymentGatewayPrimaryKey")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_str "StoreFront")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " ="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getStoreName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (jr_str "PaymentGateway")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

