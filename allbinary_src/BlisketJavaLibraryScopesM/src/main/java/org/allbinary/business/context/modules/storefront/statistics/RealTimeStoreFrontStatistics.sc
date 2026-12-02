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
# jpackage org.allbinary.business.context.modules.storefront.statistics
# jclass RealTimeStoreFrontStatistics extends Object implements StoreFrontStatisticsInterface
# jfield RealTimeStoreFrontStatistics storeFrontAdvertisementsStatisticsInterface storeFrontUsersStatisticsInterface storeFrontInventoryStatisticsInterface storeFrontOrderHistoryStatisticsInterface
global RealTimeStoreFrontStatistics__sinit = 0:i64
# jsig RealTimeStoreFrontStatistics__clinit -> i64
fn RealTimeStoreFrontStatistics__clinit ()
    returning i64
    if ((deref RealTimeStoreFrontStatistics__sinit) != 0:i64)
        return 0:i64
    RealTimeStoreFrontStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RealTimeStoreFrontStatistics__initFields i64 -> i64
fn RealTimeStoreFrontStatistics__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RealTimeStoreFrontStatistics__init_1 i64 i64 -> i64
fn RealTimeStoreFrontStatistics__init_1 (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RealTimeStoreFrontStatistics__initFields this)
    (RealTimeStoreFrontStatistics__uset_storeFrontAdvertisementsStatisticsInterface this (StoreFrontAdvertisementsStatistics__new_1 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RealTimeStoreFrontStatistics__uset_storeFrontUsersStatisticsInterface this (StoreFrontUsersStatistics__new_1 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RealTimeStoreFrontStatistics__uset_storeFrontInventoryStatisticsInterface this (StoreFrontInventoryStatistics__new_1 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RealTimeStoreFrontStatistics__uset_storeFrontOrderHistoryStatisticsInterface this (StoreFrontOrdersHistoryStatistics__new_1 (deref l_storeFrontInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RealTimeStoreFrontStatistics__new_1 i64 -> i64
fn RealTimeStoreFrontStatistics__new_1 (p_storeFrontInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (RealTimeStoreFrontStatistics__clinit)
    local this : i64 = (jnew (deref jcid_RealTimeStoreFrontStatistics) (deref jsize_RealTimeStoreFrontStatistics))
    (RealTimeStoreFrontStatistics__init_1 (deref this) p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RealTimeStoreFrontStatistics__m_getAdvertisements_0 i64 -> i64
fn RealTimeStoreFrontStatistics__m_getAdvertisements_0 (this)
    returning i64
    let this = (jI this)
    return (RealTimeStoreFrontStatistics__uget_storeFrontAdvertisementsStatisticsInterface this)
# jsig RealTimeStoreFrontStatistics__m_getUsers_0 i64 -> i64
fn RealTimeStoreFrontStatistics__m_getUsers_0 (this)
    returning i64
    let this = (jI this)
    return (RealTimeStoreFrontStatistics__uget_storeFrontUsersStatisticsInterface this)
# jsig RealTimeStoreFrontStatistics__m_getInventory_0 i64 -> i64
fn RealTimeStoreFrontStatistics__m_getInventory_0 (this)
    returning i64
    let this = (jI this)
    return (RealTimeStoreFrontStatistics__uget_storeFrontInventoryStatisticsInterface this)
# jsig RealTimeStoreFrontStatistics__m_getOrders_0 i64 -> i64
fn RealTimeStoreFrontStatistics__m_getOrders_0 (this)
    returning i64
    let this = (jI this)
    return (RealTimeStoreFrontStatistics__uget_storeFrontOrderHistoryStatisticsInterface this)

