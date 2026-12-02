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
# jclass StoreFrontAdvertisementsStatisticsData extends Object
# jfield StoreFrontAdvertisementsStatisticsData NAME
global StoreFrontAdvertisementsStatisticsData__sinit = 0:i64
global StoreFrontAdvertisementsStatisticsData__sv_instance = 0:i64
# jsig StoreFrontAdvertisementsStatisticsData__sget_instance -> i64
fn StoreFrontAdvertisementsStatisticsData__sget_instance ()
    returning i64
    (StoreFrontAdvertisementsStatisticsData__clinit)
    return (deref StoreFrontAdvertisementsStatisticsData__sv_instance)
# jsig StoreFrontAdvertisementsStatisticsData__sset_instance i64 -> i64
fn StoreFrontAdvertisementsStatisticsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontAdvertisementsStatisticsData__clinit)
    StoreFrontAdvertisementsStatisticsData__sv_instance = v
    return v
# jsig StoreFrontAdvertisementsStatisticsData__clinit -> i64
fn StoreFrontAdvertisementsStatisticsData__clinit ()
    returning i64
    if ((deref StoreFrontAdvertisementsStatisticsData__sinit) != 0:i64)
        return 0:i64
    StoreFrontAdvertisementsStatisticsData__sinit = 1:i64
    (Object__clinit)
    StoreFrontAdvertisementsStatisticsData__sv_instance = (StoreFrontAdvertisementsStatisticsData__new_0)
    return 0:i64
# jsig StoreFrontAdvertisementsStatisticsData__initFields i64 -> i64
fn StoreFrontAdvertisementsStatisticsData__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontAdvertisementsStatisticsData__uset_NAME this (jr_str "STOREFRONT_ADVERTISEMENTS_STATISTICS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontAdvertisementsStatisticsData__s_getInstance_0 -> i64
fn StoreFrontAdvertisementsStatisticsData__s_getInstance_0 ()
    returning i64
    (StoreFrontAdvertisementsStatisticsData__clinit)
    return (StoreFrontAdvertisementsStatisticsData__sget_instance)
# jsig StoreFrontAdvertisementsStatisticsData__init_0 i64 -> i64
fn StoreFrontAdvertisementsStatisticsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontAdvertisementsStatisticsData__initFields this)
    return 0:i64
# jsig StoreFrontAdvertisementsStatisticsData__new_0 -> i64
fn StoreFrontAdvertisementsStatisticsData__new_0 ()
    returning i64
    (StoreFrontAdvertisementsStatisticsData__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontAdvertisementsStatisticsData) (deref jsize_StoreFrontAdvertisementsStatisticsData))
    (StoreFrontAdvertisementsStatisticsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

