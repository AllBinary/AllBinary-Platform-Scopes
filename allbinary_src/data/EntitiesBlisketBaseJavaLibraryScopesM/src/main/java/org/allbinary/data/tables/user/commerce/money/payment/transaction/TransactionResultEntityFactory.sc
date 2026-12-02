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
# jclass TransactionResultEntityFactory extends Object
# jfield TransactionResultEntityFactory logUtil
global TransactionResultEntityFactory__sinit = 0:i64
global TransactionResultEntityFactory__sv_instance = 0:i64
# jsig TransactionResultEntityFactory__sget_instance -> i64
fn TransactionResultEntityFactory__sget_instance ()
    returning i64
    (TransactionResultEntityFactory__clinit)
    return (deref TransactionResultEntityFactory__sv_instance)
# jsig TransactionResultEntityFactory__sset_instance i64 -> i64
fn TransactionResultEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransactionResultEntityFactory__clinit)
    TransactionResultEntityFactory__sv_instance = v
    return v
# jsig TransactionResultEntityFactory__clinit -> i64
fn TransactionResultEntityFactory__clinit ()
    returning i64
    if ((deref TransactionResultEntityFactory__sinit) != 0:i64)
        return 0:i64
    TransactionResultEntityFactory__sinit = 1:i64
    (Object__clinit)
    TransactionResultEntityFactory__sv_instance = (TransactionResultEntityFactory__new_0)
    return 0:i64
# jsig TransactionResultEntityFactory__initFields i64 -> i64
fn TransactionResultEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransactionResultEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionResultEntityFactory__s_getInstance_0 -> i64
fn TransactionResultEntityFactory__s_getInstance_0 ()
    returning i64
    (TransactionResultEntityFactory__clinit)
    return (TransactionResultEntityFactory__sget_instance)
# jsig TransactionResultEntityFactory__init_0 i64 -> i64
fn TransactionResultEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionResultEntityFactory__initFields this)
    return 0:i64
# jsig TransactionResultEntityFactory__new_0 -> i64
fn TransactionResultEntityFactory__new_0 ()
    returning i64
    (TransactionResultEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransactionResultEntityFactory) (deref jsize_TransactionResultEntityFactory))
    (TransactionResultEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionResultEntityFactory__m_getTransactionResultEntityInstance_0 i64 -> i64
fn TransactionResultEntityFactory__m_getTransactionResultEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (TransactionResultEntity__new_0)

