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
# jclass BillingAddressesEntity extends StreetAddressesEntity
# jfield BillingAddressesEntity TABLENAME
global BillingAddressesEntity__sinit = 0:i64
# jsig BillingAddressesEntity__clinit -> i64
fn BillingAddressesEntity__clinit ()
    returning i64
    if ((deref BillingAddressesEntity__sinit) != 0:i64)
        return 0:i64
    BillingAddressesEntity__sinit = 1:i64
    (StreetAddressesEntity__clinit)
    return 0:i64
# jsig BillingAddressesEntity__initFields i64 -> i64
fn BillingAddressesEntity__initFields (this)
    returning i64
    let this = (jI this)
    (BillingAddressesEntity__uset_TABLENAME this (jr_str "billing"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressesEntity__init_1 i64 i64 -> i64
fn BillingAddressesEntity__init_1 (this p_userName)
    returning i64
    let this = (jI this)
    let p_userName = (jI p_userName)
    local l_userName : i64 = p_userName
    (StreetAddressesEntity__init_1 this (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BillingAddressesEntity__initFields this)
    (BillingAddressesEntity__u_setTableName_1__hS this (BillingAddressesEntity__uget_TABLENAME this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BillingAddressesEntity__new_1 i64 -> i64
fn BillingAddressesEntity__new_1 (p_userName)
    returning i64
    let p_userName = (jI p_userName)
    (BillingAddressesEntity__clinit)
    local this : i64 = (jnew (deref jcid_BillingAddressesEntity) (deref jsize_BillingAddressesEntity))
    (BillingAddressesEntity__init_1 (deref this) p_userName)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

