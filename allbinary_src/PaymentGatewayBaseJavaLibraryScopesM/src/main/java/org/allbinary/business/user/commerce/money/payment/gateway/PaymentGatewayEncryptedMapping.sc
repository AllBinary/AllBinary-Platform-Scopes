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
# jclass PaymentGatewayEncryptedMapping extends Object implements TableMappingInterface
# jfield PaymentGatewayEncryptedMapping paymentGatewayInterface
global PaymentGatewayEncryptedMapping__sinit = 0:i64
# jsig PaymentGatewayEncryptedMapping__clinit -> i64
fn PaymentGatewayEncryptedMapping__clinit ()
    returning i64
    if ((deref PaymentGatewayEncryptedMapping__sinit) != 0:i64)
        return 0:i64
    PaymentGatewayEncryptedMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentGatewayEncryptedMapping__initFields i64 -> i64
fn PaymentGatewayEncryptedMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentGatewayEncryptedMapping__init_1 i64 i64 -> i64
fn PaymentGatewayEncryptedMapping__init_1 (this p_paymentGatewayInterface)
    returning i64
    let this = (jI this)
    let p_paymentGatewayInterface = (jI p_paymentGatewayInterface)
    local l_paymentGatewayInterface : i64 = p_paymentGatewayInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentGatewayEncryptedMapping__initFields this)
    (PaymentGatewayEncryptedMapping__uset_paymentGatewayInterface this (deref l_paymentGatewayInterface))
    return 0:i64
# jsig PaymentGatewayEncryptedMapping__new_1 i64 -> i64
fn PaymentGatewayEncryptedMapping__new_1 (p_paymentGatewayInterface)
    returning i64
    let p_paymentGatewayInterface = (jI p_paymentGatewayInterface)
    (PaymentGatewayEncryptedMapping__clinit)
    local this : i64 = (jnew (deref jcid_PaymentGatewayEncryptedMapping) (deref jsize_PaymentGatewayEncryptedMapping))
    (PaymentGatewayEncryptedMapping__init_1 (deref this) p_paymentGatewayInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentGatewayEncryptedMapping__m_toHashMap_0 i64 -> i64
fn PaymentGatewayEncryptedMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toHashMap_1__hZ (PaymentGatewayEncryptedMapping__uget_paymentGatewayInterface this) 1:i64)
# jsig PaymentGatewayEncryptedMapping__m_toVector_0 i64 -> i64
fn PaymentGatewayEncryptedMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toVector_1__hZ (PaymentGatewayEncryptedMapping__uget_paymentGatewayInterface this) 1:i64)
# jsig PaymentGatewayEncryptedMapping__m_getKey_0 i64 -> i64
fn PaymentGatewayEncryptedMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getKey_0 (PaymentGatewayEncryptedMapping__uget_paymentGatewayInterface this))

