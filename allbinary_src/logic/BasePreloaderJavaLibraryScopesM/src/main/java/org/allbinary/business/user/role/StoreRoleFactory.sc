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
# jpackage org.allbinary.business.user.role
# jclass StoreRoleFactory extends Object
# jfield StoreRoleFactory roles subscriberRoles wholesaleRoles
global StoreRoleFactory__sinit = 0:i64
global StoreRoleFactory__sv_instance = 0:i64
# jsig StoreRoleFactory__sget_instance -> i64
fn StoreRoleFactory__sget_instance ()
    returning i64
    (StoreRoleFactory__clinit)
    return (deref StoreRoleFactory__sv_instance)
# jsig StoreRoleFactory__sset_instance i64 -> i64
fn StoreRoleFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreRoleFactory__clinit)
    StoreRoleFactory__sv_instance = v
    return v
# jsig StoreRoleFactory__clinit -> i64
fn StoreRoleFactory__clinit ()
    returning i64
    if ((deref StoreRoleFactory__sinit) != 0:i64)
        return 0:i64
    StoreRoleFactory__sinit = 1:i64
    (Object__clinit)
    StoreRoleFactory__sv_instance = (StoreRoleFactory__new_0)
    return 0:i64
# jsig StoreRoleFactory__initFields i64 -> i64
fn StoreRoleFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StoreRoleFactory__uset_roles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreRoleFactory__uset_subscriberRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreRoleFactory__uset_wholesaleRoles this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreRoleFactory__s_getInstance_0 -> i64
fn StoreRoleFactory__s_getInstance_0 ()
    returning i64
    (StoreRoleFactory__clinit)
    return (StoreRoleFactory__sget_instance)
# jsig StoreRoleFactory__init_0 i64 -> i64
fn StoreRoleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreRoleFactory__initFields this)
    local l_basicUserRoleFactory : i64 = (BasicUserRoleFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (StoreRoleFactory__uget_roles this) (jgetf_CUSTOMER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (StoreRoleFactory__uget_roles this) (jgetf_SUBSCRIBERCUSTOMER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (StoreRoleFactory__uget_roles this) (jgetf_WHOLESALECUSTOMER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (StoreRoleFactory__uget_subscriberRoles this) (jgetf_SUBSCRIBERCUSTOMER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hU (StoreRoleFactory__uget_wholesaleRoles this) (jgetf_WHOLESALECUSTOMER (deref l_basicUserRoleFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreRoleFactory__new_0 -> i64
fn StoreRoleFactory__new_0 ()
    returning i64
    (StoreRoleFactory__clinit)
    local this : i64 = (jnew (deref jcid_StoreRoleFactory) (deref jsize_StoreRoleFactory))
    (StoreRoleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreRoleFactory__m_getRoles_0 i64 -> i64
fn StoreRoleFactory__m_getRoles_0 (this)
    returning i64
    let this = (jI this)
    return (StoreRoleFactory__uget_roles this)
# jsig StoreRoleFactory__m_getSubscriberRoles_0 i64 -> i64
fn StoreRoleFactory__m_getSubscriberRoles_0 (this)
    returning i64
    let this = (jI this)
    return (StoreRoleFactory__uget_subscriberRoles this)
# jsig StoreRoleFactory__m_getWholesaleRoles_0 i64 -> i64
fn StoreRoleFactory__m_getWholesaleRoles_0 (this)
    returning i64
    let this = (jI this)
    return (StoreRoleFactory__uget_wholesaleRoles this)

