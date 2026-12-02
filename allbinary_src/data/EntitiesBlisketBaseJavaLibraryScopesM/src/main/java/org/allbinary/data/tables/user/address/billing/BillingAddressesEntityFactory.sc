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
# jpackage org.allbinary.data.tables.user.address.billing
# jclass BillingAddressesEntityFactory extends Object
# jfield BillingAddressesEntityFactory logUtil
global BillingAddressesEntityFactory__sinit = 0:i64
global BillingAddressesEntityFactory__sv_instance = 0:i64
# jsig BillingAddressesEntityFactory__sget_instance -> i64
fn BillingAddressesEntityFactory__sget_instance ()
    returning i64
    (BillingAddressesEntityFactory__clinit)
    return (deref BillingAddressesEntityFactory__sv_instance)
# jsig BillingAddressesEntityFactory__sset_instance i64 -> i64
fn BillingAddressesEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BillingAddressesEntityFactory__clinit)
    BillingAddressesEntityFactory__sv_instance = v
    return v
# jsig BillingAddressesEntityFactory__clinit -> i64
fn BillingAddressesEntityFactory__clinit ()
    returning i64
    if ((deref BillingAddressesEntityFactory__sinit) != 0:i64)
        return 0:i64
    BillingAddressesEntityFactory__sinit = 1:i64
    (Object__clinit)
    BillingAddressesEntityFactory__sv_instance = (BillingAddressesEntityFactory__new_0)
    return 0:i64
# jsig BillingAddressesEntityFactory__initFields i64 -> i64
fn BillingAddressesEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BillingAddressesEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressesEntityFactory__s_getInstance_0 -> i64
fn BillingAddressesEntityFactory__s_getInstance_0 ()
    returning i64
    (BillingAddressesEntityFactory__clinit)
    return (BillingAddressesEntityFactory__sget_instance)
# jsig BillingAddressesEntityFactory__init_0 i64 -> i64
fn BillingAddressesEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressesEntityFactory__initFields this)
    return 0:i64
# jsig BillingAddressesEntityFactory__new_0 -> i64
fn BillingAddressesEntityFactory__new_0 ()
    returning i64
    (BillingAddressesEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_BillingAddressesEntityFactory) (deref jsize_BillingAddressesEntityFactory))
    (BillingAddressesEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BillingAddressesEntityFactory__m_getInstance_1__pS i64 i64 -> i64
fn BillingAddressesEntityFactory__m_getInstance_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    loop ()
        return (BillingAddressesEntity__new_1 (deref l_userName))

