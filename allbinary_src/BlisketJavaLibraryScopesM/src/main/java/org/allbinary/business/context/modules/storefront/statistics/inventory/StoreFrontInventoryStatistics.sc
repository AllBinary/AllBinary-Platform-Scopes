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
# jclass StoreFrontInventoryStatistics extends Object implements StoreFrontInventoryStatisticsInterface
# jfield StoreFrontInventoryStatistics totalNumberOfItems totalInventorySaleValueMoney
global StoreFrontInventoryStatistics__sinit = 0:i64
# jsig StoreFrontInventoryStatistics__clinit -> i64
fn StoreFrontInventoryStatistics__clinit ()
    returning i64
    if ((deref StoreFrontInventoryStatistics__sinit) != 0:i64)
        return 0:i64
    StoreFrontInventoryStatistics__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontInventoryStatistics__initFields i64 -> i64
fn StoreFrontInventoryStatistics__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontInventoryStatistics__init_1 i64 i64 -> i64
fn StoreFrontInventoryStatistics__init_1 (this p_storeFrontInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontInventoryStatistics__initFields this)
    (StoreFrontInventoryStatistics__uset_totalInventorySaleValueMoney this (Money__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_inventoryEntityInterface : i64 = (jm_getInventoryEntityInstance_0 (InventoryEntityFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_itemVector : i64 = (jm_getItems_1__hO__xStoreFrontInterface (deref l_inventoryEntityInterface) (deref l_storeFrontInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_itemVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69906 : bool = true
    loop ()
        if (not (deref jfirst_N69906))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69906 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_itemInterface : i64 = (jm_get_1__hI (deref l_itemVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_numberInStock : i64 = (jm_intValue_0 (Integer__s_valueOf_1__hU (jm_getNumber_0 (deref l_itemInterface))))
        if ((deref jexc) != 0:i64)
            break;
        (StoreFrontInventoryStatistics__uset_totalNumberOfItems this (jladd (StoreFrontInventoryStatistics__uget_totalNumberOfItems this) (deref l_numberInStock)))
        local l_itemPriceMoney : i64 = (jm_getPrice_0 (deref l_itemInterface))
        if ((deref jexc) != 0:i64)
            break;
        (jm_multiply_1__hI (deref l_itemPriceMoney) (deref l_numberInStock))
        if ((deref jexc) != 0:i64)
            break;
        (jm_add_1__hS (StoreFrontInventoryStatistics__uget_totalInventorySaleValueMoney this) (jm_toString_0 (deref l_itemPriceMoney)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFrontInventoryStatistics__new_1 i64 -> i64
fn StoreFrontInventoryStatistics__new_1 (p_storeFrontInterface)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    (StoreFrontInventoryStatistics__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontInventoryStatistics) (deref jsize_StoreFrontInventoryStatistics))
    (StoreFrontInventoryStatistics__init_1 (deref this) p_storeFrontInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontInventoryStatistics__m_getNumber_0 i64 -> i64
fn StoreFrontInventoryStatistics__m_getNumber_0 (this)
    returning i64
    let this = (jI this)
    return (Long__new_1 (StoreFrontInventoryStatistics__uget_totalNumberOfItems this))
# jsig StoreFrontInventoryStatistics__m_getTotal_0 i64 -> i64
fn StoreFrontInventoryStatistics__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (StoreFrontInventoryStatistics__uget_totalInventorySaleValueMoney this)
# jsig StoreFrontInventoryStatistics__m_toHashMap_0 i64 -> i64
fn StoreFrontInventoryStatistics__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NUMBEROFITEMS (StoreFrontInventoryStatisticsData__s_getInstance_0)) (jm_toString_0 (jm_getNumber_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_TOTALVALUE (StoreFrontInventoryStatisticsData__s_getInstance_0)) (jm_toString_0 (jm_getTotal_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig StoreFrontInventoryStatistics__m_toVector_0 i64 -> i64
fn StoreFrontInventoryStatistics__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontInventoryStatistics__m_getKey_0 i64 -> i64
fn StoreFrontInventoryStatistics__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

