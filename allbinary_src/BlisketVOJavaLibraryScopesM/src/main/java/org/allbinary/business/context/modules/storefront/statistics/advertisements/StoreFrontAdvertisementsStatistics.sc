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
# jpackage org.allbinary.business.context.modules.storefront.statistics.advertisements
# jclass StoreFrontAdvertisementsStatistics extends Object implements StoreFrontAdvertisementsStatisticsInterface
global StoreFrontAdvertisementsStatistics__sinit = 0:i64
# jsig StoreFrontAdvertisementsStatistics__clinit -> i64
fn StoreFrontAdvertisementsStatistics__clinit ()
    returning i64
    if ((deref StoreFrontAdvertisementsStatistics__sinit) != 0:i64)
        return 0:i64
    StoreFrontAdvertisementsStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontAdvertisementsStatistics__initFields i64 -> i64
fn StoreFrontAdvertisementsStatistics__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontAdvertisementsStatistics__init_1 i64 i64 -> i64
fn StoreFrontAdvertisementsStatistics__init_1 (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontAdvertisementsStatistics__initFields this)
    return 0:i64
# jsig StoreFrontAdvertisementsStatistics__new_1 i64 -> i64
fn StoreFrontAdvertisementsStatistics__new_1 (p_storeFrontInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (StoreFrontAdvertisementsStatistics__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontAdvertisementsStatistics) (deref jsize_StoreFrontAdvertisementsStatistics))
    (StoreFrontAdvertisementsStatistics__init_1 (deref this) p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontAdvertisementsStatistics__m_toHashMap_0 i64 -> i64
fn StoreFrontAdvertisementsStatistics__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig StoreFrontAdvertisementsStatistics__m_toVector_0 i64 -> i64
fn StoreFrontAdvertisementsStatistics__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontAdvertisementsStatistics__m_getKey_0 i64 -> i64
fn StoreFrontAdvertisementsStatistics__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

