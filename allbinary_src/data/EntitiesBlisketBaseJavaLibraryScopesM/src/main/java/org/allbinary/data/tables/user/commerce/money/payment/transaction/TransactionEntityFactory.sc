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
# jpackage org.allbinary.data.tables.user.commerce.money.payment.transaction
# jclass TransactionEntityFactory extends Object
# jfield TransactionEntityFactory logUtil
global TransactionEntityFactory__sinit = 0:i64
global TransactionEntityFactory__sv_instance = 0:i64
# jsig TransactionEntityFactory__sget_instance -> i64
fn TransactionEntityFactory__sget_instance ()
    returning i64
    (TransactionEntityFactory__clinit)
    return (deref TransactionEntityFactory__sv_instance)
# jsig TransactionEntityFactory__sset_instance i64 -> i64
fn TransactionEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransactionEntityFactory__clinit)
    TransactionEntityFactory__sv_instance = v
    return v
# jsig TransactionEntityFactory__clinit -> i64
fn TransactionEntityFactory__clinit ()
    returning i64
    if ((deref TransactionEntityFactory__sinit) != 0:i64)
        return 0:i64
    TransactionEntityFactory__sinit = 1:i64
    (Object__clinit)
    TransactionEntityFactory__sv_instance = (TransactionEntityFactory__new_0)
    return 0:i64
# jsig TransactionEntityFactory__initFields i64 -> i64
fn TransactionEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransactionEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionEntityFactory__s_getInstance_0 -> i64
fn TransactionEntityFactory__s_getInstance_0 ()
    returning i64
    (TransactionEntityFactory__clinit)
    return (TransactionEntityFactory__sget_instance)
# jsig TransactionEntityFactory__init_0 i64 -> i64
fn TransactionEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionEntityFactory__initFields this)
    return 0:i64
# jsig TransactionEntityFactory__new_0 -> i64
fn TransactionEntityFactory__new_0 ()
    returning i64
    (TransactionEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransactionEntityFactory) (deref jsize_TransactionEntityFactory))
    (TransactionEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionEntityFactory__m_getTransactionEntityInstance_0 i64 -> i64
fn TransactionEntityFactory__m_getTransactionEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (TransactionEntity__new_0)

