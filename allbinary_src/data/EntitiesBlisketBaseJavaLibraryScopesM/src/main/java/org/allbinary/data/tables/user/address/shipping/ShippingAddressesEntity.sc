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
# jclass ShippingAddressesEntity extends StreetAddressesEntity
# jfield ShippingAddressesEntity TABLENAME
global ShippingAddressesEntity__sinit = 0:i64
# jsig ShippingAddressesEntity__clinit -> i64
fn ShippingAddressesEntity__clinit ()
    returning i64
    if ((deref ShippingAddressesEntity__sinit) != 0:i64)
        return 0:i64
    ShippingAddressesEntity__sinit = 1:i64
    (StreetAddressesEntity__clinit)
    return 0:i64
# jsig ShippingAddressesEntity__initFields i64 -> i64
fn ShippingAddressesEntity__initFields (this)
    returning i64
    let this = (jI this)
    (ShippingAddressesEntity__uset_TABLENAME this (jr_str "shipping"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingAddressesEntity__init_1 i64 i64 -> i64
fn ShippingAddressesEntity__init_1 (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (StreetAddressesEntity__init_1 this (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShippingAddressesEntity__initFields this)
    (ShippingAddressesEntity__u_setTableName_1__hS this (ShippingAddressesEntity__uget_TABLENAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShippingAddressesEntity__new_1 i64 -> i64
fn ShippingAddressesEntity__new_1 (p_userName)
    returning i64
    let p_userName = (jI p_userName)
    (ShippingAddressesEntity__clinit)
    local this : i64 = (jnew (deref jcid_ShippingAddressesEntity) (deref jsize_ShippingAddressesEntity))
    (ShippingAddressesEntity__init_1 (deref this) p_userName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

