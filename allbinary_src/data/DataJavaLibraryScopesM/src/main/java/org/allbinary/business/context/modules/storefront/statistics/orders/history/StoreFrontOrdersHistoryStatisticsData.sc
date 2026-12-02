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
# jpackage org.allbinary.business.context.modules.storefront.statistics.orders.history
# jclass StoreFrontOrdersHistoryStatisticsData extends Object
# jfield StoreFrontOrdersHistoryStatisticsData NAME NUMBEROFORDERS SUBTOTAL SHIPPINGCOST TAXES TOTAL
global StoreFrontOrdersHistoryStatisticsData__sinit = 0:i64
global StoreFrontOrdersHistoryStatisticsData__sv_instance = 0:i64
# jsig StoreFrontOrdersHistoryStatisticsData__sget_instance -> i64
fn StoreFrontOrdersHistoryStatisticsData__sget_instance ()
    returning i64
    (StoreFrontOrdersHistoryStatisticsData__clinit)
    return (deref StoreFrontOrdersHistoryStatisticsData__sv_instance)
# jsig StoreFrontOrdersHistoryStatisticsData__sset_instance i64 -> i64
fn StoreFrontOrdersHistoryStatisticsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (StoreFrontOrdersHistoryStatisticsData__clinit)
    StoreFrontOrdersHistoryStatisticsData__sv_instance = v
    return v
# jsig StoreFrontOrdersHistoryStatisticsData__clinit -> i64
fn StoreFrontOrdersHistoryStatisticsData__clinit ()
    returning i64
    if ((deref StoreFrontOrdersHistoryStatisticsData__sinit) != 0:i64)
        return 0:i64
    StoreFrontOrdersHistoryStatisticsData__sinit = 1:i64
    (Object__clinit)
    StoreFrontOrdersHistoryStatisticsData__sv_instance = (StoreFrontOrdersHistoryStatisticsData__new_0)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatisticsData__initFields i64 -> i64
fn StoreFrontOrdersHistoryStatisticsData__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFrontOrdersHistoryStatisticsData__uset_NAME this (jr_str "STOREFRONT_ORDERS_HISTORY_STATISTICS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsData__uset_NUMBEROFORDERS this (jr_str "STOREFRONT_ORDERS_HISTORY_STATISTICS_NUMBER_OF_ORDERS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsData__uset_SUBTOTAL this (jr_str "STOREFRONT_ORDERS_HISTORY_STATISTICS_SUBTOTAL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsData__uset_SHIPPINGCOST this (jr_str "STOREFRONT_ORDERS_HISTORY_STATISTICS_SHIPPINGCOST"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsData__uset_TAXES this (jr_str "STOREFRONT_ORDERS_HISTORY_STATISTICS_TAXES"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsData__uset_TOTAL this (jr_str "STOREFRONT_ORDERS_HISTORY_STATISTICS_TOTAL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontOrdersHistoryStatisticsData__s_getInstance_0 -> i64
fn StoreFrontOrdersHistoryStatisticsData__s_getInstance_0 ()
    returning i64
    (StoreFrontOrdersHistoryStatisticsData__clinit)
    return (StoreFrontOrdersHistoryStatisticsData__sget_instance)
# jsig StoreFrontOrdersHistoryStatisticsData__init_0 i64 -> i64
fn StoreFrontOrdersHistoryStatisticsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsData__initFields this)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatisticsData__new_0 -> i64
fn StoreFrontOrdersHistoryStatisticsData__new_0 ()
    returning i64
    (StoreFrontOrdersHistoryStatisticsData__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontOrdersHistoryStatisticsData) (deref jsize_StoreFrontOrdersHistoryStatisticsData))
    (StoreFrontOrdersHistoryStatisticsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

