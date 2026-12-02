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
# jpackage org.allbinary.data.tables.user.commerce.money.payment
# jclass PaymentEntityFactory extends Object
# jfield PaymentEntityFactory logUtil
global PaymentEntityFactory__sinit = 0:i64
global PaymentEntityFactory__sv_instance = 0:i64
# jsig PaymentEntityFactory__sget_instance -> i64
fn PaymentEntityFactory__sget_instance ()
    returning i64
    (PaymentEntityFactory__clinit)
    return (deref PaymentEntityFactory__sv_instance)
# jsig PaymentEntityFactory__sset_instance i64 -> i64
fn PaymentEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PaymentEntityFactory__clinit)
    PaymentEntityFactory__sv_instance = v
    return v
# jsig PaymentEntityFactory__clinit -> i64
fn PaymentEntityFactory__clinit ()
    returning i64
    if ((deref PaymentEntityFactory__sinit) != 0:i64)
        return 0:i64
    PaymentEntityFactory__sinit = 1:i64
    (Object__clinit)
    PaymentEntityFactory__sv_instance = (PaymentEntityFactory__new_0)
    return 0:i64
# jsig PaymentEntityFactory__initFields i64 -> i64
fn PaymentEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PaymentEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PaymentEntityFactory__s_getInstance_0 -> i64
fn PaymentEntityFactory__s_getInstance_0 ()
    returning i64
    (PaymentEntityFactory__clinit)
    return (PaymentEntityFactory__sget_instance)
# jsig PaymentEntityFactory__init_0 i64 -> i64
fn PaymentEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PaymentEntityFactory__initFields this)
    return 0:i64
# jsig PaymentEntityFactory__new_0 -> i64
fn PaymentEntityFactory__new_0 ()
    returning i64
    (PaymentEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaymentEntityFactory) (deref jsize_PaymentEntityFactory))
    (PaymentEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaymentEntityFactory__m_getPaymentEntityInstance_0 i64 -> i64
fn PaymentEntityFactory__m_getPaymentEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (PaymentEntity__new_0)

