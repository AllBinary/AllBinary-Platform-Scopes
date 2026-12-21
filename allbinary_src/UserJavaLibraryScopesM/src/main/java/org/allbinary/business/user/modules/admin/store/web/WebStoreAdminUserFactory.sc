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
# jpackage org.allbinary.business.user.modules.admin.store.web
# jclass WebStoreAdminUserFactory extends Object implements UserFactoryInterface
global WebStoreAdminUserFactory__sinit = 0:i64
# jsig WebStoreAdminUserFactory__clinit -> i64
fn WebStoreAdminUserFactory__clinit ()
    returning i64
    if ((deref WebStoreAdminUserFactory__sinit) != 0:i64)
        return 0:i64
    WebStoreAdminUserFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig WebStoreAdminUserFactory__initFields i64 -> i64
fn WebStoreAdminUserFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WebStoreAdminUserFactory__init_0 i64 -> i64
fn WebStoreAdminUserFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WebStoreAdminUserFactory__initFields this)
    return 0:i64
# jsig WebStoreAdminUserFactory__new_0 -> i64
fn WebStoreAdminUserFactory__new_0 ()
    returning i64
    (WebStoreAdminUserFactory__clinit)
    local this : i64 = (jnew (deref jcid_WebStoreAdminUserFactory) (deref jsize_WebStoreAdminUserFactory))
    (WebStoreAdminUserFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WebStoreAdminUserFactory__m_getInstance_0 i64 -> i64
fn WebStoreAdminUserFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (WebStoreAdminUser__new_0)
# jsig WebStoreAdminUserFactory__m_getInstance_1__pO__xHashMap i64 i64 -> i64
fn WebStoreAdminUserFactory__m_getInstance_1__pO__xHashMap (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    return (WebStoreAdminUser__new_1 (deref l_hashMap))

