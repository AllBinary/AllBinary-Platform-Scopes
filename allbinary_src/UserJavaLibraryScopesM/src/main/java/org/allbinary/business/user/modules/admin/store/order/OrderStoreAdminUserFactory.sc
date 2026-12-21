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
# jpackage org.allbinary.business.user.modules.admin.store.order
# jclass OrderStoreAdminUserFactory extends Object implements UserFactoryInterface
global OrderStoreAdminUserFactory__sinit = 0:i64
# jsig OrderStoreAdminUserFactory__clinit -> i64
fn OrderStoreAdminUserFactory__clinit ()
    returning i64
    if ((deref OrderStoreAdminUserFactory__sinit) != 0:i64)
        return 0:i64
    OrderStoreAdminUserFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OrderStoreAdminUserFactory__initFields i64 -> i64
fn OrderStoreAdminUserFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrderStoreAdminUserFactory__init_0 i64 -> i64
fn OrderStoreAdminUserFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrderStoreAdminUserFactory__initFields this)
    return 0:i64
# jsig OrderStoreAdminUserFactory__new_0 -> i64
fn OrderStoreAdminUserFactory__new_0 ()
    returning i64
    (OrderStoreAdminUserFactory__clinit)
    local this : i64 = (jnew (deref jcid_OrderStoreAdminUserFactory) (deref jsize_OrderStoreAdminUserFactory))
    (OrderStoreAdminUserFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrderStoreAdminUserFactory__m_getInstance_0 i64 -> i64
fn OrderStoreAdminUserFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (OrderStoreAdminUser__new_0)
# jsig OrderStoreAdminUserFactory__m_getInstance_1__pO__xHashMap i64 i64 -> i64
fn OrderStoreAdminUserFactory__m_getInstance_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    return (OrderStoreAdminUser__new_1 (deref l_hashMap))

