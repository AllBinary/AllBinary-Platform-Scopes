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
# jclass RealTimeStoreFrontStatisticsView extends Object implements DomNodeInterface
# jfield RealTimeStoreFrontStatisticsView storeFrontStatisticsInterface userRole
global RealTimeStoreFrontStatisticsView__sinit = 0:i64
# jsig RealTimeStoreFrontStatisticsView__clinit -> i64
fn RealTimeStoreFrontStatisticsView__clinit ()
    returning i64
    if ((deref RealTimeStoreFrontStatisticsView__sinit) != 0:i64)
        return 0:i64
    RealTimeStoreFrontStatisticsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RealTimeStoreFrontStatisticsView__initFields i64 -> i64
fn RealTimeStoreFrontStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RealTimeStoreFrontStatisticsView__init_2 i64 i64 i64 -> i64
fn RealTimeStoreFrontStatisticsView__init_2 (this p_storeFrontStatisticsInterface p_userRole)
    returning i64
    let this = (jI this)
    let p_storeFrontStatisticsInterface = (jI p_storeFrontStatisticsInterface)
    let p_userRole = (jI p_userRole)
    local l_storeFrontStatisticsInterface : i64 = p_storeFrontStatisticsInterface
    local l_userRole : i64 = p_userRole
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RealTimeStoreFrontStatisticsView__initFields this)
    (RealTimeStoreFrontStatisticsView__uset_storeFrontStatisticsInterface this (deref l_storeFrontStatisticsInterface))
    (RealTimeStoreFrontStatisticsView__uset_userRole this (deref l_userRole))
    return 0:i64
# jsig RealTimeStoreFrontStatisticsView__new_2 i64 i64 -> i64
fn RealTimeStoreFrontStatisticsView__new_2 (p_storeFrontStatisticsInterface p_userRole)
    returning i64
    let p_storeFrontStatisticsInterface = (jI p_storeFrontStatisticsInterface)
    let p_userRole = (jI p_userRole)
    (RealTimeStoreFrontStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_RealTimeStoreFrontStatisticsView) (deref jsize_RealTimeStoreFrontStatisticsView))
    (RealTimeStoreFrontStatisticsView__init_2 (deref this) p_storeFrontStatisticsInterface p_userRole)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RealTimeStoreFrontStatisticsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn RealTimeStoreFrontStatisticsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (jm_createElement_1__hS (deref l_document) (jgetf_NAME (StoreFrontStatisticsData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontAdvertisementsStatisticsInterface : i64 = (jm_getAdvertisements_0 (RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontAdvertisementsStatisticsDomNodeInterface : i64 = (StoreFrontAdvertisementsStatisticsView__new_1 (deref l_storeFrontAdvertisementsStatisticsInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_storeFrontAdvertisementsStatisticsDomNodeInterface) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontInventoryStatisticsInterface : i64 = (jm_getInventory_0 (RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontInventoryStatisticsDomNodeInterface : i64 = (StoreFrontInventoryStatisticsView__new_1 (deref l_storeFrontInventoryStatisticsInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_storeFrontInventoryStatisticsDomNodeInterface) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontOrdersHistoryStatisticsInterface : i64 = (jm_getOrders_0 (RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_storeFrontOrdersHistoryStatisticsDomNodeInterface : i64 = (StoreFrontOrdersHistoryStatisticsView__new_1 (deref l_storeFrontOrdersHistoryStatisticsInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_storeFrontOrdersHistoryStatisticsDomNodeInterface) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((RealTimeStoreFrontStatisticsView__uget_userRole this) == (jgetf_ADMINISTRATOR (UserRoleFactory__s_getInstance_0)))))
        local l_storeFrontUsersStatisticsInterface : i64 = (jm_getUsers_0 (RealTimeStoreFrontStatisticsView__uget_storeFrontStatisticsInterface this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_storeFrontUsersStatisticsDomNodeInterface : i64 = (StoreFrontUsersStatisticsView__new_1 (deref l_storeFrontUsersStatisticsInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_storeFrontUsersStatisticsDomNodeInterface) (deref l_document)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_node)

