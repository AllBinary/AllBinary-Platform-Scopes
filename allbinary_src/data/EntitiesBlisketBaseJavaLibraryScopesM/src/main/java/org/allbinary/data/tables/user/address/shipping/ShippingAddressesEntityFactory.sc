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
# jpackage org.allbinary.data.tables.user.address.shipping
# jclass ShippingAddressesEntityFactory extends Object
# jfield ShippingAddressesEntityFactory logUtil
global ShippingAddressesEntityFactory__sinit = 0:i64
global ShippingAddressesEntityFactory__sv_instance = 0:i64
# jsig ShippingAddressesEntityFactory__sget_instance -> i64
fn ShippingAddressesEntityFactory__sget_instance ()
    returning i64
    (ShippingAddressesEntityFactory__clinit)
    return (deref ShippingAddressesEntityFactory__sv_instance)
# jsig ShippingAddressesEntityFactory__sset_instance i64 -> i64
fn ShippingAddressesEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShippingAddressesEntityFactory__clinit)
    ShippingAddressesEntityFactory__sv_instance = v
    return v
# jsig ShippingAddressesEntityFactory__clinit -> i64
fn ShippingAddressesEntityFactory__clinit ()
    returning i64
    if ((deref ShippingAddressesEntityFactory__sinit) != 0:i64)
        return 0:i64
    ShippingAddressesEntityFactory__sinit = 1:i64
    (Object__clinit)
    ShippingAddressesEntityFactory__sv_instance = (ShippingAddressesEntityFactory__new_0)
    return 0:i64
# jsig ShippingAddressesEntityFactory__initFields i64 -> i64
fn ShippingAddressesEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ShippingAddressesEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingAddressesEntityFactory__s_getInstance_0 -> i64
fn ShippingAddressesEntityFactory__s_getInstance_0 ()
    returning i64
    (ShippingAddressesEntityFactory__clinit)
    return (ShippingAddressesEntityFactory__sget_instance)
# jsig ShippingAddressesEntityFactory__init_0 i64 -> i64
fn ShippingAddressesEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingAddressesEntityFactory__initFields this)
    return 0:i64
# jsig ShippingAddressesEntityFactory__new_0 -> i64
fn ShippingAddressesEntityFactory__new_0 ()
    returning i64
    (ShippingAddressesEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShippingAddressesEntityFactory) (deref jsize_ShippingAddressesEntityFactory))
    (ShippingAddressesEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShippingAddressesEntityFactory__m_getInstance_1__pS i64 i64 -> i64
fn ShippingAddressesEntityFactory__m_getInstance_1__pS (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    loop ()
        return (ShippingAddressesEntity__new_1 (deref l_userName))

