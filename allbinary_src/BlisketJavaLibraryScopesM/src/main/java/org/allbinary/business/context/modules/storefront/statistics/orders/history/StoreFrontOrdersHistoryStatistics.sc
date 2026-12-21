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
# jclass StoreFrontOrdersHistoryStatistics extends Object implements StoreFrontOrdersHistoryStatisticsInterface
# jfield StoreFrontOrdersHistoryStatistics numberOfOrdersLong subTotalMoney shippingCostMoney taxesMoney totalMoney
global StoreFrontOrdersHistoryStatistics__sinit = 0:i64
# jsig StoreFrontOrdersHistoryStatistics__clinit -> i64
fn StoreFrontOrdersHistoryStatistics__clinit ()
    returning i64
    if ((deref StoreFrontOrdersHistoryStatistics__sinit) != 0:i64)
        return 0:i64
    StoreFrontOrdersHistoryStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatistics__initFields i64 -> i64
fn StoreFrontOrdersHistoryStatistics__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatistics__init_1 i64 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__init_1 (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatistics__initFields this)
    (StoreFrontOrdersHistoryStatistics__uset_subTotalMoney this (Money__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatistics__uset_shippingCostMoney this (Money__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatistics__uset_taxesMoney this (Money__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatistics__uset_totalMoney this (Money__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHistoryEntityInterface : i64 = (OrderHistoryEntityFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_orderHistoryInterfaceVector : i64 = (jm_getStoreOrders_1__hO__xStoreFrontInterface (deref l_orderHistoryEntityInterface) (deref l_storeFrontInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_numberOfOrders : i64 = 0:i64
    local l_orderHistoryInterface : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_orderHistoryInterfaceVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N71042 : bool = true
    loop ()
        if (not (deref jfirst_N71042))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71042 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_orderHistoryInterface = (jm_get_1__hI (deref l_orderHistoryInterfaceVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_numberOfOrders = (jladd (deref l_numberOfOrders) 1:i64)
        (jm_add_1__hU (StoreFrontOrdersHistoryStatistics__uget_subTotalMoney this) (jm_getSubTotal_0 (deref l_orderHistoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (StoreFrontOrdersHistoryStatistics__uget_shippingCostMoney this) (jm_getShippingCost_0 (deref l_orderHistoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (StoreFrontOrdersHistoryStatistics__uget_taxesMoney this) (jm_getTaxes_0 (deref l_orderHistoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hU (StoreFrontOrdersHistoryStatistics__uget_totalMoney this) (jm_getTotal_0 (deref l_orderHistoryInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatistics__uset_numberOfOrdersLong this (Long__new_1 (deref l_numberOfOrders)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontOrdersHistoryStatistics__new_1 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__new_1 (p_storeFrontInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (StoreFrontOrdersHistoryStatistics__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontOrdersHistoryStatistics) (deref jsize_StoreFrontOrdersHistoryStatistics))
    (StoreFrontOrdersHistoryStatistics__init_1 (deref this) p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontOrdersHistoryStatistics__m_getNumberOfOrders_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_getNumberOfOrders_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontOrdersHistoryStatistics__uget_numberOfOrdersLong this)
# jsig StoreFrontOrdersHistoryStatistics__m_getSubTotal_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_getSubTotal_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontOrdersHistoryStatistics__uget_subTotalMoney this)
# jsig StoreFrontOrdersHistoryStatistics__m_getShippingCost_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_getShippingCost_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontOrdersHistoryStatistics__uget_shippingCostMoney this)
# jsig StoreFrontOrdersHistoryStatistics__m_getTaxes_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_getTaxes_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontOrdersHistoryStatistics__uget_taxesMoney this)
# jsig StoreFrontOrdersHistoryStatistics__m_getTotal_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontOrdersHistoryStatistics__uget_totalMoney this)
# jsig StoreFrontOrdersHistoryStatistics__m_toHashMap_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontOrdersHistoryStatisticsData : i64 = (StoreFrontOrdersHistoryStatisticsData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NUMBEROFORDERS (deref l_storeFrontOrdersHistoryStatisticsData)) (jm_toString_0 (jm_getNumberOfOrders_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SUBTOTAL (deref l_storeFrontOrdersHistoryStatisticsData)) (jm_toString_0 (jm_getSubTotal_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_SHIPPINGCOST (deref l_storeFrontOrdersHistoryStatisticsData)) (jm_toString_0 (jm_getShippingCost_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_TAXES (deref l_storeFrontOrdersHistoryStatisticsData)) (jm_toString_0 (jm_getTaxes_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_TOTAL (deref l_storeFrontOrdersHistoryStatisticsData)) (jm_toString_0 (jm_getTotal_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig StoreFrontOrdersHistoryStatistics__m_toVector_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatistics__m_getKey_0 i64 -> i64
fn StoreFrontOrdersHistoryStatistics__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

