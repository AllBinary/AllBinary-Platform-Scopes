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
# jclass TransactionTypeFactory extends Object
# jfield TransactionTypeFactory SALE CREDIT AUTHORIZATION DELAYEDCAPTURE VOID INQUIRY
global TransactionTypeFactory__sinit = 0:i64
global TransactionTypeFactory__sv_instance = 0:i64
# jsig TransactionTypeFactory__sget_instance -> i64
fn TransactionTypeFactory__sget_instance ()
    returning i64
    (TransactionTypeFactory__clinit)
    return (deref TransactionTypeFactory__sv_instance)
# jsig TransactionTypeFactory__sset_instance i64 -> i64
fn TransactionTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransactionTypeFactory__clinit)
    TransactionTypeFactory__sv_instance = v
    return v
# jsig TransactionTypeFactory__clinit -> i64
fn TransactionTypeFactory__clinit ()
    returning i64
    if ((deref TransactionTypeFactory__sinit) != 0:i64)
        return 0:i64
    TransactionTypeFactory__sinit = 1:i64
    (Object__clinit)
    TransactionTypeFactory__sv_instance = (TransactionTypeFactory__new_0)
    return 0:i64
# jsig TransactionTypeFactory__initFields i64 -> i64
fn TransactionTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TransactionTypeFactory__uset_SALE this (TransactionType__new_1 (jr_str "Sale")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionTypeFactory__uset_CREDIT this (TransactionType__new_1 (jr_str "Credit")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionTypeFactory__uset_AUTHORIZATION this (TransactionType__new_1 (jr_str "Authorization")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionTypeFactory__uset_DELAYEDCAPTURE this (TransactionType__new_1 (jr_str "Delayed Capture")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionTypeFactory__uset_VOID this (TransactionType__new_1 (jr_str "Void")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransactionTypeFactory__uset_INQUIRY this (TransactionType__new_1 (jr_str "Inquiry")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransactionTypeFactory__init_0 i64 -> i64
fn TransactionTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TransactionTypeFactory__initFields this)
# jsig TransactionTypeFactory__new_0 -> i64
fn TransactionTypeFactory__new_0 ()
    returning i64
    (TransactionTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransactionTypeFactory) (deref jsize_TransactionTypeFactory))
    (TransactionTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransactionTypeFactory__s_getInstance_0 -> i64
fn TransactionTypeFactory__s_getInstance_0 ()
    returning i64
    (TransactionTypeFactory__clinit)
    return (TransactionTypeFactory__sget_instance)

