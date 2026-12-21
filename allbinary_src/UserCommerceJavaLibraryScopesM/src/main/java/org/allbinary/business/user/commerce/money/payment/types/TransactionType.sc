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
# jpackage org.allbinary.business.user.commerce.money.payment.types
# jclass TransactionType extends Object
# jfield TransactionType name
global TransactionType__sinit = 0:i64
# jsig TransactionType__clinit -> i64
fn TransactionType__clinit ()
    returning i64
    if ((deref TransactionType__sinit) != 0:i64)
        return 0:i64
    TransactionType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransactionType__initFields i64 -> i64
fn TransactionType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransactionType__init_1 i64 i64 -> i64
fn TransactionType__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionType__initFields this)
    (TransactionType__uset_name this (deref l_name))
    return 0:i64
# jsig TransactionType__new_1 i64 -> i64
fn TransactionType__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (TransactionType__clinit)
    local this : i64 = (jnew (deref jcid_TransactionType) (deref jsize_TransactionType))
    (TransactionType__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionType__m_isEqual_1__pO__xTransactionType i64 i64 -> i64
fn TransactionType__m_isEqual_1__pO__xTransactionType (this p_transactionType)
    returning i64
    let this = (jI this)
    let p_transactionType = (jI p_transactionType)
    local l_transactionType : i64 = p_transactionType
    if (jt (jb ((jm_compareTo_1__hS (jm_toString_0 this) (jm_toString_0 (deref l_transactionType))) == 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig TransactionType__m_toString_0 i64 -> i64
fn TransactionType__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (TransactionType__uget_name this)

