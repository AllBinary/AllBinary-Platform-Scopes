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
# jclass StoreFrontOrdersHistoryStatisticsView extends Object implements DomNodeInterface
# jfield StoreFrontOrdersHistoryStatisticsView storeFrontOrdersHistoryStatisticsInterface
global StoreFrontOrdersHistoryStatisticsView__sinit = 0:i64
# jsig StoreFrontOrdersHistoryStatisticsView__clinit -> i64
fn StoreFrontOrdersHistoryStatisticsView__clinit ()
    returning i64
    if ((deref StoreFrontOrdersHistoryStatisticsView__sinit) != 0:i64)
        return 0:i64
    StoreFrontOrdersHistoryStatisticsView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatisticsView__initFields i64 -> i64
fn StoreFrontOrdersHistoryStatisticsView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreFrontOrdersHistoryStatisticsView__init_1 i64 i64 -> i64
fn StoreFrontOrdersHistoryStatisticsView__init_1 (this p_storeFrontOrdersHistoryStatisticsInterface)
    returning i64
    let this = (jI this)
    let p_storeFrontOrdersHistoryStatisticsInterface = (jI p_storeFrontOrdersHistoryStatisticsInterface)
    local l_storeFrontOrdersHistoryStatisticsInterface : i64 = p_storeFrontOrdersHistoryStatisticsInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFrontOrdersHistoryStatisticsView__initFields this)
    (StoreFrontOrdersHistoryStatisticsView__uset_storeFrontOrdersHistoryStatisticsInterface this (deref l_storeFrontOrdersHistoryStatisticsInterface))
    return 0:i64
# jsig StoreFrontOrdersHistoryStatisticsView__new_1 i64 -> i64
fn StoreFrontOrdersHistoryStatisticsView__new_1 (p_storeFrontOrdersHistoryStatisticsInterface)
    returning i64
    let p_storeFrontOrdersHistoryStatisticsInterface = (jI p_storeFrontOrdersHistoryStatisticsInterface)
    (StoreFrontOrdersHistoryStatisticsView__clinit)
    local this : i64 = (jnew (deref jcid_StoreFrontOrdersHistoryStatisticsView) (deref jsize_StoreFrontOrdersHistoryStatisticsView))
    (StoreFrontOrdersHistoryStatisticsView__init_1 (deref this) p_storeFrontOrdersHistoryStatisticsInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFrontOrdersHistoryStatisticsView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn StoreFrontOrdersHistoryStatisticsView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_hashMap : i64 = (jm_toHashMap_0 (StoreFrontOrdersHistoryStatisticsView__uget_storeFrontOrdersHistoryStatisticsInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (jgetf_NAME (StoreFrontOrdersHistoryStatisticsData__s_getInstance_0)) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

