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
# jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
# jclass PaymentTransactionKeys extends Object
# jfield PaymentTransactionKeys key
global PaymentTransactionKeys__sinit = 0:i64
# jsig PaymentTransactionKeys__clinit -> i64
fn PaymentTransactionKeys__clinit ()
    returning i64
    if ((deref PaymentTransactionKeys__sinit) != 0:i64)
        return 0:i64
    PaymentTransactionKeys__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaymentTransactionKeys__initFields i64 -> i64
fn PaymentTransactionKeys__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaymentTransactionKeys__init_1 i64 i64 -> i64
fn PaymentTransactionKeys__init_1 (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentTransactionKeys__initFields this)
    (PaymentTransactionKeys__uset_key this (deref l_value))
    return 0:i64
# jsig PaymentTransactionKeys__new_1 i64 -> i64
fn PaymentTransactionKeys__new_1 (p_value)
    returning i64
    let p_value = (jI p_value)
    (PaymentTransactionKeys__clinit)
    local this : i64 = (jnew (deref jcid_PaymentTransactionKeys) (deref jsize_PaymentTransactionKeys))
    (PaymentTransactionKeys__init_1 (deref this) p_value)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentTransactionKeys__m_toString_0 i64 -> i64
fn PaymentTransactionKeys__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (PaymentTransactionKeys__uget_key this)

