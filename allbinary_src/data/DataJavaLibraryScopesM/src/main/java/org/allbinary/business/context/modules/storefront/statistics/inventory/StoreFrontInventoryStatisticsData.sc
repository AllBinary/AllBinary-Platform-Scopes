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
# jpackage org.allbinary.business.context.modules.storefront.statistics.inventory
# jclass StoreFrontInventoryStatisticsData extends Object
# jfield StoreFrontInventoryStatisticsData NAME NUMBEROFITEMS TOTALVALUE
global StoreFrontInventoryStatisticsData__sinit = 0:i64
global StoreFrontInventoryStatisticsData__sv_instance = 0:i64
# jsig StoreFrontInventoryStatisticsData__sget_instance -> i64
fn StoreFrontInventoryStatisticsData__sget_instance ()
    returning i64
    (StoreFrontInventoryStatisticsData__clinit)
    return (deref StoreFrontInventoryStatisticsData__sv_instance)
# jsig StoreFrontInventoryStatisticsData__sset_instance i64 -> i64
fn StoreFrontInventoryStatisticsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontInventoryStatisticsData__clinit)
    StoreFrontInventoryStatisticsData__sv_instance = v
    return v
# jsig StoreFrontInventoryStatisticsData__clinit -> i64
fn StoreFrontInventoryStatisticsData__clinit ()
    returning i64
    if ((deref StoreFrontInventoryStatisticsData__sinit) != 0:i64)
        return 0:i64
    StoreFrontInventoryStatisticsData__sinit = 1:i64
    (Object__clinit)
    StoreFrontInventoryStatisticsData__sv_instance = (StoreFrontInventoryStatisticsData__new_0)
    return 0:i64
# jsig StoreFrontInventoryStatisticsData__initFields i64 -> i64
fn StoreFrontInventoryStatisticsData__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontInventoryStatisticsData__uset_NAME this (jr_str "STOREFRONT_INVENTORY_STATISTICS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontInventoryStatisticsData__uset_NUMBEROFITEMS this (jr_str "STOREFRONT_INVENTORY_STATISTICS_NUMBER_OF_ITEMS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontInventoryStatisticsData__uset_TOTALVALUE this (jr_str "STOREFRONT_INVENTORY_STATISTICS_TOTAL_VALUE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontInventoryStatisticsData__s_getInstance_0 -> i64
fn StoreFrontInventoryStatisticsData__s_getInstance_0 ()
    returning i64
    (StoreFrontInventoryStatisticsData__clinit)
    return (StoreFrontInventoryStatisticsData__sget_instance)
# jsig StoreFrontInventoryStatisticsData__init_0 i64 -> i64
fn StoreFrontInventoryStatisticsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontInventoryStatisticsData__initFields this)
    return 0:i64
# jsig StoreFrontInventoryStatisticsData__new_0 -> i64
fn StoreFrontInventoryStatisticsData__new_0 ()
    returning i64
    (StoreFrontInventoryStatisticsData__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontInventoryStatisticsData) (deref jsize_StoreFrontInventoryStatisticsData))
    (StoreFrontInventoryStatisticsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

